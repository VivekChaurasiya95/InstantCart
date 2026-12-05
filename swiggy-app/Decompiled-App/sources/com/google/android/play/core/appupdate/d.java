package com.google.android.play.core.appupdate;

import android.content.IntentFilter;
import androidx.appcompat.app.v;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.google.android.play.core.appupdate.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22622a;
    public final v b;

    public /* synthetic */ d(v vVar, int i2) {
        this.f22622a = i2;
        this.b = vVar;
    }

    @Override // com.google.android.play.core.appupdate.internal.c
    public final Object zza() {
        int i2 = this.f22622a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                return new c(new com.google.android.play.core.appupdate.internal.l("AppUpdateListenerRegistry", 0), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), ((androidx.compose.ui.text.font.a) vVar.b).f8412a);
            default:
                return new k(((androidx.compose.ui.text.font.a) vVar.b).f8412a);
        }
    }
}
