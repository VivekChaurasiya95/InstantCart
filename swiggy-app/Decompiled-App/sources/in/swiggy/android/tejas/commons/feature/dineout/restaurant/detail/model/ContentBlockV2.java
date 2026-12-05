package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\fHÆ\u0003J\u009c\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020=HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!¨\u0006>"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "media", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "textContainer", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "textInfoList", "", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "subTextIcon", "textIconSeparator", "", "tooltip", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "contentInfoList", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Ljava/lang/Boolean;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;Ljava/util/List;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getMedia", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getTextContainer", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "getTextInfoList", "()Ljava/util/List;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getSubTextIcon", "getTextIconSeparator", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTooltip", "()Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "getContentInfoList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Ljava/lang/Boolean;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;Ljava/util/List;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContentBlockV2 {
    private final ContainerStyle containerStyle;
    private final List<ContentBlockV2> contentInfoList;
    private final CTA cta;
    private final Media media;
    private final TextInfoV2 subText;
    private final Media subTextIcon;
    private final TextInfoV2 text;
    private final ContainerStyleV2 textContainer;
    private final Boolean textIconSeparator;

    @NotNull
    private final List<TextInfoV2> textInfoList;
    private final DynamicTooltipV2Entity tooltip;

    public /* synthetic */ ContentBlockV2(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, ContainerStyleV2 containerStyleV2, ContainerStyle containerStyle, List list, CTA cta, Media media2, Boolean bool, DynamicTooltipV2Entity dynamicTooltipV2Entity, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoV2, textInfoV3, media, (i2 & 8) != 0 ? null : containerStyleV2, (i2 & 16) != 0 ? null : containerStyle, list, cta, (i2 & 128) != 0 ? null : media2, (i2 & 256) != 0 ? Boolean.FALSE : bool, (i2 & 512) != 0 ? null : dynamicTooltipV2Entity, (i2 & 1024) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentBlockV2 copy$default(ContentBlockV2 contentBlockV2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, ContainerStyleV2 containerStyleV2, ContainerStyle containerStyle, List list, CTA cta, Media media2, Boolean bool, DynamicTooltipV2Entity dynamicTooltipV2Entity, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = contentBlockV2.text;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = contentBlockV2.subText;
        }
        if ((i2 & 4) != 0) {
            media = contentBlockV2.media;
        }
        if ((i2 & 8) != 0) {
            containerStyleV2 = contentBlockV2.textContainer;
        }
        if ((i2 & 16) != 0) {
            containerStyle = contentBlockV2.containerStyle;
        }
        if ((i2 & 32) != 0) {
            list = contentBlockV2.textInfoList;
        }
        if ((i2 & 64) != 0) {
            cta = contentBlockV2.cta;
        }
        if ((i2 & 128) != 0) {
            media2 = contentBlockV2.subTextIcon;
        }
        if ((i2 & 256) != 0) {
            bool = contentBlockV2.textIconSeparator;
        }
        if ((i2 & 512) != 0) {
            dynamicTooltipV2Entity = contentBlockV2.tooltip;
        }
        if ((i2 & 1024) != 0) {
            list2 = contentBlockV2.contentInfoList;
        }
        DynamicTooltipV2Entity dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
        List list3 = list2;
        Media media3 = media2;
        Boolean bool2 = bool;
        List list4 = list;
        CTA cta2 = cta;
        ContainerStyle containerStyle2 = containerStyle;
        Media media4 = media;
        return contentBlockV2.copy(textInfoV2, textInfoV3, media4, containerStyleV2, containerStyle2, list4, cta2, media3, bool2, dynamicTooltipV2Entity2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DynamicTooltipV2Entity getTooltip() {
        return this.tooltip;
    }

    public final List<ContentBlockV2> component11() {
        return this.contentInfoList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerStyleV2 getTextContainer() {
        return this.textContainer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final List<TextInfoV2> component6() {
        return this.textInfoList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Media getSubTextIcon() {
        return this.subTextIcon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getTextIconSeparator() {
        return this.textIconSeparator;
    }

    @NotNull
    public final ContentBlockV2 copy(TextInfoV2 text, TextInfoV2 subText, Media media, ContainerStyleV2 textContainer, ContainerStyle containerStyle, @NotNull List<TextInfoV2> textInfoList, CTA cta, Media subTextIcon, Boolean textIconSeparator, DynamicTooltipV2Entity tooltip, List<ContentBlockV2> contentInfoList) {
        textInfoList.getClass();
        return new ContentBlockV2(text, subText, media, textContainer, containerStyle, textInfoList, cta, subTextIcon, textIconSeparator, tooltip, contentInfoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentBlockV2)) {
            return false;
        }
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) other;
        return Intrinsics.e(this.text, contentBlockV2.text) && Intrinsics.e(this.subText, contentBlockV2.subText) && Intrinsics.e(this.media, contentBlockV2.media) && Intrinsics.e(this.textContainer, contentBlockV2.textContainer) && Intrinsics.e(this.containerStyle, contentBlockV2.containerStyle) && Intrinsics.e(this.textInfoList, contentBlockV2.textInfoList) && Intrinsics.e(this.cta, contentBlockV2.cta) && Intrinsics.e(this.subTextIcon, contentBlockV2.subTextIcon) && Intrinsics.e(this.textIconSeparator, contentBlockV2.textIconSeparator) && Intrinsics.e(this.tooltip, contentBlockV2.tooltip) && Intrinsics.e(this.contentInfoList, contentBlockV2.contentInfoList);
    }

    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    public final List<ContentBlockV2> getContentInfoList() {
        return this.contentInfoList;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final Media getSubTextIcon() {
        return this.subTextIcon;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public final ContainerStyleV2 getTextContainer() {
        return this.textContainer;
    }

    public final Boolean getTextIconSeparator() {
        return this.textIconSeparator;
    }

    @NotNull
    public final List<TextInfoV2> getTextInfoList() {
        return this.textInfoList;
    }

    public final DynamicTooltipV2Entity getTooltip() {
        return this.tooltip;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.subText;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        Media media = this.media;
        int iHashCode3 = (iHashCode2 + (media == null ? 0 : media.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.textContainer;
        int iHashCode4 = (iHashCode3 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        ContainerStyle containerStyle = this.containerStyle;
        int iD = l.d((iHashCode4 + (containerStyle == null ? 0 : containerStyle.hashCode())) * 31, 31, this.textInfoList);
        CTA cta = this.cta;
        int iHashCode5 = (iD + (cta == null ? 0 : cta.hashCode())) * 31;
        Media media2 = this.subTextIcon;
        int iHashCode6 = (iHashCode5 + (media2 == null ? 0 : media2.hashCode())) * 31;
        Boolean bool = this.textIconSeparator;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.tooltip;
        int iHashCode8 = (iHashCode7 + (dynamicTooltipV2Entity == null ? 0 : dynamicTooltipV2Entity.hashCode())) * 31;
        List<ContentBlockV2> list = this.contentInfoList;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        TextInfoV2 textInfoV2 = this.text;
        TextInfoV2 textInfoV3 = this.subText;
        Media media = this.media;
        ContainerStyleV2 containerStyleV2 = this.textContainer;
        ContainerStyle containerStyle = this.containerStyle;
        List<TextInfoV2> list = this.textInfoList;
        CTA cta = this.cta;
        Media media2 = this.subTextIcon;
        Boolean bool = this.textIconSeparator;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.tooltip;
        List<ContentBlockV2> list2 = this.contentInfoList;
        StringBuilder sb = new StringBuilder("ContentBlockV2(text=");
        sb.append(textInfoV2);
        sb.append(", subText=");
        sb.append(textInfoV3);
        sb.append(", media=");
        sb.append(media);
        sb.append(", textContainer=");
        sb.append(containerStyleV2);
        sb.append(", containerStyle=");
        sb.append(containerStyle);
        sb.append(", textInfoList=");
        sb.append(list);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", subTextIcon=");
        sb.append(media2);
        sb.append(", textIconSeparator=");
        sb.append(bool);
        sb.append(", tooltip=");
        sb.append(dynamicTooltipV2Entity);
        sb.append(", contentInfoList=");
        return a1.m(sb, list2, ")");
    }

    public ContentBlockV2(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, ContainerStyleV2 containerStyleV2, ContainerStyle containerStyle, @NotNull List<TextInfoV2> list, CTA cta, Media media2, Boolean bool, DynamicTooltipV2Entity dynamicTooltipV2Entity, List<ContentBlockV2> list2) {
        list.getClass();
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.media = media;
        this.textContainer = containerStyleV2;
        this.containerStyle = containerStyle;
        this.textInfoList = list;
        this.cta = cta;
        this.subTextIcon = media2;
        this.textIconSeparator = bool;
        this.tooltip = dynamicTooltipV2Entity;
        this.contentInfoList = list2;
    }
}
