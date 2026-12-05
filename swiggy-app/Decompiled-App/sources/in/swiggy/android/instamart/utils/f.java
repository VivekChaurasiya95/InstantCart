package in.swiggy.android.instamart.utils;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.utils.cache.InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1;
import in.swiggy.android.instamart.store.m;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.r;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f54191a;
    public in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.instamart.models.f f54192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f54193d = new m(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f54194e;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(f fVar, in.swiggy.android.instamart.repository.e eVar, j0 j0Var, ContinuationImpl continuationImpl) {
        InstamartNavigationCacheHandler$getTransformedResponse$1 instamartNavigationCacheHandler$getTransformedResponse$1;
        if (continuationImpl instanceof InstamartNavigationCacheHandler$getTransformedResponse$1) {
            instamartNavigationCacheHandler$getTransformedResponse$1 = (InstamartNavigationCacheHandler$getTransformedResponse$1) continuationImpl;
            int i2 = instamartNavigationCacheHandler$getTransformedResponse$1.f54173d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartNavigationCacheHandler$getTransformedResponse$1.f54173d = i2 - Integer.MIN_VALUE;
            } else {
                instamartNavigationCacheHandler$getTransformedResponse$1 = new InstamartNavigationCacheHandler$getTransformedResponse$1(fVar, continuationImpl);
            }
        } else {
            instamartNavigationCacheHandler$getTransformedResponse$1 = new InstamartNavigationCacheHandler$getTransformedResponse$1(fVar, continuationImpl);
        }
        Object objW = instamartNavigationCacheHandler$getTransformedResponse$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartNavigationCacheHandler$getTransformedResponse$1.f54173d;
        try {
            if (i3 == 0) {
                l.b(objW);
                instamartNavigationCacheHandler$getTransformedResponse$1.f54171a = eVar;
                instamartNavigationCacheHandler$getTransformedResponse$1.f54173d = 1;
                objW = j0Var.w(instamartNavigationCacheHandler$getTransformedResponse$1);
                if (objW == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eVar = instamartNavigationCacheHandler$getTransformedResponse$1.f54171a;
                l.b(objW);
            }
            Response response = (Response) objW;
            if (response == null) {
                return null;
            }
            eVar.getClass();
            return r.INSTANCE.b(response, eVar.f54068c, eVar.b, eVar.f54069d);
        } catch (Exception e2) {
            w.i("InstamartNavigationCacheHandler", "Error while caching response", e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        InstamartNavigationCacheHandler$getResponse$1 instamartNavigationCacheHandler$getResponse$1;
        if (continuationImpl instanceof InstamartNavigationCacheHandler$getResponse$1) {
            instamartNavigationCacheHandler$getResponse$1 = (InstamartNavigationCacheHandler$getResponse$1) continuationImpl;
            int i2 = instamartNavigationCacheHandler$getResponse$1.f54170c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartNavigationCacheHandler$getResponse$1.f54170c = i2 - Integer.MIN_VALUE;
            } else {
                instamartNavigationCacheHandler$getResponse$1 = new InstamartNavigationCacheHandler$getResponse$1(this, continuationImpl);
            }
        } else {
            instamartNavigationCacheHandler$getResponse$1 = new InstamartNavigationCacheHandler$getResponse$1(this, continuationImpl);
        }
        Object objW = instamartNavigationCacheHandler$getResponse$1.f54169a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartNavigationCacheHandler$getResponse$1.f54170c;
        try {
            if (i3 == 0) {
                l.b(objW);
                j0 j0Var = this.f54191a;
                if (j0Var == null) {
                    return null;
                }
                instamartNavigationCacheHandler$getResponse$1.f54170c = 1;
                objW = j0Var.w(instamartNavigationCacheHandler$getResponse$1);
                if (objW == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objW);
            }
            return (in.swiggy.android.tejas.f) objW;
        } catch (Exception e2) {
            w.i("InstamartNavigationCacheHandler", "Error while fetching cached response", e2);
            return null;
        }
    }

    public final Object c(in.swiggy.android.instamart.repository.e eVar, j0 j0Var, in.swiggy.koordinates.core.e eVar2, in.swiggy.android.instamart.models.f fVar, m mVar, InstamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1 instamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1) throws Throwable {
        Object objK = n.k(new InstamartNavigationCacheHandler$setListingResponseJob$2(this, eVar2, fVar, mVar, eVar, j0Var, null), instamartDiscoveryCacheManager$cacheInstamartResponse$$inlined$ioScope$1);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(in.swiggy.koordinates.core.e eVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        InstamartNavigationCacheHandler$validateCachedResponse$1 instamartNavigationCacheHandler$validateCachedResponse$1;
        InstamartCacheMissReason instamartCacheMissReason;
        boolean zE;
        boolean z;
        if (continuationImpl instanceof InstamartNavigationCacheHandler$validateCachedResponse$1) {
            instamartNavigationCacheHandler$validateCachedResponse$1 = (InstamartNavigationCacheHandler$validateCachedResponse$1) continuationImpl;
            int i2 = instamartNavigationCacheHandler$validateCachedResponse$1.f54184c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartNavigationCacheHandler$validateCachedResponse$1.f54184c = i2 - Integer.MIN_VALUE;
            } else {
                instamartNavigationCacheHandler$validateCachedResponse$1 = new InstamartNavigationCacheHandler$validateCachedResponse$1(this, continuationImpl);
            }
        } else {
            instamartNavigationCacheHandler$validateCachedResponse$1 = new InstamartNavigationCacheHandler$validateCachedResponse$1(this, continuationImpl);
        }
        Object objB = instamartNavigationCacheHandler$validateCachedResponse$1.f54183a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartNavigationCacheHandler$validateCachedResponse$1.f54184c;
        boolean z2 = true;
        try {
            if (i3 == 0) {
                l.b(objB);
                in.swiggy.koordinates.core.e eVar2 = this.b;
                if (eVar2 == null || this.f54192c == null) {
                    if (eVar2 == null && this.f54192c == null) {
                        instamartCacheMissReason = InstamartCacheMissReason.PRECACHE_NOT_TRIGGERED;
                    } else {
                        instamartCacheMissReason = eVar2 == null ? InstamartCacheMissReason.CACHED_LOCATION_NULL : InstamartCacheMissReason.CACHED_PARAMS_NULL;
                    }
                    return new c(false, instamartCacheMissReason);
                }
                if (str == null || StringsKt.T(str)) {
                    in.swiggy.android.instamart.models.f fVar = this.f54192c;
                    String str2 = fVar != null ? fVar.f53986d : null;
                    if (str2 == null || StringsKt.T(str2)) {
                        zE = true;
                    } else {
                        in.swiggy.android.instamart.models.f fVar2 = this.f54192c;
                        zE = Intrinsics.e(str, fVar2 != null ? fVar2.f53986d : null);
                    }
                } else {
                    in.swiggy.android.instamart.models.f fVar3 = this.f54192c;
                    zE = Intrinsics.e(str, fVar3 != null ? fVar3.f53986d : null);
                }
                if (!zE) {
                    return new c(false, InstamartCacheMissReason.OFFSET_MISMATCH);
                }
                in.swiggy.koordinates.core.e eVar3 = this.b;
                if (eVar3 == null) {
                    z = false;
                } else {
                    double d2 = eVar3.f85061a;
                    double d3 = eVar3.b;
                    double d4 = eVar.f85061a;
                    double d5 = eVar.b;
                    if (d2 == d4 && d3 == d5) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    return new c(false, InstamartCacheMissReason.LOCATION_MISMATCH);
                }
                if (!(System.currentTimeMillis() <= TimeUnit.SECONDS.toMillis((long) this.f54193d.getMaxTTL()) + this.f54194e)) {
                    return new c(false, InstamartCacheMissReason.TTL_EXPIRED);
                }
                instamartNavigationCacheHandler$validateCachedResponse$1.f54184c = 1;
                objB = b(instamartNavigationCacheHandler$validateCachedResponse$1);
                if (objB == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objB);
            }
            in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) objB;
            if (fVar4 == null || !(fVar4 instanceof h)) {
                z2 = false;
            }
            return new c(z2, z2 ? InstamartCacheMissReason.NONE : InstamartCacheMissReason.RESPONSE_UNAVAILABLE);
        } catch (Exception e2) {
            w.i("InstamartNavigationCacheHandler", "Error while fetching cached response", e2);
            return new c(false, InstamartCacheMissReason.EXCEPTION);
        }
    }
}
