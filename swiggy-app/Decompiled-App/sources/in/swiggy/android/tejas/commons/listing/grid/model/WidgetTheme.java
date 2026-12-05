package in.swiggy.android.tejas.commons.listing.grid.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "", "defaultMode", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;", "darkMode", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;)V", "getDefaultMode", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;", "getDarkMode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class WidgetTheme {
    private final ThemeInfo darkMode;

    @NotNull
    private final ThemeInfo defaultMode;

    public WidgetTheme(@NotNull ThemeInfo themeInfo, ThemeInfo themeInfo2) {
        themeInfo.getClass();
        this.defaultMode = themeInfo;
        this.darkMode = themeInfo2;
    }

    public static /* synthetic */ WidgetTheme copy$default(WidgetTheme widgetTheme, ThemeInfo themeInfo, ThemeInfo themeInfo2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            themeInfo = widgetTheme.defaultMode;
        }
        if ((i2 & 2) != 0) {
            themeInfo2 = widgetTheme.darkMode;
        }
        return widgetTheme.copy(themeInfo, themeInfo2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ThemeInfo getDefaultMode() {
        return this.defaultMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThemeInfo getDarkMode() {
        return this.darkMode;
    }

    @NotNull
    public final WidgetTheme copy(@NotNull ThemeInfo defaultMode, ThemeInfo darkMode) {
        defaultMode.getClass();
        return new WidgetTheme(defaultMode, darkMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetTheme)) {
            return false;
        }
        WidgetTheme widgetTheme = (WidgetTheme) other;
        return Intrinsics.e(this.defaultMode, widgetTheme.defaultMode) && Intrinsics.e(this.darkMode, widgetTheme.darkMode);
    }

    public final ThemeInfo getDarkMode() {
        return this.darkMode;
    }

    @NotNull
    public final ThemeInfo getDefaultMode() {
        return this.defaultMode;
    }

    public int hashCode() {
        int iHashCode = this.defaultMode.hashCode() * 31;
        ThemeInfo themeInfo = this.darkMode;
        return iHashCode + (themeInfo == null ? 0 : themeInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "WidgetTheme(defaultMode=" + this.defaultMode + ", darkMode=" + this.darkMode + ")";
    }
}
