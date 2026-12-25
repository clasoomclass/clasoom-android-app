package com.clasoom.mobile;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int NAVY = Color.rgb(10, 49, 139);
    private static final int BLUE = Color.rgb(20, 83, 210);
    private static final int ORANGE = Color.rgb(245, 105, 0);
    private String selectedRole = "Student";
    private Button studentButton, teacherButton, adminButton;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(dp(24), dp(18), dp(24), dp(28));
        page.setBackgroundColor(Color.WHITE);
        scroll.addView(page);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.clasoom_logo);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        page.addView(logo, new LinearLayout.LayoutParams(-1, dp(205)));

        TextView heading = text("Welcome to Clasoom", 24, NAVY, true);
        heading.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams hp = params(-1, -2); hp.topMargin = dp(8); page.addView(heading, hp);
        TextView sub = text("Sign in to continue learning", 14, Color.DKGRAY, false);
        sub.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = params(-1, -2); sp.topMargin = dp(6); page.addView(sub, sp);

        TextView roleLabel = text("Select your account", 15, NAVY, true);
        LinearLayout.LayoutParams rl = params(-1, -2); rl.topMargin = dp(28); page.addView(roleLabel, rl);
        LinearLayout roles = new LinearLayout(this); roles.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rp = params(-1, -2); rp.topMargin = dp(12); page.addView(roles, rp);
        studentButton = roleButton("Student"); teacherButton = roleButton("Teacher"); adminButton = roleButton("Admin");
        roles.addView(studentButton, weightParams()); roles.addView(teacherButton, weightParams()); roles.addView(adminButton, weightParams());
        updateRoleButtons();

        EditText email = field("Email or mobile number", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        LinearLayout.LayoutParams ep = params(-1, dp(54)); ep.topMargin = dp(24); page.addView(email, ep);
        EditText password = field("Password", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        LinearLayout.LayoutParams pp = params(-1, dp(54)); pp.topMargin = dp(12); page.addView(password, pp);

        Button login = new Button(this); login.setText("Continue"); login.setTextColor(Color.WHITE); login.setAllCaps(false);
        login.setTextSize(16); login.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ORANGE));
        LinearLayout.LayoutParams lp = params(-1, dp(54)); lp.topMargin = dp(22); page.addView(login, lp);
        login.setOnClickListener(v -> Toast.makeText(this, "Login connection will be enabled after Clasoom authentication configuration.", Toast.LENGTH_LONG).show());

        TextView site = text("www.clasoom.com", 14, BLUE, true); site.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams wp = params(-1, -2); wp.topMargin = dp(24); page.addView(site, wp);
        site.setOnClickListener(v -> startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse("https://www.clasoom.com"))));
        setContentView(scroll);
    }

    private Button roleButton(String label) {
        Button b = new Button(this); b.setText(label); b.setAllCaps(false); b.setTextSize(12);
        b.setOnClickListener(v -> { selectedRole = label; updateRoleButtons(); }); return b;
    }
    private void updateRoleButtons() {
        setRole(studentButton, "Student"); setRole(teacherButton, "Teacher"); setRole(adminButton, "Admin");
    }
    private void setRole(Button b, String role) {
        boolean active = selectedRole.equals(role); b.setTextColor(active ? Color.WHITE : NAVY);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(active ? NAVY : Color.rgb(235,240,250)));
    }
    private EditText field(String hint, int type) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setTextSize(15); e.setHint(hint); e.setInputType(type);
        e.setPadding(dp(14), 0, dp(14), 0); e.setBackgroundTintList(android.content.res.ColorStateList.valueOf(BLUE)); return e;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    private LinearLayout.LayoutParams params(int w, int h) { return new LinearLayout.LayoutParams(w, h); }
    private LinearLayout.LayoutParams weightParams() { LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(48), 1); p.setMargins(dp(3),0,dp(3),0); return p; }
    private int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
}
