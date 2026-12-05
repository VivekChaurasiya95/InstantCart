package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.food.v2.COCList;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DynamicContentList;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cocCollectionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cocListTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantEntityTransformer;

    @NotNull
    private final u dynamicContentListTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridHeaderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridLayoutTransformer;

    public h(u uVar, i iVar, k kVar, l lVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.dynamicContentListTransformer = uVar;
        this.cocListTransformer = iVar;
        this.cocCollectionEntityTransformer = kVar;
        this.dineoutRestaurantEntityTransformer = lVar;
        this.gridLayoutTransformer = cVar;
        this.gridHeaderTransformer = cVar2;
        this.analyticsTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnyMessage info_with_style;
        DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntityB;
        GridLayout gridLayout;
        Header header_;
        GridHeaderData gridHeaderData;
        AnalyticsData analyticsData;
        GridWidget gridWidget = (GridWidget) obj;
        gridWidget.getClass();
        GridElements grid_elements = gridWidget.getGrid_elements();
        if (grid_elements != null && (info_with_style = grid_elements.getInfo_with_style()) != null) {
            ProtoAdapter<DynamicContentList> protoAdapter = DynamicContentList.ADAPTER;
            if (info_with_style.unpackOrNull(protoAdapter) != null) {
                dineoutRestaurantCollectionEntityB = this.dynamicContentListTransformer.b((DynamicContentList) info_with_style.unpack(protoAdapter), gridWidget.getHeader_(), gridWidget.getAnalytics(), gridWidget.getId());
            } else {
                ProtoAdapter<COCList> protoAdapter2 = COCList.ADAPTER;
                if (info_with_style.unpackOrNull(protoAdapter2) != null) {
                    dineoutRestaurantCollectionEntityB = (DineoutRestaurantCollectionEntity) this.cocListTransformer.transform(info_with_style.unpack(protoAdapter2));
                } else {
                    ProtoAdapter<COCList.Collection> protoAdapter3 = COCList.Collection.ADAPTER;
                    if (info_with_style.unpackOrNull(protoAdapter3) != null) {
                        dineoutRestaurantCollectionEntityB = (DineoutRestaurantCollectionEntity) this.cocCollectionEntityTransformer.transform(info_with_style.unpack(protoAdapter3));
                    } else {
                        ProtoAdapter<DineoutRestaurant> protoAdapter4 = DineoutRestaurant.ADAPTER;
                        dineoutRestaurantCollectionEntityB = info_with_style.unpackOrNull(protoAdapter4) != null ? (DineoutRestaurantCollectionEntity) this.dineoutRestaurantEntityTransformer.transform(info_with_style.unpack(protoAdapter4)) : null;
                    }
                }
            }
            if (dineoutRestaurantCollectionEntityB != null) {
                Analytics analytics = gridWidget.getAnalytics();
                if (analytics != null && (analyticsData = (AnalyticsData) this.analyticsTransformer.transform(analytics)) != null) {
                    DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity = new DineoutRestaurantCollectionEntity(dineoutRestaurantCollectionEntityB.getData(), analyticsData);
                    dineoutRestaurantCollectionEntity.setContextMetadata(dineoutRestaurantCollectionEntityB.getContextMetadata());
                    dineoutRestaurantCollectionEntity.setMenuVisitable(dineoutRestaurantCollectionEntityB.getIsMenuVisitable());
                    dineoutRestaurantCollectionEntity.setCurrentPageTab(dineoutRestaurantCollectionEntityB.getCurrentPageTab());
                    dineoutRestaurantCollectionEntityB = dineoutRestaurantCollectionEntity;
                }
                if (!dineoutRestaurantCollectionEntityB.getData().getRenderHeaderOutsideScroll() && (header_ = gridWidget.getHeader_()) != null && (gridHeaderData = (GridHeaderData) this.gridHeaderTransformer.transform(header_)) != null) {
                    DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity2 = new DineoutRestaurantCollectionEntity(DineoutRestaurantCollectionData.copy$default(dineoutRestaurantCollectionEntityB.getData(), new HeaderWidgetEntity(gridHeaderData), true, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4092, null), dineoutRestaurantCollectionEntityB.getAnalyticsData());
                    dineoutRestaurantCollectionEntity2.setContextMetadata(dineoutRestaurantCollectionEntityB.getContextMetadata());
                    dineoutRestaurantCollectionEntity2.setMenuVisitable(dineoutRestaurantCollectionEntityB.getIsMenuVisitable());
                    dineoutRestaurantCollectionEntity2.setCurrentPageTab(dineoutRestaurantCollectionEntityB.getCurrentPageTab());
                    dineoutRestaurantCollectionEntityB = dineoutRestaurantCollectionEntity2;
                }
                Layout layout = gridWidget.getLayout();
                if (layout == null || (gridLayout = (GridLayout) this.gridLayoutTransformer.transform(layout)) == null) {
                    return dineoutRestaurantCollectionEntityB;
                }
                ContainerStyle containerStyle = gridLayout.getContainerStyle();
                String containerColor = containerStyle.getContainerColor();
                String str = (containerColor == null || StringsKt.T(containerColor)) ? null : containerColor;
                CornerRadius containerCornerRadius = containerStyle.getContainerCornerRadius();
                if (containerCornerRadius == null || (containerCornerRadius.getTopLeft() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerCornerRadius.getTopRight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerCornerRadius.getBottomLeft() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerCornerRadius.getBottomRight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    containerCornerRadius = null;
                }
                Padding containerPadding = containerStyle.getContainerPadding();
                if (containerPadding.getLeft() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerPadding.getTop() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerPadding.getRight() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerPadding.getBottom() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    containerPadding = null;
                }
                ContainerStyleV2 containerStyleV2 = (str == null && containerCornerRadius == null && containerPadding == null) ? null : new ContainerStyleV2(0, 0, containerPadding, null, containerCornerRadius, str != null ? new BackgroundDetailsV2(null, str, null, null, null, null, null, 125, null) : null, null, null, null, null, 640, null);
                DineoutRestaurantCollectionData data = dineoutRestaurantCollectionEntityB.getData();
                ContainerStyleV2 containerStyle2 = dineoutRestaurantCollectionEntityB.getData().getContainerStyle();
                ContainerStyleV2 containerStyleV3 = containerStyle2 == null ? containerStyleV2 : containerStyle2;
                float itemSpacing = gridLayout.getItemSpacing();
                float lineSpacing = gridLayout.getLineSpacing();
                List<DineoutRestaurantCollectionCardData> cards = dineoutRestaurantCollectionEntityB.getData().getCards();
                ArrayList arrayList = new ArrayList(b0.q(cards, 10));
                for (DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardData : cards) {
                    ContainerStyleV2 containerStyle3 = dineoutRestaurantCollectionCardData.getContainerStyle();
                    arrayList.add(DineoutRestaurantCollectionCardData.copy$default(dineoutRestaurantCollectionCardData, null, null, containerStyle3 == null ? containerStyleV2 : containerStyle3, null, null, null, null, null, gridLayout.getItemSpacing(), gridLayout.getLineSpacing(), null, 1275, null));
                }
                DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity3 = new DineoutRestaurantCollectionEntity(DineoutRestaurantCollectionData.copy$default(data, null, false, null, containerStyleV3, null, null, null, null, null, arrayList, itemSpacing, lineSpacing, in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL, null), dineoutRestaurantCollectionEntityB.getAnalyticsData());
                dineoutRestaurantCollectionEntity3.setContextMetadata(dineoutRestaurantCollectionEntityB.getContextMetadata());
                dineoutRestaurantCollectionEntity3.setMenuVisitable(dineoutRestaurantCollectionEntityB.getIsMenuVisitable());
                dineoutRestaurantCollectionEntity3.setCurrentPageTab(dineoutRestaurantCollectionEntityB.getCurrentPageTab());
                return dineoutRestaurantCollectionEntity3;
            }
        }
        return null;
    }
}
