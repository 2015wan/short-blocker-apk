package com.focus.shortblocker;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends Activity {
    private BlockerSettings blockerSettings;
    private TextView statusText;
    private Switch blockingSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        blockerSettings = new BlockerSettings(this);
        setContentView(createContentView());
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshState();
    }

    private View createContentView() {
        ScrollView scrollView = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 48, 40, 48);
        scrollView.addView(root);

        TextView title = new TextView(this);
        title.setText("专注拦截器");
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER_HORIZONTAL);
        root.addView(title, matchWrap());

        TextView description = new TextView(this);
        description.setText("开启后，打开抖音或快手会立即返回桌面，并显示专注提示。关闭后恢复正常。");
        description.setTextSize(16);
        description.setPadding(0, 32, 0, 24);
        root.addView(description, matchWrap());

        blockingSwitch = new Switch(this);
        blockingSwitch.setText("开启拦截");
        blockingSwitch.setTextSize(18);
        blockingSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            blockerSettings.setBlockingEnabled(isChecked);
            refreshState();
        });
        root.addView(blockingSwitch, matchWrap());

        statusText = new TextView(this);
        statusText.setTextSize(15);
        statusText.setPadding(0, 24, 0, 24);
        root.addView(statusText, matchWrap());

        Button accessibilityButton = new Button(this);
        accessibilityButton.setText("打开无障碍设置");
        accessibilityButton.setOnClickListener(view ->
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(accessibilityButton, matchWrap());

        Button batteryButton = new Button(this);
        batteryButton.setText("忽略电池优化");
        batteryButton.setOnClickListener(view -> openBatteryOptimizationSettings());
        root.addView(batteryButton, matchWrap());

        TextView oppoGuide = new TextView(this);
        oppoGuide.setText("OPPO 设置建议：允许本应用自启动、允许后台运行、在最近任务中锁定本应用，并不要手动关闭无障碍服务。");
        oppoGuide.setTextSize(14);
        oppoGuide.setPadding(0, 32, 0, 0);
        root.addView(oppoGuide, matchWrap());

        return scrollView;
    }

    private void refreshState() {
        boolean enabled = blockerSettings.isBlockingEnabled();
        boolean accessibilityEnabled = isAccessibilityServiceEnabled();
        blockingSwitch.setChecked(enabled);
        statusText.setText("拦截开关：" + (enabled ? "已开启" : "已关闭")
                + "\n无障碍服务：" + (accessibilityEnabled ? "已开启" : "未开启")
                + "\n目标应用：抖音、快手");
    }

    private boolean isAccessibilityServiceEnabled() {
        String enabledServices = Settings.Secure.getString(
                getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        );
        if (TextUtils.isEmpty(enabledServices)) {
            return false;
        }
        String expected = getPackageName() + "/" + BlockAccessibilityService.class.getName();
        return enabledServices.toLowerCase().contains(expected.toLowerCase());
    }

    private void openBatteryOptimizationSettings() {
        Intent intent = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
        intent.setData(Uri.parse("package:" + getPackageName()));
        try {
            startActivity(intent);
        } catch (Exception ignored) {
            startActivity(new Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS));
        }
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
    }
}
