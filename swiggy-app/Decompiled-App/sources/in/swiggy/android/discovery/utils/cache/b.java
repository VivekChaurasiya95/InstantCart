package in.swiggy.android.discovery.utils.cache;

import android.net.Uri;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f43118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dosceneshome.repository.a f43119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f43120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f43121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f43122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f43123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f43124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f43125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f43126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f43127m;
    public final Lazy n;

    public b(IFeatureFlags iFeatureFlags, in.swiggy.android.dosceneshome.repository.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, dagger.a aVar6) {
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        this.f43118d = iFeatureFlags;
        this.f43119e = aVar;
        this.f43120f = aVar2;
        this.f43121g = aVar3;
        this.f43122h = aVar4;
        this.f43123i = aVar5;
        this.f43124j = aVar6;
        final int i2 = 0;
        this.f43126l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        return (String) ((n) bVar.f43122h.get()).f43181f.getF87262a();
                    case 1:
                        try {
                            String value = bVar.f43118d.getValue("android_home_earlyfetch_config");
                            if (value == null) {
                                value = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.a aVar7 = kotlinx.serialization.json.b.f88604d;
                            aVar7.getClass();
                            Object objB = aVar7.b(value, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.Companion.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception unused) {
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                    default:
                        boolean Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) bVar.f43123i.get())).a());
                        Lazy lazy = bVar.f43127m;
                        return Boolean.valueOf(Z ? ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) lazy.getF87262a()).b() : ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) lazy.getF87262a()).a());
                }
            }
        });
        final int i3 = 1;
        this.f43127m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return (String) ((n) bVar.f43122h.get()).f43181f.getF87262a();
                    case 1:
                        try {
                            String value = bVar.f43118d.getValue("android_home_earlyfetch_config");
                            if (value == null) {
                                value = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.a aVar7 = kotlinx.serialization.json.b.f88604d;
                            aVar7.getClass();
                            Object objB = aVar7.b(value, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.Companion.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception unused) {
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                    default:
                        boolean Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) bVar.f43123i.get())).a());
                        Lazy lazy = bVar.f43127m;
                        return Boolean.valueOf(Z ? ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) lazy.getF87262a()).b() : ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) lazy.getF87262a()).a());
                }
            }
        });
        final int i4 = 2;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        return (String) ((n) bVar.f43122h.get()).f43181f.getF87262a();
                    case 1:
                        try {
                            String value = bVar.f43118d.getValue("android_home_earlyfetch_config");
                            if (value == null) {
                                value = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.a aVar7 = kotlinx.serialization.json.b.f88604d;
                            aVar7.getClass();
                            Object objB = aVar7.b(value, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.Companion.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception unused) {
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                    default:
                        boolean Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) bVar.f43123i.get())).a());
                        Lazy lazy = bVar.f43127m;
                        return Boolean.valueOf(Z ? ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) lazy.getF87262a()).b() : ((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) lazy.getF87262a()).a());
                }
            }
        });
    }

    public static final HashMap R3(b bVar, String str) {
        String name;
        HashMap map = new HashMap();
        try {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (queryParameter != null && !StringsKt.T(queryParameter)) {
                        map.put(str2, queryParameter);
                    }
                }
            }
            return map;
        } catch (Exception unused) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, new IllegalArgumentException(defpackage.w.k("Invalid deeplink format: ", str)));
            return map;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S3(ContinuationImpl continuationImpl) {
        DineoutDiscoveryCacheManager$getCacheResponseState$1 dineoutDiscoveryCacheManager$getCacheResponseState$1;
        in.swiggy.android.tejas.f fVar;
        Object bVar;
        if (continuationImpl instanceof DineoutDiscoveryCacheManager$getCacheResponseState$1) {
            dineoutDiscoveryCacheManager$getCacheResponseState$1 = (DineoutDiscoveryCacheManager$getCacheResponseState$1) continuationImpl;
            int i2 = dineoutDiscoveryCacheManager$getCacheResponseState$1.f43064c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dineoutDiscoveryCacheManager$getCacheResponseState$1.f43064c = i2 - Integer.MIN_VALUE;
            } else {
                dineoutDiscoveryCacheManager$getCacheResponseState$1 = new DineoutDiscoveryCacheManager$getCacheResponseState$1(this, continuationImpl);
            }
        } else {
            dineoutDiscoveryCacheManager$getCacheResponseState$1 = new DineoutDiscoveryCacheManager$getCacheResponseState$1(this, continuationImpl);
        }
        Object objS = dineoutDiscoveryCacheManager$getCacheResponseState$1.f43063a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dineoutDiscoveryCacheManager$getCacheResponseState$1.f43064c;
        if (i3 == 0) {
            kotlin.l.b(objS);
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
            i0 i0VarB = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.b();
            if (i0VarB != null) {
                dineoutDiscoveryCacheManager$getCacheResponseState$1.f43064c = 1;
                objS = i0VarB.s(dineoutDiscoveryCacheManager$getCacheResponseState$1);
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                fVar = null;
            }
            if (fVar instanceof in.swiggy.android.tejas.h) {
                bVar = new in.swiggy.android.discovery.utils.cache.viewmodel.b((in.swiggy.android.tejas.h) fVar);
            } else {
                if ((fVar instanceof in.swiggy.android.tejas.g) && fVar != null) {
                    p.j();
                    return null;
                }
                bVar = in.swiggy.android.discovery.utils.cache.viewmodel.a.f43183a;
            }
            w.e("DISCOVERY_CACHING", "dineout api call result: " + this + ", " + System.currentTimeMillis());
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.a();
            return bVar;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objS);
        fVar = (in.swiggy.android.tejas.f) objS;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            bVar = new in.swiggy.android.discovery.utils.cache.viewmodel.b((in.swiggy.android.tejas.h) fVar);
        } else {
            if (fVar instanceof in.swiggy.android.tejas.g) {
            }
            bVar = in.swiggy.android.discovery.utils.cache.viewmodel.a.f43183a;
        }
        w.e("DISCOVERY_CACHING", "dineout api call result: " + this + ", " + System.currentTimeMillis());
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.a();
        return bVar;
    }
}
