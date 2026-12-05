package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Button;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Icon;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.BookingSlots;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DineoutRestaurantInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutBookingSlotsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutButton;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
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
public final class t implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private static final s Companion = new s(0);
    private static final int DEFAULT_DESCRIPTION_ICON_SIZE_DP = 16;

    @NotNull
    private final a bookingSlotsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c buttonTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public t(in.swiggy.android.tejas.commons.transformers.c cVar, MediaTransformer mediaTransformer, in.swiggy.android.tejas.commons.transformers.c cVar2, g gVar, DimensionTransformer dimensionTransformer, a aVar) {
        cVar.getClass();
        cVar2.getClass();
        this.textInfoTransformer = cVar;
        this.mediaTransformer = mediaTransformer;
        this.ctaTransformer = cVar2;
        this.buttonTransformer = gVar;
        this.dimensionTransformer = dimensionTransformer;
        this.bookingSlotsTransformer = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0295  */
    /* JADX WARN: Code duplicated, block: B:141:0x029a  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DineoutRestaurantSmallTileData transform(DineoutRestaurant dineoutRestaurant) {
        DineoutRestaurantInfo info;
        List listE0;
        BrandLogo brandLogo;
        Iterator it;
        String str;
        Integer numValueOf;
        int iIntValue;
        Container.ContainerSize size;
        Dimension height;
        Container.ContainerSize size2;
        Dimension width;
        Dimension height2;
        Dimension width2;
        dineoutRestaurant.getClass();
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE.INSTANCE) || (info = dineoutRestaurant.getInfo()) == null) {
            return null;
        }
        DineoutRestaurantInfo.Offers offers = info.getOffers();
        List<DineoutRestaurantInfo.Offers.OfferInfo> offer_list = offers != null ? offers.getOffer_list() : null;
        if (offer_list == null) {
            offer_list = EmptyList.f87280a;
        }
        List<DineoutRestaurantInfo.Offers.OfferInfo> list = offer_list;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (DineoutRestaurantInfo.Offers.OfferInfo offerInfo : list) {
            String logo = offerInfo.getLogo();
            boolean show_separator = offerInfo.getShow_separator();
            TextInfo text = offerInfo.getText();
            TextInfoV2 textInfoV2 = text != null ? (TextInfoV2) this.textInfoTransformer.transform(text) : null;
            String icon = offerInfo.getIcon();
            String background_color = offerInfo.getBackground_color();
            Layout.CornerRadius corner_radius = offerInfo.getCorner_radius();
            arrayList.add(new Offer(logo, show_separator, textInfoV2, icon, background_color, corner_radius != null ? new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null));
        }
        String id = info.getId();
        String rating = info.getRating();
        TextInfo title = info.getTitle();
        TextInfoV2 textInfoV3 = title != null ? (TextInfoV2) this.textInfoTransformer.transform(title) : null;
        List<TextInfo> secondary_info = info.getSecondary_info();
        if (secondary_info != null) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = secondary_info.iterator();
            while (it2.hasNext()) {
                TextInfoV2 textInfoV4 = (TextInfoV2) cVar.transform((TextInfo) it2.next());
                if (textInfoV4 != null) {
                    arrayList2.add(textInfoV4);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                String title2 = ((TextInfoV2) obj).getTitle();
                if (title2 != null && !StringsKt.T(title2)) {
                    arrayList3.add(obj);
                }
            }
            listE0 = CollectionsKt.E0(arrayList3);
        } else {
            listE0 = null;
        }
        Icon brand_logo = info.getBrand_logo();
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
        boolean is_favourite = info.getIs_favourite();
        boolean promoted = info.getPromoted();
        String ad_tracking_id = info.getAd_tracking_id();
        String str2 = "";
        BrandLogo brandLogo2 = brandLogo;
        List<Tag> tags = info.getTags();
        Button primary_button = info.getPrimary_button();
        DineoutButton dineoutButton = primary_button != null ? (DineoutButton) this.buttonTransformer.transform(primary_button) : null;
        List<Media> media_files = info.getMedia_files();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.mediaTransformer;
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = media_files.iterator();
        while (it3.hasNext()) {
            Iterator it4 = it3;
            in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) cVar2.transform((Media) it3.next());
            if (media != null) {
                arrayList4.add(media);
            }
            it3 = it4;
        }
        DineoutRestaurantInfo.ContentAlignment content_alignment = info.getContent_alignment();
        BookingSlots slots = info.getSlots();
        DineoutBookingSlotsData dineoutBookingSlotsDataTransform = slots != null ? this.bookingSlotsTransformer.transform(slots) : null;
        DineoutRestaurantInfo.Content description = info.getDescription();
        List<TextContentWidget$ContentBlock> info_list = description != null ? description.getInfo_list() : null;
        if (info_list == null) {
            info_list = EmptyList.f87280a;
        }
        List<TextContentWidget$ContentBlock> list2 = info_list;
        DineoutBookingSlotsData dineoutBookingSlotsData = dineoutBookingSlotsDataTransform;
        ArrayList arrayList5 = new ArrayList(b0.q(list2, 10));
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            TextContentWidget$ContentBlock textContentWidget$ContentBlock = (TextContentWidget$ContentBlock) it5.next();
            Icon icon2 = textContentWidget$ContentBlock.getIcon();
            String id3 = icon2 != null ? icon2.getId() : null;
            String str3 = id3 == null ? str2 : id3;
            Icon icon3 = textContentWidget$ContentBlock.getIcon();
            Float fValueOf = (icon3 == null || (size2 = icon3.getSize()) == null || (width = size2.getWidth()) == null) ? null : Float.valueOf(width.getValue_());
            Icon icon4 = textContentWidget$ContentBlock.getIcon();
            Float fValueOf2 = (icon4 == null || (size = icon4.getSize()) == null || (height = size.getHeight()) == null) ? null : Float.valueOf(height.getValue_());
            if (StringsKt.T(str3)) {
                it = it5;
                str = str2;
                iIntValue = 0;
            } else {
                if (fValueOf == null || fValueOf.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                if (fValueOf2 == null || fValueOf2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf2 = null;
                }
                if (fValueOf == null || fValueOf2 == null) {
                    it = it5;
                    str = str2;
                } else {
                    it = it5;
                    str = str2;
                    int iB = kotlin.math.c.b((Math.max(fValueOf.floatValue(), fValueOf2.floatValue()) / Math.min(fValueOf.floatValue(), fValueOf2.floatValue())) * 16.0f);
                    numValueOf = Integer.valueOf(iB);
                    if (iB <= 0) {
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 16;
                    }
                }
                numValueOf = null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 16;
                }
            }
            Integer num = StringsKt.T(str3) ? null : 16;
            int iIntValue2 = num != null ? num.intValue() : 0;
            TextInfo text2 = textContentWidget$ContentBlock.getText();
            String str4 = id;
            arrayList5.add(new DineoutRestaurantSmallTileData.DescriptionRow(str3, iIntValue, iIntValue2, text2 != null ? (TextInfoV2) this.textInfoTransformer.transform(text2) : null));
            id = str4;
            rating = rating;
            it5 = it;
            str2 = str;
        }
        String str5 = id;
        String str6 = rating;
        Cta cta = dineoutRestaurant.getCta();
        return new DineoutRestaurantSmallTileData(str5, str6, textInfoV3, listE0, arrayList, brandLogo2, is_favourite, promoted, ad_tracking_id, tags, dineoutButton, arrayList4, content_alignment, dineoutBookingSlotsData, arrayList5, cta != null ? (CTA) this.ctaTransformer.transform(cta) : null);
    }
}
