package com.facebook.appevents.iap;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.internal.FeatureManager$Feature;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f16108d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f16106a = new r();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f16107c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f16109e = new AtomicBoolean(false);

    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(r.class)) {
            return;
        }
        try {
            if (!com.facebook.appevents.internal.i.c()) {
                p.l();
            } else {
                f16109e.set(true);
                f();
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, r.class);
        }
    }

    public static final String d() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(r.class)) {
            return null;
        }
        try {
            return f16108d;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, r.class);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final synchronized Bundle e(List list, long j2, boolean z, List list2) {
        Bundle bundle;
        Bundle bundle2;
        ?? r11;
        boolean z2;
        Bundle bundle3;
        ?? r7;
        ?? r0;
        Object obj;
        Long l2;
        Bundle bundle4 = null;
        bundle4 = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(r.class)) {
            return null;
        }
        try {
            list.getClass();
            list2.getClass();
            if (list2.isEmpty()) {
                return null;
            }
            if (list.size() != list2.size()) {
                return null;
            }
            ArrayList<Pair> arrayList = new ArrayList();
            int size = list.size();
            ?? bundle5 = 0;
            int i2 = 0;
            while (i2 < size) {
                a aVar = (a) list.get(i2);
                Pair pair = (Pair) list2.get(i2);
                Bundle bundle6 = (Bundle) pair.f87263a;
                com.facebook.appevents.l lVar = (com.facebook.appevents.l) pair.b;
                int i3 = i2;
                a aVar2 = new a(aVar.f16054a, new BigDecimal(String.valueOf(aVar.b)).setScale(2, RoundingMode.HALF_UP).doubleValue(), aVar.f16055c);
                List<Pair> list3 = z ? (List) b.get(aVar2) : (List) f16107c.get(aVar2);
                List list4 = list3;
                if (list4 == null || list4.isEmpty()) {
                    Bundle bundle7 = bundle4;
                    Bundle bundle8 = bundle7;
                    Bundle bundle9 = bundle8;
                    r11 = bundle9;
                    z2 = false;
                    r0 = bundle8;
                    r7 = bundle9;
                    bundle3 = bundle7;
                } else {
                    Bundle bundle10 = bundle4;
                    Bundle bundle11 = bundle10;
                    ?? ValueOf = bundle11;
                    z2 = false;
                    Object objC = bundle10;
                    Bundle bundle12 = bundle4;
                    Object obj2 = bundle11;
                    for (Pair pair2 : list3) {
                        long jLongValue = ((Number) pair2.f87263a).longValue();
                        Pair pair3 = (Pair) pair2.b;
                        Bundle bundle13 = (Bundle) pair3.f87263a;
                        com.facebook.appevents.l lVar2 = (com.facebook.appevents.l) pair3.b;
                        long jAbs = Math.abs(j2 - jLongValue);
                        List list5 = n.f16096a;
                        com.facebook.internal.o oVarB = com.facebook.internal.q.b(com.facebook.k.b());
                        if (oVarB != null) {
                            bundle2 = bundle12;
                            try {
                                obj = oVarB.w;
                                bundle2 = bundle2;
                            } catch (Throwable th) {
                                th = th;
                                bundle = bundle2;
                            }
                        } else {
                            bundle2 = bundle12;
                            obj = bundle12;
                        }
                        if (jAbs <= ((obj == null || ((l2 = oVarB.w) != null && l2.longValue() == 0)) ? n.f16097c : oVarB.w.longValue()) && (ValueOf == 0 || jLongValue < ValueOf.longValue())) {
                            r rVar = f16106a;
                            boolean z3 = !z;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(r.class)) {
                                objC = bundle2;
                            } else {
                                try {
                                    objC = rVar.c(bundle6, lVar, bundle13, lVar2, z3, false);
                                } catch (Throwable th2) {
                                    com.facebook.internal.instrument.crashshield.a.a(th2, r.class);
                                    objC = bundle2;
                                }
                            }
                            String strC = f16106a.c(bundle6, lVar, bundle13, lVar2, z3, true);
                            obj2 = obj2;
                            if (strC != null) {
                                obj2 = strC;
                            }
                            if (objC != null) {
                                ValueOf = Long.valueOf(jLongValue);
                                arrayList.add(new Pair(aVar2, Long.valueOf(jLongValue)));
                                z2 = true;
                            }
                        }
                        bundle12 = bundle2;
                        objC = objC;
                        obj2 = obj2;
                        ValueOf = ValueOf;
                    }
                    bundle3 = bundle12;
                    r0 = objC;
                    r7 = obj2;
                    r11 = ValueOf;
                }
                if (r7 != 0) {
                    if (bundle5 == 0) {
                        bundle5 = new Bundle();
                    }
                    bundle5.putString("fb_iap_test_dedup_result", "1");
                    bundle5.putString("fb_iap_test_dedup_key_used", r7);
                }
                if (z2) {
                    if (bundle5 == 0) {
                        bundle5 = new Bundle();
                    }
                    bundle5.putString("fb_iap_non_deduped_event_time", String.valueOf(r11 != 0 ? r11.longValue() / 1000 : 0L));
                    bundle5.putString("fb_iap_actual_dedup_result", "1");
                    bundle5.putString("fb_iap_actual_dedup_key_used", r0);
                }
                if (z && !z2) {
                    ConcurrentHashMap concurrentHashMap = f16107c;
                    if (concurrentHashMap.get(aVar2) == null) {
                        concurrentHashMap.put(aVar2, new ArrayList());
                    }
                    List list6 = (List) concurrentHashMap.get(aVar2);
                    if (list6 != null) {
                        list6.add(new Pair(Long.valueOf(j2), new Pair(bundle6, lVar)));
                    }
                } else if (!z && !z2) {
                    ConcurrentHashMap concurrentHashMap2 = b;
                    if (concurrentHashMap2.get(aVar2) == null) {
                        concurrentHashMap2.put(aVar2, new ArrayList());
                    }
                    List list7 = (List) concurrentHashMap2.get(aVar2);
                    if (list7 != null) {
                        list7.add(new Pair(Long.valueOf(j2), new Pair(bundle6, lVar)));
                    }
                }
                i2 = i3 + 1;
                bundle4 = bundle3;
                bundle5 = bundle5;
            }
            bundle2 = bundle4;
            for (Pair pair4 : arrayList) {
                List list8 = z ? (List) b.get(pair4.f87263a) : (List) f16107c.get(pair4.f87263a);
                if (list8 != null) {
                    Iterator it = list8.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        int i5 = i4 + 1;
                        if (((Number) ((Pair) it.next()).f87263a).longValue() == ((Number) pair4.b).longValue()) {
                            list8.remove(i4);
                            break;
                        }
                        i4 = i5;
                    }
                    if (z) {
                        if (list8.isEmpty()) {
                            b.remove(pair4.f87263a);
                        } else {
                            b.put(pair4.f87263a, list8);
                        }
                    } else if (list8.isEmpty()) {
                        f16107c.remove(pair4.f87263a);
                    } else {
                        f16107c.put(pair4.f87263a, list8);
                    }
                }
            }
            return bundle5;
        } catch (Throwable th3) {
            th = th3;
            bundle = bundle4;
        }
        com.facebook.internal.instrument.crashshield.a.a(th, r.class);
        return bundle;
    }

    public static final void f() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(r.class)) {
            return;
        }
        try {
            if (f16109e.get()) {
                InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersionB = f16106a.b();
                int i2 = q.f16105a[inAppPurchaseUtils$BillingClientVersionB.ordinal()];
                if (i2 == 2) {
                    d.b(InAppPurchaseUtils$BillingClientVersion.V1);
                    return;
                }
                if (i2 != 3) {
                    if (i2 == 4 && com.facebook.internal.l.b(FeatureManager$Feature.IapLoggingLib5To7)) {
                        f.b(com.facebook.k.a(), inAppPurchaseUtils$BillingClientVersionB);
                        return;
                    }
                    return;
                }
                if (com.facebook.internal.l.b(FeatureManager$Feature.IapLoggingLib2)) {
                    f.b(com.facebook.k.a(), inAppPurchaseUtils$BillingClientVersionB);
                } else {
                    d.b(InAppPurchaseUtils$BillingClientVersion.V2_V4);
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, r.class);
        }
    }

    public final InAppPurchaseUtils$BillingClientVersion b() {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        try {
            if (set.contains(this)) {
                return null;
            }
            try {
                Context contextA = com.facebook.k.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                applicationInfo.getClass();
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string == null) {
                    return InAppPurchaseUtils$BillingClientVersion.NONE;
                }
                List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 3, 2, null);
                if (string.length() == 0) {
                    return InAppPurchaseUtils$BillingClientVersion.V5_V7;
                }
                String strConcat = "GPBL.".concat(string);
                if (!set.contains(r.class)) {
                    try {
                        f16108d = strConcat;
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, r.class);
                    }
                }
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0));
                if (intOrNull == null) {
                    return InAppPurchaseUtils$BillingClientVersion.V5_V7;
                }
                int iIntValue = intOrNull.intValue();
                if (iIntValue == 1) {
                    return InAppPurchaseUtils$BillingClientVersion.V1;
                }
                return iIntValue < 5 ? InAppPurchaseUtils$BillingClientVersion.V2_V4 : InAppPurchaseUtils$BillingClientVersion.V5_V7;
            } catch (Exception unused) {
                return InAppPurchaseUtils$BillingClientVersion.V5_V7;
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
            return null;
        }
    }

    public final String c(Bundle bundle, com.facebook.appevents.l lVar, Bundle bundle2, com.facebook.appevents.l lVar2, boolean z, boolean z2) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                List<Pair> listD = z2 ? n.d(z) : n.c(z);
                if (listD != null) {
                    for (Pair pair : listD) {
                        Map map = com.facebook.appevents.l.b;
                        Object objJ0 = com.google.android.gms.dynamite.f.j0(OperationalDataEnum.IAPParameters, (String) pair.f87263a, bundle, lVar);
                        String str = objJ0 instanceof String ? (String) objJ0 : null;
                        if (str != null && str.length() != 0) {
                            for (String str2 : (List) pair.b) {
                                Map map2 = com.facebook.appevents.l.b;
                                Object objJ1 = com.google.android.gms.dynamite.f.j0(OperationalDataEnum.IAPParameters, str2, bundle2, lVar2);
                                String str3 = objJ1 instanceof String ? (String) objJ1 : null;
                                if (str3 != null && str3.length() != 0 && str3.equals(str)) {
                                    return z ? (String) pair.f87263a : str2;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
