package com.focus.shortblocker;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class BlockedActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BlockerSettings settings = new BlockerSettings(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(40, 48, 40, 48);

        TextView title = new TextView(this);
        title.setText("已开启专注模式");
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        root.addView(title, matchWrap());

        TextView message = new TextView(this);
        message.setText("刚刚尝试打开的应用已被拦截。\n\n如果确实需要使用，请回到本应用关闭拦截开关。");
        message.setTextSize(17);
        message.setGravity(Gravity.CENTER);
        message.setPadding(0, 32, 0, 32);
        root.addView(message, matchWrap());

        TextView lastPackage = new TextView(this);
        lastPackage.setText("最近拦截：" + readablePackageName(settings.getLastBlockedPackage()));
        lastPackage.setGravity(Gravity.CENTER);
        root.addView(lastPackage, matchWrap());

        Button closeButton = new Button(this);
        closeButton.setText("知道了");
        closeButton.setOnClickListener(view -> finish());
        root.addView(closeButton, matchWrap());

        setContentView(root);
    }

    private String readablePackageName(String packageName) {
        if (BlockerSettings.DOUYIN_PACKAGE.equals(packageName)) {
            return "抖音";
        }
        if (BlockerSettings.KUAISHOU_PACKAGE.equals(packageName)) {
            return "快手";
        }
        return packageName == null || packageName.isEmpty() ? "未知应用" : packageName;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
    }
}
