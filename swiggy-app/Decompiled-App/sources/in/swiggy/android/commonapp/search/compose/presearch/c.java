package in.swiggy.android.commonapp.search.compose.presearch;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchlanding.m;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.presearchquery.compose.h;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchlanding.repository.a f31394a;
    public final in.swiggy.koordinates.compass.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f31395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f31397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f31398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f31399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f31400h;

    public c(in.swiggy.android.searchlanding.repository.a aVar, in.swiggy.koordinates.compass.core.b bVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, in.swiggy.android.web.intentChooser.b bVar2, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.instamart.repository.k kVar3) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        kVar3.getClass();
        this.f31394a = aVar;
        this.b = bVar;
        this.f31395c = kVar;
        this.f31396d = cVar;
        this.f31397e = iFeatureFlags;
        this.f31398f = bVar2;
        this.f31399g = kVar2;
        this.f31400h = kVar3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(ContinuationImpl continuationImpl) {
        FoodPreSearchIdeasForYouGateway$fetchResponse$1 foodPreSearchIdeasForYouGateway$fetchResponse$1;
        if (continuationImpl instanceof FoodPreSearchIdeasForYouGateway$fetchResponse$1) {
            foodPreSearchIdeasForYouGateway$fetchResponse$1 = (FoodPreSearchIdeasForYouGateway$fetchResponse$1) continuationImpl;
            int i2 = foodPreSearchIdeasForYouGateway$fetchResponse$1.f31389c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foodPreSearchIdeasForYouGateway$fetchResponse$1.f31389c = i2 - Integer.MIN_VALUE;
            } else {
                foodPreSearchIdeasForYouGateway$fetchResponse$1 = new FoodPreSearchIdeasForYouGateway$fetchResponse$1(this, continuationImpl);
            }
        } else {
            foodPreSearchIdeasForYouGateway$fetchResponse$1 = new FoodPreSearchIdeasForYouGateway$fetchResponse$1(this, continuationImpl);
        }
        FoodPreSearchIdeasForYouGateway$fetchResponse$1 foodPreSearchIdeasForYouGateway$fetchResponse$2 = foodPreSearchIdeasForYouGateway$fetchResponse$1;
        Object objL = foodPreSearchIdeasForYouGateway$fetchResponse$2.f31388a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = foodPreSearchIdeasForYouGateway$fetchResponse$2.f31389c;
        if (i3 == 0) {
            l.b(objL);
            if (!j.O(this.f31397e.getValue("xp_food_ai_search"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                return null;
            }
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.b).f85010f.getValue()).f84864a;
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            String strG = androidx.compose.ui.unit.a.g();
            foodPreSearchIdeasForYouGateway$fetchResponse$2.f31389c = 1;
            MarketPlace marketplace = MarketPlaces.FOOD.getMarketplace();
            objL = this.f31394a.f63753a.l(d2, d3, new in.swiggy.android.tejas.feature.search.request.a(z.c(marketplace), strG, marketplace.getBusinessLineId()), foodPreSearchIdeasForYouGateway$fetchResponse$2);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objL);
        }
        return new a(this, (f) objL);
    }

    public final h0 b() {
        if (!j.O(this.f31397e.getValue("xp_food_ai_search"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            return null;
        }
        float fT = ((in.swiggy.android.commons.utils.contextservice.b) this.f31396d).t();
        int i2 = m.ideas_for_you_shimmer_title_width;
        k kVar = this.f31395c;
        return new h0(i.a(new h(kVar.n(i2) / fT, kVar.n(g.dimen_206dp) / fT, kVar.n(m.ideas_for_you_shimmer_chip_width_164) / fT, kVar.n(m.ideas_for_you_shimmer_chip_width_151) / fT, kVar.n(g.dimen_210dp) / fT)), null, null, null, null, null, true, null, null, null, null, null, null, null, null, null, 65470);
    }
}
