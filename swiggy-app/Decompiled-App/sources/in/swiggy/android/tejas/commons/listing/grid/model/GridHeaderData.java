package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\b\u0086\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010J\u001a\u00020\u0012HÆ\u0003J\t\u0010K\u001a\u00020\u0012HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010O\u001a\u00020\u0012HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jì\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010UJ\u0013\u0010V\u001a\u00020\u00122\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020\u000bHÖ\u0001J\t\u0010Y\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0019\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010#R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010#¨\u0006Z"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "", EntityTileTextContainer.TITLE, "", "subtitle", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "imageId", "headerStyling", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "titleSize", "", "leadingText", "collapseConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;", "shareCTA", "Lin/swiggy/android/tejas/commons/feature/listing/sharecta/model/ShareCTA;", "backNavigation", "", "shouldRender", "backgroundColor", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "frequencyCappingInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "hideHeader", "subtitlePrefixIcon", "mediaConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;", "sectionIntro", "Lin/swiggy/android/tejas/commons/listing/grid/model/SectionIntro;", "subtitleSuffixIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;Lin/swiggy/android/tejas/commons/feature/listing/sharecta/model/ShareCTA;ZZLjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;ZLjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;Lin/swiggy/android/tejas/commons/listing/grid/model/SectionIntro;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getImageId", "getHeaderStyling", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "getTitleSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLeadingText", "getCollapseConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;", "getShareCTA", "()Lin/swiggy/android/tejas/commons/feature/listing/sharecta/model/ShareCTA;", "getBackNavigation", "()Z", "getShouldRender", "getBackgroundColor", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getFrequencyCappingInfo", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "getHideHeader", "getSubtitlePrefixIcon", "getMediaConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;", "getSectionIntro", "()Lin/swiggy/android/tejas/commons/listing/grid/model/SectionIntro;", "getSubtitleSuffixIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;Lin/swiggy/android/tejas/commons/feature/listing/sharecta/model/ShareCTA;ZZLjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;ZLjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/MediaConfig;Lin/swiggy/android/tejas/commons/listing/grid/model/SectionIntro;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridHeaderData {
    private final CTA action;
    private final boolean backNavigation;
    private final String backgroundColor;
    private final CollapseConfig collapseConfig;
    private final FrequencyCappingInfo frequencyCappingInfo;
    private final HeaderStyling headerStyling;
    private final boolean hideHeader;
    private final String imageId;
    private final String leadingText;
    private final MediaConfig mediaConfig;
    private final Padding padding;
    private final SectionIntro sectionIntro;
    private final ShareCTA shareCTA;
    private final boolean shouldRender;
    private final String subtitle;
    private final String subtitlePrefixIcon;
    private final String subtitleSuffixIcon;
    private final String title;
    private final Integer titleSize;

    public /* synthetic */ GridHeaderData(String str, String str2, CTA cta, String str3, HeaderStyling headerStyling, Integer num, String str4, CollapseConfig collapseConfig, ShareCTA shareCTA, boolean z, boolean z2, String str5, Padding padding, FrequencyCappingInfo frequencyCappingInfo, boolean z3, String str6, MediaConfig mediaConfig, SectionIntro sectionIntro, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : str3, headerStyling, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : collapseConfig, (i2 & 256) != 0 ? null : shareCTA, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? true : z2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str5, (i2 & 4096) != 0 ? null : padding, (i2 & 8192) != 0 ? null : frequencyCappingInfo, (i2 & 16384) != 0 ? false : z3, (32768 & i2) != 0 ? null : str6, (65536 & i2) != 0 ? null : mediaConfig, (131072 & i2) != 0 ? null : sectionIntro, (i2 & 262144) != 0 ? null : str7);
    }

    public static /* synthetic */ GridHeaderData copy$default(GridHeaderData gridHeaderData, String str, String str2, CTA cta, String str3, HeaderStyling headerStyling, Integer num, String str4, CollapseConfig collapseConfig, ShareCTA shareCTA, boolean z, boolean z2, String str5, Padding padding, FrequencyCappingInfo frequencyCappingInfo, boolean z3, String str6, MediaConfig mediaConfig, SectionIntro sectionIntro, String str7, int i2, Object obj) {
        String str8;
        SectionIntro sectionIntro2;
        String str9 = (i2 & 1) != 0 ? gridHeaderData.title : str;
        String str10 = (i2 & 2) != 0 ? gridHeaderData.subtitle : str2;
        CTA cta2 = (i2 & 4) != 0 ? gridHeaderData.action : cta;
        String str11 = (i2 & 8) != 0 ? gridHeaderData.imageId : str3;
        HeaderStyling headerStyling2 = (i2 & 16) != 0 ? gridHeaderData.headerStyling : headerStyling;
        Integer num2 = (i2 & 32) != 0 ? gridHeaderData.titleSize : num;
        String str12 = (i2 & 64) != 0 ? gridHeaderData.leadingText : str4;
        CollapseConfig collapseConfig2 = (i2 & 128) != 0 ? gridHeaderData.collapseConfig : collapseConfig;
        ShareCTA shareCTA2 = (i2 & 256) != 0 ? gridHeaderData.shareCTA : shareCTA;
        boolean z4 = (i2 & 512) != 0 ? gridHeaderData.backNavigation : z;
        boolean z5 = (i2 & 1024) != 0 ? gridHeaderData.shouldRender : z2;
        String str13 = (i2 & Barcode.FORMAT_PDF417) != 0 ? gridHeaderData.backgroundColor : str5;
        Padding padding2 = (i2 & 4096) != 0 ? gridHeaderData.padding : padding;
        FrequencyCappingInfo frequencyCappingInfo2 = (i2 & 8192) != 0 ? gridHeaderData.frequencyCappingInfo : frequencyCappingInfo;
        String str14 = str9;
        boolean z6 = (i2 & 16384) != 0 ? gridHeaderData.hideHeader : z3;
        String str15 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? gridHeaderData.subtitlePrefixIcon : str6;
        MediaConfig mediaConfig2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? gridHeaderData.mediaConfig : mediaConfig;
        SectionIntro sectionIntro3 = (i2 & 131072) != 0 ? gridHeaderData.sectionIntro : sectionIntro;
        if ((i2 & 262144) != 0) {
            sectionIntro2 = sectionIntro3;
            str8 = gridHeaderData.subtitleSuffixIcon;
        } else {
            str8 = str7;
            sectionIntro2 = sectionIntro3;
        }
        return gridHeaderData.copy(str14, str10, cta2, str11, headerStyling2, num2, str12, collapseConfig2, shareCTA2, z4, z5, str13, padding2, frequencyCappingInfo2, z6, str15, mediaConfig2, sectionIntro2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getBackNavigation() {
        return this.backNavigation;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShouldRender() {
        return this.shouldRender;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final FrequencyCappingInfo getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getHideHeader() {
        return this.hideHeader;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSubtitlePrefixIcon() {
        return this.subtitlePrefixIcon;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final MediaConfig getMediaConfig() {
        return this.mediaConfig;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final SectionIntro getSectionIntro() {
        return this.sectionIntro;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSubtitleSuffixIcon() {
        return this.subtitleSuffixIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getTitleSize() {
        return this.titleSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLeadingText() {
        return this.leadingText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CollapseConfig getCollapseConfig() {
        return this.collapseConfig;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ShareCTA getShareCTA() {
        return this.shareCTA;
    }

    @NotNull
    public final GridHeaderData copy(String title, String subtitle, CTA action, String imageId, HeaderStyling headerStyling, Integer titleSize, String leadingText, CollapseConfig collapseConfig, ShareCTA shareCTA, boolean backNavigation, boolean shouldRender, String backgroundColor, Padding padding, FrequencyCappingInfo frequencyCappingInfo, boolean hideHeader, String subtitlePrefixIcon, MediaConfig mediaConfig, SectionIntro sectionIntro, String subtitleSuffixIcon) {
        return new GridHeaderData(title, subtitle, action, imageId, headerStyling, titleSize, leadingText, collapseConfig, shareCTA, backNavigation, shouldRender, backgroundColor, padding, frequencyCappingInfo, hideHeader, subtitlePrefixIcon, mediaConfig, sectionIntro, subtitleSuffixIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridHeaderData)) {
            return false;
        }
        GridHeaderData gridHeaderData = (GridHeaderData) other;
        return Intrinsics.e(this.title, gridHeaderData.title) && Intrinsics.e(this.subtitle, gridHeaderData.subtitle) && Intrinsics.e(this.action, gridHeaderData.action) && Intrinsics.e(this.imageId, gridHeaderData.imageId) && Intrinsics.e(this.headerStyling, gridHeaderData.headerStyling) && Intrinsics.e(this.titleSize, gridHeaderData.titleSize) && Intrinsics.e(this.leadingText, gridHeaderData.leadingText) && Intrinsics.e(this.collapseConfig, gridHeaderData.collapseConfig) && Intrinsics.e(this.shareCTA, gridHeaderData.shareCTA) && this.backNavigation == gridHeaderData.backNavigation && this.shouldRender == gridHeaderData.shouldRender && Intrinsics.e(this.backgroundColor, gridHeaderData.backgroundColor) && Intrinsics.e(this.padding, gridHeaderData.padding) && Intrinsics.e(this.frequencyCappingInfo, gridHeaderData.frequencyCappingInfo) && this.hideHeader == gridHeaderData.hideHeader && Intrinsics.e(this.subtitlePrefixIcon, gridHeaderData.subtitlePrefixIcon) && Intrinsics.e(this.mediaConfig, gridHeaderData.mediaConfig) && Intrinsics.e(this.sectionIntro, gridHeaderData.sectionIntro) && Intrinsics.e(this.subtitleSuffixIcon, gridHeaderData.subtitleSuffixIcon);
    }

    public final CTA getAction() {
        return this.action;
    }

    public final boolean getBackNavigation() {
        return this.backNavigation;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final CollapseConfig getCollapseConfig() {
        return this.collapseConfig;
    }

    public final FrequencyCappingInfo getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    public final HeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    public final boolean getHideHeader() {
        return this.hideHeader;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final String getLeadingText() {
        return this.leadingText;
    }

    public final MediaConfig getMediaConfig() {
        return this.mediaConfig;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final SectionIntro getSectionIntro() {
        return this.sectionIntro;
    }

    public final ShareCTA getShareCTA() {
        return this.shareCTA;
    }

    public final boolean getShouldRender() {
        return this.shouldRender;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitlePrefixIcon() {
        return this.subtitlePrefixIcon;
    }

    public final String getSubtitleSuffixIcon() {
        return this.subtitleSuffixIcon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTitleSize() {
        return this.titleSize;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.action;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HeaderStyling headerStyling = this.headerStyling;
        int iHashCode5 = (iHashCode4 + (headerStyling == null ? 0 : headerStyling.hashCode())) * 31;
        Integer num = this.titleSize;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.leadingText;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CollapseConfig collapseConfig = this.collapseConfig;
        int iHashCode8 = (iHashCode7 + (collapseConfig == null ? 0 : collapseConfig.hashCode())) * 31;
        ShareCTA shareCTA = this.shareCTA;
        int iC = w.c(w.c((iHashCode8 + (shareCTA == null ? 0 : shareCTA.hashCode())) * 31, 31, this.backNavigation), 31, this.shouldRender);
        String str5 = this.backgroundColor;
        int iHashCode9 = (iC + (str5 == null ? 0 : str5.hashCode())) * 31;
        Padding padding = this.padding;
        int iHashCode10 = (iHashCode9 + (padding == null ? 0 : padding.hashCode())) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        int iC2 = w.c((iHashCode10 + (frequencyCappingInfo == null ? 0 : frequencyCappingInfo.hashCode())) * 31, 31, this.hideHeader);
        String str6 = this.subtitlePrefixIcon;
        int iHashCode11 = (iC2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MediaConfig mediaConfig = this.mediaConfig;
        int iHashCode12 = (iHashCode11 + (mediaConfig == null ? 0 : mediaConfig.hashCode())) * 31;
        SectionIntro sectionIntro = this.sectionIntro;
        int iHashCode13 = (iHashCode12 + (sectionIntro == null ? 0 : sectionIntro.hashCode())) * 31;
        String str7 = this.subtitleSuffixIcon;
        return iHashCode13 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        CTA cta = this.action;
        String str3 = this.imageId;
        HeaderStyling headerStyling = this.headerStyling;
        Integer num = this.titleSize;
        String str4 = this.leadingText;
        CollapseConfig collapseConfig = this.collapseConfig;
        ShareCTA shareCTA = this.shareCTA;
        boolean z = this.backNavigation;
        boolean z2 = this.shouldRender;
        String str5 = this.backgroundColor;
        Padding padding = this.padding;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        boolean z3 = this.hideHeader;
        String str6 = this.subtitlePrefixIcon;
        MediaConfig mediaConfig = this.mediaConfig;
        SectionIntro sectionIntro = this.sectionIntro;
        String str7 = this.subtitleSuffixIcon;
        StringBuilder sbW = w.w("GridHeaderData(title=", str, ", subtitle=", str2, ", action=");
        sbW.append(cta);
        sbW.append(", imageId=");
        sbW.append(str3);
        sbW.append(", headerStyling=");
        sbW.append(headerStyling);
        sbW.append(", titleSize=");
        sbW.append(num);
        sbW.append(", leadingText=");
        sbW.append(str4);
        sbW.append(", collapseConfig=");
        sbW.append(collapseConfig);
        sbW.append(", shareCTA=");
        sbW.append(shareCTA);
        sbW.append(", backNavigation=");
        sbW.append(z);
        sbW.append(", shouldRender=");
        a.B(sbW, z2, ", backgroundColor=", str5, ", padding=");
        sbW.append(padding);
        sbW.append(", frequencyCappingInfo=");
        sbW.append(frequencyCappingInfo);
        sbW.append(", hideHeader=");
        a.B(sbW, z3, ", subtitlePrefixIcon=", str6, ", mediaConfig=");
        sbW.append(mediaConfig);
        sbW.append(", sectionIntro=");
        sbW.append(sectionIntro);
        sbW.append(", subtitleSuffixIcon=");
        return l.v(sbW, str7, ")");
    }

    public GridHeaderData(String str, String str2, CTA cta, String str3, HeaderStyling headerStyling, Integer num, String str4, CollapseConfig collapseConfig, ShareCTA shareCTA, boolean z, boolean z2, String str5, Padding padding, FrequencyCappingInfo frequencyCappingInfo, boolean z3, String str6, MediaConfig mediaConfig, SectionIntro sectionIntro, String str7) {
        this.title = str;
        this.subtitle = str2;
        this.action = cta;
        this.imageId = str3;
        this.headerStyling = headerStyling;
        this.titleSize = num;
        this.leadingText = str4;
        this.collapseConfig = collapseConfig;
        this.shareCTA = shareCTA;
        this.backNavigation = z;
        this.shouldRender = z2;
        this.backgroundColor = str5;
        this.padding = padding;
        this.frequencyCappingInfo = frequencyCappingInfo;
        this.hideHeader = z3;
        this.subtitlePrefixIcon = str6;
        this.mediaConfig = mediaConfig;
        this.sectionIntro = sectionIntro;
        this.subtitleSuffixIcon = str7;
    }
}
