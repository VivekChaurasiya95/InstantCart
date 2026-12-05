package com.wibmo.threeds2.sdk.ui;

import android.content.DialogInterface;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27270a;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f27270a) {
            case 0:
                if (dialogInterface != null) {
                    try {
                        dialogInterface.dismiss();
                    } catch (IllegalArgumentException e2) {
                        LogInstrumentation.e("wibmo.3dssdk.CllBase", "Error: " + e2);
                        return;
                    }
                }
                break;
            default:
                if (dialogInterface != null) {
                    try {
                        dialogInterface.dismiss();
                    } catch (IllegalArgumentException e3) {
                        LogInstrumentation.e("wibmo.3dssdk.CllBase", "Error: " + e3);
                    }
                }
                break;
        }
    }
}
