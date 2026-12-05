package in.swiggy.android.menucommons.utils;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.core.impl.utils.executor.i;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.dls.componentkit.menuitem.rating.e;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.w;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static e a(MenuItem menuItem, k kVar, int i2, AppTypeRatingConfig appTypeRatingConfig) {
        GradientDrawable.Orientation gradientDirection;
        LabelFont ratingFontName;
        DlsFontV2 dlsFontV2B0;
        LabelFont ratingCountFontName;
        DlsFontV2 dlsFontV2B1;
        Float fG;
        menuItem.getClass();
        kVar.getClass();
        appTypeRatingConfig.getClass();
        RatingsPresentationConfig ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
        TextStyleV2 textStyleV2L0 = null;
        LinearGradientWithOrientation bgGradient = ratingsPresentationConfig != null ? ratingsPresentationConfig.getBgGradient() : null;
        if (ratingsPresentationConfig == null) {
            return null;
        }
        String str = menuItem.rating;
        float fFloatValue = (str == null || (fG = w.g(str)) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fG.floatValue();
        String str2 = menuItem.ratingCountV2;
        String strD = (str2 == null || str2.length() == 0) ? null : kVar.d(i2, menuItem.ratingCountV2);
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig.getRatingIconColor(), "color_positive");
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig.getRatingTextColor(), "text_color_high_emphasis");
        TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingsPresentationConfig.getRatingCountTextColor(), "text_color_high_emphasis");
        List colors = bgGradient != null ? bgGradient.getColors() : null;
        if (colors == null) {
            colors = EmptyList.f87280a;
        }
        if (bgGradient == null || (gradientDirection = bgGradient.getGradientDirection()) == null) {
            gradientDirection = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        in.swiggy.dls.componentkit.menuitem.rating.b bVar = new in.swiggy.dls.componentkit.menuitem.rating.b(colors, gradientDirection);
        Integer ratingIcon = appTypeRatingConfig.getRatingIcon();
        TextStyleV2 textStyleV2L1 = (appTypeRatingConfig.getUseLocalRatingFont() || (ratingFontName = ratingsPresentationConfig.getRatingFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(ratingFontName, null)) == null) ? null : i.l0(dlsFontV2B0);
        if (!appTypeRatingConfig.getUseLocalRatingCountFont() && (ratingCountFontName = ratingsPresentationConfig.getRatingCountFontName()) != null && (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(ratingCountFontName, null)) != null) {
            textStyleV2L0 = i.l0(dlsFontV2B1);
        }
        return new e(fFloatValue, strD, textColorC, textColorC2, textColorC3, bVar, ratingIcon, textStyleV2L1, textStyleV2L0, appTypeRatingConfig.getMenuItemRatingConfig(), null, 6146);
    }
}
