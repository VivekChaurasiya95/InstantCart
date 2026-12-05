package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridThemeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "<init>", "()V", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "themeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "getThemeType", "(Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;)Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;)Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridThemeTransformer implements c {
    private final ThemeType getThemeType(Layout.Theme.ThemeInfo.ThemeType themeType) {
        if (Intrinsics.e(themeType, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE) || (themeType instanceof Layout.Theme.ThemeInfo.ThemeType.Unrecognized) || Intrinsics.e(themeType, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            return ThemeType.THEME_TYPE_LIGHT;
        }
        if (Intrinsics.e(themeType, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
            return ThemeType.THEME_TYPE_DARK;
        }
        p.j();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public WidgetTheme transform(@NotNull Layout.Theme t) {
        Layout.Theme.ThemeInfo default_mode;
        t.getClass();
        ThemeInfo themeInfo = 0;
        themeInfo = 0;
        if (Intrinsics.e(t, new Layout.Theme(themeInfo, null, null, 7, null)) || t.getDefault_mode() == null || (default_mode = t.getDefault_mode()) == null) {
            return null;
        }
        ThemeInfo themeInfo2 = new ThemeInfo(default_mode.getBackground_colour(), getThemeType(default_mode.getTheme()));
        Layout.Theme.ThemeInfo dark_mode = t.getDark_mode();
        if (dark_mode != null && !StringsKt.T(dark_mode.getBackground_colour())) {
            themeInfo = new ThemeInfo(dark_mode.getBackground_colour(), getThemeType(dark_mode.getTheme()));
        }
        return new WidgetTheme(themeInfo2, themeInfo);
    }
}
