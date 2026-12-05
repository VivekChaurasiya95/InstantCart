package com.wibmo.threeds2.sdk.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27252a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f27254d;

    public /* synthetic */ j(m mVar, Object obj, Object obj2, int i2) {
        this.f27252a = i2;
        this.f27254d = mVar;
        this.b = obj;
        this.f27253c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        int i2 = this.f27252a;
        Object obj = this.f27253c;
        Object obj2 = this.b;
        m mVar = this.f27254d;
        switch (i2) {
            case 0:
                ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) obj2;
                if (!t.h(challengeNativeActivity)) {
                    Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                } else if (mVar.f27259c.getText().toString().isEmpty()) {
                    Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.otp_not_empty), 0).show();
                } else if (mVar.f27259c.getText().toString().length() >= mVar.x) {
                    InputMethodManager inputMethodManager = (InputMethodManager) challengeNativeActivity.getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(mVar.f27259c.getWindowToken(), 0);
                    }
                    String string = mVar.f27259c.getText().toString();
                    ChallengeNativeActivity challengeNativeActivity2 = (ChallengeNativeActivity) ((com.google.android.gms.dynamic.d) obj).b;
                    if (challengeNativeActivity2.a2) {
                        challengeNativeActivity2.G.setText(string);
                    } else {
                        challengeNativeActivity2.F.setText(string);
                    }
                    challengeNativeActivity2.U1 = true;
                    challengeNativeActivity2.U0();
                } else {
                    Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.invalid_otp), 0).show();
                }
                break;
            case 1:
                ChallengeNativeActivity challengeNativeActivity3 = (ChallengeNativeActivity) obj2;
                if (!t.h(challengeNativeActivity3)) {
                    Toast.makeText(challengeNativeActivity3.getApplicationContext(), challengeNativeActivity3.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                } else {
                    TextView textView = mVar.n;
                    if (textView != null) {
                        textView.setEnabled(false);
                    }
                    mVar.f27258a = true;
                    ProgressBar progressBar = mVar.f27264h;
                    if (progressBar != null) {
                        progressBar.setProgress(0);
                    }
                    ChallengeNativeActivity challengeNativeActivity4 = (ChallengeNativeActivity) ((com.google.android.gms.dynamic.d) obj).b;
                    challengeNativeActivity4.U1 = false;
                    challengeNativeActivity4.T0();
                }
                break;
            default:
                if (mVar.f27264h.getProgress() < 100) {
                    ((ObjectAnimator) obj2).cancel();
                    mVar.f27260d.setVisibility(8);
                    mVar.f27259c.setText((String) obj);
                    mVar.f27267k.setVisibility(0);
                    mVar.p.setVisibility(8);
                    mVar.f27268l.setText("Submit OTP");
                    boolean z = mVar.F;
                    TextView textView2 = mVar.n;
                    if (!z) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setVisibility(0);
                        mVar.n.setEnabled(true);
                        mVar.c((Activity) mVar.E.get());
                    }
                }
                break;
        }
    }
}
