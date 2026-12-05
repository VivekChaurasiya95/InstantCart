package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J]\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/SectionIntro;", "", "imageId", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "padding", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "dimension", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "backgroundImageId", "imageSize", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "getImageId", "()Ljava/lang/String;", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getPadding", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "getDimension", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getBackgroundImageId", "getImageSize", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SectionIntro {
    private final String backgroundImageId;
    private final ItemStyle dimension;
    private final String imageId;
    private final ItemStyle imageSize;
    private final PaddingInfo padding;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;

    public /* synthetic */ SectionIntro(String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, PaddingInfo paddingInfo, ItemStyle itemStyle, String str2, ItemStyle itemStyle2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textInfoV2, textInfoV3, paddingInfo, (i2 & 16) != 0 ? null : itemStyle, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : itemStyle2);
    }

    public static /* synthetic */ SectionIntro copy$default(SectionIntro sectionIntro, String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, PaddingInfo paddingInfo, ItemStyle itemStyle, String str2, ItemStyle itemStyle2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sectionIntro.imageId;
        }
        if ((i2 & 2) != 0) {
            textInfoV2 = sectionIntro.text;
        }
        if ((i2 & 4) != 0) {
            textInfoV3 = sectionIntro.subText;
        }
        if ((i2 & 8) != 0) {
            paddingInfo = sectionIntro.padding;
        }
        if ((i2 & 16) != 0) {
            itemStyle = sectionIntro.dimension;
        }
        if ((i2 & 32) != 0) {
            str2 = sectionIntro.backgroundImageId;
        }
        if ((i2 & 64) != 0) {
            itemStyle2 = sectionIntro.imageSize;
        }
        String str3 = str2;
        ItemStyle itemStyle3 = itemStyle2;
        ItemStyle itemStyle4 = itemStyle;
        TextInfoV2 textInfoV4 = textInfoV3;
        return sectionIntro.copy(str, textInfoV2, textInfoV4, paddingInfo, itemStyle4, str3, itemStyle3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PaddingInfo getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ItemStyle getDimension() {
        return this.dimension;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ItemStyle getImageSize() {
        return this.imageSize;
    }

    @NotNull
    public final SectionIntro copy(String imageId, TextInfoV2 text, TextInfoV2 subText, PaddingInfo padding, ItemStyle dimension, String backgroundImageId, ItemStyle imageSize) {
        return new SectionIntro(imageId, text, subText, padding, dimension, backgroundImageId, imageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionIntro)) {
            return false;
        }
        SectionIntro sectionIntro = (SectionIntro) other;
        return Intrinsics.e(this.imageId, sectionIntro.imageId) && Intrinsics.e(this.text, sectionIntro.text) && Intrinsics.e(this.subText, sectionIntro.subText) && Intrinsics.e(this.padding, sectionIntro.padding) && Intrinsics.e(this.dimension, sectionIntro.dimension) && Intrinsics.e(this.backgroundImageId, sectionIntro.backgroundImageId) && Intrinsics.e(this.imageSize, sectionIntro.imageSize);
    }

    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    public final ItemStyle getDimension() {
        return this.dimension;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final ItemStyle getImageSize() {
        return this.imageSize;
    }

    public final PaddingInfo getPadding() {
        return this.padding;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.subText;
        int iHashCode3 = (iHashCode2 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        PaddingInfo paddingInfo = this.padding;
        int iHashCode4 = (iHashCode3 + (paddingInfo == null ? 0 : paddingInfo.hashCode())) * 31;
        ItemStyle itemStyle = this.dimension;
        int iHashCode5 = (iHashCode4 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        String str2 = this.backgroundImageId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ItemStyle itemStyle2 = this.imageSize;
        return iHashCode6 + (itemStyle2 != null ? itemStyle2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SectionIntro(imageId=" + this.imageId + ", text=" + this.text + ", subText=" + this.subText + ", padding=" + this.padding + ", dimension=" + this.dimension + ", backgroundImageId=" + this.backgroundImageId + ", imageSize=" + this.imageSize + ")";
    }

    public SectionIntro(String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, PaddingInfo paddingInfo, ItemStyle itemStyle, String str2, ItemStyle itemStyle2) {
        this.imageId = str;
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.padding = paddingInfo;
        this.dimension = itemStyle;
        this.backgroundImageId = str2;
        this.imageSize = itemStyle2;
    }
}
