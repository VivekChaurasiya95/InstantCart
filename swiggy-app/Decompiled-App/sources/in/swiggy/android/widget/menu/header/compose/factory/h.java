package in.swiggy.android.widget.menu.header.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.grouporder.m;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75433a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f75434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f75435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f75436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f75437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.grouporder.a f75438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f75439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f75440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f75441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f75442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f75443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f75444m;
    public final h1 n;
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c o;
    public final in.swiggy.koordinates.compass.core.b p;
    public final in.swiggy.android.swiggylocation.base.a q;

    public h(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.commons.utils.a aVar3, m mVar, in.swiggy.grouporder.a aVar4, in.swiggy.android.widget.restaurant.commons.services.i iVar, io.reactivex.internal.disposables.a aVar5, SharedPreferences sharedPreferences, k kVar, in.swiggy.android.cappingsdk.b bVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3, h1 h1Var, in.swiggy.android.widget.dynamic.widget.compose.factory.c cVar, in.swiggy.koordinates.compass.core.b bVar4, in.swiggy.android.swiggylocation.base.a aVar6) {
        aVar.getClass();
        b2Var.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        mVar.getClass();
        aVar4.getClass();
        iVar.getClass();
        aVar5.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        h1Var.getClass();
        bVar4.getClass();
        aVar6.getClass();
        this.f75433a = aVar;
        this.b = b2Var;
        this.f75434c = bVar;
        this.f75435d = aVar2;
        this.f75436e = aVar3;
        this.f75437f = mVar;
        this.f75438g = aVar4;
        this.f75439h = iVar;
        this.f75440i = aVar5;
        this.f75441j = sharedPreferences;
        this.f75442k = kVar;
        this.f75443l = bVar2;
        this.f75444m = bVar3;
        this.n = h1Var;
        this.o = cVar;
        this.p = bVar4;
        this.q = aVar6;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(RestaurantEntity.class), q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class)});
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        in.swiggy.android.tejas.feature.menu.header.model.f fVar;
        in.swiggy.android.tejas.feature.menu.header.model.f fVar2;
        listingCardEntity.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f)) {
            if (listingCardEntity instanceof RestaurantEntity) {
                RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
                fVar2 = new in.swiggy.android.tejas.feature.menu.header.model.f(new in.swiggy.android.tejas.feature.menu.header.model.e(restaurantEntity, null, null, "", null, null), restaurantEntity.getWidgetId());
                fVar2.setAnalyticsData(restaurantEntity.getAnalyticsData());
                fVar2.setContextMetadata(restaurantEntity.getContextMetadata());
                fVar2.setMenuVisitable(restaurantEntity.getIsMenuVisitable());
                fVar2.setCurrentPageTab(restaurantEntity.getCurrentPageTab());
                Relevance relevance = listingCardEntity.getRelevance();
                if (relevance != null) {
                    fVar2.setRelevance(relevance);
                }
            } else {
                fVar = null;
            }
            if (fVar == null) {
                return null;
            }
            f fVar3 = new f(fVar, listingCardEntity instanceof RestaurantEntity, com.facebook.appevents.f.b, hVar, this.f75433a, this.b, this.f75434c, this.f75435d, this.f75436e, this.f75437f, this.f75438g, this.f75439h, this.f75440i, this.f75441j, this.f75442k, this.f75443l, this.f75444m, this.n, this.o, this.p, this.q);
            fVar3.init();
            return new h0(fVar3.J, new MenuHeaderComposeWidgetFactory$toItemSlots$1(1, fVar3, f.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new MenuHeaderComposeWidgetFactory$toItemSlots$2(0, fVar3, f.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
        }
        fVar2 = (in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity;
        fVar = fVar2;
        if (fVar == null) {
            return null;
        }
        f fVar4 = new f(fVar, listingCardEntity instanceof RestaurantEntity, com.facebook.appevents.f.b, hVar, this.f75433a, this.b, this.f75434c, this.f75435d, this.f75436e, this.f75437f, this.f75438g, this.f75439h, this.f75440i, this.f75441j, this.f75442k, this.f75443l, this.f75444m, this.n, this.o, this.p, this.q);
        fVar4.init();
        return new h0(fVar4.J, new MenuHeaderComposeWidgetFactory$toItemSlots$1(1, fVar4, f.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new MenuHeaderComposeWidgetFactory$toItemSlots$2(0, fVar4, f.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
