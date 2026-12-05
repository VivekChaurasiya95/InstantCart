package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes4.dex */
final class zze extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.tasks.i f22669a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zze(Handler handler, com.google.android.gms.tasks.i iVar) {
        super(handler);
        this.f22669a = iVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i2, Bundle bundle) {
        com.google.android.gms.tasks.i iVar = this.f22669a;
        if (i2 == 1) {
            iVar.d(-1);
        } else if (i2 != 2) {
            iVar.d(1);
        } else {
            iVar.d(0);
        }
    }
}
