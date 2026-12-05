package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderIconConfig;", "", "headingPrefixIcon", "", "headingSuffixIcon", "subHeadingPrefixIcon", "subHeadingSuffixIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeadingPrefixIcon", "()Ljava/lang/String;", "getHeadingSuffixIcon", "getSubHeadingPrefixIcon", "getSubHeadingSuffixIcon", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderIconConfig {

    @NotNull
    private final String headingPrefixIcon;

    @NotNull
    private final String headingSuffixIcon;

    @NotNull
    private final String subHeadingPrefixIcon;

    @NotNull
    private final String subHeadingSuffixIcon;

    public HeaderIconConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.headingPrefixIcon = str;
        this.headingSuffixIcon = str2;
        this.subHeadingPrefixIcon = str3;
        this.subHeadingSuffixIcon = str4;
    }

    public static /* synthetic */ HeaderIconConfig copy$default(HeaderIconConfig headerIconConfig, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = headerIconConfig.headingPrefixIcon;
        }
        if ((i2 & 2) != 0) {
            str2 = headerIconConfig.headingSuffixIcon;
        }
        if ((i2 & 4) != 0) {
            str3 = headerIconConfig.subHeadingPrefixIcon;
        }
        if ((i2 & 8) != 0) {
            str4 = headerIconConfig.subHeadingSuffixIcon;
        }
        return headerIconConfig.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeadingPrefixIcon() {
        return this.headingPrefixIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeadingSuffixIcon() {
        return this.headingSuffixIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubHeadingPrefixIcon() {
        return this.subHeadingPrefixIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubHeadingSuffixIcon() {
        return this.subHeadingSuffixIcon;
    }

    @NotNull
    public final HeaderIconConfig copy(@NotNull String headingPrefixIcon, @NotNull String headingSuffixIcon, @NotNull String subHeadingPrefixIcon, @NotNull String subHeadingSuffixIcon) {
        headingPrefixIcon.getClass();
        headingSuffixIcon.getClass();
        subHeadingPrefixIcon.getClass();
        subHeadingSuffixIcon.getClass();
        return new HeaderIconConfig(headingPrefixIcon, headingSuffixIcon, subHeadingPrefixIcon, subHeadingSuffixIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderIconConfig)) {
            return false;
        }
        HeaderIconConfig headerIconConfig = (HeaderIconConfig) other;
        return Intrinsics.e(this.headingPrefixIcon, headerIconConfig.headingPrefixIcon) && Intrinsics.e(this.headingSuffixIcon, headerIconConfig.headingSuffixIcon) && Intrinsics.e(this.subHeadingPrefixIcon, headerIconConfig.subHeadingPrefixIcon) && Intrinsics.e(this.subHeadingSuffixIcon, headerIconConfig.subHeadingSuffixIcon);
    }

    @NotNull
    public final String getHeadingPrefixIcon() {
        return this.headingPrefixIcon;
    }

    @NotNull
    public final String getHeadingSuffixIcon() {
        return this.headingSuffixIcon;
    }

    @NotNull
    public final String getSubHeadingPrefixIcon() {
        return this.subHeadingPrefixIcon;
    }

    @NotNull
    public final String getSubHeadingSuffixIcon() {
        return this.subHeadingSuffixIcon;
    }

    public int hashCode() {
        return this.subHeadingSuffixIcon.hashCode() + w.b(w.b(this.headingPrefixIcon.hashCode() * 31, 31, this.headingSuffixIcon), 31, this.subHeadingPrefixIcon);
    }

    @NotNull
    public String toString() {
        String str = this.headingPrefixIcon;
        String str2 = this.headingSuffixIcon;
        return l.w(w.w("HeaderIconConfig(headingPrefixIcon=", str, ", headingSuffixIcon=", str2, ", subHeadingPrefixIcon="), this.subHeadingPrefixIcon, ", subHeadingSuffixIcon=", this.subHeadingSuffixIcon, ")");
    }
}
