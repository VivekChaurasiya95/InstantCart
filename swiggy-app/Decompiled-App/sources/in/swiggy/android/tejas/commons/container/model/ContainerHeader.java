package in.swiggy.android.tejas.commons.container.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/container/model/ContainerHeader;", "", EntityTileTextContainer.TITLE, "", "subtitle", "titleStyle", "Lin/swiggy/android/tejas/commons/container/model/ContainerTextStyle;", "subtitleStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/container/model/ContainerTextStyle;Lin/swiggy/android/tejas/commons/container/model/ContainerTextStyle;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getTitleStyle", "()Lin/swiggy/android/tejas/commons/container/model/ContainerTextStyle;", "getSubtitleStyle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerHeader {

    @NotNull
    private final String subtitle;

    @NotNull
    private final ContainerTextStyle subtitleStyle;

    @NotNull
    private final String title;

    @NotNull
    private final ContainerTextStyle titleStyle;

    public ContainerHeader(@NotNull String str, @NotNull String str2, @NotNull ContainerTextStyle containerTextStyle, @NotNull ContainerTextStyle containerTextStyle2) {
        str.getClass();
        str2.getClass();
        containerTextStyle.getClass();
        containerTextStyle2.getClass();
        this.title = str;
        this.subtitle = str2;
        this.titleStyle = containerTextStyle;
        this.subtitleStyle = containerTextStyle2;
    }

    public static /* synthetic */ ContainerHeader copy$default(ContainerHeader containerHeader, String str, String str2, ContainerTextStyle containerTextStyle, ContainerTextStyle containerTextStyle2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerHeader.title;
        }
        if ((i2 & 2) != 0) {
            str2 = containerHeader.subtitle;
        }
        if ((i2 & 4) != 0) {
            containerTextStyle = containerHeader.titleStyle;
        }
        if ((i2 & 8) != 0) {
            containerTextStyle2 = containerHeader.subtitleStyle;
        }
        return containerHeader.copy(str, str2, containerTextStyle, containerTextStyle2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerTextStyle getTitleStyle() {
        return this.titleStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerTextStyle getSubtitleStyle() {
        return this.subtitleStyle;
    }

    @NotNull
    public final ContainerHeader copy(@NotNull String title, @NotNull String subtitle, @NotNull ContainerTextStyle titleStyle, @NotNull ContainerTextStyle subtitleStyle) {
        title.getClass();
        subtitle.getClass();
        titleStyle.getClass();
        subtitleStyle.getClass();
        return new ContainerHeader(title, subtitle, titleStyle, subtitleStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerHeader)) {
            return false;
        }
        ContainerHeader containerHeader = (ContainerHeader) other;
        return Intrinsics.e(this.title, containerHeader.title) && Intrinsics.e(this.subtitle, containerHeader.subtitle) && Intrinsics.e(this.titleStyle, containerHeader.titleStyle) && Intrinsics.e(this.subtitleStyle, containerHeader.subtitleStyle);
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final ContainerTextStyle getSubtitleStyle() {
        return this.subtitleStyle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ContainerTextStyle getTitleStyle() {
        return this.titleStyle;
    }

    public int hashCode() {
        return this.subtitleStyle.hashCode() + ((this.titleStyle.hashCode() + w.b(this.title.hashCode() * 31, 31, this.subtitle)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        ContainerTextStyle containerTextStyle = this.titleStyle;
        ContainerTextStyle containerTextStyle2 = this.subtitleStyle;
        StringBuilder sbW = w.w("ContainerHeader(title=", str, ", subtitle=", str2, ", titleStyle=");
        sbW.append(containerTextStyle);
        sbW.append(", subtitleStyle=");
        sbW.append(containerTextStyle2);
        sbW.append(")");
        return sbW.toString();
    }
}
