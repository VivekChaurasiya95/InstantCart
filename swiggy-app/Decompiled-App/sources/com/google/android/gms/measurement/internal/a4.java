package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.internal.measurement.zzqz;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes4.dex */
public final class a4 extends o1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f21337j = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f21338k = {"_err"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SecureRandom f21339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f21340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MeasurementManagerFutures$Api33Ext5JavaImpl f21342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f21343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f21344i;

    public a4(f1 f1Var) {
        super(f1Var);
        this.f21344i = null;
        this.f21340e = new AtomicLong(0L);
    }

    public static boolean B0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static long C(zzbc zzbcVar) {
        long length = 0;
        if (zzbcVar == null) {
            return 0L;
        }
        Bundle bundle = zzbcVar.f21746a;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) obj).length;
            }
        }
        return length;
    }

    public static long D(byte[] bArr) {
        com.google.android.gms.common.internal.c0.i(bArr);
        int i2 = 0;
        com.google.android.gms.common.internal.c0.k(bArr.length > 0);
        long j2 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j2 += (((long) bArr[length]) & 255) << i2;
            i2 += 8;
        }
        return j2;
    }

    public static boolean D0(String str) {
        com.google.android.gms.common.internal.c0.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static int F0(String str) {
        if ("_ldl".equals(str)) {
            return Barcode.FORMAT_PDF417;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return "_lgclid".equals(str) ? 100 : 36;
    }

    public static Bundle G(List list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzok zzokVar = (zzok) it.next();
                String str = zzokVar.f21755e;
                String str2 = zzokVar.b;
                if (str != null) {
                    bundle.putString(str2, str);
                } else {
                    Long l2 = zzokVar.f21754d;
                    if (l2 != null) {
                        bundle.putLong(str2, l2.longValue());
                    } else {
                        Double d2 = zzokVar.f21757g;
                        if (d2 != null) {
                            bundle.putDouble(str2, d2.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static MessageDigest J0() {
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static String K(int i2, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i2) {
            return str;
        }
        if (z) {
            return str.substring(0, str.offsetByCodePoints(0, i2)).concat("...");
        }
        return null;
    }

    public static void L(Bundle bundle, int i2, String str, Object obj) {
        if (r0(i2, bundle)) {
            bundle.putString("_ev", K(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static void W(r2 r2Var, Bundle bundle, boolean z) {
        if (bundle == null || r2Var == null || (bundle.containsKey("_sc") && !z)) {
            if (bundle != null && r2Var == null && z) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = r2Var.f21603a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = r2Var.b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", r2Var.f21604c);
    }

    public static void X(z3 z3Var, String str, int i2, String str2, String str3, int i3) {
        Bundle bundle = new Bundle();
        r0(i2, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i2 == 6 || i2 == 7 || i2 == 2) {
            bundle.putLong("_el", i3);
        }
        z3Var.zza(str, "_err", bundle);
    }

    public static boolean d0(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.c0.i(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean e0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean f0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean i0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            com.google.android.gms.common.internal.c0.i(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean j0(String str, String[] strArr) {
        com.google.android.gms.common.internal.c0.i(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] l0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static boolean n0(Context context) {
        ServiceInfo serviceInfo;
        com.google.android.gms.common.internal.c0.i(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static ArrayList q0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzaf zzafVar = (zzaf) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzafVar.f21735a);
            bundle.putString(FirebaseAnalytics.Param.ORIGIN, zzafVar.b);
            bundle.putLong("creation_timestamp", zzafVar.f21737d);
            bundle.putString("name", zzafVar.f21736c.b);
            Object objA = zzafVar.f21736c.a();
            com.google.android.gms.common.internal.c0.i(objA);
            s1.e(bundle, objA);
            bundle.putBoolean("active", zzafVar.f21738e);
            String str = zzafVar.f21739f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbh zzbhVar = zzafVar.f21740g;
            if (zzbhVar != null) {
                bundle.putString("timed_out_event_name", zzbhVar.f21747a);
                zzbc zzbcVar = zzbhVar.b;
                if (zzbcVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbcVar.x1());
                }
            }
            bundle.putLong("trigger_timeout", zzafVar.f21741h);
            zzbh zzbhVar2 = zzafVar.f21742i;
            if (zzbhVar2 != null) {
                bundle.putString("triggered_event_name", zzbhVar2.f21747a);
                zzbc zzbcVar2 = zzbhVar2.b;
                if (zzbcVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbcVar2.x1());
                }
            }
            bundle.putLong("triggered_timestamp", zzafVar.f21736c.f21753c);
            bundle.putLong("time_to_live", zzafVar.f21743j);
            zzbh zzbhVar3 = zzafVar.f21744k;
            if (zzbhVar3 != null) {
                bundle.putString("expired_event_name", zzbhVar3.f21747a);
                zzbc zzbcVar3 = zzbhVar3.b;
                if (zzbcVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbcVar3.x1());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean r0(int i2, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i2);
        return true;
    }

    public static int u0() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    public static boolean z0(String str) {
        String str2 = (String) t.x0.a(null);
        return str2.equals(ComposeSessionReplayConstants.Masking.MASK_CHARACTER) || Arrays.asList(str2.split(",")).contains(str);
    }

    public final int A(String str) {
        if (!t0(LoggingConstants.THREE_DS_EVENT, str)) {
            return 2;
        }
        if (k0(LoggingConstants.THREE_DS_EVENT, s1.f21614a, s1.b, str)) {
            return !c0(40, LoggingConstants.THREE_DS_EVENT, str) ? 2 : 0;
        }
        return 13;
    }

    public final int A0() {
        if (this.f21344i == null) {
            com.google.android.gms.common.d dVar = com.google.android.gms.common.d.b;
            Context context = ((f1) this.b).f21411a;
            dVar.getClass();
            this.f21344i = Integer.valueOf(com.google.android.gms.common.d.a(context) / 1000);
        }
        return this.f21344i.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    public final int B(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i2;
        int size;
        f1 f1Var = (f1) this.b;
        v();
        int i3 = 0;
        if (!f0(obj)) {
            i2 = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!j0(str2, r1.f21600c)) {
                return 20;
            }
            u2 u2VarM = f1Var.m();
            u2VarM.v();
            u2VarM.z();
            if (u2VarM.L() && u2VarM.u().A0() < 200900) {
                return 25;
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i2 = 0;
            }
            if (size > 200) {
                zzj().f21448l.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i2 = 17;
            } else {
                i2 = 0;
            }
        }
        if (!b0((B0(str) || B0(str2)) ? Math.max(f1Var.f21416g.x(null, false), 256) : f1Var.f21416g.x(null, false), obj, "param", str2)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                Z(str, str2, (Bundle) obj, list, z);
                return i2;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        zzj().f21448l.a(parcelable.getClass(), "All Parcelable[] elements must be of type Bundle. Value type, name", str2);
                        return 4;
                    }
                    Z(str, str2, (Bundle) parcelable, list, z);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    int i4 = i3 + 1;
                    if (!(obj2 instanceof Bundle)) {
                        zzj().f21448l.a(obj2 != null ? obj2.getClass() : "null", "All ArrayList elements must be of type Bundle. Value type, name", str2);
                        return 4;
                    }
                    Z(str, str2, (Bundle) obj2, list, z);
                    i3 = i4;
                }
            }
        }
        return i2;
    }

    public final long C0() {
        long j2;
        boolean zBooleanValue;
        Integer num;
        Object e2;
        v();
        String strC = ((f1) this.b).j().C();
        String str = (String) t.d0.a(null);
        if (!str.equals(ComposeSessionReplayConstants.Masking.MASK_CHARACTER) && !Arrays.asList(str.split(",")).contains(strC)) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j2 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j2 = 8;
        } else {
            j2 = u0() < ((Integer) t.X.a(null)).intValue() ? 16L : 0L;
        }
        if (!y0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j2 |= 2;
        }
        if (j2 == 0) {
            if (this.f21343h == null) {
                _COROUTINE.a aVarH0 = H0();
                zBooleanValue = false;
                if (aVarH0 != null) {
                    try {
                        num = (Integer) aVarH0.s().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException e3) {
                                e2 = e3;
                                zzj().f21446j.c("Measurement manager api exception", e2);
                                this.f21343h = Boolean.FALSE;
                            } catch (CancellationException e4) {
                                e2 = e4;
                                zzj().f21446j.c("Measurement manager api exception", e2);
                                this.f21343h = Boolean.FALSE;
                            } catch (ExecutionException e5) {
                                e2 = e5;
                                zzj().f21446j.c("Measurement manager api exception", e2);
                                this.f21343h = Boolean.FALSE;
                            } catch (TimeoutException e6) {
                                e2 = e6;
                                zzj().f21446j.c("Measurement manager api exception", e2);
                                this.f21343h = Boolean.FALSE;
                            }
                        }
                        this.f21343h = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e7) {
                        num = null;
                        e2 = e7;
                    }
                    zzj().o.c("Measurement manager api status result", num);
                    zBooleanValue = this.f21343h.booleanValue();
                }
            } else {
                zBooleanValue = this.f21343h.booleanValue();
            }
            if (!zBooleanValue) {
                j2 |= 64;
            }
        }
        if (j2 == 0) {
            return 1L;
        }
        return j2;
    }

    public final Bundle E(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objP0 = p0(bundle.get(str), str);
                if (objP0 == null) {
                    zzj().f21448l.c("Param value can't be null", ((f1) this.b).f21422m.f(str));
                } else {
                    O(bundle2, str, objP0);
                }
            }
        }
        return bundle2;
    }

    public final boolean E0(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = ((f1) this.b).f21411a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    public final Bundle F(String str, Bundle bundle, List list, boolean z) {
        int i2;
        int i3;
        a4 a4Var = this;
        f1 f1Var = (f1) a4Var.b;
        boolean zJ0 = j0(str, s1.f21616d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        f fVar = f1Var.f21416g;
        g0 g0Var = f1Var.f21422m;
        int i4 = fVar.u().m0(201500000) ? 100 : 25;
        int i5 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                int i6 = 14;
                if (z) {
                    i2 = 0;
                } else if (!a4Var.w0("event param", str2)) {
                    i2 = 3;
                } else if (!a4Var.k0("event param", null, null, str2)) {
                    i2 = 14;
                } else if (a4Var.c0(40, "event param", str2)) {
                    i2 = 0;
                } else {
                    i2 = 3;
                }
                if (i2 == 0) {
                    if (!a4Var.t0("event param", str2)) {
                        i6 = 3;
                    } else if (a4Var.k0("event param", null, null, str2)) {
                        if (a4Var.c0(40, "event param", str2)) {
                            i6 = 0;
                        } else {
                            i6 = 3;
                        }
                    }
                    i3 = i6;
                } else {
                    i3 = i2;
                }
            } else {
                i3 = 0;
            }
            if (i3 != 0) {
                L(bundle2, i3, str2, i3 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iB = a4Var.B(str, str2, bundle.get(str2), bundle2, list, z, zJ0);
                if (iB == 17) {
                    L(bundle2, iB, str2, Boolean.FALSE);
                } else if (iB != 0 && !"_ev".equals(str2)) {
                    L(bundle2, iB, iB == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (D0(str2) && (i5 = i5 + 1) > i4) {
                    zzj().f21445i.a(g0Var.c(str), androidx.camera.camera2.internal.l.j(i4, "Event can't contain more than ", " params"), g0Var.a(bundle));
                    r0(5, bundle2);
                    bundle2.remove(str2);
                }
            }
            a4Var = this;
        }
        return bundle2;
    }

    public final long G0() {
        long andIncrement;
        long j2;
        long j3 = this.f21340e.get();
        AtomicLong atomicLong = this.f21340e;
        if (j3 != 0) {
            synchronized (atomicLong) {
                this.f21340e.compareAndSet(-1L, 1L);
                andIncrement = this.f21340e.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((f1) this.b).n.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i2 = this.f21341f + 1;
            this.f21341f = i2;
            j2 = jNextLong + ((long) i2);
        }
        return j2;
    }

    public final Bundle H(boolean z, Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = z ? uri.getQueryParameter("gbraid") : null;
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && ((!z || TextUtils.isEmpty(queryParameter5)) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9))) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (z && !TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (z && !TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString(FirebaseAnalytics.Param.TERM, queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString(FirebaseAnalytics.Param.CONTENT, queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter(FirebaseAnalytics.Param.ACLID);
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString(FirebaseAnalytics.Param.ACLID, queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter(FirebaseAnalytics.Param.CP1);
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString(FirebaseAnalytics.Param.CP1, queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString(FirebaseAnalytics.Param.CAMPAIGN_ID, queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString(FirebaseAnalytics.Param.SOURCE_PLATFORM, queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString(FirebaseAnalytics.Param.CREATIVE_FORMAT, queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString(FirebaseAnalytics.Param.MARKETING_TACTIC, queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e2) {
            zzj().f21446j.c("Install referrer url isn't a hierarchical URI", e2);
            return null;
        }
    }

    public final _COROUTINE.a H0() {
        if (this.f21342g == null) {
            Context context = ((f1) this.b).f21411a;
            context.getClass();
            StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
            int i2 = Build.VERSION.SDK_INT;
            androidx.privacysandbox.ads.adservices.internal.a aVar = androidx.privacysandbox.ads.adservices.internal.a.f11299a;
            sb.append(i2 >= 30 ? aVar.a() : 0);
            Log.d("MeasurementManager", sb.toString());
            androidx.privacysandbox.ads.adservices.measurement.b bVar = (i2 >= 30 ? aVar.a() : 0) >= 5 ? new androidx.privacysandbox.ads.adservices.measurement.b(context) : null;
            this.f21342g = bVar != null ? new MeasurementManagerFutures$Api33Ext5JavaImpl(bVar) : null;
        }
        return this.f21342g;
    }

    public final zzbh I(String str, Bundle bundle, String str2, long j2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (A(str) != 0) {
            zzj().f21443g.c("Invalid conditional property event name", ((f1) this.b).f21422m.g(str));
            kotlinx.io.a.w();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleF = F(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleF = E(bundleF);
        }
        com.google.android.gms.common.internal.c0.i(bundleF);
        return new zzbh(str, new zzbc(bundleF), str2, j2);
    }

    public final String I0() {
        byte[] bArr = new byte[16];
        K0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Object J(int i2, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return K(i2, String.valueOf(obj), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleE = E((Bundle) parcelable);
                if (!bundleE.isEmpty()) {
                    arrayList.add(bundleE);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final SecureRandom K0() {
        v();
        if (this.f21339d == null) {
            this.f21339d = new SecureRandom();
        }
        return this.f21339d;
    }

    public final void M(Bundle bundle, long j2) {
        long j3 = bundle.getLong("_et");
        if (j3 != 0) {
            zzj().f21446j.c("Params already contained engagement", Long.valueOf(j3));
        }
        bundle.putLong("_et", j2 + j3);
    }

    public final void N(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                u().O(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void O(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            zzj().f21448l.a(((f1) this.b).f21422m.f(str), "Not putting event parameter. Invalid value type. name, type", obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void P(androidx.camera.core.y yVar, int i2) {
        f1 f1Var = (f1) this.b;
        Bundle bundle = (Bundle) yVar.f1956e;
        int i3 = 0;
        for (String str : new TreeSet(bundle.keySet())) {
            if (D0(str) && (i3 = i3 + 1) > i2) {
                zzj().f21445i.a(f1Var.f21422m.c((String) yVar.f1954c), androidx.camera.camera2.internal.l.j(i2, "Event can't contain more than ", " params"), f1Var.f21422m.a(bundle));
                r0(5, bundle);
                bundle.remove(str);
            }
        }
    }

    public final void Q(zzdl zzdlVar, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i2);
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning int value to wrapper", e2);
        }
    }

    public final void R(zzdl zzdlVar, long j2) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j2);
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning long value to wrapper", e2);
        }
    }

    public final void S(zzdl zzdlVar, Bundle bundle) {
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning bundle value to wrapper", e2);
        }
    }

    public final void T(zzdl zzdlVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning bundle list to wrapper", e2);
        }
    }

    public final void U(zzdl zzdlVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning boolean value to wrapper", e2);
        }
    }

    public final void V(zzdl zzdlVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzdlVar.zza(bundle);
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning byte array to wrapper", e2);
        }
    }

    public final void Y(String str, zzdl zzdlVar) {
        try {
            zzdlVar.zza(com.airbnb.lottie.compose.a.b("r", str));
        } catch (RemoteException e2) {
            h0 h0Var = ((f1) this.b).f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Error returning string value to wrapper", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    public final void Z(String str, String str2, Bundle bundle, List list, boolean z) {
        int i2;
        int i3;
        int iB;
        list = list;
        f1 f1Var = (f1) this.b;
        if (bundle == null) {
            return;
        }
        f fVar = f1Var.f21416g;
        g0 g0Var = f1Var.f21422m;
        fVar.getClass();
        int i4 = 231100000;
        int i5 = (zzqz.zza() && ((f1) fVar.b).f21416g.I(null, t.D0) && fVar.u().m0(231100000)) ? 35 : 0;
        int i6 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str3)) {
                if (z) {
                    i2 = 0;
                } else if (!w0("event param", str3)) {
                    i2 = 3;
                } else if (!k0("event param", null, null, str3)) {
                    i2 = 14;
                } else if (c0(40, "event param", str3)) {
                    i2 = 0;
                } else {
                    i2 = 3;
                }
                if (i2 != 0) {
                    i3 = i2;
                } else if (!t0("event param", str3)) {
                    i3 = 3;
                } else if (!k0("event param", null, null, str3)) {
                    i3 = 14;
                } else if (c0(40, "event param", str3)) {
                    i3 = 0;
                } else {
                    i3 = 3;
                }
            } else {
                i3 = 0;
            }
            if (i3 != 0) {
                L(bundle, i3, str3, i3 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (f0(bundle.get(str3))) {
                    zzj().f21448l.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iB = 22;
                } else {
                    iB = B(str, str3, bundle.get(str3), bundle, list, z, false);
                }
                if (iB == 0 || "_ev".equals(str3)) {
                    if (D0(str3) && !j0(str3, r1.f21601d)) {
                        i6++;
                        if (!m0(i4)) {
                            zzj().f21445i.a(g0Var.c(str), "Item array not supported on client's version of Google Play Services (Android Only)", g0Var.a(bundle));
                            r0(23, bundle);
                            bundle.remove(str3);
                        } else if (i6 > i5) {
                            if (zzqz.zza() && f1Var.f21416g.I(null, t.D0)) {
                                zzj().f21445i.a(g0Var.c(str), androidx.camera.camera2.internal.l.j(i5, "Item can't contain more than ", " item-scoped custom params"), g0Var.a(bundle));
                                r0(28, bundle);
                                bundle.remove(str3);
                            } else {
                                zzj().f21445i.a(g0Var.c(str), "Item cannot contain custom parameters", g0Var.a(bundle));
                                r0(23, bundle);
                                bundle.remove(str3);
                            }
                        }
                    }
                    i4 = 231100000;
                } else {
                    L(bundle, iB, str3, bundle.get(str3));
                    bundle.remove(str3);
                }
            }
        }
    }

    public final void a0(Parcelable[] parcelableArr, int i2, boolean z) {
        f1 f1Var = (f1) this.b;
        com.google.android.gms.common.internal.c0.i(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i3 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (D0(str) && !j0(str, r1.f21601d) && (i3 = i3 + 1) > i2) {
                    if (z) {
                        zzj().f21445i.a(f1Var.f21422m.f(str), androidx.camera.camera2.internal.l.j(i2, "Param can't contain more than ", " item-scoped custom parameters"), f1Var.f21422m.a(bundle));
                        r0(28, bundle);
                    } else {
                        zzj().f21445i.a(f1Var.f21422m.f(str), "Param cannot contain item-scoped custom parameters", f1Var.f21422m.a(bundle));
                        r0(23, bundle);
                    }
                    bundle.remove(str);
                }
            }
        }
    }

    public final boolean b0(int i2, Object obj, String str, String str2) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf.codePointCount(0, strValueOf.length()) <= i2) {
            return true;
        }
        zzj().f21448l.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
        return false;
    }

    public final boolean c0(int i2, String str, String str2) {
        if (str2 == null) {
            zzj().f21445i.c("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i2) {
            return true;
        }
        zzj().f21445i.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i2), str2);
        return false;
    }

    public final boolean g0(String str, double d2) {
        try {
            SharedPreferences.Editor editorEdit = ((f1) this.b).f21411a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d2));
            return editorEdit.commit();
        } catch (RuntimeException e2) {
            zzj().f21443g.c("Failed to persist Deferred Deep Link. exception", e2);
            return false;
        }
    }

    public final boolean h0(String str, String str2) {
        f1 f1Var = (f1) this.b;
        if (!TextUtils.isEmpty(str)) {
            com.google.android.gms.common.internal.c0.i(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(f1Var.b)) {
                zzj().f21445i.c("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", h0.z(str));
                return false;
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                com.google.android.gms.common.internal.c0.i(str2);
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                zzj().f21445i.c("Invalid admob_app_id. Analytics disabled.", h0.z(str2));
                return false;
            }
            if (TextUtils.isEmpty(f1Var.b)) {
                zzj().f21445i.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
        }
        return false;
    }

    public final boolean k0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            zzj().f21445i.c("Name is required and can't be null. Type", str);
            return false;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            if (str2.startsWith(f21337j[i2])) {
                zzj().f21445i.a(str, "Name starts with reserved prefix. Type, name", str2);
                return false;
            }
        }
        if (strArr == null || !j0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && j0(str2, strArr2)) {
            return true;
        }
        zzj().f21445i.a(str, "Name is reserved. Type, name", str2);
        return false;
    }

    public final boolean m0(int i2) {
        Boolean bool = ((f1) this.b).m().f21654f;
        if (A0() < i2 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int o0(String str) {
        if (!t0("user property", str)) {
            return 6;
        }
        if (k0("user property", u1.f21651a, null, str)) {
            return !c0(24, "user property", str) ? 6 : 0;
        }
        return 15;
    }

    public final Object p0(Object obj, String str) {
        f1 f1Var = (f1) this.b;
        if ("_ev".equals(str)) {
            return J(Math.max(f1Var.f21416g.x(null, false), 256), obj, true, true);
        }
        return J(B0(str) ? Math.max(f1Var.f21416g.x(null, false), 256) : f1Var.f21416g.x(null, false), obj, false, true);
    }

    public final boolean s0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoC = com.google.android.gms.common.wrappers.c.a(context).c(64, str);
            if (packageInfoC == null || (signatureArr = packageInfoC.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e2) {
            zzj().f21443g.c("Package name not found", e2);
            return true;
        } catch (CertificateException e3) {
            zzj().f21443g.c("Error obtaining certificate", e3);
            return true;
        }
    }

    public final boolean t0(String str, String str2) {
        if (str2 == null) {
            zzj().f21445i.c("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().f21445i.c("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            zzj().f21445i.a(str, "Name must start with a letter or _ (underscore). Type, name", str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzj().f21445i.a(str, "Name must consist of letters, digits or _ (underscores). Type, name", str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Object v0(Object obj, String str) {
        return "_ldl".equals(str) ? J(F0(str), obj, true, false) : J(F0(str), obj, false, false);
    }

    public final boolean w0(String str, String str2) {
        if (str2 == null) {
            zzj().f21445i.c("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().f21445i.c("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            zzj().f21445i.a(str, "Name must start with a letter. Type, name", str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzj().f21445i.a(str, "Name must consist of letters, digits or _ (underscores). Type, name", str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean x0(String str, String str2) {
        f1 f1Var = (f1) this.b;
        if (zzrw.zza() && f1Var.f21416g.I(null, t.w0) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return f1Var.f21416g.y("debug.firebase.analytics.app").equals(str);
    }

    @Override // com.google.android.gms.measurement.internal.o1
    public final boolean y() {
        return true;
    }

    public final boolean y0(String str) {
        v();
        if (((Context) com.google.android.gms.common.wrappers.c.a(((f1) this.b).f21411a).f6878a).checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        zzj().n.c("Permission not granted", str);
        return false;
    }

    public final int z(Object obj, String str) {
        return "_ldl".equals(str) ? b0(F0(str), obj, "user property referrer", str) : b0(F0(str), obj, "user property", str) ? 0 : 7;
    }
}
