package in.swiggy.android.tejas.commons.listing.grid.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;", "", "backgroundColor", "", "themeMode", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeMode;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeMode;)V", "getBackgroundColor", "()Ljava/lang/String;", "getThemeMode", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeMode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class VariantTheme {
    private final String backgroundColor;

    @NotNull
    private final ThemeMode themeMode;

    public /* synthetic */ VariantTheme(String str, ThemeMode themeMode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? ThemeMode.THEME_MODE_INVALID : themeMode);
    }

    public static /* synthetic */ VariantTheme copy$default(VariantTheme variantTheme, String str, ThemeMode themeMode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = variantTheme.backgroundColor;
        }
        if ((i2 & 2) != 0) {
            themeMode = variantTheme.themeMode;
        }
        return variantTheme.copy(str, themeMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThemeMode getThemeMode() {
        return this.themeMode;
    }

    @NotNull
    public final VariantTheme copy(String backgroundColor, @NotNull ThemeMode themeMode) {
        themeMode.getClass();
        return new VariantTheme(backgroundColor, themeMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariantTheme)) {
            return false;
        }
        VariantTheme variantTheme = (VariantTheme) other;
        return Intrinsics.e(this.backgroundColor, variantTheme.backgroundColor) && this.themeMode == variantTheme.themeMode;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final ThemeMode getThemeMode() {
        return this.themeMode;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        return this.themeMode.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "VariantTheme(backgroundColor=" + this.backgroundColor + ", themeMode=" + this.themeMode + ")";
    }

    public VariantTheme(String str, @NotNull ThemeMode themeMode) {
        themeMode.getClass();
        this.backgroundColor = str;
        this.themeMode = themeMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VariantTheme() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
