package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    public static float a(Dimension dimension, int i2, int i3) {
        int i4 = f.$EnumSwitchMapping$1[dimension.getType().ordinal()];
        if (i4 != 1) {
            return i4 != 2 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : dimension.getValue();
        }
        float value = dimension.getValue();
        return value == 1.0f ? value : (value / i3) * i2;
    }

    public static void b(in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, GridEntity gridEntity, int i2, ArrayList arrayList) {
        ItemStyle style = aVar.getStyle();
        if (style != null) {
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = new in.swiggy.android.tejas.commons.instamart.grid.models.a(aVar.k(), aVar.getItems(), ItemStyle.copy$default(style, Dimension.copy$default(style.getWidth(), null, a(style.getWidth(), i2, aVar.getItems().size()), null, 5, null), null, null, null, null, null, 62, null), aVar.c(), aVar.d(), aVar.f(), aVar.j(), 736);
            aVar2.l(aVar.g());
            Object data = gridEntity.getData();
            data.getClass();
            CardGrid cardGrid = (CardGrid) data;
            GridEntity gridEntity2 = new GridEntity(cardGrid.copy((16382 & 1) != 0 ? cardGrid.header : null, (16382 & 2) != 0 ? cardGrid.layout : null, (16382 & 4) != 0 ? cardGrid.widgetItem : aVar2, (16382 & 8) != 0 ? cardGrid.id : null, (16382 & 16) != 0 ? cardGrid.footer : null, (16382 & 32) != 0 ? cardGrid.type : null, (16382 & 64) != 0 ? cardGrid.isMenuVisitable : false, (16382 & 128) != 0 ? cardGrid.analytics : null, (16382 & 256) != 0 ? cardGrid.animationConfig : null, (16382 & 512) != 0 ? cardGrid.shouldUsePercTracker : false, (16382 & 1024) != 0 ? cardGrid.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? cardGrid.entityType : null, (16382 & 4096) != 0 ? cardGrid.frequencyCapping : null, (16382 & 8192) != 0 ? cardGrid.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
            gridEntity2.setContextMetadata(gridEntity.getContextMetadata());
            gridEntity2.setAnalyticsData(gridEntity.getAnalyticsData());
            gridEntity2.setMenuVisitable(gridEntity.getIsMenuVisitable());
            gridEntity2.setCurrentPageTab(gridEntity.getCurrentPageTab());
            gridEntity2.setRelevance(gridEntity.getRelevance());
            gridEntity2.setParentStyling(gridEntity.getParentStyling());
            arrayList.add(gridEntity2);
        }
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<ListingCardEntity> list = (List) obj;
        ArrayList arrayListS = androidx.activity.a.s(list);
        ArrayList arrayList = new ArrayList();
        for (ListingCardEntity listingCardEntity : list) {
            if (listingCardEntity instanceof GridEntity) {
                GridEntity gridEntity = (GridEntity) listingCardEntity;
                GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                int columns = gridEntity.getData().getLayout().getColumns();
                if (widgetItem instanceof GridImageSection) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    GridImageSection gridImageSection = (GridImageSection) widgetItem;
                    for (GridImageItem gridImageItem : gridImageSection.getInfo()) {
                        ClusterThemeType clusterThemeType = gridImageItem.getClusterThemeType();
                        int i2 = clusterThemeType == null ? -1 : f.$EnumSwitchMapping$0[clusterThemeType.ordinal()];
                        if (i2 == 1) {
                            arrayList2.add(gridImageItem);
                        } else if (i2 == 2) {
                            arrayList3.add(gridImageItem);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        GridImageSection gridImageSection2 = new GridImageSection(arrayList2, ItemStyle.copy$default(gridImageSection.getStyle(), Dimension.copy$default(gridImageSection.getStyle().getWidth(), null, a(gridImageSection.getStyle().getWidth(), columns, arrayList2.size()), null, 5, null), null, null, null, null, null, 62, null), gridImageSection.getType());
                        CardGrid data = gridEntity.getData();
                        GridEntity gridEntity2 = new GridEntity(data.copy((16382 & 1) != 0 ? data.header : null, (16382 & 2) != 0 ? data.layout : null, (16382 & 4) != 0 ? data.widgetItem : gridImageSection2, (16382 & 8) != 0 ? data.id : null, (16382 & 16) != 0 ? data.footer : null, (16382 & 32) != 0 ? data.type : null, (16382 & 64) != 0 ? data.isMenuVisitable : false, (16382 & 128) != 0 ? data.analytics : null, (16382 & 256) != 0 ? data.animationConfig : null, (16382 & 512) != 0 ? data.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data.entityType : null, (16382 & 4096) != 0 ? data.frequencyCapping : null, (16382 & 8192) != 0 ? data.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity2.setContextMetadata(gridEntity.getContextMetadata());
                        gridEntity2.setAnalyticsData(gridEntity.getAnalyticsData());
                        gridEntity2.setMenuVisitable(gridEntity.getIsMenuVisitable());
                        gridEntity2.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        gridEntity2.setRelevance(listingCardEntity.getRelevance());
                        gridEntity2.setParentStyling(gridEntity.getParentStyling());
                        arrayListS.add(gridEntity2);
                    }
                    if (!arrayList3.isEmpty()) {
                        GridImageSection gridImageSection3 = new GridImageSection(arrayList3, ItemStyle.copy$default(gridImageSection.getStyle(), Dimension.copy$default(gridImageSection.getStyle().getWidth(), null, a(gridImageSection.getStyle().getWidth(), columns, arrayList3.size()), null, 5, null), null, null, null, null, null, 62, null), gridImageSection.getType());
                        CardGrid data2 = gridEntity.getData();
                        GridEntity gridEntity3 = new GridEntity(data2.copy((16382 & 1) != 0 ? data2.header : null, (16382 & 2) != 0 ? data2.layout : null, (16382 & 4) != 0 ? data2.widgetItem : gridImageSection3, (16382 & 8) != 0 ? data2.id : null, (16382 & 16) != 0 ? data2.footer : null, (16382 & 32) != 0 ? data2.type : null, (16382 & 64) != 0 ? data2.isMenuVisitable : false, (16382 & 128) != 0 ? data2.analytics : null, (16382 & 256) != 0 ? data2.animationConfig : null, (16382 & 512) != 0 ? data2.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data2.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data2.entityType : null, (16382 & 4096) != 0 ? data2.frequencyCapping : null, (16382 & 8192) != 0 ? data2.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity3.setContextMetadata(gridEntity.getContextMetadata());
                        gridEntity3.setAnalyticsData(gridEntity.getAnalyticsData());
                        gridEntity3.setMenuVisitable(gridEntity.getIsMenuVisitable());
                        gridEntity3.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        gridEntity3.setRelevance(listingCardEntity.getRelevance());
                        gridEntity3.setParentStyling(gridEntity.getParentStyling());
                        arrayList.add(gridEntity3);
                    }
                } else if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem;
                    for (RemoteLottieEntity remoteLottieEntity : aVar.getInfo()) {
                        ClusterThemeType clusterThemeType2 = remoteLottieEntity.getData().getClusterThemeType();
                        int i3 = clusterThemeType2 == null ? -1 : f.$EnumSwitchMapping$0[clusterThemeType2.ordinal()];
                        if (i3 == 1) {
                            arrayList4.add(remoteLottieEntity);
                        } else if (i3 == 2) {
                            arrayList5.add(remoteLottieEntity);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar2 = new in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a(arrayList4, ItemStyle.copy$default(aVar.getItemStyle(), Dimension.copy$default(aVar.getItemStyle().getWidth(), null, a(aVar.getItemStyle().getWidth(), columns, arrayList4.size()), null, 5, null), null, null, null, null, null, 62, null));
                        CardGrid data3 = gridEntity.getData();
                        GridEntity gridEntity4 = new GridEntity(data3.copy((16382 & 1) != 0 ? data3.header : null, (16382 & 2) != 0 ? data3.layout : null, (16382 & 4) != 0 ? data3.widgetItem : aVar2, (16382 & 8) != 0 ? data3.id : null, (16382 & 16) != 0 ? data3.footer : null, (16382 & 32) != 0 ? data3.type : null, (16382 & 64) != 0 ? data3.isMenuVisitable : false, (16382 & 128) != 0 ? data3.analytics : null, (16382 & 256) != 0 ? data3.animationConfig : null, (16382 & 512) != 0 ? data3.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data3.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data3.entityType : null, (16382 & 4096) != 0 ? data3.frequencyCapping : null, (16382 & 8192) != 0 ? data3.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity4.setContextMetadata(gridEntity.getContextMetadata());
                        gridEntity4.setAnalyticsData(gridEntity.getAnalyticsData());
                        gridEntity4.setMenuVisitable(gridEntity.getIsMenuVisitable());
                        gridEntity4.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        gridEntity4.setRelevance(listingCardEntity.getRelevance());
                        gridEntity4.setParentStyling(gridEntity.getParentStyling());
                        arrayListS.add(gridEntity4);
                    }
                    if (!arrayList5.isEmpty()) {
                        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar3 = new in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a(arrayList5, ItemStyle.copy$default(aVar.getItemStyle(), Dimension.copy$default(aVar.getItemStyle().getWidth(), null, a(aVar.getItemStyle().getWidth(), columns, arrayList5.size()), null, 5, null), null, null, null, null, null, 62, null));
                        CardGrid data4 = gridEntity.getData();
                        GridEntity gridEntity5 = new GridEntity(data4.copy((16382 & 1) != 0 ? data4.header : null, (16382 & 2) != 0 ? data4.layout : null, (16382 & 4) != 0 ? data4.widgetItem : aVar3, (16382 & 8) != 0 ? data4.id : null, (16382 & 16) != 0 ? data4.footer : null, (16382 & 32) != 0 ? data4.type : null, (16382 & 64) != 0 ? data4.isMenuVisitable : false, (16382 & 128) != 0 ? data4.analytics : null, (16382 & 256) != 0 ? data4.animationConfig : null, (16382 & 512) != 0 ? data4.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data4.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data4.entityType : null, (16382 & 4096) != 0 ? data4.frequencyCapping : null, (16382 & 8192) != 0 ? data4.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity5.setContextMetadata(gridEntity.getContextMetadata());
                        gridEntity5.setAnalyticsData(gridEntity.getAnalyticsData());
                        gridEntity5.setMenuVisitable(gridEntity.getIsMenuVisitable());
                        gridEntity5.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        gridEntity5.setRelevance(listingCardEntity.getRelevance());
                        gridEntity5.setParentStyling(gridEntity.getParentStyling());
                        arrayList.add(gridEntity5);
                    }
                } else if (widgetItem instanceof GridMediaSection) {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    GridMediaSection gridMediaSection = (GridMediaSection) widgetItem;
                    for (Object obj2 : gridMediaSection.getInfo()) {
                        if (obj2 instanceof GridImageItem) {
                            ClusterThemeType clusterThemeType3 = ((GridImageItem) obj2).getClusterThemeType();
                            int i4 = clusterThemeType3 == null ? -1 : f.$EnumSwitchMapping$0[clusterThemeType3.ordinal()];
                            if (i4 == 1) {
                                arrayList6.add(obj2);
                            } else if (i4 == 2) {
                                arrayList7.add(obj2);
                            }
                        } else if (obj2 instanceof RemoteLottieEntity) {
                            ClusterThemeType clusterThemeType4 = ((RemoteLottieEntity) obj2).getData().getClusterThemeType();
                            int i5 = clusterThemeType4 == null ? -1 : f.$EnumSwitchMapping$0[clusterThemeType4.ordinal()];
                            if (i5 == 1) {
                                arrayList6.add(obj2);
                            } else if (i5 == 2) {
                                arrayList7.add(obj2);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        GridMediaSection gridMediaSection2 = new GridMediaSection(arrayList6, gridMediaSection.getStyle());
                        CardGrid data5 = gridEntity.getData();
                        GridEntity gridEntity6 = new GridEntity(data5.copy((16382 & 1) != 0 ? data5.header : null, (16382 & 2) != 0 ? data5.layout : null, (16382 & 4) != 0 ? data5.widgetItem : gridMediaSection2, (16382 & 8) != 0 ? data5.id : null, (16382 & 16) != 0 ? data5.footer : null, (16382 & 32) != 0 ? data5.type : null, (16382 & 64) != 0 ? data5.isMenuVisitable : false, (16382 & 128) != 0 ? data5.analytics : null, (16382 & 256) != 0 ? data5.animationConfig : null, (16382 & 512) != 0 ? data5.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data5.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data5.entityType : null, (16382 & 4096) != 0 ? data5.frequencyCapping : null, (16382 & 8192) != 0 ? data5.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity6.setContextMetadata(gridEntity.getContextMetadata());
                        gridEntity6.setAnalyticsData(gridEntity.getAnalyticsData());
                        gridEntity6.setMenuVisitable(gridEntity.getIsMenuVisitable());
                        gridEntity6.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        gridEntity6.setRelevance(listingCardEntity.getRelevance());
                        gridEntity6.setParentStyling(gridEntity.getParentStyling());
                        arrayListS.add(gridEntity6);
                    }
                    if (!arrayList7.isEmpty()) {
                        GridMediaSection gridMediaSection3 = new GridMediaSection(arrayList7, gridMediaSection.getStyle());
                        CardGrid data6 = gridEntity.getData();
                        GridEntity gridEntity7 = new GridEntity(data6.copy((16382 & 1) != 0 ? data6.header : null, (16382 & 2) != 0 ? data6.layout : null, (16382 & 4) != 0 ? data6.widgetItem : gridMediaSection3, (16382 & 8) != 0 ? data6.id : null, (16382 & 16) != 0 ? data6.footer : null, (16382 & 32) != 0 ? data6.type : null, (16382 & 64) != 0 ? data6.isMenuVisitable : false, (16382 & 128) != 0 ? data6.analytics : null, (16382 & 256) != 0 ? data6.animationConfig : null, (16382 & 512) != 0 ? data6.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data6.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data6.entityType : null, (16382 & 4096) != 0 ? data6.frequencyCapping : null, (16382 & 8192) != 0 ? data6.entityId : null), gridEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity7.setContextMetadata(gridEntity.getContextMetadata());
                        gridEntity7.setAnalyticsData(gridEntity.getAnalyticsData());
                        gridEntity7.setMenuVisitable(gridEntity.getIsMenuVisitable());
                        gridEntity7.setCurrentPageTab(gridEntity.getCurrentPageTab());
                        gridEntity7.setRelevance(listingCardEntity.getRelevance());
                        gridEntity7.setParentStyling(gridEntity.getParentStyling());
                        arrayList.add(gridEntity7);
                    }
                } else if (widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) {
                    in.swiggy.android.tejas.commons.instamart.grid.models.a aVar4 = (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem;
                    ClusterThemeType clusterThemeTypeC = aVar4.c();
                    int i6 = clusterThemeTypeC != null ? f.$EnumSwitchMapping$0[clusterThemeTypeC.ordinal()] : -1;
                    if (i6 == 1) {
                        b(aVar4, gridEntity, columns, arrayListS);
                    } else if (i6 != 2) {
                        b(aVar4, gridEntity, columns, arrayList);
                    } else {
                        b(aVar4, gridEntity, columns, arrayList);
                    }
                }
            }
        }
        return new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.f(arrayListS, arrayList);
    }
}
