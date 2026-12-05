package com.wibmo.threeds2.sdk.ui;

import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.Toast;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27248a;
    public final /* synthetic */ ChallengeNativeActivity b;

    public /* synthetic */ e(ChallengeNativeActivity challengeNativeActivity, int i2) {
        this.f27248a = i2;
        this.b = challengeNativeActivity;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) throws JSONException {
        int i3 = this.f27248a;
        ChallengeNativeActivity challengeNativeActivity = this.b;
        switch (i3) {
            case 0:
                if (i2 == 6) {
                    if (t.h(challengeNativeActivity)) {
                        challengeNativeActivity.U0();
                    } else {
                        Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                    }
                } else {
                    if (i2 != 4) {
                        return false;
                    }
                    if (challengeNativeActivity.F.getText().toString().isEmpty() || challengeNativeActivity.F.getText().toString().length() < challengeNativeActivity.Z1) {
                        Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.invalid_otp), 0).show();
                    } else if (t.h(challengeNativeActivity)) {
                        challengeNativeActivity.U0();
                    } else {
                        Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                    }
                }
                return true;
            default:
                if (i2 == 6) {
                    if (t.h(challengeNativeActivity)) {
                        challengeNativeActivity.U0();
                    } else {
                        Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                    }
                } else {
                    if (i2 != 4) {
                        return false;
                    }
                    if (challengeNativeActivity.G.getText().toString().isEmpty() || challengeNativeActivity.G.getText().toString().length() < challengeNativeActivity.Z1) {
                        Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.invalid_otp), 0).show();
                    } else if (t.h(challengeNativeActivity)) {
                        challengeNativeActivity.U0();
                    } else {
                        Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                    }
                }
                return true;
        }
    }
}
