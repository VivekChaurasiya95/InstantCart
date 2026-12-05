package in.swiggy.android.transformersPlugin.feature.listing.grid.transformer.v2;

import in.swiggy.android.tejas.commons.d;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.DinersoneRestaurantsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.FeaturedDinersoneRestaurantsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.NearByDinersoneRestaurantsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.SimilarDinersoneRestaurantsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.AnimatedMediaCardsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.GridSkuCollectionsSectionTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAV2WidgetsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAWidgetV2Transformer;
import in.swiggy.android.tejas.feature.dineout.restaurantcollection.p;
import in.swiggy.android.transformersPlugin.feature.events.grid.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NearByDinersoneRestaurantsEntityTransformer f67929a;
    public final SimilarDinersoneRestaurantsEntityTransformer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DinersoneRestaurantsTransformer f67930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f67931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FeaturedDinersoneRestaurantsEntityTransformer f67932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridSkuCollectionsSectionTransformer f67933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NBAV2WidgetsTransformer f67934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final NBAWidgetV2Transformer f67935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnimatedMediaCardsTransformer f67936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f67937j;

    public a(NearByDinersoneRestaurantsEntityTransformer nearByDinersoneRestaurantsEntityTransformer, SimilarDinersoneRestaurantsEntityTransformer similarDinersoneRestaurantsEntityTransformer, DinersoneRestaurantsTransformer dinersoneRestaurantsTransformer, c cVar, FeaturedDinersoneRestaurantsEntityTransformer featuredDinersoneRestaurantsEntityTransformer, GridSkuCollectionsSectionTransformer gridSkuCollectionsSectionTransformer, NBAV2WidgetsTransformer nBAV2WidgetsTransformer, NBAWidgetV2Transformer nBAWidgetV2Transformer, AnimatedMediaCardsTransformer animatedMediaCardsTransformer, p pVar) {
        this.f67929a = nearByDinersoneRestaurantsEntityTransformer;
        this.b = similarDinersoneRestaurantsEntityTransformer;
        this.f67930c = dinersoneRestaurantsTransformer;
        this.f67931d = cVar;
        this.f67932e = featuredDinersoneRestaurantsEntityTransformer;
        this.f67933f = gridSkuCollectionsSectionTransformer;
        this.f67934g = nBAV2WidgetsTransformer;
        this.f67935h = nBAWidgetV2Transformer;
        this.f67936i = animatedMediaCardsTransformer;
        this.f67937j = pVar;
    }
}
