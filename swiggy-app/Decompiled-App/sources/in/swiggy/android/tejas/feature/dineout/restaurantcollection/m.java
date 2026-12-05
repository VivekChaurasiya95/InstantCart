package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ExploreMoreCard;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantExploreMoreCardData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public m(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DineoutRestaurantExploreMoreCardData transform(ExploreMoreCard exploreMoreCard) {
        Cta action;
        CTA cta;
        Padding container_padding;
        CornerRadius container_corner_radius;
        BorderStyle border_style;
        Dimension width;
        String text;
        exploreMoreCard.getClass();
        ImageInfoLayoutCard.ItemStyle image_size = exploreMoreCard.getImage_size();
        if (image_size != null && (action = exploreMoreCard.getAction()) != null && (cta = (CTA) this.ctaTransformer.transform(action)) != null) {
            String link = cta.getLink();
            CTA cta2 = (link == null || StringsKt.T(link) || (text = cta.getText()) == null || StringsKt.T(text) || StringsKt.T(cta.getType())) ? null : cta;
            if (cta2 == null || (container_padding = exploreMoreCard.getContainer_padding()) == null || (container_corner_radius = exploreMoreCard.getContainer_corner_radius()) == null || (border_style = exploreMoreCard.getBorder_style()) == null) {
                return null;
            }
            String preview_image = exploreMoreCard.getPreview_image();
            if (StringsKt.T(preview_image)) {
                preview_image = null;
            }
            if (preview_image == null) {
                return null;
            }
            String shadow_preview_image = exploreMoreCard.getShadow_preview_image();
            if (StringsKt.T(shadow_preview_image)) {
                shadow_preview_image = null;
            }
            if (shadow_preview_image != null && (width = image_size.getWidth()) != null) {
                Float fValueOf = Float.valueOf(width.getValue_());
                if (fValueOf.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    float fFloatValue = fValueOf.floatValue();
                    Dimension height = image_size.getHeight();
                    if (height != null) {
                        Float fValueOf2 = Float.valueOf(height.getValue_());
                        if (fValueOf2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fValueOf2 = null;
                        }
                        if (fValueOf2 != null) {
                            float fFloatValue2 = fValueOf2.floatValue();
                            String bg_colour = exploreMoreCard.getBg_colour();
                            if (StringsKt.T(bg_colour)) {
                                bg_colour = null;
                            }
                            if (bg_colour == null) {
                                return null;
                            }
                            in.swiggy.android.tejas.commons.listing.grid.model.Padding padding = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(container_padding.getLeft(), container_padding.getTop(), container_padding.getRight(), container_padding.getBottom());
                            in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(container_corner_radius.getTop_left(), container_corner_radius.getTop_right(), container_corner_radius.getBottom_left(), container_corner_radius.getBottom_right());
                            String color = border_style.getColor();
                            if (StringsKt.T(color)) {
                                color = null;
                            }
                            if (color == null) {
                                return null;
                            }
                            Float fValueOf3 = Float.valueOf(border_style.getHeight());
                            if (fValueOf3.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                fValueOf3 = null;
                            }
                            if (fValueOf3 != null) {
                                float fFloatValue3 = fValueOf3.floatValue();
                                Float fValueOf4 = Float.valueOf(border_style.getOpacity());
                                if (fValueOf4.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    fValueOf4 = null;
                                }
                                if (fValueOf4 != null) {
                                    float fFloatValue4 = fValueOf4.floatValue();
                                    Float fValueOf5 = Float.valueOf(border_style.getRadius());
                                    if (fValueOf5.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        fValueOf5 = null;
                                    }
                                    if (fValueOf5 != null) {
                                        return new DineoutRestaurantExploreMoreCardData(preview_image, shadow_preview_image, fFloatValue, fFloatValue2, cta2, bg_colour, padding, cornerRadius, new DineoutRestaurantExploreMoreCardData.BorderStyle(color, fFloatValue3, fFloatValue4, fValueOf5.floatValue()));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
