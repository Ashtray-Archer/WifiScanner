package com.wifiscanner.app;

import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import android.widget.LinearLayout;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import java.util.Arrays;

import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
public class SignalRowTest {
    @Test @Config(sdk = {29, 34}, qualifiers = "notnight")
    public void day() { checkRows(Configuration.UI_MODE_NIGHT_NO); }

    @Test @Config(sdk = {29, 34}, qualifiers = "night")
    public void night() { checkRows(Configuration.UI_MODE_NIGHT_YES); }

    private void checkRows(int mode) {
        for (int theme : new int[]{R.style.Theme_WifiScanner, R.style.Theme_WifiScanner_Green}) {
            ContextThemeWrapper context = new ContextThemeWrapper(RuntimeEnvironment.getApplication(), theme);
            assertEquals(mode, context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK);
            LinearLayout rows = new LinearLayout(context);
            rows.setOrientation(LinearLayout.VERTICAL);
            WifiAp three = new WifiAp(), four = new WifiAp();
            three.rssi = -56;
            four.rssi = -55;
            WifiApAdapter adapter = new WifiApAdapter(null);
            adapter.setAll(Arrays.asList(three, four));
            assertEquals(2, adapter.getItemCount());
            WifiApAdapter.VH first = adapter.onCreateViewHolder(rows, 0);
            WifiApAdapter.VH second = adapter.onCreateViewHolder(rows, 0);
            rows.addView(first.itemView);
            rows.addView(second.itemView);
            adapter.onBindViewHolder(first, 0);
            adapter.onBindViewHolder(second, 1);
            assertEquals("-55 dBm · Excellent", first.signal.getText().toString());
            assertEquals("-56 dBm · Good", second.signal.getText().toString());
            assertEquals(0xffa8d5ba, first.signal.getCurrentTextColor());
            assertEquals(0xff98caff, second.signal.getCurrentTextColor());
            assertNotEquals(first.signal.getCompoundDrawableTintList().getDefaultColor(),
                            second.signal.getCompoundDrawableTintList().getDefaultColor());
            adapter.onBindViewHolder(first, 1);
            assertEquals(second.signal.getCurrentTextColor(), first.signal.getCurrentTextColor());
            assertEquals(second.signal.getText().toString(), first.signal.getText().toString());
        }
    }
}
