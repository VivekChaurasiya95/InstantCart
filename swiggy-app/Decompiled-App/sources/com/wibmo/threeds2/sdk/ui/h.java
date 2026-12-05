package com.wibmo.threeds2.sdk.ui;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f27250a;
    public final /* synthetic */ m b;

    public h(m mVar, ObjectAnimator objectAnimator) {
        this.b = mVar;
        this.f27250a = objectAnimator;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        m mVar = this.b;
        if (mVar.f27264h.getProgress() < 100) {
            this.f27250a.cancel();
            mVar.f27260d.setVisibility(8);
            mVar.f27267k.setVisibility(0);
            mVar.p.setVisibility(8);
            mVar.f27268l.setText("Submit OTP");
        }
    }
}
