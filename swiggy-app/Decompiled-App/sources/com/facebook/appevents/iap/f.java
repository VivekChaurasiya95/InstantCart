package com.facebook.appevents.iap;

import android.content.Context;
import com.facebook.internal.FeatureManager$Feature;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16065a = new f();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX WARN: Code duplicated, block: B:24:0x0038 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #6 {, blocks: (B:16:0x0026, B:24:0x0038, B:22:0x0033, B:19:0x002f), top: B:93:0x0026, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0061 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #4 {, blocks: (B:39:0x004f, B:47:0x0061, B:45:0x005c, B:42:0x0058), top: B:89:0x004f, outer: #2, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0072 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0078 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0081 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x008b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0097 A[Catch: all -> 0x0043, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x000f, B:12:0x0019, B:14:0x0023, B:15:0x0025, B:28:0x003f, B:29:0x0040, B:56:0x006e, B:58:0x0072, B:61:0x0078, B:63:0x0081, B:71:0x0097, B:73:0x009b, B:69:0x0091, B:74:0x00ac, B:34:0x0047, B:35:0x0048, B:37:0x004c, B:38:0x004e, B:51:0x0068, B:52:0x0069, B:55:0x006d, B:66:0x008d, B:39:0x004f, B:47:0x0061, B:45:0x005c, B:16:0x0026, B:24:0x0038, B:22:0x0033), top: B:87:0x000f, outer: #3, inners: #0, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final synchronized void b(Context context, InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion) {
        boolean z;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(f.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = b;
            if (atomicBoolean.get()) {
                return;
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Object objA = null;
            if (inAppPurchaseUtils$BillingClientVersion == InAppPurchaseUtils$BillingClientVersion.V2_V4) {
                synchronized (l.f16072l) {
                    if (!set.contains(l.class)) {
                        try {
                            objA = l.f16073m;
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, l.class);
                        }
                        if (objA == null) {
                            objA = p.c(context);
                        }
                    } else if (objA == null) {
                        objA = p.c(context);
                    }
                }
                ref$ObjectRef.f87429a = objA;
                if (ref$ObjectRef.f87429a == null) {
                    atomicBoolean.set(true);
                    return;
                }
                if (com.facebook.internal.l.b(FeatureManager$Feature.AndroidIAPSubscriptionAutoLogging)) {
                    com.facebook.appevents.integrity.e eVar = com.facebook.appevents.integrity.e.f16127a;
                    if (set.contains(com.facebook.appevents.integrity.e.class)) {
                        z = false;
                    } else {
                        try {
                            z = com.facebook.appevents.integrity.e.b;
                        } catch (Throwable th2) {
                            com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.integrity.e.class);
                            z = false;
                        }
                    }
                    if (z || inAppPurchaseUtils$BillingClientVersion == InAppPurchaseUtils$BillingClientVersion.V2_V4) {
                        ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new androidx.camera.camera2.internal.compat.g(16, ref$ObjectRef, inAppPurchaseUtils$BillingClientVersion, context));
                    } else {
                        ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new e(inAppPurchaseUtils$BillingClientVersion, context, 0));
                    }
                } else {
                    ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new e(inAppPurchaseUtils$BillingClientVersion, context, 0));
                }
                return;
            }
            if (inAppPurchaseUtils$BillingClientVersion != InAppPurchaseUtils$BillingClientVersion.V5_V7) {
                if (ref$ObjectRef.f87429a == null) {
                    atomicBoolean.set(true);
                    return;
                }
                if (com.facebook.internal.l.b(FeatureManager$Feature.AndroidIAPSubscriptionAutoLogging)) {
                    com.facebook.appevents.integrity.e eVar2 = com.facebook.appevents.integrity.e.f16127a;
                    if (set.contains(com.facebook.appevents.integrity.e.class)) {
                        z = false;
                    } else {
                        z = com.facebook.appevents.integrity.e.b;
                    }
                    if (z) {
                    }
                    ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new androidx.camera.camera2.internal.compat.g(16, ref$ObjectRef, inAppPurchaseUtils$BillingClientVersion, context));
                } else {
                    ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new e(inAppPurchaseUtils$BillingClientVersion, context, 0));
                }
                return;
            }
            j jVar = m.G;
            synchronized (jVar) {
                if (!set.contains(m.class)) {
                    try {
                        objA = m.I;
                    } catch (Throwable th3) {
                        com.facebook.internal.instrument.crashshield.a.a(th3, m.class);
                    }
                    if (objA == null) {
                        objA = jVar.a(context);
                    }
                } else if (objA == null) {
                    objA = jVar.a(context);
                }
            }
            ref$ObjectRef.f87429a = objA;
            if (ref$ObjectRef.f87429a == null) {
                atomicBoolean.set(true);
                return;
            }
            if (com.facebook.internal.l.b(FeatureManager$Feature.AndroidIAPSubscriptionAutoLogging)) {
                com.facebook.appevents.integrity.e eVar3 = com.facebook.appevents.integrity.e.f16127a;
                if (set.contains(com.facebook.appevents.integrity.e.class)) {
                    z = false;
                } else {
                    z = com.facebook.appevents.integrity.e.b;
                }
                if (z) {
                }
                ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new androidx.camera.camera2.internal.compat.g(16, ref$ObjectRef, inAppPurchaseUtils$BillingClientVersion, context));
            } else {
                ((g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.INAPP, new e(inAppPurchaseUtils$BillingClientVersion, context, 0));
            }
            return;
            throw th;
        } catch (Throwable th4) {
            com.facebook.internal.instrument.crashshield.a.a(th4, f.class);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion, String str) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        ConcurrentHashMap concurrentHashMap5;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            boolean z = false;
            if (!set.contains(p.class)) {
                try {
                    z = !com.facebook.k.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, p.class);
                }
            }
            boolean z2 = z;
            if (z2) {
                p.j();
            }
            if (inAppPurchaseUtils$BillingClientVersion == InAppPurchaseUtils$BillingClientVersion.V2_V4) {
                p pVar = l.f16072l;
                p.f(p.g(), p.h(), false, str, inAppPurchaseUtils$BillingClientVersion, z2);
                p.f(p.i(), p.h(), true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                p.g().clear();
                p.i().clear();
            } else {
                j jVar = m.G;
                ConcurrentHashMap concurrentHashMap6 = null;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                    concurrentHashMap = null;
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                        concurrentHashMap2 = null;
                        p.f(concurrentHashMap, concurrentHashMap2, false, str, inAppPurchaseUtils$BillingClientVersion, z2);
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                            concurrentHashMap3 = null;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        try {
                                            concurrentHashMap6 = m.K;
                                        } catch (Throwable th2) {
                                            com.facebook.internal.instrument.crashshield.a.a(th2, m.class);
                                        }
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    try {
                                        concurrentHashMap5 = m.J;
                                    } catch (Throwable th3) {
                                        com.facebook.internal.instrument.crashshield.a.a(th3, m.class);
                                        concurrentHashMap5 = null;
                                    }
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                try {
                                    concurrentHashMap4 = m.L;
                                } catch (Throwable th4) {
                                    com.facebook.internal.instrument.crashshield.a.a(th4, m.class);
                                    concurrentHashMap4 = null;
                                }
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            try {
                                concurrentHashMap3 = m.K;
                            } catch (Throwable th5) {
                                com.facebook.internal.instrument.crashshield.a.a(th5, m.class);
                                concurrentHashMap3 = null;
                            }
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    } else {
                        try {
                            concurrentHashMap2 = m.L;
                        } catch (Throwable th6) {
                            com.facebook.internal.instrument.crashshield.a.a(th6, m.class);
                            concurrentHashMap2 = null;
                        }
                        p.f(concurrentHashMap, concurrentHashMap2, false, str, inAppPurchaseUtils$BillingClientVersion, z2);
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                            concurrentHashMap3 = null;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            concurrentHashMap3 = m.K;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    }
                } else {
                    try {
                        concurrentHashMap = m.J;
                    } catch (Throwable th7) {
                        com.facebook.internal.instrument.crashshield.a.a(th7, m.class);
                        concurrentHashMap = null;
                    }
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                        concurrentHashMap2 = null;
                        p.f(concurrentHashMap, concurrentHashMap2, false, str, inAppPurchaseUtils$BillingClientVersion, z2);
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                            concurrentHashMap3 = null;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            concurrentHashMap3 = m.K;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    } else {
                        concurrentHashMap2 = m.L;
                        p.f(concurrentHashMap, concurrentHashMap2, false, str, inAppPurchaseUtils$BillingClientVersion, z2);
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                            concurrentHashMap3 = null;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        } else {
                            concurrentHashMap3 = m.K;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                concurrentHashMap4 = null;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            } else {
                                concurrentHashMap4 = m.L;
                                p.f(concurrentHashMap3, concurrentHashMap4, true, str, inAppPurchaseUtils$BillingClientVersion, z2);
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                } else {
                                    concurrentHashMap5 = m.J;
                                    concurrentHashMap5.clear();
                                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(m.class)) {
                                        concurrentHashMap6 = m.K;
                                    }
                                    concurrentHashMap6.clear();
                                }
                            }
                        }
                    }
                }
            }
            if (z2) {
                p.k();
            }
        } catch (Throwable th8) {
            com.facebook.internal.instrument.crashshield.a.a(th8, this);
        }
    }
}
