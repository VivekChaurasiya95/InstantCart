package in.swiggy.android.tejas.feature.listing.collection.transformers;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.presentation.food.v2.DishGroup;
import com.swiggy.presentation.food.v2.ExpansionCta;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RxDishGroupDynamicCollection;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c expandableCtaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c rigEntityTransformer;

    public g(j jVar, p0 p0Var, i iVar, in.swiggy.android.tejas.feature.listing.rig.transformer.b bVar, e eVar) {
        this.headerTransformer = jVar;
        this.restaurantEntityTransformer = p0Var;
        this.ctaTransformer = iVar;
        this.rigEntityTransformer = bVar;
        this.expandableCtaTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        rxDishGroupDynamicCollection.getClass();
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.feature.listing.collection.model.f fVar = (in.swiggy.android.tejas.feature.listing.collection.model.f) this.headerTransformer.transform(rxDishGroupDynamicCollection);
        if (fVar != null) {
            arrayList.add(fVar);
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 1;
        for (AnyMessage anyMessage : rxDishGroupDynamicCollection.getCard()) {
            ProtoAdapter<Restaurant> protoAdapter = Restaurant.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter) != null) {
                RestaurantEntity restaurantEntity = (RestaurantEntity) this.restaurantEntityTransformer.transform((Restaurant) anyMessage.unpack(protoAdapter));
                if (restaurantEntity != null) {
                    restaurantEntity.setCollectionMetadata(new CollectionMetadata(rxDishGroupDynamicCollection.getId(), i2, rxDishGroupDynamicCollection.getTheme()));
                    arrayList2.add(restaurantEntity);
                    i2++;
                }
            } else {
                ProtoAdapter<DishGroup> protoAdapter2 = DishGroup.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter2) != null) {
                    RIGEntity rIGEntity = (RIGEntity) this.rigEntityTransformer.transform((DishGroup) anyMessage.unpack(protoAdapter2));
                    if (rIGEntity != null) {
                        rIGEntity.c();
                        arrayList2.add(rIGEntity);
                        i2++;
                    }
                }
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.expandableCtaTransformer;
        ExpansionCta expansion_cta = rxDishGroupDynamicCollection.getExpansion_cta();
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
        LabelEntity labelEntity = (LabelEntity) this.ctaTransformer.transform(rxDishGroupDynamicCollection);
        if (labelEntity != null) {
            arrayList.add(labelEntity);
        }
        return arrayList;
    }
}
