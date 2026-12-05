package in.swiggy.android.mxn.gifting.utils;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.core.impl.utils.executor.i;
import com.facebook.appevents.j;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BrandLabelPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.rating.b;
import in.swiggy.dls.componentkit.menuitem.rating.d;
import in.swiggy.dls.componentkit.menuitem.rating.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.text.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static e a(String str, float f2, k kVar) {
        TextColor textColor = TextColor.COLOR_POSITIVE;
        return new e(f2, str, textColor, textColor, TextColor.TEXT_COLOR_LOW_EMPHASIS, new b(a0.j(kVar.b(f.rating_bg_default), kVar.b(f.rating_bg_default)), GradientDrawable.Orientation.LEFT_RIGHT), Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_star), null, null, AppTypeRatingConfig.Swiggy.getMenuItemRatingConfig(), null, 6914);
    }

    public static e b(Variation variation, k kVar, boolean z) {
        InstamartProductRating instamartProductRating;
        List<String> listJ;
        GradientDrawable.Orientation gradientDirection;
        Float fG;
        Float fG2;
        kVar.getClass();
        strD = null;
        String strD = null;
        if (variation == null || (instamartProductRating = variation.getInstamartProductRating()) == null) {
            return null;
        }
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            String itemRating = instamartProductRating.getItemRating();
            if (itemRating != null && (fG2 = w.g(itemRating)) != null) {
                fFloatValue = fG2.floatValue();
            }
            String itemRatingCount = instamartProductRating.getItemRatingCount();
            if (itemRatingCount != null && itemRatingCount.length() > 0) {
                strD = kVar.d(d0.string_with_peranthisis, instamartProductRating.getItemRatingCount());
            }
            return a(strD, fFloatValue, kVar);
        }
        String itemRating2 = instamartProductRating.getItemRating();
        if (itemRating2 != null && (fG = w.g(itemRating2)) != null) {
            fFloatValue = fG.floatValue();
        }
        float f2 = fFloatValue;
        String itemRatingCount2 = instamartProductRating.getItemRatingCount();
        String strD2 = (itemRatingCount2 == null || itemRatingCount2.length() <= 0) ? null : kVar.d(d0.string_with_peranthisis, instamartProductRating.getItemRatingCount());
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(instamartProductRating.getRatingIconColor(), "color_positive");
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(instamartProductRating.getItemRatingColor(), "text_color_high_emphasis");
        TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(instamartProductRating.getRatingCountColor(), "text_color_low_emphasis");
        BackgroundGradient gradient = instamartProductRating.getGradient();
        if (gradient == null || (listJ = gradient.getColors()) == null) {
            listJ = a0.j(String.valueOf(instamartProductRating.getRatingIconColor()), kVar.b(f.white100));
        }
        BackgroundGradient gradient2 = instamartProductRating.getGradient();
        if (gradient2 == null || (gradientDirection = gradient2.getGradientDirection()) == null) {
            gradientDirection = GradientDrawable.Orientation.LEFT_RIGHT;
        }
        b bVar = new b(listJ, gradientDirection);
        int i2 = in.swiggy.dls.componentkit.f.dls_ck_star;
        d menuItemRatingConfig = AppTypeRatingConfig.Swiggy.getMenuItemRatingConfig();
        String ratingFontName = instamartProductRating.getRatingFontName();
        TextStyleV2 textStyleV2L0 = ratingFontName != null ? i.l0(in.swiggy.android.instamart_widgets.di.b.b0(LabelFont.valueOf(ratingFontName), null)) : null;
        String ratingCountFontName = instamartProductRating.getRatingCountFontName();
        return new e(f2, strD2, textColorC, textColorC2, textColorC3, bVar, Integer.valueOf(i2), textStyleV2L0, ratingCountFontName != null ? i.l0(in.swiggy.android.instamart_widgets.di.b.b0(LabelFont.valueOf(ratingCountFontName), null)) : null, menuItemRatingConfig, null, 6146);
    }

    public static e c(MenuItem menuItem, k kVar, int i2, Restaurant restaurant, int i3) {
        String strD;
        GradientDrawable.Orientation gradientDirection;
        LabelFont ratingFontName;
        DlsFontV2 dlsFontV2B0;
        LabelFont ratingCountFontName;
        DlsFontV2 dlsFontV2B1;
        in.swiggy.dls.componentkit.menuitem.rating.a aVar;
        LinearGradientWithOrientation bgGradient;
        List colors;
        LinearGradientWithOrientation strokeGradient;
        List colors2;
        AppTypeRatingConfig appTypeRatingConfig = AppTypeRatingConfig.Swiggy;
        boolean z = (i3 & 16) == 0;
        kVar.getClass();
        appTypeRatingConfig.getClass();
        String str = menuItem.rating;
        Float fG = str != null ? w.g(str) : null;
        if (fG == null) {
            return null;
        }
        float fFloatValue = fG.floatValue();
        String str2 = restaurant != null ? restaurant.mTotalRatingsString : null;
        if (str2 == null || str2.length() == 0) {
            String str3 = menuItem.ratingCountV2;
            strD = (str3 == null || str3.length() == 0) ? null : kVar.d(i2, menuItem.ratingCountV2);
            if (strD == null) {
                strD = "";
            }
        } else {
            strD = kVar.d(i2, restaurant != null ? restaurant.mTotalRatingsString : null);
        }
        String str4 = strD;
        if (z) {
            return a(str4, j.R(fFloatValue, restaurant != null ? restaurant.averageRating : null), kVar);
        }
        float fR = j.R(fFloatValue, restaurant != null ? restaurant.averageRating : null);
        RatingsPresentationConfig ratingsPresentationConfig = restaurant != null ? restaurant.ratingPresentationConfig : null;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig != null ? ratingsPresentationConfig.getRatingIconColor() : null, "color_positive");
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c("color_positive", "text_color_high_emphasis");
        RatingsPresentationConfig ratingsPresentationConfig2 = restaurant != null ? restaurant.ratingPresentationConfig : null;
        TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig2 != null ? ratingsPresentationConfig2.getRatingCountTextColor() : null, "text_color_high_emphasis");
        RatingsPresentationConfig ratingsPresentationConfig3 = restaurant != null ? restaurant.ratingPresentationConfig : null;
        LinearGradientWithOrientation bgGradient2 = ratingsPresentationConfig3 != null ? ratingsPresentationConfig3.getBgGradient() : null;
        List colors3 = bgGradient2 != null ? bgGradient2.getColors() : null;
        if (colors3 == null) {
            colors3 = EmptyList.f87280a;
        }
        if (bgGradient2 == null || (gradientDirection = bgGradient2.getGradientDirection()) == null) {
            gradientDirection = GradientDrawable.Orientation.LEFT_RIGHT;
        }
        b bVar = new b(colors3, gradientDirection);
        Integer ratingIcon = appTypeRatingConfig.getRatingIcon();
        RatingsPresentationConfig ratingsPresentationConfig4 = restaurant != null ? restaurant.ratingPresentationConfig : null;
        TextStyleV2 textStyleV2L0 = (appTypeRatingConfig.getUseLocalRatingFont() || ratingsPresentationConfig4 == null || (ratingFontName = ratingsPresentationConfig4.getRatingFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(ratingFontName, null)) == null) ? null : i.l0(dlsFontV2B0);
        RatingsPresentationConfig ratingsPresentationConfig5 = restaurant != null ? restaurant.ratingPresentationConfig : null;
        TextStyleV2 textStyleV2L1 = (appTypeRatingConfig.getUseLocalRatingCountFont() || ratingsPresentationConfig5 == null || (ratingCountFontName = ratingsPresentationConfig5.getRatingCountFontName()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(ratingCountFontName, null)) == null) ? null : i.l0(dlsFontV2B1);
        d menuItemRatingConfig = appTypeRatingConfig.getMenuItemRatingConfig();
        if ((restaurant != null ? restaurant.ratingPresentationConfig : null) == null) {
            aVar = null;
        } else {
            BrandLabelPresentationConfig brandLabelPresentationConfig = restaurant.ratingPresentationConfig.getBrandLabelPresentationConfig();
            aVar = new in.swiggy.dls.componentkit.menuitem.rating.a(brandLabelPresentationConfig != null ? brandLabelPresentationConfig.getTextColor() : null, brandLabelPresentationConfig != null ? brandLabelPresentationConfig.getBrandLabelText() : null, (brandLabelPresentationConfig == null || (strokeGradient = brandLabelPresentationConfig.getStrokeGradient()) == null || (colors2 = strokeGradient.getColors()) == null) ? new ArrayList() : new ArrayList(colors2), (brandLabelPresentationConfig == null || (bgGradient = brandLabelPresentationConfig.getBgGradient()) == null || (colors = bgGradient.getColors()) == null) ? new ArrayList() : new ArrayList(colors));
        }
        return new e(fR, str4, textColorC, textColorC2, textColorC3, bVar, ratingIcon, textStyleV2L0, textStyleV2L1, menuItemRatingConfig, aVar, 4098);
    }

    public static in.swiggy.dls.im.componentkit.items.productRating.b d(e eVar) {
        Integer num;
        float f2 = eVar.f81141a;
        float f3 = eVar.b;
        String str = eVar.f81142c;
        TextColor textColor = eVar.f81143d;
        TextColor textColor2 = eVar.f81144e;
        TextColor textColor3 = eVar.f81145f;
        b bVar = eVar.f81146g;
        in.swiggy.dls.im.componentkit.items.productRating.a aVar = bVar != null ? new in.swiggy.dls.im.componentkit.items.productRating.a(bVar.f81133a, bVar.b) : null;
        Integer num2 = eVar.f81147h;
        TextStyleV2 textStyleV2 = eVar.f81148i;
        TextStyleV2 textStyleV3 = eVar.f81149j;
        d dVar = eVar.f81150k;
        return new in.swiggy.dls.im.componentkit.items.productRating.b(f2, f3, str, textColor, textColor2, textColor3, aVar, num2, textStyleV2, textStyleV3, dVar != null ? dVar.f81137a : null, dVar != null ? dVar.b : null, (dVar == null || (num = dVar.f81138c) == null) ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp : num.intValue(), true);
    }
}
