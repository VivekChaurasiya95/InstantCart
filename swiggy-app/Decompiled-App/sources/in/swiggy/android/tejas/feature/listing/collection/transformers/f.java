package in.swiggy.android.tejas.feature.listing.collection.transformers;

import com.swiggy.presentation.food.v2.ExpansionCta;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantCollection;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c expandableCtaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantEntityTransformer;

    public f(c cVar, p0 p0Var, b bVar, e eVar) {
        this.headerTransformer = cVar;
        this.restaurantEntityTransformer = p0Var;
        this.ctaTransformer = bVar;
        this.expandableCtaTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantCollection restaurantCollection = (RestaurantCollection) obj;
        restaurantCollection.getClass();
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.feature.listing.collection.model.f fVar = (in.swiggy.android.tejas.feature.listing.collection.model.f) this.headerTransformer.transform(restaurantCollection);
        if (fVar != null) {
            arrayList.add(fVar);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = restaurantCollection.getRestaurants().iterator();
        int i2 = 1;
        while (it.hasNext()) {
            RestaurantEntity restaurantEntity = (RestaurantEntity) this.restaurantEntityTransformer.transform((Restaurant) it.next());
            if (restaurantEntity != null) {
                restaurantEntity.setCollectionMetadata(new CollectionMetadata(restaurantCollection.getId(), i2, restaurantCollection.getTheme()));
                arrayList2.add(restaurantEntity);
                i2++;
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.expandableCtaTransformer;
        ExpansionCta expansion_cta = restaurantCollection.getExpansion_cta();
        if (expansion_cta == null) {
            expansion_cta = new ExpansionCta(0, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.listing.collection.model.d dVar = (in.swiggy.android.tejas.feature.listing.collection.model.d) cVar.transform(expansion_cta);
        if (dVar == null || arrayList2.size() <= dVar.a().c()) {
            arrayList.addAll(arrayList2);
        } else {
            dVar.a().d(arrayList2);
            arrayList.addAll(CollectionsKt.w0(arrayList2, dVar.a().c()));
            arrayList.add(dVar);
        }
        LabelEntity labelEntity = (LabelEntity) this.ctaTransformer.transform(restaurantCollection);
        if (labelEntity != null) {
            arrayList.add(labelEntity);
        }
        return arrayList;
    }
}
