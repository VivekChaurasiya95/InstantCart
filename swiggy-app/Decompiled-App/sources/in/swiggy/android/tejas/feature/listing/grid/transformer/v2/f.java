package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ThemeType themeType = (ThemeType) obj;
        themeType.getClass();
        if (Intrinsics.e(themeType, ThemeType.THEME_TYPE_ACTIVE.INSTANCE)) {
            return ClusterThemeType.THEME_TYPE_ACTIVE;
        }
        return Intrinsics.e(themeType, ThemeType.THEME_TYPE_INACTIVE.INSTANCE) ? ClusterThemeType.THEME_TYPE_INACTIVE : ClusterThemeType.THEME_TYPE_INVALID;
    }
}
