package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.presentation.food.v2.COCList;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c collectionTransformer;

    @NotNull
    private final j styleTransformer;

    public i(k kVar, j jVar) {
        this.collectionTransformer = kVar;
        this.styleTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity;
        COCList cOCList = (COCList) obj;
        cOCList.getClass();
        List<COCList.Collection> collection_list = cOCList.getCollection_list();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.collectionTransformer;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection_list.iterator();
        while (it.hasNext()) {
            DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity2 = (DineoutRestaurantCollectionEntity) cVar.transform((COCList.Collection) it.next());
            if (dineoutRestaurantCollectionEntity2 != null) {
                arrayList.add(dineoutRestaurantCollectionEntity2);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                dineoutRestaurantCollectionEntity = (DineoutRestaurantCollectionEntity) CollectionsKt.U(arrayList);
            } else {
                DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity3 = (DineoutRestaurantCollectionEntity) CollectionsKt.U(arrayList);
                DineoutRestaurantCollectionData data = dineoutRestaurantCollectionEntity3.getData();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    List<DineoutRestaurantCollectionCardData> listResolvedCards = ((DineoutRestaurantCollectionEntity) it2.next()).getData().resolvedCards();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it3 = listResolvedCards.iterator();
                    while (it3.hasNext()) {
                        f0.u(((DineoutRestaurantCollectionCardData) it3.next()).resolvedItems(), arrayList3);
                    }
                    f0.u(arrayList3, arrayList2);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    f0.u(((DineoutRestaurantCollectionEntity) it4.next()).getData().getTiles(), arrayList4);
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    f0.u(((DineoutRestaurantCollectionEntity) it5.next()).getData().getBigTiles(), arrayList5);
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    f0.u(((DineoutRestaurantCollectionEntity) it6.next()).getData().resolvedCards(), arrayList6);
                }
                DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity4 = new DineoutRestaurantCollectionEntity(DineoutRestaurantCollectionData.copy$default(data, null, false, null, null, arrayList2, arrayList4, arrayList5, null, null, arrayList6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3471, null), null, 2, null);
                dineoutRestaurantCollectionEntity4.setContextMetadata(dineoutRestaurantCollectionEntity3.getContextMetadata());
                dineoutRestaurantCollectionEntity4.setMenuVisitable(dineoutRestaurantCollectionEntity3.getIsMenuVisitable());
                dineoutRestaurantCollectionEntity4.setCurrentPageTab(dineoutRestaurantCollectionEntity3.getCurrentPageTab());
                dineoutRestaurantCollectionEntity = dineoutRestaurantCollectionEntity4;
            }
            if (dineoutRestaurantCollectionEntity != null) {
                j jVar = this.styleTransformer;
                jVar.getClass();
                DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyleA = jVar.a(cOCList.getStyle());
                if (dineoutRestaurantCollectionStyleA == null) {
                    return dineoutRestaurantCollectionEntity;
                }
                DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity5 = new DineoutRestaurantCollectionEntity(DineoutRestaurantCollectionData.copy$default(dineoutRestaurantCollectionEntity.getData(), null, false, dineoutRestaurantCollectionStyleA, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4091, null), dineoutRestaurantCollectionEntity.getAnalyticsData());
                dineoutRestaurantCollectionEntity5.setContextMetadata(dineoutRestaurantCollectionEntity.getContextMetadata());
                dineoutRestaurantCollectionEntity5.setMenuVisitable(dineoutRestaurantCollectionEntity.getIsMenuVisitable());
                dineoutRestaurantCollectionEntity5.setCurrentPageTab(dineoutRestaurantCollectionEntity.getCurrentPageTab());
                return dineoutRestaurantCollectionEntity5;
            }
        }
        return null;
    }
}
