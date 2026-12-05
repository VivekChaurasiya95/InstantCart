package in.swiggy.android.tejas.feature.listing.restaurantcollection.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.presentation.food.v2.DishGroup;
import com.swiggy.presentation.food.v2.DishGroupCollectionWithCTA;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.label.transformer.d;
import in.swiggy.android.tejas.feature.listing.restaurantcollection.model.RestaurantCollectionCtaItem;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c labelTransformer;

    @NotNull
    private final c rigTransformer;

    public a(in.swiggy.android.tejas.feature.listing.rig.transformer.b bVar, c cVar, c cVar2, d dVar) {
        cVar.getClass();
        cVar2.getClass();
        this.rigTransformer = bVar;
        this.analyticsTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.labelTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishGroupCollectionWithCTA dishGroupCollectionWithCTA = (DishGroupCollectionWithCTA) obj;
        dishGroupCollectionWithCTA.getClass();
        c cVar = this.analyticsTransformer;
        Analytics analytics = dishGroupCollectionWithCTA.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        c cVar2 = this.labelTransformer;
        Label title = dishGroupCollectionWithCTA.getTitle();
        if (title == null) {
            title = new Label(null, null, 0, null, null, 0, null, 0, 0, null, null, null, null, null, 0, null, null, null, null, false, null, null, false, null, null, false, null, false, null, 536870911, null);
        }
        LabelEntity labelEntity = (LabelEntity) cVar2.transform(title);
        c cVar3 = this.ctaTransformer;
        Cta cta = dishGroupCollectionWithCTA.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        List listE0 = CollectionsKt.E0(dishGroupCollectionWithCTA.getImages());
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dishGroupCollectionWithCTA.getDish_groups().iterator();
        while (it.hasNext()) {
            RIGEntity rIGEntity = (RIGEntity) this.rigTransformer.transform((DishGroup) it.next());
            if (rIGEntity != null) {
                arrayList.add(rIGEntity);
            }
        }
        return new RestaurantCollectionCtaItem(arrayList, labelEntity, cta2, listE0, analyticsData);
    }
}
