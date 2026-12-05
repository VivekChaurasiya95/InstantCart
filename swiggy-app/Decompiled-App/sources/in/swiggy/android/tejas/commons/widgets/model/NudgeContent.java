package in.swiggy.android.tejas.commons.widgets.model;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/widgets/model/NudgeContent;", "", "info", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subInfo", "infoIcon", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "subInfoIcon", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "textIconSeparator", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;ZLin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getInfo", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubInfo", "getInfoIcon", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getSubInfoIcon", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getTextIconSeparator", "()Z", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeContent {
    private final ContainerStyleV2 containerStyle;
    private final TextInfoV2 description;
    private final TextInfoV2 info;
    private final Media infoIcon;
    private final TextInfoV2 subInfo;
    private final Media subInfoIcon;
    private final boolean textIconSeparator;

    public NudgeContent(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, Media media2, ContainerStyleV2 containerStyleV2, boolean z, TextInfoV2 textInfoV4) {
        this.info = textInfoV2;
        this.subInfo = textInfoV3;
        this.infoIcon = media;
        this.subInfoIcon = media2;
        this.containerStyle = containerStyleV2;
        this.textIconSeparator = z;
        this.description = textInfoV4;
    }

    public static /* synthetic */ NudgeContent copy$default(NudgeContent nudgeContent, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, Media media2, ContainerStyleV2 containerStyleV2, boolean z, TextInfoV2 textInfoV4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = nudgeContent.info;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = nudgeContent.subInfo;
        }
        if ((i2 & 4) != 0) {
            media = nudgeContent.infoIcon;
        }
        if ((i2 & 8) != 0) {
            media2 = nudgeContent.subInfoIcon;
        }
        if ((i2 & 16) != 0) {
            containerStyleV2 = nudgeContent.containerStyle;
        }
        if ((i2 & 32) != 0) {
            z = nudgeContent.textIconSeparator;
        }
        if ((i2 & 64) != 0) {
            textInfoV4 = nudgeContent.description;
        }
        boolean z2 = z;
        TextInfoV2 textInfoV5 = textInfoV4;
        ContainerStyleV2 containerStyleV3 = containerStyleV2;
        Media media3 = media;
        return nudgeContent.copy(textInfoV2, textInfoV3, media3, media2, containerStyleV3, z2, textInfoV5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubInfo() {
        return this.subInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Media getInfoIcon() {
        return this.infoIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Media getSubInfoIcon() {
        return this.subInfoIcon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getTextIconSeparator() {
        return this.textIconSeparator;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    @NotNull
    public final NudgeContent copy(TextInfoV2 info, TextInfoV2 subInfo, Media infoIcon, Media subInfoIcon, ContainerStyleV2 containerStyle, boolean textIconSeparator, TextInfoV2 description) {
        return new NudgeContent(info, subInfo, infoIcon, subInfoIcon, containerStyle, textIconSeparator, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeContent)) {
            return false;
        }
        NudgeContent nudgeContent = (NudgeContent) other;
        return Intrinsics.e(this.info, nudgeContent.info) && Intrinsics.e(this.subInfo, nudgeContent.subInfo) && Intrinsics.e(this.infoIcon, nudgeContent.infoIcon) && Intrinsics.e(this.subInfoIcon, nudgeContent.subInfoIcon) && Intrinsics.e(this.containerStyle, nudgeContent.containerStyle) && this.textIconSeparator == nudgeContent.textIconSeparator && Intrinsics.e(this.description, nudgeContent.description);
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final TextInfoV2 getInfo() {
        return this.info;
    }

    public final Media getInfoIcon() {
        return this.infoIcon;
    }

    public final TextInfoV2 getSubInfo() {
        return this.subInfo;
    }

    public final Media getSubInfoIcon() {
        return this.subInfoIcon;
    }

    public final boolean getTextIconSeparator() {
        return this.textIconSeparator;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.info;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.subInfo;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        Media media = this.infoIcon;
        int iHashCode3 = (iHashCode2 + (media == null ? 0 : media.hashCode())) * 31;
        Media media2 = this.subInfoIcon;
        int iHashCode4 = (iHashCode3 + (media2 == null ? 0 : media2.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iC = w.c((iHashCode4 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31, 31, this.textIconSeparator);
        TextInfoV2 textInfoV4 = this.description;
        return iC + (textInfoV4 != null ? textInfoV4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NudgeContent(info=" + this.info + ", subInfo=" + this.subInfo + ", infoIcon=" + this.infoIcon + ", subInfoIcon=" + this.subInfoIcon + ", containerStyle=" + this.containerStyle + ", textIconSeparator=" + this.textIconSeparator + ", description=" + this.description + ")";
    }
}
