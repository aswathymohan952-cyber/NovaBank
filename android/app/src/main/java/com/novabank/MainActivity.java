package com.novabank;

import android.app.Activity;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.content.DialogInterface;
public class MainActivity extends Activity {

    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        showLoginScreen();
    }

    private void showLoginScreen() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("NovaBank");
        title.setTextSize(32);
        title.setTextColor(Color.rgb(15, 23, 42));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Secure Online Banking");
        subtitle.setTextSize(18);
        subtitle.setGravity(Gravity.CENTER);

        Button fingerprintButton = new Button(this);
        fingerprintButton.setText("🔐 Login with Fingerprint");

        statusText = new TextView(this);
        statusText.setText("Use your fingerprint to continue");
        statusText.setTextSize(16);
        statusText.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(subtitle);

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        buttonParams.setMargins(0, 50, 0, 20);

        layout.addView(fingerprintButton, buttonParams);
        layout.addView(statusText);

        setContentView(layout);

     fingerprintButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        authenticateFingerprint();
    }
});
    }

    private void authenticateFingerprint() {

        android.hardware.biometrics.BiometricManager biometricManager =
                getSystemService(android.hardware.biometrics.BiometricManager.class);

        if (biometricManager == null) {
            statusText.setText("Biometric authentication is not available.");
            return;
        }

        int result = biometricManager.canAuthenticate(
                android.hardware.biometrics.BiometricManager.Authenticators.BIOMETRIC_STRONG
        );

        if (result != android.hardware.biometrics.BiometricManager.BIOMETRIC_SUCCESS) {

            statusText.setText(
                    "Fingerprint authentication is not available.\n" +
                    "Please register a fingerprint in Android Settings."
            );

            return;
        }

        android.hardware.biometrics.BiometricPrompt.AuthenticationCallback callback =
                new android.hardware.biometrics.BiometricPrompt.AuthenticationCallback() {

                    @Override
                    public void onAuthenticationSucceeded(
                            android.hardware.biometrics.BiometricPrompt.AuthenticationResult result) {

                        runOnUiThread(new Runnable() {
    @Override
    public void run() {
        statusText.setText("✓ Fingerprint verified!");
        showDashboard();
    }
});
                    }

                    @Override
                    public void onAuthenticationFailed() {

                       runOnUiThread(new Runnable() {
    @Override
    public void run() {
        statusText.setText("Fingerprint not recognized. Try again.");
    }
});
                    }

                    @Override
                    public void onAuthenticationError(
                            int errorCode,
                            CharSequence errString) {

                       runOnUiThread(new Runnable() {
    @Override
    public void run() {
        statusText.setText("Authentication error: " + errString);
    }
});
                    }
                };

        android.hardware.biometrics.BiometricPrompt prompt =
                new android.hardware.biometrics.BiometricPrompt.Builder(this)
                        .setTitle("NovaBank Authentication")
                        .setSubtitle("Verify your fingerprint")
                        .setDescription("Use your registered fingerprint to access NovaBank.")
                        .setNegativeButton(
                                "Cancel",
                                getMainExecutor(),
                                new DialogInterface.OnClickListener() {
    @Override
    public void onClick(DialogInterface dialog, int which) {
        statusText.setText("Authentication cancelled.");
    }
}
                        )
                        .build();

        prompt.authenticate(
                new CancellationSignal(),
                getMainExecutor(),
                callback
        );
    }

    private void showDashboard() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("NovaBank");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(30, 58, 138));

        TextView welcome = new TextView(this);
        welcome.setText("\nWelcome back, Admin 👋");
        welcome.setTextSize(20);

        Button accountsButton = new Button(this);
        accountsButton.setText("ACCOUNT TYPES");

        layout.addView(title);
        layout.addView(welcome);
        layout.addView(accountsButton);

        setContentView(layout);

       accountsButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        showAccountTypes();
    }
});
    }

    private void showAccountTypes() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(this);
        title.setText("ACCOUNT TYPES");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(30, 58, 138));

        TextView subtitle = new TextView(this);
        subtitle.setText(
                "Choose an account to view its available balance."
        );
        subtitle.setTextSize(16);

        Button savingsButton = new Button(this);
        savingsButton.setText("💰 Savings Account");

        Button currentButton = new Button(this);
        currentButton.setText("🏦 Current Account");

        layout.addView(title);
        layout.addView(subtitle);

        layout.addView(savingsButton);
        layout.addView(currentButton);

        setContentView(layout);

        savingsButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        showSavingsBalance();
    }
});

        currentButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        showCurrentBalance();
    }
});
    }

    private void showSavingsBalance() {

        showBalancePage(
                "💰 Savings Account",
                "Available Balance",
                "₹10,000.00"
        );
    }

    private void showCurrentBalance() {

        showBalancePage(
                "🏦 Current Account",
                "Available Balance",
                "₹0.00"
        );
    }

    private void showBalancePage(
            String accountName,
            String balanceLabel,
            String balance) {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 40, 30, 40);

        TextView title = new TextView(this);
        title.setText(accountName);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);

        TextView label = new TextView(this);
        label.setText("\n" + balanceLabel);
        label.setTextSize(16);
        label.setGravity(Gravity.CENTER);

        TextView balanceView = new TextView(this);
        balanceView.setText(balance);
        balanceView.setTextSize(36);
        balanceView.setTextColor(Color.rgb(4, 120, 87));
        balanceView.setGravity(Gravity.CENTER);

        Button backButton = new Button(this);
        backButton.setText("← Back to Account Types");

        layout.addView(title);
        layout.addView(label);
        layout.addView(balanceView);
        layout.addView(backButton);

        setContentView(layout);

        backButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        showAccountTypes();
    }
});

    }
}
