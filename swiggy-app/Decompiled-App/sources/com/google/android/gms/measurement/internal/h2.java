package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class h2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21452a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f21454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21456f;

    public h2(k2 k2Var, boolean z, Uri uri, String str, String str2) {
        this.f21452a = 1;
        this.b = z;
        this.f21455e = uri;
        this.f21453c = str;
        this.f21454d = str2;
        this.f21456f = k2Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e6 A[Catch: RuntimeException -> 0x005c, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[Catch: RuntimeException -> 0x005c, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c A[Catch: RuntimeException -> 0x005c, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x014d A[Catch: RuntimeException -> 0x005c, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0169 A[Catch: RuntimeException -> 0x005c, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0172 A[Catch: RuntimeException -> 0x005c, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0182 A[Catch: RuntimeException -> 0x005c, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0188 A[Catch: RuntimeException -> 0x005c, TryCatch #0 {RuntimeException -> 0x005c, blocks: (B:7:0x003f, B:9:0x0050, B:15:0x0060, B:48:0x00e6, B:50:0x00f0, B:55:0x0106, B:57:0x010c, B:60:0x0119, B:62:0x011f, B:63:0x0134, B:66:0x0145, B:69:0x014d, B:73:0x0169, B:76:0x017e, B:75:0x0172, B:77:0x0182, B:79:0x0188, B:81:0x018e, B:83:0x0194, B:85:0x019c, B:87:0x01a4, B:89:0x01ac, B:91:0x01b2, B:92:0x01b7, B:20:0x0078, B:23:0x0080, B:27:0x008d, B:29:0x0093, B:31:0x0099, B:33:0x009f, B:35:0x00a7, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:43:0x00cb, B:45:0x00d9), top: B:98:0x003f }] */
    @Override // java.lang.Runnable
    public final void run() {
        u0 u0Var;
        Bundle bundleH;
        boolean z;
        String str;
        CharSequence charSequence;
        String str2;
        u0 u0Var2;
        Bundle bundleH2;
        int i2 = this.f21452a;
        Object obj = this.f21455e;
        Object obj2 = this.f21456f;
        switch (i2) {
            case 0:
                u2 u2VarM = ((f1) ((x1) obj2).b).m();
                u2VarM.v();
                u2VarM.z();
                u2VarM.E(new w2(u2VarM, (AtomicReference) obj, this.f21453c, this.f21454d, u2VarM.O(false), this.b));
                break;
            case 1:
                Uri uri = (Uri) obj;
                String str3 = this.f21454d;
                x1 x1Var = ((k2) obj2).f21510a;
                x1Var.v();
                try {
                    a4 a4VarU = x1Var.u();
                    u0 u0Var3 = x1Var.r;
                    f1 f1Var = (f1) x1Var.b;
                    boolean z2 = zzqn.zza() && f1Var.f21416g.I(null, t.R0);
                    if (!TextUtils.isEmpty(str3)) {
                        if (!str3.contains("gclid")) {
                            if (z2) {
                                u0Var = u0Var3;
                                if (!str3.contains("gbraid")) {
                                }
                                z = this.b;
                                str = this.f21453c;
                                if (z) {
                                    a4 a4VarU2 = x1Var.u();
                                    if (zzqn.zza()) {
                                        str2 = "Activity created with data 'referrer' without required params";
                                        charSequence = "utm_medium";
                                        boolean z3 = f1Var.f21416g.I(null, t.R0);
                                        bundleH2 = a4VarU2.H(z3, uri);
                                        if (bundleH2 != null) {
                                            bundleH2.putString("_cis", "intent");
                                            if (!bundleH2.containsKey("gclid") && bundleH != null && bundleH.containsKey("gclid")) {
                                                bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                            }
                                            x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                            u0Var2 = u0Var;
                                            u0Var2.a(str, bundleH2);
                                        }
                                        if (TextUtils.isEmpty(str3)) {
                                            x1Var.zzj().n.c("Activity created with referrer", str3);
                                            if (!f1Var.f21416g.I(null, t.o0)) {
                                                if (bundleH != null) {
                                                    x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                                    u0Var2.a(str, bundleH);
                                                } else {
                                                    x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                                }
                                                x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                            } else if (str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains(charSequence) && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                                                x1Var.zzj().n.b(str2);
                                            } else if (!TextUtils.isEmpty(str3)) {
                                                x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", str3, true);
                                            }
                                        }
                                    } else {
                                        charSequence = "utm_medium";
                                        str2 = "Activity created with data 'referrer' without required params";
                                    }
                                    bundleH2 = a4VarU2.H(z3, uri);
                                    if (bundleH2 != null) {
                                        bundleH2.putString("_cis", "intent");
                                        if (!bundleH2.containsKey("gclid")) {
                                            bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                        }
                                        x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                        u0Var2 = u0Var;
                                        u0Var2.a(str, bundleH2);
                                    }
                                    if (TextUtils.isEmpty(str3)) {
                                        x1Var.zzj().n.c("Activity created with referrer", str3);
                                        if (!f1Var.f21416g.I(null, t.o0)) {
                                            if (str3.contains("gclid")) {
                                            }
                                            x1Var.zzj().n.b(str2);
                                        } else {
                                            if (bundleH != null) {
                                                x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                                u0Var2.a(str, bundleH);
                                            } else {
                                                x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                            }
                                            x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                        }
                                    }
                                } else {
                                    charSequence = "utm_medium";
                                    str2 = "Activity created with data 'referrer' without required params";
                                }
                                u0Var2 = u0Var;
                                if (TextUtils.isEmpty(str3)) {
                                    x1Var.zzj().n.c("Activity created with referrer", str3);
                                    if (!f1Var.f21416g.I(null, t.o0)) {
                                        if (str3.contains("gclid")) {
                                        }
                                        x1Var.zzj().n.b(str2);
                                    } else {
                                        if (bundleH != null) {
                                            x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                            u0Var2.a(str, bundleH);
                                        } else {
                                            x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                        }
                                        x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                    }
                                }
                            } else {
                                u0Var = u0Var3;
                            }
                            if (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_id") && !str3.contains("dclid") && !str3.contains("srsltid") && !str3.contains("sfmc_id")) {
                                a4VarU.zzj().n.b("Activity created with data 'referrer' without required params");
                            }
                            z = this.b;
                            str = this.f21453c;
                            if (z) {
                                a4 a4VarU3 = x1Var.u();
                                if (zzqn.zza()) {
                                    str2 = "Activity created with data 'referrer' without required params";
                                    charSequence = "utm_medium";
                                    if (f1Var.f21416g.I(null, t.R0)) {
                                    }
                                    bundleH2 = a4VarU3.H(z3, uri);
                                    if (bundleH2 != null) {
                                        bundleH2.putString("_cis", "intent");
                                        if (!bundleH2.containsKey("gclid")) {
                                            bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                        }
                                        x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                        u0Var2 = u0Var;
                                        u0Var2.a(str, bundleH2);
                                    }
                                    if (TextUtils.isEmpty(str3)) {
                                        x1Var.zzj().n.c("Activity created with referrer", str3);
                                        if (!f1Var.f21416g.I(null, t.o0)) {
                                            if (str3.contains("gclid")) {
                                            }
                                            x1Var.zzj().n.b(str2);
                                        } else {
                                            if (bundleH != null) {
                                                x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                                u0Var2.a(str, bundleH);
                                            } else {
                                                x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                            }
                                            x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                        }
                                    }
                                } else {
                                    charSequence = "utm_medium";
                                    str2 = "Activity created with data 'referrer' without required params";
                                }
                                bundleH2 = a4VarU3.H(z3, uri);
                                if (bundleH2 != null) {
                                    bundleH2.putString("_cis", "intent");
                                    if (!bundleH2.containsKey("gclid")) {
                                        bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                    }
                                    x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                    u0Var2 = u0Var;
                                    u0Var2.a(str, bundleH2);
                                }
                                if (TextUtils.isEmpty(str3)) {
                                    x1Var.zzj().n.c("Activity created with referrer", str3);
                                    if (!f1Var.f21416g.I(null, t.o0)) {
                                        if (str3.contains("gclid")) {
                                        }
                                        x1Var.zzj().n.b(str2);
                                    } else {
                                        if (bundleH != null) {
                                            x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                            u0Var2.a(str, bundleH);
                                        } else {
                                            x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                        }
                                        x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                    }
                                }
                            } else {
                                charSequence = "utm_medium";
                                str2 = "Activity created with data 'referrer' without required params";
                            }
                            u0Var2 = u0Var;
                            if (TextUtils.isEmpty(str3)) {
                                x1Var.zzj().n.c("Activity created with referrer", str3);
                                if (!f1Var.f21416g.I(null, t.o0)) {
                                    if (str3.contains("gclid")) {
                                    }
                                    x1Var.zzj().n.b(str2);
                                } else {
                                    if (bundleH != null) {
                                        x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                        u0Var2.a(str, bundleH);
                                    } else {
                                        x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                    }
                                    x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                }
                            }
                        } else {
                            u0Var = u0Var3;
                        }
                        bundleH = a4VarU.H(z2, Uri.parse("https://google.com/search?".concat(str3)));
                        if (bundleH != null) {
                            bundleH.putString("_cis", "referrer");
                        }
                        z = this.b;
                        str = this.f21453c;
                        if (z) {
                            a4 a4VarU4 = x1Var.u();
                            if (zzqn.zza()) {
                                str2 = "Activity created with data 'referrer' without required params";
                                charSequence = "utm_medium";
                                if (f1Var.f21416g.I(null, t.R0)) {
                                }
                                bundleH2 = a4VarU4.H(z3, uri);
                                if (bundleH2 != null) {
                                    bundleH2.putString("_cis", "intent");
                                    if (!bundleH2.containsKey("gclid")) {
                                        bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                    }
                                    x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                    u0Var2 = u0Var;
                                    u0Var2.a(str, bundleH2);
                                }
                                if (TextUtils.isEmpty(str3)) {
                                    x1Var.zzj().n.c("Activity created with referrer", str3);
                                    if (!f1Var.f21416g.I(null, t.o0)) {
                                        if (str3.contains("gclid")) {
                                        }
                                        x1Var.zzj().n.b(str2);
                                    } else {
                                        if (bundleH != null) {
                                            x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                            u0Var2.a(str, bundleH);
                                        } else {
                                            x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                        }
                                        x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                    }
                                }
                            } else {
                                charSequence = "utm_medium";
                                str2 = "Activity created with data 'referrer' without required params";
                            }
                            bundleH2 = a4VarU4.H(z3, uri);
                            if (bundleH2 != null) {
                                bundleH2.putString("_cis", "intent");
                                if (!bundleH2.containsKey("gclid")) {
                                    bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                }
                                x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                u0Var2 = u0Var;
                                u0Var2.a(str, bundleH2);
                            }
                            if (TextUtils.isEmpty(str3)) {
                                x1Var.zzj().n.c("Activity created with referrer", str3);
                                if (!f1Var.f21416g.I(null, t.o0)) {
                                    if (str3.contains("gclid")) {
                                    }
                                    x1Var.zzj().n.b(str2);
                                } else {
                                    if (bundleH != null) {
                                        x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                        u0Var2.a(str, bundleH);
                                    } else {
                                        x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                    }
                                    x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                }
                            }
                        } else {
                            charSequence = "utm_medium";
                            str2 = "Activity created with data 'referrer' without required params";
                        }
                        u0Var2 = u0Var;
                        if (TextUtils.isEmpty(str3)) {
                            x1Var.zzj().n.c("Activity created with referrer", str3);
                            if (!f1Var.f21416g.I(null, t.o0)) {
                                if (str3.contains("gclid")) {
                                }
                                x1Var.zzj().n.b(str2);
                            } else {
                                if (bundleH != null) {
                                    x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                    u0Var2.a(str, bundleH);
                                } else {
                                    x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                }
                                x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                            }
                        }
                    } else {
                        u0Var = u0Var3;
                    }
                    bundleH = null;
                    z = this.b;
                    str = this.f21453c;
                    if (z) {
                        a4 a4VarU5 = x1Var.u();
                        if (zzqn.zza()) {
                            str2 = "Activity created with data 'referrer' without required params";
                            charSequence = "utm_medium";
                            if (f1Var.f21416g.I(null, t.R0)) {
                            }
                            bundleH2 = a4VarU5.H(z3, uri);
                            if (bundleH2 != null) {
                                bundleH2.putString("_cis", "intent");
                                if (!bundleH2.containsKey("gclid")) {
                                    bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                                }
                                x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                                u0Var2 = u0Var;
                                u0Var2.a(str, bundleH2);
                            }
                            if (TextUtils.isEmpty(str3)) {
                                x1Var.zzj().n.c("Activity created with referrer", str3);
                                if (!f1Var.f21416g.I(null, t.o0)) {
                                    if (str3.contains("gclid")) {
                                    }
                                    x1Var.zzj().n.b(str2);
                                } else {
                                    if (bundleH != null) {
                                        x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                        u0Var2.a(str, bundleH);
                                    } else {
                                        x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                    }
                                    x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                                }
                            }
                        } else {
                            charSequence = "utm_medium";
                            str2 = "Activity created with data 'referrer' without required params";
                        }
                        bundleH2 = a4VarU5.H(z3, uri);
                        if (bundleH2 != null) {
                            bundleH2.putString("_cis", "intent");
                            if (!bundleH2.containsKey("gclid")) {
                                bundleH2.putString("_cer", "gclid=" + bundleH.getString("gclid"));
                            }
                            x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH2);
                            u0Var2 = u0Var;
                            u0Var2.a(str, bundleH2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            x1Var.zzj().n.c("Activity created with referrer", str3);
                            if (!f1Var.f21416g.I(null, t.o0)) {
                                if (str3.contains("gclid")) {
                                }
                                x1Var.zzj().n.b(str2);
                            } else {
                                if (bundleH != null) {
                                    x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                    u0Var2.a(str, bundleH);
                                } else {
                                    x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                                }
                                x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                            }
                        }
                    } else {
                        charSequence = "utm_medium";
                        str2 = "Activity created with data 'referrer' without required params";
                    }
                    u0Var2 = u0Var;
                    if (TextUtils.isEmpty(str3)) {
                        x1Var.zzj().n.c("Activity created with referrer", str3);
                        if (!f1Var.f21416g.I(null, t.o0)) {
                            if (str3.contains("gclid")) {
                            }
                            x1Var.zzj().n.b(str2);
                        } else {
                            if (bundleH != null) {
                                x1Var.b0(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleH);
                                u0Var2.a(str, bundleH);
                            } else {
                                x1Var.zzj().n.c("Referrer does not contain valid parameters", str3);
                            }
                            x1Var.P(ComposeSessionReplayConstants.CSS.AUTO, "_ldl", null, true);
                        }
                    }
                } catch (RuntimeException e2) {
                    x1Var.zzj().f21443g.c("Throwable caught in handleReferrerForOnActivityCreated", e2);
                    return;
                }
                break;
            default:
                u2 u2VarM2 = ((AppMeasurementDynamiteService) obj2).f21316a.m();
                u2VarM2.v();
                u2VarM2.z();
                u2VarM2.E(new w2(u2VarM2, this.f21453c, this.f21454d, u2VarM2.O(false), this.b, (zzdl) obj));
                break;
        }
    }

    public /* synthetic */ h2(Object obj, Object obj2, String str, String str2, boolean z, int i2) {
        this.f21452a = i2;
        this.f21455e = obj2;
        this.f21453c = str;
        this.f21454d = str2;
        this.b = z;
        this.f21456f = obj;
    }
}
