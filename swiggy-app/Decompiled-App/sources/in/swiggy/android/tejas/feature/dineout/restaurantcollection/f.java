package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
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
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutBookingSlotsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private static final e Companion = new e(0);
    private static final int DEFAULT_DESCRIPTION_ICON_SIZE_DP = 16;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final a bookingSlotsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public f(in.swiggy.android.tejas.commons.transformers.c cVar, MediaTransformer mediaTransformer, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, a aVar) {
        j4.u(cVar, cVar2, cVar3);
        this.textInfoTransformer = cVar;
        this.mediaTransformer = mediaTransformer;
        this.analyticsTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.bookingSlotsTransformer = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:152:0x030b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0342  */
    /* JADX WARN: Code duplicated, block: B:162:0x0347  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7, types: [java.lang.Float] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DineoutRestaurantBigTileData transform(DineoutRestaurant dineoutRestaurant) {
        DineoutRestaurantInfo info;
        TextInfoV2 textInfoV2;
        List listE0;
        Layout.CornerRadius corner_radius;
        ?? r19;
        ?? r21;
        AnalyticsData analyticsData;
        Integer numValueOf;
        int iIntValue;
        Container.ContainerSize size;
        Dimension height;
        Container.ContainerSize size2;
        Dimension width;
        TextInfoV2 textInfoV3;
        f fVar = this;
        dineoutRestaurant.getClass();
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_LARGE_TILE.INSTANCE) || (info = dineoutRestaurant.getInfo()) == null) {
            return null;
        }
        DineoutRestaurantInfo.Offers offers = info.getOffers();
        List<DineoutRestaurantInfo.Offers.OfferInfo> offer_list = offers != null ? offers.getOffer_list() : null;
        if (offer_list == null) {
            offer_list = EmptyList.f87280a;
        }
        List<DineoutRestaurantInfo.Offers.OfferInfo> list = offer_list;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (DineoutRestaurantInfo.Offers.OfferInfo offerInfo : list) {
            String logo = offerInfo.getLogo();
            boolean show_separator = offerInfo.getShow_separator();
            TextInfo text = offerInfo.getText();
            TextInfoV2 textInfoV4 = text != null ? (TextInfoV2) fVar.textInfoTransformer.transform(text) : null;
            String icon = offerInfo.getIcon();
            String background_color = offerInfo.getBackground_color();
            Layout.CornerRadius corner_radius2 = offerInfo.getCorner_radius();
            arrayList.add(new DineoutRestaurantBigTileData.Offer(logo, show_separator, textInfoV4, icon, background_color, corner_radius2 != null ? new CornerRadius(corner_radius2.getTop_left(), corner_radius2.getTop_right(), corner_radius2.getBottom_left(), corner_radius2.getBottom_right()) : null));
        }
        String id = info.getId();
        Media media = (Media) CollectionsKt.firstOrNull(info.getMedia_files());
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media2 = media != null ? (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) fVar.mediaTransformer.transform(media) : null;
        List<Media> media_files = info.getMedia_files();
        in.swiggy.android.tejas.commons.transformers.c cVar = fVar.mediaTransformer;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = media_files.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media3 = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) cVar.transform((Media) it.next());
            if (media3 != null) {
                arrayList2.add(media3);
            }
        }
        boolean promoted = info.getPromoted();
        TextInfo title = info.getTitle();
        if (title == null || (textInfoV3 = (TextInfoV2) fVar.textInfoTransformer.transform(title)) == null) {
            String name = info.getName();
            if (StringsKt.T(name)) {
                name = null;
            }
            textInfoV2 = name != null ? new TextInfoV2(name, null, null, 28) : null;
        } else {
            textInfoV2 = textInfoV3;
        }
        String rating = info.getRating();
        List<TextInfo> secondary_info = info.getSecondary_info();
        if (secondary_info != null) {
            in.swiggy.android.tejas.commons.transformers.c cVar2 = fVar.textInfoTransformer;
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = secondary_info.iterator();
            while (it2.hasNext()) {
                TextInfoV2 textInfoV5 = (TextInfoV2) cVar2.transform((TextInfo) it2.next());
                if (textInfoV5 != null) {
                    arrayList3.add(textInfoV5);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                String title2 = ((TextInfoV2) obj).getTitle();
                if (title2 != null && !StringsKt.T(title2)) {
                    arrayList4.add(obj);
                }
            }
            listE0 = CollectionsKt.E0(arrayList4);
        } else {
            listE0 = null;
        }
        List<Tag> tags = info.getTags();
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = tags.iterator();
        while (it3.hasNext()) {
            List<Tag.TagItem> items = ((Tag) it3.next()).getItems();
            ArrayList arrayList6 = new ArrayList(b0.q(items, i2));
            for (Iterator it4 = items.iterator(); it4.hasNext(); it4 = it4) {
                Tag.TagItem tagItem = (Tag.TagItem) it4.next();
                TextInfo title3 = tagItem.getTitle();
                DineoutRestaurantInfo dineoutRestaurantInfo = info;
                TextInfoV2 textInfoV6 = title3 != null ? (TextInfoV2) fVar.textInfoTransformer.transform(title3) : null;
                String logo2 = tagItem.getLogo();
                String background_color2 = tagItem.getBackground_color();
                com.swiggy.gandalf.widgets.v2.CornerRadius corner_radius3 = tagItem.getCorner_radius();
                CornerRadius cornerRadius = corner_radius3 != null ? new CornerRadius(corner_radius3.getTop_left(), corner_radius3.getTop_right(), corner_radius3.getBottom_left(), corner_radius3.getBottom_right()) : null;
                BorderStyle border = tagItem.getBorder();
                String color = border != null ? border.getColor() : null;
                String str = color == null ? "" : color;
                BorderStyle border2 = tagItem.getBorder();
                arrayList6.add(new DineoutRestaurantBigTileData.Tag(textInfoV6, logo2, background_color2, cornerRadius, str, border2 != null ? border2.getHeight() : 0.0f));
                info = dineoutRestaurantInfo;
                it3 = it3;
                id = id;
            }
            f0.u(arrayList6, arrayList5);
            i2 = 10;
        }
        DineoutRestaurantInfo dineoutRestaurantInfo2 = info;
        String str2 = id;
        Cta cta = dineoutRestaurant.getCta();
        CTA cta2 = cta != null ? (CTA) fVar.ctaTransformer.transform(cta) : null;
        Analytics analytics = dineoutRestaurant.getAnalytics();
        AnalyticsData analyticsData2 = analytics != null ? (AnalyticsData) fVar.analyticsTransformer.transform(analytics) : null;
        String str3 = null;
        String ad_tracking_id = dineoutRestaurantInfo2.getAd_tracking_id();
        BookingSlots slots = dineoutRestaurantInfo2.getSlots();
        DineoutBookingSlotsData dineoutBookingSlotsDataTransform = slots != null ? fVar.bookingSlotsTransformer.transform(slots) : null;
        DineoutRestaurantInfo.Content description = dineoutRestaurantInfo2.getDescription();
        List<TextContentWidget$ContentBlock> info_list = description != null ? description.getInfo_list() : null;
        if (info_list == null) {
            info_list = EmptyList.f87280a;
        }
        List<TextContentWidget$ContentBlock> list2 = info_list;
        ArrayList arrayList7 = new ArrayList(b0.q(list2, 10));
        for (TextContentWidget$ContentBlock textContentWidget$ContentBlock : list2) {
            Icon icon2 = textContentWidget$ContentBlock.getIcon();
            String id2 = icon2 != null ? icon2.getId() : str3;
            String str4 = id2 == null ? "" : id2;
            Icon icon3 = textContentWidget$ContentBlock.getIcon();
            ?? ValueOf = (icon3 == null || (size2 = icon3.getSize()) == null || (width = size2.getWidth()) == null) ? str3 : Float.valueOf(width.getValue_());
            Icon icon4 = textContentWidget$ContentBlock.getIcon();
            ?? ValueOf2 = (icon4 == null || (size = icon4.getSize()) == null || (height = size.getHeight()) == null) ? str3 : Float.valueOf(height.getValue_());
            if (StringsKt.T(str4)) {
                analyticsData = analyticsData2;
                iIntValue = 0;
            } else {
                if (ValueOf != 0) {
                    float fFloatValue = ValueOf.floatValue();
                    r19 = ValueOf;
                    if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        r19 = str3;
                    }
                } else {
                    r19 = str3;
                }
                if (ValueOf2 != 0) {
                    float fFloatValue2 = ValueOf2.floatValue();
                    r21 = ValueOf2;
                    if (fFloatValue2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        r21 = str3;
                    }
                } else {
                    r21 = str3;
                }
                if (r19 == 0 || r21 == 0) {
                    analyticsData = analyticsData2;
                } else {
                    analyticsData = analyticsData2;
                    int iB = kotlin.math.c.b((Math.max(r19.floatValue(), r21.floatValue()) / Math.min(r19.floatValue(), r21.floatValue())) * 16.0f);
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
            Integer num = StringsKt.T(str4) ? null : 16;
            int iIntValue2 = num != null ? num.intValue() : 0;
            TextInfo text2 = textContentWidget$ContentBlock.getText();
            DineoutBookingSlotsData dineoutBookingSlotsData = dineoutBookingSlotsDataTransform;
            arrayList7.add(new DineoutRestaurantBigTileData.DescriptionRow(str4, iIntValue, iIntValue2, text2 != null ? (TextInfoV2) fVar.textInfoTransformer.transform(text2) : null));
            fVar = this;
            dineoutBookingSlotsDataTransform = dineoutBookingSlotsData;
            analyticsData2 = analyticsData;
            str3 = null;
        }
        AnalyticsData analyticsData3 = analyticsData2;
        DineoutBookingSlotsData dineoutBookingSlotsData2 = dineoutBookingSlotsDataTransform;
        boolean is_favourite = dineoutRestaurantInfo2.getIs_favourite();
        Media media4 = (Media) CollectionsKt.firstOrNull(dineoutRestaurantInfo2.getMedia_files());
        return new DineoutRestaurantBigTileData(str2, null, media2, arrayList2, promoted, textInfoV2, rating, listE0, arrayList, arrayList5, cta2, analyticsData3, ad_tracking_id, dineoutBookingSlotsData2, arrayList7, is_favourite, (media4 == null || (corner_radius = media4.getCorner_radius()) == null) ? null : new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()), 2, null);
    }
}
