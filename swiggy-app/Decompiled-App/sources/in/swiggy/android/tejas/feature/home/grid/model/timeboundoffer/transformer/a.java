package in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.transformer;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.presentation.food.v2.OfferInfo;
import com.swiggy.presentation.food.v2.OfferWidgetBanner;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.OfferBannerType;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c timeBoundOfferEntityTransformer;

    public a(b bVar) {
        this.timeBoundOfferEntityTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferBannerType offerBannerTypeValueOf;
        String name;
        String name2;
        String name3;
        Dimension height;
        Dimension.RelativeDimensionReference reference;
        Dimension height2;
        Dimension height3;
        Dimension.Type type;
        String name4;
        Dimension width;
        Dimension.RelativeDimensionReference reference2;
        Dimension width2;
        Dimension width3;
        Dimension.Type type2;
        boolean z;
        OfferWidgetBanner offerWidgetBanner = (OfferWidgetBanner) obj;
        offerWidgetBanner.getClass();
        if (offerWidgetBanner.equals(new OfferWidgetBanner(null, null, null, null, 15, null))) {
            return null;
        }
        Style style = offerWidgetBanner.getStyle();
        ArrayList arrayList = new ArrayList();
        c cVar = this.timeBoundOfferEntityTransformer;
        OfferInfo offer_info = offerWidgetBanner.getOffer_info();
        if (offer_info == null) {
            offer_info = new OfferInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16777215, null);
        }
        in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b bVar = (in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b) cVar.transform(offer_info);
        com.swiggy.presentation.food.v2.OfferBannerType widget_type = offerWidgetBanner.getWidget_type();
        widget_type.getClass();
        if (widget_type.getF26884a() == com.swiggy.presentation.food.v2.OfferBannerType.OFFER_BANNER_TYPE_INVALID.INSTANCE.f27112a || ((z = widget_type instanceof com.swiggy.presentation.food.v2.OfferBannerType.Unrecognized))) {
            offerBannerTypeValueOf = OfferBannerType.valueOf("OFFER_BANNER_TYPE_SMALL");
        } else {
            offerBannerTypeValueOf = OfferBannerType.valueOf(z ? "UNRECOGNIZED" : widget_type.toString());
        }
        if (bVar != null) {
            arrayList.add(new in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c(bVar, offerBannerTypeValueOf));
        }
        String str = "TYPE_INVALID";
        if (style == null || (width3 = style.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        float value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float value_2 = (style == null || (width2 = style.getWidth()) == null) ? 0.0f : width2.getValue_();
        if (style == null || (width = style.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        if (style != null && (height3 = style.getHeight()) != null && (type = height3.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str);
        if (style != null && (height2 = style.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        if (style == null || (height = style.getHeight()) == null || (reference = height.getReference()) == null || (name3 = DimensionTypeKt.getName(reference)) == null) {
            name3 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.a(arrayList, new ItemStyle(dimension, new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(name3)), null, null, null, null, 60, null));
    }
}
