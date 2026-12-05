package in.swiggy.android.searchresults.guidedsearch;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.e;
import in.swiggy.android.tejas.feature.search.request.srp.SrpGuidedFacetRequest;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.TransformationProviderFactory$ProviderType;
import in.swiggy.koordinates.addressDefaulting.models.f;
import in.swiggy.koordinates.addressDefaulting.models.g;
import in.swiggy.koordinates.addressDefaulting.models.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.o;
import in.swiggy.koordinates.compass.core.dataModels.q;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.i;
import org.jsoup.select.Elements;
import org.jsoup.select.m;
import org.jsoup.select.n;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f64029a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f64030c;

    public d(ICartServiceProvider iCartServiceProvider, x xVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        iCartServiceProvider.getClass();
        xVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f64029a = iCartServiceProvider;
        this.b = sharedPreferences;
        this.f64030c = iFeatureFlags;
    }

    public static e g(in.swiggy.android.widget.primaryfilters.b bVar) {
        Object next;
        List list = bVar.F;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((in.swiggy.android.widget.primaryfilters.internal.e) next).f76427a.p());
        in.swiggy.android.widget.primaryfilters.internal.e eVar = (in.swiggy.android.widget.primaryfilters.internal.e) next;
        if (eVar != null) {
            return eVar.f76427a;
        }
        return null;
    }

    public static Map h(e eVar) {
        return o0.b(new Pair("QUERY_SUBSTITUTIONS", z.c(new SrpGuidedFacetRequest(eVar.g(), eVar.n(), eVar.i()))));
    }

    public in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b b() {
        if (((in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b) this.b) == null) {
            if (in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.d.f84761a[((TransformationProviderFactory$ProviderType) this.f64030c).ordinal()] != 1) {
                p.j();
                return null;
            }
            this.b = new in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b((in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b) this.f64029a);
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b bVar = (in.swiggy.kmm.asseturlbuilder.v2.transformer.provider.b) this.b;
        bVar.getClass();
        return bVar;
    }

    @Override // org.jsoup.select.n
    public void c(org.jsoup.nodes.n nVar, int i2) {
        if (nVar instanceof i) {
            i iVar = (i) nVar;
            if (((m) this.f64030c).a((i) this.f64029a, iVar)) {
                ((Elements) this.b).add(iVar);
            }
        }
    }

    public boolean d(long j2) {
        Long l2 = (Long) this.f64029a;
        return l2 != null && l2.longValue() == j2;
    }

    public boolean e() {
        j jVar;
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.f64030c);
        q qVar = ((j) cVar.f85010f.getValue()).b;
        String str = qVar instanceof l ? ((l) qVar).f84868a : null;
        boolean z = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.m;
        in.swiggy.koordinates.addressDefaulting.models.i iVar = ((in.swiggy.android.compass.defaulting.d) this.f64029a).f33063g;
        boolean z2 = iVar instanceof g;
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
            in.swiggy.koordinates.core.a aVar = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).f84788a;
            jVar = new j(aVar.b, new l(aVar.f85041a));
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) {
            jVar = new j(((in.swiggy.koordinates.addressDefaulting.models.e) iVar).f84789a.f84808a, o.f84871a);
        } else if (iVar instanceof f) {
            in.swiggy.koordinates.core.a aVar2 = ((f) iVar).f84790a;
            jVar = new j(aVar2.b, new l(aVar2.f85041a));
        } else if (z2) {
            in.swiggy.koordinates.core.a aVar3 = ((g) iVar).f84792a;
            jVar = new j(aVar3.b, new l(aVar3.f85041a));
        } else if (iVar instanceof h) {
            in.swiggy.koordinates.compass.core.dataModels.a aVar4 = (in.swiggy.koordinates.compass.core.dataModels.a) cVar.f85012h.getValue();
            jVar = aVar4 != null ? new j(aVar4.f84847a, new in.swiggy.koordinates.compass.core.dataModels.n(aVar4.b)) : new j(new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), in.swiggy.koordinates.compass.core.dataModels.p.f84872a);
        } else {
            if (!Intrinsics.e(iVar, in.swiggy.koordinates.addressDefaulting.models.c.f84787a) && iVar != null) {
                p.j();
                return false;
            }
            jVar = null;
        }
        q qVar2 = jVar != null ? jVar.b : null;
        return ((in.swiggy.android.swiggylocation.utils.eventmanager.c) ((in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) this.b)).f64822d == null && !z && z2 && Intrinsics.e(str, qVar2 instanceof l ? ((l) qVar2).f84868a : null);
    }

    public LambdaSubscriber f(Restaurant restaurant, Function0 function0) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.f64029a;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return (LambdaSubscriber) CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str).subscribeToCartItemChanged().l(new in.swiggy.android.widget.rig.compose.factory.a(new q0(1, this, function0), 0), new in.swiggy.android.widget.rig.compose.factory.a(new p0(4), 1));
    }

    public in.swiggy.android.widget.primaryfilters.b i(List list) {
        in.swiggy.android.widget.primaryfilters.b bVar;
        list.getClass();
        b bVar2 = (b) this.b;
        if (bVar2 != null && (bVar = bVar2.f64024a) != null) {
            return bVar;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.widget.primaryfilters.b) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.widget.primaryfilters.b bVar3 = (in.swiggy.android.widget.primaryfilters.b) CollectionsKt.firstOrNull(arrayList);
        return bVar3 == null ? (in.swiggy.android.widget.primaryfilters.b) this.f64030c : bVar3;
    }

    public d(in.swiggy.android.compass.defaulting.d dVar, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar) {
        dVar.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f64029a = dVar;
        this.b = aVar;
        this.f64030c = bVar;
    }

    public d(in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar) {
        this.f64029a = bVar;
        this.f64030c = TransformationProviderFactory$ProviderType.IMAGEKIT;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3) {
        this.f64029a = obj;
        this.b = obj2;
        this.f64030c = obj3;
    }

    @Override // org.jsoup.select.n
    public void a(org.jsoup.nodes.n nVar, int i2) {
    }
}
