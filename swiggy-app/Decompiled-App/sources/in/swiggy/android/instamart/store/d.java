package in.swiggy.android.instamart.store;

import android.os.Build;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.api.b f54131a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f54132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f54133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.mobilenativefoundation.store.store5.impl.c f54134e;

    public d(in.swiggy.android.instamart.api.b bVar, f fVar, IFeatureFlags iFeatureFlags) {
        fVar.getClass();
        iFeatureFlags.getClass();
        this.f54131a = bVar;
        this.b = iFeatureFlags;
        this.f54132c = 300000L;
        m ttlSeconds = ((i) fVar.f54137c.getF87262a()).getTtlSeconds();
        ttlSeconds.getClass();
        this.f54132c = TimeUnit.SECONDS.toMillis(ttlSeconds.getMaxTTL());
        this.f54133d = kotlinx.coroutines.sync.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba A[PHI: r2 r11
  0x00ba: PHI (r2v13 in.swiggy.android.instamart.models.f) = 
  (r2v7 in.swiggy.android.instamart.models.f)
  (r2v11 in.swiggy.android.instamart.models.f)
  (r2v14 in.swiggy.android.instamart.models.f)
 binds: [B:42:0x00b8, B:40:0x00b5, B:19:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r11v8 boolean) = (r11v3 boolean), (r11v6 boolean), (r11v10 boolean) binds: [B:42:0x00b8, B:40:0x00b5, B:19:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:64:0x0105 A[PHI: r2 r11
  0x0105: PHI (r2v17 in.swiggy.android.instamart.models.f) = (r2v15 in.swiggy.android.instamart.models.f), (r2v18 in.swiggy.android.instamart.models.f) binds: [B:62:0x0102, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r11v15 boolean) = (r11v13 boolean), (r11v17 boolean) binds: [B:62:0x0102, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(in.swiggy.android.instamart.models.f fVar, ContinuationImpl continuationImpl) {
        InstamartDiscoveryStoreManager$getAPIResponse$1 instamartDiscoveryStoreManager$getAPIResponse$1;
        boolean zBooleanValue;
        in.swiggy.android.instamart.models.f fVar2;
        boolean z;
        in.swiggy.android.instamart.models.f fVar3;
        boolean z2;
        Object objC;
        boolean z3;
        in.swiggy.android.instamart.models.f fVar4;
        Object objA;
        org.mobilenativefoundation.store.store5.impl.c cVar;
        Object objA2;
        Object objB;
        if (continuationImpl instanceof InstamartDiscoveryStoreManager$getAPIResponse$1) {
            instamartDiscoveryStoreManager$getAPIResponse$1 = (InstamartDiscoveryStoreManager$getAPIResponse$1) continuationImpl;
            int i2 = instamartDiscoveryStoreManager$getAPIResponse$1.f54101e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = i2 - Integer.MIN_VALUE;
            } else {
                instamartDiscoveryStoreManager$getAPIResponse$1 = new InstamartDiscoveryStoreManager$getAPIResponse$1(this, continuationImpl);
            }
        } else {
            instamartDiscoveryStoreManager$getAPIResponse$1 = new InstamartDiscoveryStoreManager$getAPIResponse$1(this, continuationImpl);
        }
        Object objValueOf = instamartDiscoveryStoreManager$getAPIResponse$1.f54099c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartDiscoveryStoreManager$getAPIResponse$1.f54101e;
        in.swiggy.android.instamart.api.b bVar = this.f54131a;
        switch (i3) {
            case 0:
                kotlin.l.b(objValueOf);
                fVar.getClass();
                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar;
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 1;
                objValueOf = Boolean.valueOf(0 <= this.f54132c && Build.VERSION.SDK_INT >= 28);
                if (objValueOf != obj) {
                    zBooleanValue = ((Boolean) objValueOf).booleanValue();
                    if (zBooleanValue) {
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = zBooleanValue;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 6;
                        if (c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1) != obj) {
                            fVar2 = fVar;
                            z = zBooleanValue;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar2;
                            instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 7;
                            cVar = this.f54134e;
                            if (cVar != null || (objA2 = cVar.a()) != obj) {
                                objA2 = Unit.f87273a;
                            }
                            if (objA2 != obj) {
                                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                                instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 8;
                                objB = b(bVar, fVar2);
                                if (objB != obj) {
                                    return objB;
                                }
                            }
                        }
                    } else if (fVar.f53991i) {
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = zBooleanValue;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 2;
                        objC = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                        if (objC != obj) {
                            fVar3 = fVar;
                            z2 = zBooleanValue;
                            objValueOf = objC;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                            instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 3;
                            if (((org.mobilenativefoundation.store.store5.impl.c) ((org.mobilenativefoundation.store.store5.f) objValueOf)).a() != obj) {
                                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                                instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 4;
                                objValueOf = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                                if (objValueOf != obj) {
                                    z3 = z2;
                                    fVar4 = fVar3;
                                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                                    instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                                    objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                                    if (objA == obj) {
                                        return objA;
                                    }
                                }
                            }
                        }
                    } else {
                        fVar3 = fVar;
                        z2 = zBooleanValue;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 4;
                        objValueOf = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                        if (objValueOf != obj) {
                            z3 = z2;
                            fVar4 = fVar3;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                            instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                            objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                            if (objA == obj) {
                                return objA;
                            }
                        }
                    }
                }
                return obj;
            case 1:
                fVar = instamartDiscoveryStoreManager$getAPIResponse$1.f54098a;
                kotlin.l.b(objValueOf);
                zBooleanValue = ((Boolean) objValueOf).booleanValue();
                if (zBooleanValue) {
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar;
                    instamartDiscoveryStoreManager$getAPIResponse$1.b = zBooleanValue;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 6;
                    if (c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1) != obj) {
                        fVar2 = fVar;
                        z = zBooleanValue;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar2;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 7;
                        cVar = this.f54134e;
                        if (cVar != null) {
                            objA2 = Unit.f87273a;
                        } else {
                            objA2 = Unit.f87273a;
                        }
                        if (objA2 != obj) {
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                            instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 8;
                            objB = b(bVar, fVar2);
                            if (objB != obj) {
                                return objB;
                            }
                        }
                    }
                } else if (fVar.f53991i) {
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar;
                    instamartDiscoveryStoreManager$getAPIResponse$1.b = zBooleanValue;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 2;
                    objC = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                    if (objC != obj) {
                        fVar3 = fVar;
                        z2 = zBooleanValue;
                        objValueOf = objC;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 3;
                        if (((org.mobilenativefoundation.store.store5.impl.c) ((org.mobilenativefoundation.store.store5.f) objValueOf)).a() != obj) {
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                            instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                            instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 4;
                            objValueOf = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                            if (objValueOf != obj) {
                                z3 = z2;
                                fVar4 = fVar3;
                                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                                instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                                objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                                if (objA == obj) {
                                    return objA;
                                }
                            }
                        }
                    }
                } else {
                    fVar3 = fVar;
                    z2 = zBooleanValue;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                    instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 4;
                    objValueOf = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                    if (objValueOf != obj) {
                        z3 = z2;
                        fVar4 = fVar3;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                        objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                        if (objA == obj) {
                            return objA;
                        }
                    }
                }
                return obj;
            case 2:
                z2 = instamartDiscoveryStoreManager$getAPIResponse$1.b;
                fVar3 = instamartDiscoveryStoreManager$getAPIResponse$1.f54098a;
                kotlin.l.b(objValueOf);
                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 3;
                if (((org.mobilenativefoundation.store.store5.impl.c) ((org.mobilenativefoundation.store.store5.f) objValueOf)).a() != obj) {
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                    instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 4;
                    objValueOf = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                    if (objValueOf != obj) {
                        z3 = z2;
                        fVar4 = fVar3;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                        instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                        instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                        objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                        if (objA == obj) {
                            return objA;
                        }
                    }
                }
                return obj;
            case 3:
                z2 = instamartDiscoveryStoreManager$getAPIResponse$1.b;
                fVar3 = instamartDiscoveryStoreManager$getAPIResponse$1.f54098a;
                kotlin.l.b(objValueOf);
                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar3;
                instamartDiscoveryStoreManager$getAPIResponse$1.b = z2;
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 4;
                objValueOf = c(bVar, instamartDiscoveryStoreManager$getAPIResponse$1);
                if (objValueOf != obj) {
                    z3 = z2;
                    fVar4 = fVar3;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                    instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                    objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                    if (objA == obj) {
                        return objA;
                    }
                }
                return obj;
            case 4:
                z3 = instamartDiscoveryStoreManager$getAPIResponse$1.b;
                fVar4 = instamartDiscoveryStoreManager$getAPIResponse$1.f54098a;
                kotlin.l.b(objValueOf);
                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                instamartDiscoveryStoreManager$getAPIResponse$1.b = z3;
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 5;
                objA = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objValueOf, fVar4, instamartDiscoveryStoreManager$getAPIResponse$1);
                if (objA == obj) {
                    return obj;
                }
                return objA;
            case 5:
                kotlin.l.b(objValueOf);
                return objValueOf;
            case 6:
                z = instamartDiscoveryStoreManager$getAPIResponse$1.b;
                fVar2 = instamartDiscoveryStoreManager$getAPIResponse$1.f54098a;
                kotlin.l.b(objValueOf);
                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = fVar2;
                instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 7;
                cVar = this.f54134e;
                if (cVar != null) {
                    objA2 = Unit.f87273a;
                } else {
                    objA2 = Unit.f87273a;
                }
                if (objA2 != obj) {
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                    instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                    instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 8;
                    objB = b(bVar, fVar2);
                    if (objB != obj) {
                        return objB;
                    }
                }
                return obj;
            case 7:
                z = instamartDiscoveryStoreManager$getAPIResponse$1.b;
                fVar2 = instamartDiscoveryStoreManager$getAPIResponse$1.f54098a;
                kotlin.l.b(objValueOf);
                instamartDiscoveryStoreManager$getAPIResponse$1.f54098a = null;
                instamartDiscoveryStoreManager$getAPIResponse$1.b = z;
                instamartDiscoveryStoreManager$getAPIResponse$1.f54101e = 8;
                objB = b(bVar, fVar2);
                if (objB != obj) {
                    return obj;
                }
                return objB;
            case 8:
                kotlin.l.b(objValueOf);
                return objValueOf;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final kotlinx.coroutines.flow.g b(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.models.f fVar) {
        String str;
        AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
        boolean zD = in.swiggy.android.apputils.network.f.d(this.b);
        in.swiggy.android.apputils.network.d dVarB = in.swiggy.android.apputils.network.f.b();
        if (zD && (dVarB instanceof in.swiggy.android.apputils.network.b)) {
            throw new UnknownHostException("Network unavailable (guard)");
        }
        Map map = fVar.f53990h;
        Map<String, String> mapH = map != null ? p0.h("metainfo", map) : null;
        String str2 = fVar.f53992j;
        if (str2 != null) {
            str = str2;
        } else {
            Map map2 = fVar.f53990h;
            if (map2 != null) {
                str2 = (String) map2.get("metainfo");
                str = str2;
            } else {
                str = null;
            }
        }
        return bVar.g(fVar.f53984a, String.valueOf(fVar.b), String.valueOf(fVar.f53985c), fVar.f53986d, fVar.f53987e, fVar.f53988f, str, null, fVar.f53989g, null, null, null, null, null, mapH);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(in.swiggy.android.instamart.api.b bVar, ContinuationImpl continuationImpl) {
        InstamartDiscoveryStoreManager$getStore$1 instamartDiscoveryStoreManager$getStore$1;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof InstamartDiscoveryStoreManager$getStore$1) {
            instamartDiscoveryStoreManager$getStore$1 = (InstamartDiscoveryStoreManager$getStore$1) continuationImpl;
            int i2 = instamartDiscoveryStoreManager$getStore$1.f54105e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartDiscoveryStoreManager$getStore$1.f54105e = i2 - Integer.MIN_VALUE;
            } else {
                instamartDiscoveryStoreManager$getStore$1 = new InstamartDiscoveryStoreManager$getStore$1(this, continuationImpl);
            }
        } else {
            instamartDiscoveryStoreManager$getStore$1 = new InstamartDiscoveryStoreManager$getStore$1(this, continuationImpl);
        }
        Object obj = instamartDiscoveryStoreManager$getStore$1.f54103c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartDiscoveryStoreManager$getStore$1.f54105e;
        int i4 = 1;
        if (i3 == 0) {
            kotlin.l.b(obj);
            instamartDiscoveryStoreManager$getStore$1.f54102a = bVar;
            cVar = this.f54133d;
            instamartDiscoveryStoreManager$getStore$1.b = cVar;
            instamartDiscoveryStoreManager$getStore$1.f54105e = 1;
            if (cVar.a(instamartDiscoveryStoreManager$getStore$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.c cVar2 = instamartDiscoveryStoreManager$getStore$1.b;
            in.swiggy.android.instamart.api.b bVar2 = instamartDiscoveryStoreManager$getStore$1.f54102a;
            kotlin.l.b(obj);
            cVar = cVar2;
            bVar = bVar2;
        }
        try {
            org.mobilenativefoundation.store.store5.impl.c cVarA = this.f54134e;
            if (cVarA == null) {
                cVarA = new org.mobilenativefoundation.store.store5.impl.a(new io.github.jamsesso.jsonlogic.evaluator.b(new org.mobilenativefoundation.store.store5.a(new org.mobilenativefoundation.store.store5.a(new InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(this, bVar, null), i4), 0))).a();
                this.f54134e = cVarA;
            }
            return cVarA;
        } finally {
            cVar.e(null);
        }
    }
}
