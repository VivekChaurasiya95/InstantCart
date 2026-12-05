package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.payu.threedsui.constants.UIConstant;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public final class e2 extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f21396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x1 f21397f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e2(x1 x1Var, p1 p1Var, int i2) {
        super(p1Var);
        this.f21396e = i2;
        this.f21397f = x1Var;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:55:0x0163  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167  */
    /* JADX WARN: Code duplicated, block: B:60:0x0171  */
    /* JADX WARN: Code duplicated, block: B:63:0x0179  */
    /* JADX WARN: Code duplicated, block: B:64:0x017c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x024a A[Catch: IllegalArgumentException -> 0x0251, MalformedURLException -> 0x0253, TryCatch #5 {IllegalArgumentException -> 0x0251, MalformedURLException -> 0x0253, blocks: (B:78:0x01fe, B:80:0x024a, B:85:0x0255, B:87:0x025b, B:89:0x0263, B:90:0x0269, B:91:0x026d), top: B:112:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:87:0x025b A[Catch: IllegalArgumentException -> 0x0251, MalformedURLException -> 0x0253, TryCatch #5 {IllegalArgumentException -> 0x0251, MalformedURLException -> 0x0253, blocks: (B:78:0x01fe, B:80:0x024a, B:85:0x0255, B:87:0x025b, B:89:0x0263, B:90:0x0269, B:91:0x026d), top: B:112:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0263 A[Catch: IllegalArgumentException -> 0x0251, MalformedURLException -> 0x0253, TryCatch #5 {IllegalArgumentException -> 0x0251, MalformedURLException -> 0x0253, blocks: (B:78:0x01fe, B:80:0x024a, B:85:0x0255, B:87:0x025b, B:89:0x0263, B:90:0x0269, B:91:0x026d), top: B:112:0x01fe }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0285  */
    @Override // com.google.android.gms.measurement.internal.m
    public final void c() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        zzak zzakVarR;
        Bundle bundle;
        o oVarA;
        String str;
        int i2;
        String str2;
        a4 a4Var;
        String string;
        String strConcat;
        int i3 = this.f21396e;
        x1 x1Var = this.f21397f;
        switch (i3) {
            case 0:
                x1Var.X();
                break;
            case 1:
                x1Var.W();
                break;
            default:
                f1 f1Var = (f1) x1Var.b;
                h0 h0Var = f1Var.f21418i;
                a1 a1Var = f1Var.f21419j;
                f1.d(a1Var);
                a1Var.v();
                n2 n2Var = f1Var.r;
                f1.d(n2Var);
                f1.d(n2Var);
                String strC = f1Var.j().C();
                q0 q0Var = f1Var.f21417h;
                f1.b(q0Var);
                f1 f1Var2 = (f1) q0Var.b;
                q0Var.v();
                if (q0Var.G().i(zzjc$zza.AD_STORAGE)) {
                    f1Var2.n.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (q0Var.f21570j == null || jElapsedRealtime >= q0Var.f21572l) {
                        f fVar = f1Var2.f21416g;
                        fVar.getClass();
                        q0Var.f21572l = fVar.D(strC, t.b) + jElapsedRealtime;
                        try {
                            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(f1Var2.f21411a);
                            q0Var.f21570j = "";
                            String id = advertisingIdInfo.getId();
                            if (id != null) {
                                q0Var.f21570j = id;
                            }
                            q0Var.f21571k = advertisingIdInfo.isLimitAdTrackingEnabled();
                        } catch (Exception e2) {
                            q0Var.zzj().n.c("Unable to get advertising id", e2);
                            q0Var.f21570j = "";
                        }
                        pair = new Pair(q0Var.f21570j, Boolean.valueOf(q0Var.f21571k));
                    } else {
                        pair = new Pair(q0Var.f21570j, Boolean.valueOf(q0Var.f21571k));
                    }
                } else {
                    pair = new Pair("", Boolean.FALSE);
                }
                Boolean boolG = f1Var.f21416g.G("google_analytics_adid_collection_enabled");
                boolean z = false;
                if (!(boolG == null || boolG.booleanValue()) || ((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                    f1.d(h0Var);
                    h0Var.n.b("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                } else {
                    f1.d(n2Var);
                    n2Var.w();
                    ConnectivityManager connectivityManager = (ConnectivityManager) ((f1) n2Var.b).f21411a.getSystemService("connectivity");
                    URL url = null;
                    if (connectivityManager != null) {
                        try {
                            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        } catch (SecurityException unused) {
                            activeNetworkInfo = null;
                        }
                    } else {
                        activeNetworkInfo = null;
                    }
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        f1.d(h0Var);
                        h0Var.f21446j.b("Network is not available for Deferred Deep Link request. Skipping");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        u2 u2VarM = f1Var.m();
                        u2VarM.v();
                        u2VarM.z();
                        if (u2VarM.L() && u2VarM.u().A0() < 234200) {
                            a4Var = f1Var.f21421l;
                            f1.b(a4Var);
                            f1Var.j();
                            String str3 = (String) pair.first;
                            long jF = q0Var.w.f() - 1;
                            string = sb.toString();
                            try {
                                com.google.android.gms.common.internal.c0.f(str3);
                                com.google.android.gms.common.internal.c0.f(strC);
                                strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v102001." + a4Var.A0()) + "&rdid=" + str3 + "&bundleid=" + strC + "&retry=" + jF;
                                if (strC.equals(((f1) a4Var.b).f21416g.y("debug.deferred.deeplink"))) {
                                    strConcat = strConcat.concat("&ddl_test=1");
                                }
                                if (!string.isEmpty()) {
                                    if (string.charAt(0) != '&') {
                                        strConcat = strConcat.concat("&");
                                    }
                                    strConcat = strConcat.concat(string);
                                }
                                url = new URL(strConcat);
                            } catch (IllegalArgumentException e3) {
                                e = e3;
                                a4Var.zzj().f21443g.c("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                            } catch (MalformedURLException e4) {
                                e = e4;
                                a4Var.zzj().f21443g.c("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
                            }
                            if (url != null) {
                                f1.d(n2Var);
                                u0 u0Var = new u0();
                                u0Var.b = f1Var;
                                n2Var.v();
                                n2Var.w();
                                n2Var.zzl().C(new androidx.core.provider.j(n2Var, strC, url, u0Var));
                            }
                        } else {
                            x1 x1Var2 = f1Var.p;
                            f1.c(x1Var2);
                            x1Var2.v();
                            u2 u2VarM2 = ((f1) x1Var2.b).m();
                            u2VarM2.v();
                            u2VarM2.z();
                            c0 c0Var = u2VarM2.f21653e;
                            if (c0Var == null) {
                                u2VarM2.H();
                                u2VarM2.zzj().n.b("Failed to get consents; not connected to service yet.");
                            } else {
                                try {
                                    zzakVarR = c0Var.R(u2VarM2.O(false));
                                    u2VarM2.N();
                                } catch (RemoteException e5) {
                                    u2VarM2.zzj().f21443g.c("Failed to get consents; remote exception", e5);
                                    zzakVarR = null;
                                }
                                if (zzakVarR != null) {
                                    bundle = zzakVarR.f21745a;
                                } else {
                                    bundle = null;
                                }
                                if (bundle == null) {
                                    int i4 = f1Var.F;
                                    f1Var.F = i4 + 1;
                                    z = i4 < 10;
                                    f1.d(h0Var);
                                    j0 j0Var = h0Var.n;
                                    if (z) {
                                        str2 = "Retrying.";
                                    } else {
                                        str2 = "Skipping.";
                                    }
                                    j0Var.c(defpackage.w.D("Failed to retrieve DMA consent from the service, ", str2, " retryCount"), Integer.valueOf(f1Var.F));
                                } else {
                                    q1 q1VarD = q1.d(100, bundle);
                                    sb.append("&gcs=");
                                    sb.append(q1VarD.n());
                                    oVarA = o.a(100, bundle);
                                    str = oVarA.f21541d;
                                    sb.append("&dma=");
                                    if (oVarA.f21540c == Boolean.FALSE) {
                                        i2 = 0;
                                    } else {
                                        i2 = 1;
                                    }
                                    sb.append(i2);
                                    if (!TextUtils.isEmpty(str)) {
                                        sb.append("&dma_cps=");
                                        sb.append(str);
                                    }
                                    int i5 = o.c(bundle) == Boolean.TRUE ? 0 : 1;
                                    sb.append("&npa=");
                                    sb.append(i5);
                                    f1.d(h0Var);
                                    h0Var.o.c("Consent query parameters to Bow", sb);
                                    a4Var = f1Var.f21421l;
                                    f1.b(a4Var);
                                    f1Var.j();
                                    String str4 = (String) pair.first;
                                    long jF2 = q0Var.w.f() - 1;
                                    string = sb.toString();
                                    com.google.android.gms.common.internal.c0.f(str4);
                                    com.google.android.gms.common.internal.c0.f(strC);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v102001." + a4Var.A0()) + "&rdid=" + str4 + "&bundleid=" + strC + "&retry=" + jF2;
                                    if (strC.equals(((f1) a4Var.b).f21416g.y("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        f1.d(n2Var);
                                        u0 u0Var2 = new u0();
                                        u0Var2.b = f1Var;
                                        n2Var.v();
                                        n2Var.w();
                                        n2Var.zzl().C(new androidx.core.provider.j(n2Var, strC, url, u0Var2));
                                    }
                                }
                            }
                            zzakVarR = null;
                            if (zzakVarR != null) {
                                bundle = zzakVarR.f21745a;
                            } else {
                                bundle = null;
                            }
                            if (bundle == null) {
                                int i6 = f1Var.F;
                                f1Var.F = i6 + 1;
                                if (i6 < 10) {
                                }
                                f1.d(h0Var);
                                j0 j0Var2 = h0Var.n;
                                if (z) {
                                    str2 = "Retrying.";
                                } else {
                                    str2 = "Skipping.";
                                }
                                j0Var2.c(defpackage.w.D("Failed to retrieve DMA consent from the service, ", str2, " retryCount"), Integer.valueOf(f1Var.F));
                            } else {
                                q1 q1VarD2 = q1.d(100, bundle);
                                sb.append("&gcs=");
                                sb.append(q1VarD2.n());
                                oVarA = o.a(100, bundle);
                                str = oVarA.f21541d;
                                sb.append("&dma=");
                                if (oVarA.f21540c == Boolean.FALSE) {
                                    i2 = 0;
                                } else {
                                    i2 = 1;
                                }
                                sb.append(i2);
                                if (!TextUtils.isEmpty(str)) {
                                    sb.append("&dma_cps=");
                                    sb.append(str);
                                }
                                if (o.c(bundle) == Boolean.TRUE) {
                                }
                                sb.append("&npa=");
                                sb.append(i5);
                                f1.d(h0Var);
                                h0Var.o.c("Consent query parameters to Bow", sb);
                                a4Var = f1Var.f21421l;
                                f1.b(a4Var);
                                f1Var.j();
                                String str5 = (String) pair.first;
                                long jF3 = q0Var.w.f() - 1;
                                string = sb.toString();
                                com.google.android.gms.common.internal.c0.f(str5);
                                com.google.android.gms.common.internal.c0.f(strC);
                                strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v102001." + a4Var.A0()) + "&rdid=" + str5 + "&bundleid=" + strC + "&retry=" + jF3;
                                if (strC.equals(((f1) a4Var.b).f21416g.y("debug.deferred.deeplink"))) {
                                    strConcat = strConcat.concat("&ddl_test=1");
                                }
                                if (!string.isEmpty()) {
                                    if (string.charAt(0) != '&') {
                                        strConcat = strConcat.concat("&");
                                    }
                                    strConcat = strConcat.concat(string);
                                }
                                url = new URL(strConcat);
                                if (url != null) {
                                    f1.d(n2Var);
                                    u0 u0Var3 = new u0();
                                    u0Var3.b = f1Var;
                                    n2Var.v();
                                    n2Var.w();
                                    n2Var.zzl().C(new androidx.core.provider.j(n2Var, strC, url, u0Var3));
                                }
                            }
                        }
                    }
                }
                if (z) {
                    x1Var.t.b(UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
                }
                break;
        }
    }
}
