package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.airborne.ota.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class x1 extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k2 f21707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t1 f21708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f21709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f21711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f21712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f21713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e2 f21715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PriorityQueue f21716m;
    public boolean n;
    public q1 o;
    public final AtomicLong p;
    public long q;
    public final u0 r;
    public boolean s;
    public e2 t;
    public c2 u;
    public e2 v;
    public final g w;

    public x1(f1 f1Var) {
        super(f1Var);
        this.f21709f = new CopyOnWriteArraySet();
        this.f21712i = new Object();
        this.f21713j = false;
        this.f21714k = 1;
        this.s = true;
        this.w = new g(this, 4);
        this.f21711h = new AtomicReference();
        this.o = q1.f21574c;
        this.q = -1L;
        this.p = new AtomicLong(0L);
        this.r = new u0(f1Var, 3);
    }

    public static void I(x1 x1Var, q1 q1Var, long j2, boolean z, boolean z2) {
        int i2 = q1Var.b;
        x1Var.v();
        f1 f1Var = (f1) x1Var.b;
        x1Var.z();
        q1 q1VarG = x1Var.t().G();
        if (j2 <= x1Var.q && q1.h(q1VarG.b, i2)) {
            x1Var.zzj().f21449m.c("Dropped out-of-date consent setting, proposed settings", q1Var);
            return;
        }
        q0 q0VarT = x1Var.t();
        q0VarT.v();
        if (!q0VarT.A(i2)) {
            x1Var.zzj().f21449m.c("Lower precedence consent source ignored, proposed source", Integer.valueOf(i2));
            return;
        }
        SharedPreferences.Editor editorEdit = q0VarT.E().edit();
        editorEdit.putString("consent_settings", q1Var.o());
        editorEdit.putInt("consent_source", i2);
        editorEdit.apply();
        x1Var.zzj().o.c("Setting storage consent(FE)", q1Var);
        x1Var.q = j2;
        u2 u2VarM = f1Var.m();
        u2VarM.v();
        u2VarM.z();
        if (u2VarM.L() && u2VarM.u().A0() < 241200) {
            f1Var.m().G(z);
        } else {
            u2 u2VarM2 = f1Var.m();
            f1 f1Var2 = (f1) u2VarM2.b;
            u2VarM2.v();
            u2VarM2.z();
            if ((!zzpd.zza() || !f1Var2.f21416g.I(null, t.a1)) && z) {
                f1Var2.k().E();
            }
            t2 t2Var = new t2(0);
            t2Var.b = u2VarM2;
            u2VarM2.E(t2Var);
        }
        if (z2) {
            f1Var.m().F(new AtomicReference());
        }
    }

    public static void J(x1 x1Var, q1 q1Var, q1 q1Var2) {
        f1 f1Var = (f1) x1Var.b;
        if (zzpd.zza() && f1Var.f21416g.I(null, t.a1)) {
            return;
        }
        zzjc$zza[] zzjc_zzaArr = {zzjc$zza.ANALYTICS_STORAGE, zzjc$zza.AD_STORAGE};
        boolean z = false;
        for (int i2 = 0; i2 < 2; i2++) {
            zzjc$zza zzjc_zza = zzjc_zzaArr[i2];
            if (!q1Var2.i(zzjc_zza) && q1Var.i(zzjc_zza)) {
                z = true;
                break;
            }
        }
        boolean zK = q1Var.k(q1Var2, zzjc$zza.ANALYTICS_STORAGE, zzjc$zza.AD_STORAGE);
        if (z || zK) {
            f1Var.j().E();
        }
    }

    @Override // com.google.android.gms.measurement.internal.y
    public final boolean B() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public final void C(long j2, Object obj, String str, String str2) {
        f1 f1Var = (f1) this.b;
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f(str2);
        v();
        z();
        if (FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS.equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    String lowerCase = str3.toLowerCase(Locale.ENGLISH);
                    String str4 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    long j3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT.equals(lowerCase) ? 1L : 0L;
                    obj = Long.valueOf(j3);
                    androidx.compose.foundation.lazy.layout.r1 r1Var = t().o;
                    if (j3 == 1) {
                        str4 = "true";
                    }
                    r1Var.v(str4);
                } else if (obj == null) {
                    t().o.v("unset");
                }
                str2 = "_npa";
            } else if (obj == null) {
                t().o.v("unset");
                str2 = "_npa";
            }
            zzj().o.a("non_personalized_ads(_npa)", "Setting user property(FE)", obj);
        }
        Object obj2 = obj;
        String str5 = str2;
        if (!f1Var.e()) {
            zzj().o.b("User property not set since app measurement is disabled");
            return;
        }
        if (f1Var.f()) {
            zzok zzokVar = new zzok(j2, obj2, str5, str);
            u2 u2VarM = f1Var.m();
            u2VarM.v();
            u2VarM.z();
            f0 f0VarK = ((f1) u2VarM.b).k();
            f0VarK.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zD = false;
            zzokVar.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                f0VarK.zzj().f21444h.b("User property too long for local database. Sending directly to service");
            } else {
                zD = f0VarK.D(1, bArrMarshall);
            }
            u2VarM.E(new x2(u2VarM, u2VarM.O(true), zD, zzokVar, 0));
        }
    }

    public final void D(long j2, boolean z) {
        f1 f1Var = (f1) this.b;
        v();
        z();
        zzj().n.b("Resetting analytics data (FE)");
        i3 i3VarY = y();
        i3VarY.v();
        androidx.compose.animation.core.d2 d2Var = i3VarY.f21475g;
        ((k3) d2Var.f2506c).a();
        f1 f1Var2 = (f1) ((i3) d2Var.f2507d).b;
        if (f1Var2.f21416g.I(null, t.e1)) {
            f1Var2.n.getClass();
            d2Var.f2505a = SystemClock.elapsedRealtime();
        } else {
            d2Var.f2505a = 0L;
        }
        d2Var.b = d2Var.f2505a;
        f1Var.j().E();
        boolean zE = f1Var.e();
        q0 q0VarT = t();
        q0VarT.f21568h.g(j2);
        if (!TextUtils.isEmpty(q0VarT.t().x.u())) {
            q0VarT.x.v(null);
        }
        q0VarT.r.g(0L);
        q0VarT.s.g(0L);
        Boolean boolG = ((f1) q0VarT.b).f21416g.G("firebase_analytics_collection_deactivated");
        if (boolG == null || !boolG.booleanValue()) {
            q0VarT.C(!zE);
        }
        q0VarT.y.v(null);
        q0VarT.z.g(0L);
        q0VarT.A.k0(null);
        if (z) {
            u2 u2VarM = f1Var.m();
            u2VarM.v();
            u2VarM.z();
            zzp zzpVarO = u2VarM.O(false);
            ((f1) u2VarM.b).k().E();
            u2VarM.E(new y2(u2VarM, zzpVarO, 0));
        }
        y().f21474f.b();
        this.s = !zE;
    }

    public final void E(Bundle bundle, int i2, long j2) {
        Object obj;
        String string;
        z();
        q1 q1Var = q1.f21574c;
        zzjc$zza[] zzjc_zzaArr = zzjd.STORAGE.zzd;
        int length = zzjc_zzaArr.length;
        int i3 = 0;
        while (true) {
            obj = null;
            if (i3 >= length) {
                break;
            }
            zzjc$zza zzjc_zza = zzjc_zzaArr[i3];
            if (bundle.containsKey(zzjc_zza.zze) && (string = bundle.getString(zzjc_zza.zze)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i3++;
        }
        if (obj != null) {
            zzj().f21448l.c("Ignoring invalid consent setting", obj);
            zzj().f21448l.b("Valid consent values are 'granted', 'denied'");
        }
        boolean zG = zzl().G();
        q1 q1VarD = q1.d(i2, bundle);
        if (q1VarD.q()) {
            H(q1VarD, j2, zG);
        }
        o oVarA = o.a(i2, bundle);
        Iterator it = oVarA.f21542e.values().iterator();
        while (it.hasNext()) {
            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                F(oVarA, zG);
                break;
            }
        }
        Boolean boolC = o.c(bundle);
        if (boolC != null) {
            P(i2 == -30 ? "tcf" : Constants.APP_DIR, FirebaseAnalytics.UserProperty.ALLOW_AD_PERSONALIZATION_SIGNALS, boolC.toString(), false);
        }
    }

    public final void F(o oVar, boolean z) {
        androidx.camera.core.impl.utils.futures.j jVar = new androidx.camera.core.impl.utils.futures.j(this, oVar, false, 14);
        if (!z) {
            zzl().E(jVar);
        } else {
            v();
            jVar.run();
        }
    }

    public final void G(q1 q1Var) {
        v();
        boolean z = (q1Var.i(zzjc$zza.ANALYTICS_STORAGE) && q1Var.i(zzjc$zza.AD_STORAGE)) || ((f1) this.b).m().K();
        f1 f1Var = (f1) this.b;
        a1 a1Var = f1Var.f21419j;
        f1.d(a1Var);
        a1Var.v();
        if (z != f1Var.D) {
            f1 f1Var2 = (f1) this.b;
            a1 a1Var2 = f1Var2.f21419j;
            f1.d(a1Var2);
            a1Var2.v();
            f1Var2.D = z;
            q0 q0VarT = t();
            q0VarT.v();
            Boolean boolValueOf = q0VarT.E().contains("measurement_enabled_from_api") ? Boolean.valueOf(q0VarT.E().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                K(Boolean.valueOf(z), false);
            }
        }
    }

    public final void H(q1 q1Var, long j2, boolean z) {
        q1 q1Var2;
        boolean z2;
        q1 q1VarJ;
        boolean zK;
        boolean z3;
        z();
        int i2 = q1Var.b;
        if (zzox.zza() && ((f1) this.b).f21416g.I(null, t.W0)) {
            if (i2 != -10) {
                zzjb zzjbVar = (zzjb) q1Var.f21575a.get(zzjc$zza.AD_STORAGE);
                if (zzjbVar == null) {
                    zzjbVar = zzjb.UNINITIALIZED;
                }
                zzjb zzjbVar2 = zzjb.UNINITIALIZED;
                if (zzjbVar == zzjbVar2) {
                    zzjb zzjbVar3 = (zzjb) q1Var.f21575a.get(zzjc$zza.ANALYTICS_STORAGE);
                    if (zzjbVar3 == null) {
                        zzjbVar3 = zzjbVar2;
                    }
                    if (zzjbVar3 == zzjbVar2) {
                        zzj().f21448l.b("Ignoring empty consent settings");
                        return;
                    }
                }
            }
        } else if (i2 != -10 && q1Var.l() == null && q1Var.m() == null) {
            zzj().f21448l.b("Discarding empty consent settings");
            return;
        }
        synchronized (this.f21712i) {
            try {
                q1Var2 = this.o;
                z2 = false;
                if (q1.h(i2, q1Var2.b)) {
                    zK = q1Var.k(this.o, (zzjc$zza[]) q1Var.f21575a.keySet().toArray(new zzjc$zza[0]));
                    zzjc$zza zzjc_zza = zzjc$zza.ANALYTICS_STORAGE;
                    if (q1Var.i(zzjc_zza)) {
                        q1 q1Var3 = this.o;
                        q1Var3.getClass();
                        if (!q1Var3.i(zzjc_zza)) {
                            z2 = true;
                        }
                    }
                    q1VarJ = q1Var.j(this.o);
                    this.o = q1VarJ;
                    z3 = z2;
                    z2 = true;
                } else {
                    q1VarJ = q1Var;
                    zK = false;
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            zzj().f21449m.c("Ignoring lower-priority consent settings, proposed settings", q1VarJ);
            return;
        }
        long andIncrement = this.p.getAndIncrement();
        if (zK) {
            a0(null);
            j2 j2Var = new j2(this, q1VarJ, j2, andIncrement, z3, q1Var2);
            if (!z) {
                zzl().F(j2Var);
                return;
            } else {
                v();
                j2Var.run();
                return;
            }
        }
        l2 l2Var = new l2(this, q1VarJ, andIncrement, z3, q1Var2);
        if (z) {
            v();
            l2Var.run();
        } else if (i2 == 30 || i2 == -10) {
            zzl().F(l2Var);
        } else {
            zzl().E(l2Var);
        }
    }

    public final void K(Boolean bool, boolean z) {
        v();
        z();
        zzj().n.c("Setting app measurement enabled (FE)", bool);
        q0 q0VarT = t();
        q0VarT.v();
        SharedPreferences.Editor editorEdit = q0VarT.E().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            q0 q0VarT2 = t();
            q0VarT2.v();
            SharedPreferences.Editor editorEdit2 = q0VarT2.E().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        f1 f1Var = (f1) this.b;
        a1 a1Var = f1Var.f21419j;
        f1.d(a1Var);
        a1Var.v();
        if (f1Var.D || !(bool == null || bool.booleanValue())) {
            Y();
        }
    }

    public final void L(String str, String str2, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        boolean zB;
        x1 x1Var;
        long j3;
        Bundle[] bundleArr;
        com.google.android.gms.common.util.c cVar;
        long j4;
        boolean zD;
        Bundle[] bundleArr2;
        int length;
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.i(bundle);
        v();
        z();
        f1 f1Var = (f1) this.b;
        boolean zE = f1Var.e();
        Context context = f1Var.f21411a;
        g0 g0Var = f1Var.f21422m;
        com.google.android.gms.common.util.c cVar2 = f1Var.n;
        if (!zE) {
            zzj().n.b("Event not sent since app measurement is disabled");
            return;
        }
        List list = f1Var.j().f21378j;
        if (list != null && !list.contains(str2)) {
            zzj().n.a(str2, "Dropping non-safelisted event. event name, origin", str);
            return;
        }
        if (!this.f21710g) {
            this.f21710g = true;
            try {
                try {
                    (!f1Var.f21414e ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod(APIConstants.INITIAILIZE, Context.class).invoke(null, context);
                } catch (Exception e2) {
                    zzj().f21446j.c("Failed to invoke Tag Manager's initialize() method", e2);
                }
            } catch (ClassNotFoundException unused) {
                zzj().f21449m.b("Tag Manager is not found and thus will not be used");
            }
        }
        if (com.google.firebase.messaging.Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            cVar2.getClass();
            C(System.currentTimeMillis(), string, ComposeSessionReplayConstants.CSS.AUTO, "_lgclid");
        }
        if (z && !a4.f21338k[0].equals(str2)) {
            u().N(bundle, t().A.j0());
        }
        g gVar = this.w;
        if (!z3 && !"_iap".equals(str2)) {
            a4 a4Var = f1Var.f21421l;
            f1.b(a4Var);
            int i2 = 2;
            if (a4Var.w0(LoggingConstants.THREE_DS_EVENT, str2)) {
                if (!a4Var.k0(LoggingConstants.THREE_DS_EVENT, s1.f21614a, s1.b, str2)) {
                    i2 = 13;
                } else if (a4Var.c0(40, LoggingConstants.THREE_DS_EVENT, str2)) {
                    i2 = 0;
                }
            }
            if (i2 != 0) {
                zzj().f21445i.c("Invalid public event name. Event will not be logged (FE)", g0Var.c(str2));
                f1Var.n();
                String strK = a4.K(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                f1Var.n();
                a4.X(gVar, null, i2, "_ev", strK, length);
                return;
            }
        }
        r2 r2VarC = x().C(false);
        if (r2VarC != null && !bundle.containsKey("_sc")) {
            r2VarC.f21605d = true;
        }
        a4.W(r2VarC, bundle, z && !z3);
        boolean zEquals = "am".equals(str);
        boolean zB0 = a4.B0(str2);
        if (z && this.f21708e != null && !zB0 && !zEquals) {
            zzj().n.a(g0Var.c(str2), "Passing event to registered event handler (FE)", g0Var.a(bundle));
            com.google.android.gms.common.internal.c0.i(this.f21708e);
            ((in.swiggy.android.mndutils.n) this.f21708e).x(str, str2, bundle, j2);
            return;
        }
        if (f1Var.f()) {
            int iA = u().A(str2);
            if (iA != 0) {
                zzj().f21445i.c("Invalid event name. Event will not be logged (FE)", g0Var.c(str2));
                u();
                String strK2 = a4.K(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                f1Var.n();
                a4.X(gVar, null, iA, "_ev", strK2, length);
                return;
            }
            Bundle bundleF = u().F(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z3);
            com.google.android.gms.common.internal.c0.i(bundleF);
            if (x().C(false) != null && "_ae".equals(str2)) {
                androidx.compose.animation.core.d2 d2Var = y().f21475g;
                ((f1) ((i3) d2Var.f2507d).b).n.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j5 = jElapsedRealtime - d2Var.b;
                d2Var.b = jElapsedRealtime;
                if (j5 > 0) {
                    u().M(bundleF, j5);
                }
            }
            if (!ComposeSessionReplayConstants.CSS.AUTO.equals(str) && "_ssr".equals(str2)) {
                a4 a4VarU = u();
                String string2 = bundleF.getString("_ffr");
                int i3 = com.google.android.gms.common.util.h.f20899a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                if (Objects.equals(string2, a4VarU.t().x.u())) {
                    a4VarU.zzj().n.b("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                a4VarU.t().x.v(string2);
            } else if ("_ae".equals(str2)) {
                String strU = u().t().x.u();
                if (!TextUtils.isEmpty(strU)) {
                    bundleF.putString("_ffr", strU);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleF);
            if (f1Var.f21416g.I(null, t.M0)) {
                i3 i3VarY = y();
                i3VarY.v();
                zB = i3VarY.f21473e;
            } else {
                zB = t().u.b();
            }
            if (t().r.f() <= 0) {
                x1Var = this;
                j3 = 0;
                bundleArr = null;
                cVar = cVar2;
                j4 = j2;
            } else if (t().B(j2) && zB) {
                zzj().o.b("Current session is expired, remove the session number, ID, and engagement time");
                cVar2.getClass();
                cVar = cVar2;
                j3 = 0;
                bundleArr = null;
                j4 = j2;
                C(System.currentTimeMillis(), null, ComposeSessionReplayConstants.CSS.AUTO, "_sid");
                cVar.getClass();
                C(System.currentTimeMillis(), null, ComposeSessionReplayConstants.CSS.AUTO, "_sno");
                cVar.getClass();
                C(System.currentTimeMillis(), null, ComposeSessionReplayConstants.CSS.AUTO, "_se");
                x1Var = this;
                x1Var.t().s.g(0L);
            } else {
                x1Var = this;
                cVar = cVar2;
                j3 = 0;
                bundleArr = null;
                j4 = j2;
            }
            if (bundleF.getLong(FirebaseAnalytics.Param.EXTEND_SESSION, j3) == 1) {
                x1Var.zzj().o.b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                i3 i3Var = f1Var.f21420k;
                f1.c(i3Var);
                i3Var.f21474f.c(j4);
            }
            ArrayList arrayList2 = new ArrayList(bundleF.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                String str3 = (String) obj;
                if (str3 != null) {
                    x1Var.u();
                    Object obj2 = bundleF.get(str3);
                    if (obj2 instanceof Bundle) {
                        bundleArr2 = new Bundle[]{(Bundle) obj2};
                    } else if (obj2 instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj2;
                        bundleArr2 = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj2 instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj2;
                        bundleArr2 = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr2 = bundleArr;
                    }
                    if (bundleArr2 != null) {
                        bundleF.putParcelableArray(str3, bundleArr2);
                    }
                }
            }
            int i5 = 0;
            while (i5 < arrayList.size()) {
                Bundle bundleE = (Bundle) arrayList.get(i5);
                String str4 = i5 != 0 ? "_ep" : str2;
                bundleE.putString("_o", str);
                if (z2) {
                    bundleE = x1Var.u().E(bundleE);
                }
                Bundle bundle2 = bundleE;
                long j6 = j4;
                ArrayList arrayList4 = arrayList;
                zzbh zzbhVar = new zzbh(str4, new zzbc(bundle2), str, j6);
                u2 u2VarM = f1Var.m();
                u2VarM.getClass();
                u2VarM.v();
                u2VarM.z();
                f0 f0VarK = ((f1) u2VarM.b).k();
                f0VarK.getClass();
                Parcel parcelObtain = Parcel.obtain();
                zzbhVar.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    f0VarK.zzj().f21444h.b("Event is too long for local database. Sending event directly to service");
                    zD = false;
                } else {
                    zD = f0VarK.D(0, bArrMarshall);
                }
                u2VarM.E(new x2(u2VarM, u2VarM.O(true), zD, zzbhVar, 2));
                if (!zEquals) {
                    Iterator it = x1Var.f21709f.iterator();
                    while (it.hasNext()) {
                        ((w1) it.next()).onEvent(str, str2, new Bundle(bundle2), j2);
                    }
                }
                i5++;
                arrayList = arrayList4;
                j4 = j2;
            }
            if (x1Var.x().C(false) == null || !"_ae".equals(str2)) {
                return;
            }
            i3 i3VarY2 = x1Var.y();
            cVar.getClass();
            i3VarY2.f21475g.n(SystemClock.elapsedRealtime(), true, true);
        }
    }

    public final void M(String str, String str2, Bundle bundle) {
        ((f1) this.b).n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.google.android.gms.common.internal.c0.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzl().E(new a2(this, bundle2));
    }

    public final void N(String str, String str2, Bundle bundle, long j2) {
        v();
        L(str, str2, j2, bundle, true, this.f21708e == null || a4.B0(str2), true);
    }

    public final void O(String str, String str2, Bundle bundle, boolean z, boolean z2, long j2) {
        if (str == null) {
            str = Constants.APP_DIR;
        }
        String str3 = str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (!Objects.equals(str2, FirebaseAnalytics.Event.SCREEN_VIEW)) {
            boolean z3 = !z2 || this.f21708e == null || a4.B0(str2);
            Bundle bundle3 = new Bundle(bundle2);
            for (String str4 : bundle3.keySet()) {
                Object obj = bundle3.get(str4);
                if (obj instanceof Bundle) {
                    bundle3.putBundle(str4, new Bundle((Bundle) obj));
                } else if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    for (int i2 = 0; i2 < parcelableArr.length; i2++) {
                        if (parcelableArr[i2] instanceof Bundle) {
                            parcelableArr[i2] = new Bundle((Bundle) parcelableArr[i2]);
                        }
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        Object obj2 = list.get(i3);
                        if (obj2 instanceof Bundle) {
                            list.set(i3, new Bundle((Bundle) obj2));
                        }
                    }
                }
            }
            zzl().E(new g2(this, str3, str2, j2, bundle3, z2, z3, z));
            return;
        }
        q2 q2VarX = x();
        synchronized (q2VarX.f21585m) {
            try {
                if (!q2VarX.f21584l) {
                    q2VarX.zzj().f21448l.b("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle2.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > ((f1) q2VarX.b).f21416g.x(null, false))) {
                    q2VarX.zzj().f21448l.c("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle2.getString(FirebaseAnalytics.Param.SCREEN_CLASS);
                if (string2 != null && (string2.length() <= 0 || string2.length() > ((f1) q2VarX.b).f21416g.x(null, false))) {
                    q2VarX.zzj().f21448l.c("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    Activity activity = q2VarX.f21580h;
                    string2 = activity != null ? q2VarX.D(activity.getClass()) : "Activity";
                }
                String str5 = string2;
                r2 r2Var = q2VarX.f21576d;
                if (q2VarX.f21581i && r2Var != null) {
                    q2VarX.f21581i = false;
                    boolean zEquals = Objects.equals(r2Var.b, str5);
                    boolean zEquals2 = Objects.equals(r2Var.f21603a, string);
                    if (zEquals && zEquals2) {
                        q2VarX.zzj().f21448l.b("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                q2VarX.zzj().o.a(string == null ? "null" : string, "Logging screen view with name, class", str5);
                r2 r2Var2 = q2VarX.f21576d == null ? q2VarX.f21577e : q2VarX.f21576d;
                r2 r2Var3 = new r2(string, str5, q2VarX.u().G0(), true, j2);
                q2VarX.f21576d = r2Var3;
                q2VarX.f21577e = r2Var2;
                q2VarX.f21582j = r2Var3;
                ((f1) q2VarX.b).n.getClass();
                q2VarX.zzl().E(new k1(q2VarX, bundle2, r2Var3, r2Var2, SystemClock.elapsedRealtime(), 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void P(String str, String str2, Object obj, boolean z) {
        ((f1) this.b).n.getClass();
        Q(str, str2, obj, z, System.currentTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public final void Q(String str, String str2, Object obj, boolean z, long j2) {
        int iO0;
        int length;
        f1 f1Var = (f1) this.b;
        String str3 = str == null ? Constants.APP_DIR : str;
        if (z) {
            iO0 = u().o0(str2);
        } else {
            a4 a4VarU = u();
            if (!a4VarU.w0("user property", str2)) {
                iO0 = 6;
            } else if (!a4VarU.k0("user property", u1.f21651a, null, str2)) {
                iO0 = 15;
            } else if (a4VarU.c0(24, "user property", str2)) {
                iO0 = 0;
            } else {
                iO0 = 6;
            }
        }
        g gVar = this.w;
        if (iO0 != 0) {
            u();
            String strK = a4.K(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            f1Var.n();
            a4.X(gVar, null, iO0, "_ev", strK, length);
            return;
        }
        if (obj == null) {
            zzl().E(new k1(this, str3, str2, (Object) null, j2, 1));
            return;
        }
        int iZ = u().z(obj, str2);
        if (iZ == 0) {
            Object objV0 = u().v0(obj, str2);
            if (objV0 != null) {
                zzl().E(new k1(this, str3, str2, objV0, j2, 1));
                return;
            }
            return;
        }
        u();
        String strK2 = a4.K(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        f1Var.n();
        a4.X(gVar, null, iZ, "_ev", strK2, length);
    }

    public final /* synthetic */ void R(List list) {
        v();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray sparseArrayF = t().F();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zznk zznkVar = (zznk) it.next();
                if (!sparseArrayF.contains(zznkVar.f21751c) || ((Long) sparseArrayF.get(zznkVar.f21751c)).longValue() < zznkVar.b) {
                    S().add(zznkVar);
                }
            }
            X();
        }
    }

    public final PriorityQueue S() {
        if (this.f21716m == null) {
            this.f21716m = new PriorityQueue(Comparator.comparing(new y1(), new androidx.compose.animation.graphics.vector.d(17)));
        }
        return this.f21716m;
    }

    public final void T() {
        v();
        z();
        f1 f1Var = (f1) this.b;
        if (f1Var.f()) {
            Boolean boolG = f1Var.f21416g.G("google_analytics_deferred_deep_link_enabled");
            int i2 = 1;
            if (boolG != null && boolG.booleanValue()) {
                zzj().n.b("Deferred Deep Link feature enabled.");
                a1 a1VarZzl = zzl();
                e1 e1Var = new e1(i2);
                e1Var.b = this;
                a1VarZzl.E(e1Var);
            }
            u2 u2VarM = f1Var.m();
            u2VarM.v();
            u2VarM.z();
            zzp zzpVarO = u2VarM.O(true);
            ((f1) u2VarM.b).k().D(3, new byte[0]);
            u2VarM.E(new z2(u2VarM, zzpVarO, 0));
            this.s = false;
            q0 q0VarT = t();
            q0VarT.v();
            String string = q0VarT.E().getString("previous_os_version", null);
            ((f1) q0VarT.b).i().w();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = q0VarT.E().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            f1Var.i().w();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            b0(ComposeSessionReplayConstants.CSS.AUTO, "_ou", bundle);
        }
    }

    public final void U() {
        f1 f1Var = (f1) this.b;
        if (!(f1Var.f21411a.getApplicationContext() instanceof Application) || this.f21707d == null) {
            return;
        }
        ((Application) f1Var.f21411a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f21707d);
    }

    public final void V() {
        if (zzrl.zza() && ((f1) this.b).f21416g.I(null, t.G0)) {
            if (zzl().G()) {
                zzj().f21443g.b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (com.google.android.gms.ads.internal.client.o.a()) {
                zzj().f21443g.b("Cannot get trigger URIs from main thread");
                return;
            }
            z();
            zzj().o.b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            a1 a1VarZzl = zzl();
            z1 z1Var = new z1();
            z1Var.f21732c = this;
            z1Var.b = atomicReference;
            a1VarZzl.A(atomicReference, 5000L, "get trigger URIs", z1Var);
            List list = (List) atomicReference.get();
            if (list == null) {
                zzj().f21443g.b("Timed out waiting for get trigger URIs");
                return;
            }
            a1 a1VarZzl2 = zzl();
            com.google.common.util.concurrent.h hVar = new com.google.common.util.concurrent.h(13);
            hVar.b = this;
            hVar.f23144c = list;
            a1VarZzl2.E(hVar);
        }
    }

    public final void W() {
        String string;
        int i2;
        int i3;
        int i4;
        String string2;
        int i5;
        int i6;
        int i7;
        Bundle bundle;
        int i8;
        Bundle bundle2;
        v();
        zzj().n.b("Handle tcf update.");
        SharedPreferences sharedPreferencesD = t().D();
        HashMap map = new HashMap();
        try {
            string = sharedPreferencesD.getString("IABTCF_VendorConsents", "\u0000");
        } catch (ClassCastException unused) {
            string = "\u0000";
        }
        if (!"\u0000".equals(string) && string.length() > 754) {
            map.put("GoogleConsent", String.valueOf(string.charAt(754)));
        }
        try {
            i2 = sharedPreferencesD.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused2) {
            i2 = -1;
        }
        if (i2 != -1) {
            map.put("gdprApplies", String.valueOf(i2));
        }
        try {
            i3 = sharedPreferencesD.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused3) {
            i3 = -1;
        }
        if (i3 != -1) {
            map.put("EnableAdvertiserConsentMode", String.valueOf(i3));
        }
        try {
            i4 = sharedPreferencesD.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused4) {
            i4 = -1;
        }
        if (i4 != -1) {
            map.put("PolicyVersion", String.valueOf(i4));
        }
        try {
            string2 = sharedPreferencesD.getString("IABTCF_PurposeConsents", "\u0000");
        } catch (ClassCastException unused5) {
            string2 = "\u0000";
        }
        if (!"\u0000".equals(string2)) {
            map.put("PurposeConsents", string2);
        }
        try {
            i5 = sharedPreferencesD.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused6) {
            i5 = -1;
        }
        if (i5 != -1) {
            map.put("CmpSdkID", String.valueOf(i5));
        }
        l3 l3Var = new l3(map);
        zzj().o.c("Tcf preferences read", l3Var);
        q0 q0VarT = t();
        q0VarT.v();
        String string3 = q0VarT.E().getString("stored_tcf_param", "");
        String strA = l3Var.a();
        if (strA.equals(string3)) {
            return;
        }
        SharedPreferences.Editor editorEdit = q0VarT.E().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        HashMap map2 = l3Var.f21524a;
        if ("1".equals(map2.get("GoogleConsent")) && "1".equals(map2.get("gdprApplies")) && "1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            int iB = l3Var.b();
            if (iB < 0) {
                bundle2 = Bundle.EMPTY;
            } else {
                String str = (String) map2.get("PurposeConsents");
                if (TextUtils.isEmpty(str)) {
                    bundle2 = Bundle.EMPTY;
                } else {
                    bundle = new Bundle();
                    String str2 = "denied";
                    if (str.length() > 0) {
                        bundle.putString(zzjc$zza.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
                    }
                    if (str.length() > 3) {
                        i7 = 2;
                        bundle.putString(zzjc$zza.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                    } else {
                        i7 = 2;
                    }
                    if (str.length() <= 6 || iB < 4) {
                        i6 = 0;
                    } else {
                        String str3 = zzjc$zza.AD_USER_DATA.zze;
                        i6 = 0;
                        if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                            str2 = "granted";
                        }
                        bundle.putString(str3, str2);
                    }
                }
            }
            l3Var = l3Var;
            bundle = bundle2;
            i6 = 0;
            i7 = 2;
        } else {
            l3Var = l3Var;
            i6 = 0;
            i7 = 2;
            bundle = Bundle.EMPTY;
        }
        zzj().o.c("Consent generated from Tcf", bundle);
        if (bundle != Bundle.EMPTY) {
            ((f1) this.b).n.getClass();
            E(bundle, -30, System.currentTimeMillis());
        }
        Bundle bundle3 = new Bundle();
        StringBuilder sb = new StringBuilder("1");
        try {
            String str4 = (String) map2.get("CmpSdkID");
            i8 = !TextUtils.isEmpty(str4) ? Integer.parseInt(str4) : -1;
        } catch (NumberFormatException unused7) {
        }
        if (i8 < 0 || i8 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((i8 >> 6) & 63));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i8 & 63));
        }
        int iB2 = l3Var.b();
        if (iB2 < 0 || iB2 > 63) {
            sb.append("0");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iB2));
        }
        if ("1".equals(map2.get("gdprApplies"))) {
            i6 = i7;
        }
        int i9 = i6 | 4;
        if ("1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            i9 = i6 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9));
        bundle3.putString("_tcfd", sb.toString());
        b0(ComposeSessionReplayConstants.CSS.AUTO, "_tcf", bundle3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        zznk zznkVar;
        v();
        boolean z = false;
        Object[] objArr = 0;
        this.n = false;
        if (S().isEmpty() || this.f21713j || (zznkVar = (zznk) S().poll()) == null) {
            return;
        }
        String str = zznkVar.f21750a;
        _COROUTINE.a aVarH0 = u().H0();
        if (aVarH0 == null) {
            return;
        }
        this.f21713j = true;
        zzj().o.c("Registering trigger URI", str);
        com.google.common.util.concurrent.j jVarC = aVarH0.C(Uri.parse(str));
        if (jVarC == null) {
            this.f21713j = false;
            S().add(zznkVar);
            return;
        }
        if (!((f1) this.b).f21416g.I(null, t.L0)) {
            SparseArray sparseArrayF = t().F();
            sparseArrayF.put(zznkVar.f21751c, Long.valueOf(zznkVar.b));
            t().z(sparseArrayF);
        }
        jVarC.addListener(new com.google.common.util.concurrent.h(objArr == true ? 1 : 0, jVarC, new in.swiggy.android.web.intentChooser.a(this, zznkVar, z, 9)), new d2(this));
    }

    public final void Y() {
        x1 x1Var;
        f1 f1Var = (f1) this.b;
        v();
        String strU = t().o.u();
        if (strU == null) {
            x1Var = this;
        } else if ("unset".equals(strU)) {
            f1Var.n.getClass();
            x1Var = this;
            x1Var.C(System.currentTimeMillis(), null, Constants.APP_DIR, "_npa");
        } else {
            x1Var = this;
            Long lValueOf = Long.valueOf("true".equals(strU) ? 1L : 0L);
            f1Var.n.getClass();
            x1Var.C(System.currentTimeMillis(), lValueOf, Constants.APP_DIR, "_npa");
        }
        if (f1Var.e() && x1Var.s) {
            x1Var.zzj().n.b("Recording app launch after enabling measurement for the first time (FE)");
            x1Var.T();
            x1Var.y().f21474f.b();
            x1Var.zzl().E(new e1(x1Var));
            return;
        }
        x1Var.zzj().n.b("Updating Scion state (FE)");
        u2 u2VarM = f1Var.m();
        u2VarM.v();
        u2VarM.z();
        u2VarM.E(new y2(u2VarM, u2VarM.O(true), 2));
    }

    public final void Z(Bundle bundle, long j2) {
        f1 f1Var = (f1) this.b;
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzj().f21446j.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        s1.a(bundle2, "app_id", String.class, null);
        s1.a(bundle2, FirebaseAnalytics.Param.ORIGIN, String.class, null);
        s1.a(bundle2, "name", String.class, null);
        s1.a(bundle2, "value", Object.class, null);
        s1.a(bundle2, "trigger_event_name", String.class, null);
        s1.a(bundle2, "trigger_timeout", Long.class, 0L);
        s1.a(bundle2, "timed_out_event_name", String.class, null);
        s1.a(bundle2, "timed_out_event_params", Bundle.class, null);
        s1.a(bundle2, "triggered_event_name", String.class, null);
        s1.a(bundle2, "triggered_event_params", Bundle.class, null);
        s1.a(bundle2, "time_to_live", Long.class, 0L);
        s1.a(bundle2, "expired_event_name", String.class, null);
        s1.a(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.c0.f(bundle2.getString("name"));
        com.google.android.gms.common.internal.c0.f(bundle2.getString(FirebaseAnalytics.Param.ORIGIN));
        com.google.android.gms.common.internal.c0.i(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j2);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (u().o0(string) != 0) {
            zzj().f21443g.c("Invalid conditional user property name", f1Var.f21422m.g(string));
            return;
        }
        if (u().z(obj, string) != 0) {
            zzj().f21443g.a(f1Var.f21422m.g(string), "Invalid conditional user property value", obj);
            return;
        }
        Object objV0 = u().v0(obj, string);
        if (objV0 == null) {
            zzj().f21443g.a(f1Var.f21422m.g(string), "Unable to normalize conditional user property value", obj);
            return;
        }
        s1.e(bundle2, objV0);
        long j3 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j3 > 15552000000L || j3 < 1)) {
            zzj().f21443g.a(f1Var.f21422m.g(string), "Invalid conditional user property timeout", Long.valueOf(j3));
            return;
        }
        long j4 = bundle2.getLong("time_to_live");
        if (j4 > 15552000000L || j4 < 1) {
            zzj().f21443g.a(f1Var.f21422m.g(string), "Invalid conditional user property time to live", Long.valueOf(j4));
        } else {
            zzl().E(new b2(this, bundle2));
        }
    }

    public final void a0(String str) {
        this.f21711h.set(str);
    }

    public final void b0(String str, String str2, Bundle bundle) {
        v();
        ((f1) this.b).n.getClass();
        N(str, str2, bundle, System.currentTimeMillis());
    }

    public final Bundle c0(Bundle bundle) {
        int i2;
        g gVar;
        f1 f1Var = (f1) this.b;
        Bundle bundleJ0 = t().A.j0();
        Iterator<String> it = bundle.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i2 = 0;
            gVar = this.w;
            if (!zHasNext) {
                break;
            }
            String next = it.next();
            Object obj = bundle.get(next);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                u();
                if (a4.f0(obj)) {
                    u();
                    a4.X(gVar, null, 27, null, null, 0);
                }
                zzj().f21448l.a(next, "Invalid default event parameter type. Name, value", obj);
            } else if (a4.B0(next)) {
                zzj().f21448l.c("Invalid default event parameter name. Name", next);
            } else if (obj == null) {
                bundleJ0.remove(next);
            } else if (u().b0(f1Var.f21416g.x(null, false), obj, "param", next)) {
                u().O(bundleJ0, next, obj);
            }
        }
        u();
        int i3 = f1Var.f21416g.u().m0(201500000) ? 100 : 25;
        if (bundleJ0.size() <= i3) {
            return bundleJ0;
        }
        for (String str : new TreeSet(bundleJ0.keySet())) {
            i2++;
            if (i2 > i3) {
                bundleJ0.remove(str);
            }
        }
        u();
        a4.X(gVar, null, 26, null, null, 0);
        zzj().f21448l.b("Too many default event parameters set. Discarding beyond event parameter limit");
        return bundleJ0;
    }
}
