package in.swiggy.android.tejas.commons.listing.grid.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;", "", "backgroundColor", "", "themeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;)V", "getBackgroundColor", "()Ljava/lang/String;", "getThemeType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ThemeInfo {
    private final String backgroundColor;

    @NotNull
    private final ThemeType themeType;

    public ThemeInfo(String str, @NotNull ThemeType themeType) {
        themeType.getClass();
        this.backgroundColor = str;
        this.themeType = themeType;
    }

    public static /* synthetic */ ThemeInfo copy$default(ThemeInfo themeInfo, String str, ThemeType themeType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = themeInfo.backgroundColor;
        }
        if ((i2 & 2) != 0) {
            themeType = themeInfo.themeType;
        }
        return themeInfo.copy(str, themeType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThemeType getThemeType() {
        return this.themeType;
    }

    @NotNull
    public final ThemeInfo copy(String backgroundColor, @NotNull ThemeType themeType) {
        themeType.getClass();
        return new ThemeInfo(backgroundColor, themeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeInfo)) {
            return false;
        }
        ThemeInfo themeInfo = (ThemeInfo) other;
        return Intrinsics.e(this.backgroundColor, themeInfo.backgroundColor) && this.themeType == themeInfo.themeType;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final ThemeType getThemeType() {
        return this.themeType;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        return this.themeType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "ThemeInfo(backgroundColor=" + this.backgroundColor + ", themeType=" + this.themeType + ")";
    }

    public /* synthetic */ ThemeInfo(String str, ThemeType themeType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, themeType);
    }
}
