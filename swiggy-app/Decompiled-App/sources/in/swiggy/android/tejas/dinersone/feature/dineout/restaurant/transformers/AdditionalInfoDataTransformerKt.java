package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.DisplayType;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"getDisplayType", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/DisplayType;", "type", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "getTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;", CollectionLinkProcessor.THEME, "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getThemeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "themeType", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "tejas"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdditionalInfoDataTransformerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayType getDisplayType(AdditionalInfo.AdditionalInfoDetails.DisplayType displayType) {
        if (Intrinsics.e(displayType, AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT.INSTANCE)) {
            return DisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT;
        }
        if (Intrinsics.e(displayType, AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_MX2.INSTANCE)) {
            return DisplayType.DISPLAY_TYPE_MX2;
        }
        if (Intrinsics.e(displayType, AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            return DisplayType.DISPLAY_TYPE_INVALID;
        }
        if (displayType instanceof AdditionalInfo.AdditionalInfoDetails.DisplayType.Unrecognized) {
            return DisplayType.DISPLAY_TYPE_INVALID;
        }
        p.j();
        return null;
    }

    public static final ThemeInfo getTheme(Layout.Theme theme) {
        Layout.Theme.ThemeInfo default_mode;
        Layout.Theme.ThemeInfo default_mode2;
        String background_colour = null;
        ThemeType themeType = getThemeType((theme == null || (default_mode2 = theme.getDefault_mode()) == null) ? null : default_mode2.getTheme());
        if (theme != null && (default_mode = theme.getDefault_mode()) != null) {
            background_colour = default_mode.getBackground_colour();
        }
        if (background_colour == null) {
            background_colour = "";
        }
        return new ThemeInfo(background_colour, themeType);
    }

    @NotNull
    public static final ThemeType getThemeType(Layout.Theme.ThemeInfo.ThemeType themeType) {
        if (Intrinsics.e(themeType, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE) || Intrinsics.e(themeType, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            return ThemeType.THEME_TYPE_LIGHT;
        }
        return Intrinsics.e(themeType, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE) ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
    }
}
