package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Icon;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DineoutRestaurantInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private static final n Companion = new n(0);
    private static final int NATIVE_ASPECT_SIZE = -1;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public o(MediaTransformer mediaTransformer, DimensionTransformer dimensionTransformer, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.textInfoTransformer = cVar;
        this.mediaTransformer = mediaTransformer;
        this.ctaTransformer = cVar2;
        this.dimensionTransformer = dimensionTransformer;
        this.analyticsTransformer = cVar3;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x024b  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DineoutRestaurantLuxeTileEntity transform(DineoutRestaurant dineoutRestaurant) {
        DineoutRestaurantInfo info;
        List listE0;
        BrandLogo brandLogo;
        int iFloatValue;
        Container.ContainerSize size;
        Dimension height;
        Container.ContainerSize size2;
        Dimension width;
        Dimension height2;
        Dimension width2;
        dineoutRestaurant.getClass();
        TextInfoV2 textInfoV2 = null;
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_LUXE.INSTANCE) || (info = dineoutRestaurant.getInfo()) == null) {
            return null;
        }
        DineoutRestaurantInfo info2 = dineoutRestaurant.getInfo();
        DineoutRestaurantInfo.Content description = info2 != null ? info2.getDescription() : null;
        String id = info.getId();
        String rating = info.getRating();
        TextInfo title = info.getTitle();
        TextInfoV2 textInfoV3 = title != null ? (TextInfoV2) this.textInfoTransformer.transform(title) : null;
        List<TextInfo> secondary_info = info.getSecondary_info();
        if (secondary_info != null) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = secondary_info.iterator();
            while (it.hasNext()) {
                TextInfoV2 textInfoV4 = (TextInfoV2) cVar.transform((TextInfo) it.next());
                if (textInfoV4 != null) {
                    arrayList.add(textInfoV4);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String title2 = ((TextInfoV2) obj).getTitle();
                if (title2 != null && !StringsKt.T(title2)) {
                    arrayList2.add(obj);
                }
            }
            listE0 = CollectionsKt.E0(arrayList2);
        } else {
            listE0 = null;
        }
        DineoutRestaurantInfo.Offers offers = info.getOffers();
        List<DineoutRestaurantInfo.Offers.OfferInfo> offer_list = offers != null ? offers.getOffer_list() : null;
        if (offer_list == null) {
            offer_list = EmptyList.f87280a;
        }
        List<DineoutRestaurantInfo.Offers.OfferInfo> list = offer_list;
        ArrayList arrayList3 = new ArrayList(b0.q(list, 10));
        for (DineoutRestaurantInfo.Offers.OfferInfo offerInfo : list) {
            String logo = offerInfo.getLogo();
            boolean show_separator = offerInfo.getShow_separator();
            TextInfo text = offerInfo.getText();
            TextInfoV2 textInfoV5 = text != null ? (TextInfoV2) this.textInfoTransformer.transform(text) : textInfoV2;
            String icon = offerInfo.getIcon();
            String background_color = offerInfo.getBackground_color();
            Layout.CornerRadius corner_radius = offerInfo.getCorner_radius();
            arrayList3.add(new Offer(logo, show_separator, textInfoV5, icon, background_color, corner_radius != null ? new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null));
            info = info;
            textInfoV2 = null;
        }
        DineoutRestaurantInfo dineoutRestaurantInfo = info;
        Icon brand_logo = dineoutRestaurantInfo.getBrand_logo();
        if (brand_logo != null) {
            String id2 = brand_logo.getId();
            if (id2 == null) {
                id2 = "";
            }
            String color = brand_logo.getColor();
            if (color == null) {
                color = "";
            }
            Container.ContainerSize size3 = brand_logo.getSize();
            in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = (size3 == null || (width2 = size3.getWidth()) == null) ? null : this.dimensionTransformer.transform(width2);
            Container.ContainerSize size4 = brand_logo.getSize();
            brandLogo = new BrandLogo(id2, color, dimensionTransform, (size4 == null || (height2 = size4.getHeight()) == null) ? null : this.dimensionTransformer.transform(height2));
        } else {
            brandLogo = null;
        }
        boolean is_favourite = dineoutRestaurantInfo.getIs_favourite();
        boolean promoted = dineoutRestaurantInfo.getPromoted();
        String ad_tracking_id = dineoutRestaurantInfo.getAd_tracking_id();
        List<Tag> tags = dineoutRestaurantInfo.getTags();
        List<Media> media_files = dineoutRestaurantInfo.getMedia_files();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.mediaTransformer;
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = media_files.iterator();
        while (it2.hasNext()) {
            Iterator it3 = it2;
            in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) cVar2.transform((Media) it2.next());
            if (media != null) {
                arrayList4.add(media);
            }
            it2 = it3;
        }
        Cta cta = dineoutRestaurant.getCta();
        CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
        List<TextContentWidget$ContentBlock> info_list = description != null ? description.getInfo_list() : null;
        if (info_list == null) {
            info_list = EmptyList.f87280a;
        }
        List<TextContentWidget$ContentBlock> list2 = info_list;
        ArrayList arrayList5 = new ArrayList(b0.q(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) it4.next();
            Icon icon2 = textContentWidget$ContentBlock.getIcon();
            Iterator it5 = it4;
            TextInfo text2 = textContentWidget$ContentBlock.getText();
            TextInfoV2 textInfoV6 = text2 != null ? (TextInfoV2) this.textInfoTransformer.transform(text2) : null;
            TextInfo subtext = textContentWidget$ContentBlock.getSubtext();
            TextInfoV2 textInfoV7 = subtext != null ? (TextInfoV2) this.textInfoTransformer.transform(subtext) : null;
            String id3 = icon2 != null ? icon2.getId() : null;
            String str = id3 == null ? "" : id3;
            Float fValueOf = (icon2 == null || (size2 = icon2.getSize()) == null || (width = size2.getWidth()) == null) ? null : Float.valueOf(width.getValue_());
            int iFloatValue2 = -1;
            if (fValueOf == null) {
                iFloatValue = -1;
            } else {
                if (fValueOf.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    iFloatValue = (int) fValueOf.floatValue();
                } else {
                    iFloatValue = -1;
                }
            }
            Float fValueOf2 = (icon2 == null || (size = icon2.getSize()) == null || (height = size.getHeight()) == null) ? null : Float.valueOf(height.getValue_());
            if (fValueOf2 != null) {
                if (fValueOf2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf2 = null;
                }
                if (fValueOf2 != null) {
                    iFloatValue2 = (int) fValueOf2.floatValue();
                }
            }
            int i2 = iFloatValue2;
            String color2 = icon2 != null ? icon2.getColor() : null;
            arrayList5.add(new DineoutRestaurantLuxeTileData.DescriptionBlock(textInfoV6, textInfoV7, str, iFloatValue, i2, color2 == null ? "" : color2));
            it4 = it5;
        }
        DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData = new DineoutRestaurantLuxeTileData(id, rating, textInfoV3, listE0, arrayList3, brandLogo, is_favourite, promoted, ad_tracking_id, tags, arrayList4, cta2, arrayList5, description != null && description.getShow_separator());
        Analytics analytics = dineoutRestaurant.getAnalytics();
        return new DineoutRestaurantLuxeTileEntity(dineoutRestaurantLuxeTileData, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null);
    }
}
