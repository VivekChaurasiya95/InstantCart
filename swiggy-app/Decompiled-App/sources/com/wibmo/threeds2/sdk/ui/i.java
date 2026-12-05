package com.wibmo.threeds2.sdk.ui;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f27251a;

    public i(m mVar) {
        this.f27251a = mVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (i2 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        this.f27251a.a();
        return false;
    }
}
