package com.wibmo.threeds2.sdk.ui;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Toast;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.event.ACSPageEvents;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27247a;
    public final /* synthetic */ ChallengeNativeActivity b;

    public /* synthetic */ d(ChallengeNativeActivity challengeNativeActivity, int i2) {
        this.f27247a = i2;
        this.b = challengeNativeActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        int i2 = this.f27247a;
        ChallengeNativeActivity challengeNativeActivity = this.b;
        switch (i2) {
            case 0:
                challengeNativeActivity.H0();
                break;
            case 1:
                if (!challengeNativeActivity.p1) {
                    challengeNativeActivity.p1 = true;
                    challengeNativeActivity.P.setVisibility(0);
                    challengeNativeActivity.O.setRotation(180.0f);
                } else {
                    challengeNativeActivity.p1 = false;
                    challengeNativeActivity.P.setVisibility(8);
                    challengeNativeActivity.O.setRotation(360.0f);
                }
                break;
            case 2:
                if (!challengeNativeActivity.x1) {
                    challengeNativeActivity.x1 = true;
                    challengeNativeActivity.S.setVisibility(0);
                    challengeNativeActivity.R.setRotation(180.0f);
                } else {
                    challengeNativeActivity.x1 = false;
                    challengeNativeActivity.S.setVisibility(8);
                    challengeNativeActivity.R.setRotation(360.0f);
                }
                break;
            case 3:
                a.w.f27232g.x(ACSPageEvents.OOB_CONTINUE);
                ConfigParameters configParameters = challengeNativeActivity.X1;
                if (configParameters == null || !configParameters.f27190f) {
                    challengeNativeActivity.Y1 = Boolean.FALSE;
                } else {
                    challengeNativeActivity.q = new q(challengeNativeActivity, challengeNativeActivity.X1.f27191g);
                    challengeNativeActivity.Y1 = Boolean.TRUE;
                }
                challengeNativeActivity.p = new r(challengeNativeActivity);
                if (!challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                    if (challengeNativeActivity.Y1.booleanValue()) {
                        challengeNativeActivity.q.show();
                    } else {
                        challengeNativeActivity.p.show();
                    }
                }
                rx.d.a(new com.google.android.material.snackbar.e(challengeNativeActivity, 10)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.google.android.exoplayer2.text.cea.i(challengeNativeActivity, 18));
                break;
            case 4:
                if (!t.h(challengeNativeActivity)) {
                    Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                } else {
                    challengeNativeActivity.U0();
                }
                break;
            case 5:
                if (!t.h(challengeNativeActivity)) {
                    Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                } else {
                    challengeNativeActivity.T0();
                }
                break;
            case 6:
                if (!t.h(challengeNativeActivity)) {
                    Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                } else {
                    challengeNativeActivity.T0();
                }
                break;
            case 7:
                String string = challengeNativeActivity.Q.getText().toString();
                if (string.startsWith("http:") || string.startsWith("https:")) {
                    challengeNativeActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                }
                break;
            case 8:
                String string2 = challengeNativeActivity.P.getText().toString();
                if (string2.startsWith("http:") || string2.startsWith("https:")) {
                    challengeNativeActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)));
                }
                break;
            default:
                challengeNativeActivity.H0();
                break;
        }
    }
}
