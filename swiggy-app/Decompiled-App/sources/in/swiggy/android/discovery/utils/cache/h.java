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
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f43146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.gifting.a f43147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f43148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f43149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f43150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f43151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f43153k;

    public h(IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.gifting.a aVar, dagger.a aVar2, n nVar, dagger.a aVar3) {
        iFeatureFlags.getClass();
        aVar2.getClass();
        nVar.getClass();
        aVar3.getClass();
        this.f43146d = iFeatureFlags;
        this.f43147e = aVar;
        this.f43148f = aVar2;
        this.f43149g = nVar;
        this.f43150h = aVar3;
        final int i2 = 0;
        this.f43151i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        return (String) hVar.f43149g.f43181f.getF87262a();
                    default:
                        try {
                            String value = hVar.f43146d.getValue("android_home_earlyfetch_config");
                            if (value == null) {
                                value = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.a aVar4 = kotlinx.serialization.json.b.f88604d;
                            aVar4.getClass();
                            Object objB = aVar4.b(value, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.Companion.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception unused) {
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                }
            }
        });
        final int i3 = 1;
        this.f43153k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        return (String) hVar.f43149g.f43181f.getF87262a();
                    default:
                        try {
                            String value = hVar.f43146d.getValue("android_home_earlyfetch_config");
                            if (value == null) {
                                value = "{\"dineoutEarlyFetchEnable\":false,\"dineoutShellEarlyFetchEnable\":false,\"giftingEarlyFetchEnable\":false,\"toingEarlyFetchEnable\":false}";
                            }
                            kotlinx.serialization.json.a aVar4 = kotlinx.serialization.json.b.f88604d;
                            aVar4.getClass();
                            Object objB = aVar4.b(value, in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d.Companion.serializer());
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.o((in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB);
                            return (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d) objB;
                        } catch (Exception unused) {
                            return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d(0);
                        }
                }
            }
        });
    }

    public static final HashMap R3(h hVar, String str) {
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
            if (h.class.isAnonymousClass()) {
                name = h.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = h.class.getSimpleName();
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
        GiftingDiscoveryCacheManager$getCacheResponseState$1 giftingDiscoveryCacheManager$getCacheResponseState$1;
        in.swiggy.android.tejas.f fVar;
        Object bVar;
        if (continuationImpl instanceof GiftingDiscoveryCacheManager$getCacheResponseState$1) {
            giftingDiscoveryCacheManager$getCacheResponseState$1 = (GiftingDiscoveryCacheManager$getCacheResponseState$1) continuationImpl;
            int i2 = giftingDiscoveryCacheManager$getCacheResponseState$1.f43084c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                giftingDiscoveryCacheManager$getCacheResponseState$1.f43084c = i2 - Integer.MIN_VALUE;
            } else {
                giftingDiscoveryCacheManager$getCacheResponseState$1 = new GiftingDiscoveryCacheManager$getCacheResponseState$1(this, continuationImpl);
            }
        } else {
            giftingDiscoveryCacheManager$getCacheResponseState$1 = new GiftingDiscoveryCacheManager$getCacheResponseState$1(this, continuationImpl);
        }
        Object objS = giftingDiscoveryCacheManager$getCacheResponseState$1.f43083a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = giftingDiscoveryCacheManager$getCacheResponseState$1.f43084c;
        if (i3 == 0) {
            kotlin.l.b(objS);
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
            i0 i0VarC = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.c();
            if (i0VarC != null) {
                giftingDiscoveryCacheManager$getCacheResponseState$1.f43084c = 1;
                objS = i0VarC.s(giftingDiscoveryCacheManager$getCacheResponseState$1);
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
            w.e("DISCOVERY_CACHING", "gifting api call result: " + bVar + ", " + System.currentTimeMillis());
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
        w.e("DISCOVERY_CACHING", "gifting api call result: " + bVar + ", " + System.currentTimeMillis());
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.a();
        return bVar;
    }
}
