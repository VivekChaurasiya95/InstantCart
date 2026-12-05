package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzrw;
import com.payu.threedsbase.constants.APIConstants;
import java.util.HashMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class o3 extends n3 {
    public static String A(t0 t0Var) {
        Uri.Builder builder = new Uri.Builder();
        String strJ = t0Var.j();
        if (TextUtils.isEmpty(strJ)) {
            strJ = t0Var.d();
        }
        builder.scheme((String) t.f21626f.a(null)).encodedAuthority((String) t.f21627g.a(null)).path("config/app/" + strJ).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", "102001").appendQueryParameter("runtime_version", "0");
        return builder.build().toString();
    }

    public final String B(String str) {
        String strR = y().R(str);
        if (TextUtils.isEmpty(strR)) {
            return (String) t.r.a(null);
        }
        Uri uri = Uri.parse((String) t.r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strR + CLConstants.DOT_SALT_DELIMETER + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }

    public final q3 z(String str) {
        t0 t0VarS0;
        if (zzrw.zza()) {
            q3 q3Var = null;
            if (((f1) this.b).f21416g.I(null, t.v0)) {
                u();
                if (a4.z0(str)) {
                    zzj().o.b("sgtm feature flag enabled.");
                    t0 t0VarS1 = x().s0(str);
                    if (t0VarS1 == null) {
                        return new q3(B(str), zznt.GOOGLE_ANALYTICS);
                    }
                    String strG = t0VarS1.g();
                    zzfx.zzd zzdVarN = y().N(str);
                    if (zzdVarN == null || (t0VarS0 = x().s0(str)) == null || ((!zzdVarN.zzr() || zzdVarN.zzh().zza() != 100) && !u().x0(str, t0VarS0.l()) && (TextUtils.isEmpty(strG) || strG.hashCode() % 100 >= zzdVarN.zzh().zza()))) {
                        return new q3(B(str), zznt.GOOGLE_ANALYTICS);
                    }
                    if (t0VarS1.p()) {
                        zzj().o.b("sgtm upload enabled in manifest.");
                        zzfx.zzd zzdVarN2 = y().N(t0VarS1.f());
                        if (zzdVarN2 != null && zzdVarN2.zzr()) {
                            String strZze = zzdVarN2.zzh().zze();
                            if (!TextUtils.isEmpty(strZze)) {
                                String strZzd = zzdVarN2.zzh().zzd();
                                zzj().o.a(strZze, "sgtm configured with upload_url, server_info", TextUtils.isEmpty(strZzd) ? APIConstants.CHALLENGE_SUCCESS_VALUE : "N");
                                if (TextUtils.isEmpty(strZzd)) {
                                    q3Var = new q3(strZze, zznt.SGTM);
                                } else {
                                    HashMap mapP = androidx.compose.ui.unit.a.p("x-sgtm-server-info", strZzd);
                                    if (!TextUtils.isEmpty(t0VarS1.l())) {
                                        mapP.put("x-gtm-server-preview", t0VarS1.l());
                                    }
                                    zznt zzntVar = zznt.SGTM;
                                    q3Var = new q3();
                                    q3Var.f21586a = strZze;
                                    q3Var.b = mapP;
                                    q3Var.f21587c = zzntVar;
                                }
                            }
                        }
                    }
                    if (q3Var != null) {
                        return q3Var;
                    }
                }
            }
        }
        return new q3(B(str), zznt.GOOGLE_ANALYTICS);
    }
}
