package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.CtaIconStyle;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.BookingSlots;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutBookingSlotsData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, DimensionTransformer dimensionTransformer) {
        j4.u(cVar, cVar2, cVar3);
        this.textInfoTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.dimensionTransformer = dimensionTransformer;
    }

    public final DineoutBookingSlotsData.State.Available a(List list) {
        TextInfoV2 textInfoV2;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            DineoutBookingSlotsData.Slot slot = null;
            slot = null;
            slot = null;
            if (!it.hasNext()) {
                break;
            }
            BookingSlots.Slot slot2 = (BookingSlots.Slot) it.next();
            TextInfo title = slot2.getTitle();
            if (title != null && (textInfoV2 = (TextInfoV2) this.textInfoTransformer.transform(title)) != null) {
                String title2 = textInfoV2.getTitle();
                if (title2 == null || StringsKt.T(title2)) {
                    textInfoV2 = null;
                }
                if (textInfoV2 != null) {
                    String id = slot2.getId();
                    TextInfo sub_title = slot2.getSub_title();
                    TextInfoV2 textInfoV3 = sub_title != null ? (TextInfoV2) this.textInfoTransformer.transform(sub_title) : null;
                    Cta cta = slot2.getCta();
                    slot = new DineoutBookingSlotsData.Slot(id, textInfoV2, textInfoV3, cta != null ? (CTA) this.ctaTransformer.transform(cta) : null);
                }
            }
            if (slot != null) {
                arrayList.add(slot);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList != null) {
            return new DineoutBookingSlotsData.State.Available(arrayList);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DineoutBookingSlotsData transform(BookingSlots bookingSlots) {
        TextInfoV2 textInfoV2;
        TextInfoV2 textInfoV3;
        String title;
        String title2;
        DineoutBookingSlotsData.Header header;
        DineoutBookingSlotsData.MoreCTA moreCTA;
        DineoutBookingSlotsData.Style style;
        DineoutBookingSlotsData.MoreCTA.IconStyle iconStyle;
        DineoutBookingSlotsData.MoreCTA moreCTA2;
        CtaIconStyle icon_style;
        TextInfo header_;
        TextInfoV2 textInfoV4;
        bookingSlots.getClass();
        BookingSlots.SlotList slot_list = bookingSlots.getSlot_list();
        DineoutBookingSlotsData.State stateA = a(slot_list != null ? slot_list.getSlots() : null);
        if (stateA == null && (stateA = a(bookingSlots.getSlots())) == null) {
            BookingSlots.EmptyState empty_state = bookingSlots.getEmpty_state();
            if (empty_state != null) {
                TextInfo title3 = empty_state.getTitle();
                if (title3 == null || (textInfoV2 = (TextInfoV2) this.textInfoTransformer.transform(title3)) == null || (title2 = textInfoV2.getTitle()) == null || StringsKt.T(title2)) {
                    textInfoV2 = null;
                }
                TextInfo sub_title = empty_state.getSub_title();
                if (sub_title == null || (textInfoV3 = (TextInfoV2) this.textInfoTransformer.transform(sub_title)) == null || (title = textInfoV3.getTitle()) == null || StringsKt.T(title)) {
                    textInfoV3 = null;
                }
                stateA = (textInfoV2 == null && textInfoV3 == null) ? null : new DineoutBookingSlotsData.State.Empty(textInfoV2, textInfoV3);
            } else {
                stateA = null;
            }
            if (stateA == null) {
                return null;
            }
        }
        DineoutBookingSlotsData.State state = stateA;
        BookingSlots.Header header_2 = bookingSlots.getHeader_();
        if (header_2 == null || (header_ = header_2.getHeader_()) == null || (textInfoV4 = (TextInfoV2) this.textInfoTransformer.transform(header_)) == null) {
            header = null;
        } else {
            String title4 = textInfoV4.getTitle();
            if (title4 == null || StringsKt.T(title4)) {
                textInfoV4 = null;
            }
            if (textInfoV4 != null) {
                boolean show_separator = header_2.getShow_separator();
                Padding padding = header_2.getPadding();
                header = new DineoutBookingSlotsData.Header(textInfoV4, show_separator, padding != null ? new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null);
            } else {
                header = null;
            }
        }
        Cta cta = bookingSlots.getCta();
        if (cta != null) {
            CTA cta2 = (CTA) this.ctaTransformer.transform(cta);
            if (cta2 == null) {
                moreCTA2 = null;
            } else {
                Cta.CtaMeta meta_info = cta.getMeta_info();
                Dimension width = meta_info != null ? meta_info.getWidth() : null;
                in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = width != null ? this.dimensionTransformer.transform(width) : null;
                if (meta_info == null || (icon_style = meta_info.getIcon_style()) == null) {
                    iconStyle = null;
                } else {
                    Dimension width2 = icon_style.getWidth();
                    in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform2 = width2 != null ? this.dimensionTransformer.transform(width2) : null;
                    Dimension height = icon_style.getHeight();
                    iconStyle = new DineoutBookingSlotsData.MoreCTA.IconStyle(dimensionTransform2, height != null ? this.dimensionTransformer.transform(height) : null, icon_style.getColor(), icon_style.getShow_icon());
                }
                moreCTA2 = new DineoutBookingSlotsData.MoreCTA(cta2, dimensionTransform, iconStyle);
            }
            moreCTA = moreCTA2;
        } else {
            moreCTA = null;
        }
        Analytics analytics = bookingSlots.getAnalytics();
        AnalyticsData analyticsData = analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null;
        BookingSlots.SlotStyle slot_style = bookingSlots.getSlot_style();
        if (slot_style != null) {
            Container.ContainerSize size = slot_style.getSize();
            Dimension width3 = size != null ? size.getWidth() : null;
            in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform3 = width3 != null ? this.dimensionTransformer.transform(width3) : null;
            Container.ContainerSize size2 = slot_style.getSize();
            Dimension height2 = size2 != null ? size2.getHeight() : null;
            in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform4 = height2 != null ? this.dimensionTransformer.transform(height2) : null;
            String back_ground_colour = slot_style.getBack_ground_colour();
            Padding padding2 = slot_style.getPadding();
            in.swiggy.android.tejas.commons.listing.grid.model.Padding padding3 = padding2 != null ? new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding2.getLeft(), padding2.getTop(), padding2.getRight(), padding2.getBottom()) : null;
            CornerRadius corner_radius = slot_style.getCorner_radius();
            style = new DineoutBookingSlotsData.Style(dimensionTransform3, dimensionTransform4, back_ground_colour, padding3, corner_radius != null ? new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null, slot_style.getItem_spacing());
        } else {
            style = null;
        }
        return new DineoutBookingSlotsData(header, state, moreCTA, analyticsData, style);
    }
}
