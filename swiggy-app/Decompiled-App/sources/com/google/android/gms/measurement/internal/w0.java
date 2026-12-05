package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzm;
import com.google.android.gms.internal.measurement.zzx;
import com.payu.otpparser.Constants;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21694a;
    public /* synthetic */ v0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ String f21695c;

    public /* synthetic */ w0(int i2) {
        this.f21694a = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f21694a) {
            case 0:
                return new zzm("internal.remoteConfig", new z0(this.b, this.f21695c));
            case 1:
                v0 v0Var = this.b;
                String str = this.f21695c;
                t0 t0VarS0 = v0Var.x().s0(str);
                HashMap mapS = com.airbnb.lottie.compose.a.s("platform", "android", Constants.PACKAGE_NAME, str);
                mapS.put("gmp_version", 102001L);
                if (t0VarS0 != null) {
                    String strH = t0VarS0.h();
                    if (strH != null) {
                        mapS.put("app_version", strH);
                    }
                    mapS.put("app_version_int", Long.valueOf(t0VarS0.z()));
                    mapS.put("dynamite_version", Long.valueOf(t0VarS0.O()));
                }
                return mapS;
            default:
                v0 v0Var2 = this.b;
                String str2 = this.f21695c;
                w0 w0Var = new w0(1);
                w0Var.b = v0Var2;
                w0Var.f21695c = str2;
                return new zzx("internal.appMetadata", w0Var);
        }
    }
}
