package in.swiggy.android.discovery.utils.cache;

import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.StoreType;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mndutils.e f43167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.apputils.bottombar.d f43168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f43169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f43170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f43171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.e f43172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.instamart.store.j f43173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.k f43174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y f43175l;

    public l(in.swiggy.android.mndutils.e eVar, in.swiggy.android.apputils.bottombar.d dVar, IFeatureFlags iFeatureFlags, dagger.a aVar) {
        eVar.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.f43167d = eVar;
        this.f43168e = dVar;
        this.f43169f = iFeatureFlags;
        this.f43170g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R3(l lVar, in.swiggy.koordinates.core.e eVar, ContinuationImpl continuationImpl) {
        InstamartSearchCacheManager$executePrefetchWithErrorHandling$1 instamartSearchCacheManager$executePrefetchWithErrorHandling$1;
        if (continuationImpl instanceof InstamartSearchCacheManager$executePrefetchWithErrorHandling$1) {
            instamartSearchCacheManager$executePrefetchWithErrorHandling$1 = (InstamartSearchCacheManager$executePrefetchWithErrorHandling$1) continuationImpl;
            int i2 = instamartSearchCacheManager$executePrefetchWithErrorHandling$1.f43108c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartSearchCacheManager$executePrefetchWithErrorHandling$1.f43108c = i2 - Integer.MIN_VALUE;
            } else {
                instamartSearchCacheManager$executePrefetchWithErrorHandling$1 = new InstamartSearchCacheManager$executePrefetchWithErrorHandling$1(lVar, continuationImpl);
            }
        } else {
            instamartSearchCacheManager$executePrefetchWithErrorHandling$1 = new InstamartSearchCacheManager$executePrefetchWithErrorHandling$1(lVar, continuationImpl);
        }
        Object obj = instamartSearchCacheManager$executePrefetchWithErrorHandling$1.f43107a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartSearchCacheManager$executePrefetchWithErrorHandling$1.f43108c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                long jR = in.swiggy.android.restaurantlistingpage.repeatitems.e.r(lVar.f43169f);
                instamartSearchCacheManager$executePrefetchWithErrorHandling$1.f43108c = 1;
                if (lVar.T3(eVar, jR, instamartSearchCacheManager$executePrefetchWithErrorHandling$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (Exception e2) {
            w.l("InstamartSearchCacheManager", e2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
            in.swiggy.android.restaurantlistingpage.repeatitems.e.b = false;
        }
        return Unit.f87273a;
    }

    public final void S3() {
        in.swiggy.koordinates.compass.core.b bVar = this.f43171h;
        if (bVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        if (eVar == null || in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a) {
            return;
        }
        in.swiggy.koordinates.core.e eVar2 = in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c;
        if (eVar2 != null) {
            double dAbs = Math.abs(eVar2.f85061a - eVar.f85061a);
            in.swiggy.koordinates.core.e eVar3 = in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c;
            double dAbs2 = Math.abs((eVar3 != null ? eVar3.b : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) - eVar.b);
            if (dAbs < 0.001d && dAbs2 < 0.001d && System.currentTimeMillis() - in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d < 300000) {
                return;
            }
        }
        if (this.f43168e.g()) {
            if (in.swiggy.android.restaurantlistingpage.repeatitems.e.v(this.f43169f, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f43170g.get())).a())) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = true;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.b = false;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new InstamartSearchCacheManager$cachePreSearchItems$$inlined$ioScope$1(this, eVar, null), 2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0139, code lost:
    
        if (kotlinx.coroutines.flow.i.h(r5, r2, r3) == r4) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T3(in.swiggy.koordinates.core.e eVar, long j2, ContinuationImpl continuationImpl) throws UnknownHostException {
        InstamartSearchCacheManager$performPrefetchApiCall$1 instamartSearchCacheManager$performPrefetchApiCall$1;
        long j3;
        in.swiggy.koordinates.core.e eVar2 = eVar;
        if (continuationImpl instanceof InstamartSearchCacheManager$performPrefetchApiCall$1) {
            instamartSearchCacheManager$performPrefetchApiCall$1 = (InstamartSearchCacheManager$performPrefetchApiCall$1) continuationImpl;
            int i2 = instamartSearchCacheManager$performPrefetchApiCall$1.f43112e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartSearchCacheManager$performPrefetchApiCall$1.f43112e = i2 - Integer.MIN_VALUE;
            } else {
                instamartSearchCacheManager$performPrefetchApiCall$1 = new InstamartSearchCacheManager$performPrefetchApiCall$1(this, continuationImpl);
            }
        } else {
            instamartSearchCacheManager$performPrefetchApiCall$1 = new InstamartSearchCacheManager$performPrefetchApiCall$1(this, continuationImpl);
        }
        Object objC = instamartSearchCacheManager$performPrefetchApiCall$1.f43110c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartSearchCacheManager$performPrefetchApiCall$1.f43112e;
        if (i3 != 0) {
            if (i3 == 1) {
                j3 = instamartSearchCacheManager$performPrefetchApiCall$1.b;
                eVar2 = instamartSearchCacheManager$performPrefetchApiCall$1.f43109a;
                kotlin.l.b(objC);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objC);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(objC);
        double d2 = eVar2.f85061a;
        double d3 = eVar2.b;
        in.swiggy.android.instamart.repository.k kVar = this.f43174k;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVar.f(storeType);
        if (strF == null) {
            y yVar = this.f43175l;
            if (yVar == null) {
                Intrinsics.l("cart");
                throw null;
            }
            e0 cart = yVar.getCart();
            strF = cart instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart).f52017a.f52260a).c(storeType) : null;
        }
        String str = strF;
        in.swiggy.android.instamart.repository.k kVar2 = this.f43174k;
        if (kVar2 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVar2.f(storeType2);
        if (strF2 == null) {
            y yVar2 = this.f43175l;
            if (yVar2 == null) {
                Intrinsics.l("cart");
                throw null;
            }
            e0 cart2 = yVar2.getCart();
            strF2 = cart2 instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart2).f52017a.f52260a).c(storeType2) : null;
        }
        String str2 = strF2;
        in.swiggy.android.instamart.repository.k kVar3 = this.f43174k;
        if (kVar3 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        String strC = kVar3.c();
        Integer numValueOf = Integer.valueOf(com.google.android.play.core.splitinstall.l.z(this.f43169f) ? 1 : 0);
        y yVar3 = this.f43175l;
        if (yVar3 == null) {
            Intrinsics.l("cart");
            throw null;
        }
        e0 cart3 = yVar3.getCart();
        c0 c0Var = cart3 instanceof c0 ? (c0) cart3 : null;
        List list = c0Var != null ? c0Var.f52017a.b : null;
        in.swiggy.android.instamart.models.i iVar = new in.swiggy.android.instamart.models.i(d2, d3, str, str2, strC, null, numValueOf, Boolean.valueOf(!(list == null || list.isEmpty())), j2, null);
        in.swiggy.android.instamart.store.j jVar = this.f43173j;
        if (jVar == null) {
            Intrinsics.l("instamartSearchStoreManager");
            throw null;
        }
        instamartSearchCacheManager$performPrefetchApiCall$1.f43109a = eVar2;
        j3 = j2;
        instamartSearchCacheManager$performPrefetchApiCall$1.b = j3;
        instamartSearchCacheManager$performPrefetchApiCall$1.f43112e = 1;
        objC = jVar.c(iVar, instamartSearchCacheManager$performPrefetchApiCall$1);
        if (objC != coroutineSingletons) {
        }
        return coroutineSingletons;
        kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n((kotlinx.coroutines.flow.g) objC, in.swiggy.android.commons.utils.f.b().R0()), new InstamartSearchCacheManager$performPrefetchApiCall$2(this, null), 0), new InstamartSearchCacheManager$performPrefetchApiCall$3(this, eVar2, null), 1);
        InstamartSearchCacheManager$performPrefetchApiCall$4 instamartSearchCacheManager$performPrefetchApiCall$4 = new InstamartSearchCacheManager$performPrefetchApiCall$4(this, eVar2, null);
        instamartSearchCacheManager$performPrefetchApiCall$1.f43109a = null;
        instamartSearchCacheManager$performPrefetchApiCall$1.b = j3;
        instamartSearchCacheManager$performPrefetchApiCall$1.f43112e = 2;
    }
}
