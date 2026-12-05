package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r3 implements m0, z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21608a;
    public /* synthetic */ u3 b;

    public /* synthetic */ r3(u3 u3Var, int i2) {
        this.f21608a = i2;
        this.b = u3Var;
    }

    @Override // com.google.android.gms.measurement.internal.m0
    public void y(String str, int i2, Throwable th, byte[] bArr, Map map) {
        switch (this.f21608a) {
            case 0:
                this.b.H(str, i2, th, bArr, map);
                break;
            default:
                this.b.H(str, i2, th, bArr, map);
                break;
        }
    }

    @Override // com.google.android.gms.measurement.internal.z3
    public void zza(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        u3 u3Var = this.b;
        if (!zIsEmpty) {
            u3Var.zzl().E(new androidx.appcompat.view.menu.f(this, str, str2, bundle, 9));
            return;
        }
        f1 f1Var = u3Var.f21669l;
        if (f1Var != null) {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21443g.c("AppId not known when logging event", str2);
        }
    }

    public /* synthetic */ r3() {
        this.f21608a = 0;
    }
}
