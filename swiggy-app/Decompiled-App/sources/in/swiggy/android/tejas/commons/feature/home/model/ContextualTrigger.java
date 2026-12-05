package in.swiggy.android.tejas.commons.feature.home.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\u001aHÆ\u0003J\t\u0010J\u001a\u00020\u000eHÆ\u0003JÕ\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u000eHÆ\u0001J\u0013\u0010L\u001a\u00020\u000e2\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020\bHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010)R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001b\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)¨\u0006Q"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/ContextualTrigger;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/HomeConfig;", "id", "", EntityTileTextContainer.TITLE, "subtitle", "collapsedTitle", "hideAfterTime", "", "showAfterTime", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "mediaUrl", "isLottie", "", "strokeColor", "fillColor", "crossTintColor", "titleColor", "subtitleColor", "collapsedTitleColor", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "menuVisits", "numberOfSearches", "condition", "Lin/swiggy/android/tejas/commons/feature/home/model/CTType;", "hideCrossIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;IILin/swiggy/android/tejas/commons/feature/home/model/CTType;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCollapsedTitle", "getHideAfterTime", "()I", "getShowAfterTime", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getMediaUrl", "()Z", "getStrokeColor", "getFillColor", "getCrossTintColor", "getTitleColor", "getSubtitleColor", "getCollapsedTitleColor", "getAccessibility", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getMenuVisits", "getNumberOfSearches", "getCondition", "()Lin/swiggy/android/tejas/commons/feature/home/model/CTType;", "getHideCrossIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContextualTrigger extends HomeConfig {
    private final AccessibilityData accessibility;

    @NotNull
    private final String collapsedTitle;

    @NotNull
    private final String collapsedTitleColor;

    @NotNull
    private final CTType condition;

    @NotNull
    private final String crossTintColor;
    private final CTA cta;

    @NotNull
    private final String fillColor;
    private final int hideAfterTime;
    private final boolean hideCrossIcon;

    @NotNull
    private final String id;
    private final boolean isLottie;

    @NotNull
    private final String mediaUrl;
    private final int menuVisits;
    private final int numberOfSearches;
    private final int showAfterTime;

    @NotNull
    private final String strokeColor;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String subtitleColor;

    @NotNull
    private final String title;

    @NotNull
    private final String titleColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualTrigger(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, int i3, CTA cta, @NotNull String str5, boolean z, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, AccessibilityData accessibilityData, int i4, int i5, @NotNull CTType cTType, boolean z2) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        a.w(str, str2, str3, str4, str5);
        a.w(str6, str7, str8, str9, str10);
        str11.getClass();
        cTType.getClass();
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.collapsedTitle = str4;
        this.hideAfterTime = i2;
        this.showAfterTime = i3;
        this.cta = cta;
        this.mediaUrl = str5;
        this.isLottie = z;
        this.strokeColor = str6;
        this.fillColor = str7;
        this.crossTintColor = str8;
        this.titleColor = str9;
        this.subtitleColor = str10;
        this.collapsedTitleColor = str11;
        this.accessibility = accessibilityData;
        this.menuVisits = i4;
        this.numberOfSearches = i5;
        this.condition = cTType;
        this.hideCrossIcon = z2;
    }

    public static /* synthetic */ ContextualTrigger copy$default(ContextualTrigger contextualTrigger, String str, String str2, String str3, String str4, int i2, int i3, CTA cta, String str5, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, AccessibilityData accessibilityData, int i4, int i5, CTType cTType, boolean z2, int i6, Object obj) {
        boolean z3;
        CTType cTType2;
        String str12 = (i6 & 1) != 0 ? contextualTrigger.id : str;
        String str13 = (i6 & 2) != 0 ? contextualTrigger.title : str2;
        String str14 = (i6 & 4) != 0 ? contextualTrigger.subtitle : str3;
        String str15 = (i6 & 8) != 0 ? contextualTrigger.collapsedTitle : str4;
        int i7 = (i6 & 16) != 0 ? contextualTrigger.hideAfterTime : i2;
        int i8 = (i6 & 32) != 0 ? contextualTrigger.showAfterTime : i3;
        CTA cta2 = (i6 & 64) != 0 ? contextualTrigger.cta : cta;
        String str16 = (i6 & 128) != 0 ? contextualTrigger.mediaUrl : str5;
        boolean z4 = (i6 & 256) != 0 ? contextualTrigger.isLottie : z;
        String str17 = (i6 & 512) != 0 ? contextualTrigger.strokeColor : str6;
        String str18 = (i6 & 1024) != 0 ? contextualTrigger.fillColor : str7;
        String str19 = (i6 & Barcode.FORMAT_PDF417) != 0 ? contextualTrigger.crossTintColor : str8;
        String str20 = (i6 & 4096) != 0 ? contextualTrigger.titleColor : str9;
        String str21 = (i6 & 8192) != 0 ? contextualTrigger.subtitleColor : str10;
        String str22 = str12;
        String str23 = (i6 & 16384) != 0 ? contextualTrigger.collapsedTitleColor : str11;
        AccessibilityData accessibilityData2 = (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? contextualTrigger.accessibility : accessibilityData;
        int i9 = (i6 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? contextualTrigger.menuVisits : i4;
        int i10 = (i6 & 131072) != 0 ? contextualTrigger.numberOfSearches : i5;
        CTType cTType3 = (i6 & 262144) != 0 ? contextualTrigger.condition : cTType;
        if ((i6 & 524288) != 0) {
            cTType2 = cTType3;
            z3 = contextualTrigger.hideCrossIcon;
        } else {
            z3 = z2;
            cTType2 = cTType3;
        }
        return contextualTrigger.copy(str22, str13, str14, str15, i7, i8, cta2, str16, z4, str17, str18, str19, str20, str21, str23, accessibilityData2, i9, i10, cTType2, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStrokeColor() {
        return this.strokeColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFillColor() {
        return this.fillColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCrossTintColor() {
        return this.crossTintColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTitleColor() {
        return this.titleColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCollapsedTitleColor() {
        return this.collapsedTitleColor;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getMenuVisits() {
        return this.menuVisits;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getNumberOfSearches() {
        return this.numberOfSearches;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CTType getCondition() {
        return this.condition;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getHideCrossIcon() {
        return this.hideCrossIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCollapsedTitle() {
        return this.collapsedTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHideAfterTime() {
        return this.hideAfterTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getShowAfterTime() {
        return this.showAfterTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsLottie() {
        return this.isLottie;
    }

    @NotNull
    public final ContextualTrigger copy(@NotNull String id, @NotNull String title, @NotNull String subtitle, @NotNull String collapsedTitle, int hideAfterTime, int showAfterTime, CTA cta, @NotNull String mediaUrl, boolean isLottie, @NotNull String strokeColor, @NotNull String fillColor, @NotNull String crossTintColor, @NotNull String titleColor, @NotNull String subtitleColor, @NotNull String collapsedTitleColor, AccessibilityData accessibility, int menuVisits, int numberOfSearches, @NotNull CTType condition, boolean hideCrossIcon) {
        a.w(id, title, subtitle, collapsedTitle, mediaUrl);
        a.w(strokeColor, fillColor, crossTintColor, titleColor, subtitleColor);
        collapsedTitleColor.getClass();
        condition.getClass();
        return new ContextualTrigger(id, title, subtitle, collapsedTitle, hideAfterTime, showAfterTime, cta, mediaUrl, isLottie, strokeColor, fillColor, crossTintColor, titleColor, subtitleColor, collapsedTitleColor, accessibility, menuVisits, numberOfSearches, condition, hideCrossIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextualTrigger)) {
            return false;
        }
        ContextualTrigger contextualTrigger = (ContextualTrigger) other;
        return Intrinsics.e(this.id, contextualTrigger.id) && Intrinsics.e(this.title, contextualTrigger.title) && Intrinsics.e(this.subtitle, contextualTrigger.subtitle) && Intrinsics.e(this.collapsedTitle, contextualTrigger.collapsedTitle) && this.hideAfterTime == contextualTrigger.hideAfterTime && this.showAfterTime == contextualTrigger.showAfterTime && Intrinsics.e(this.cta, contextualTrigger.cta) && Intrinsics.e(this.mediaUrl, contextualTrigger.mediaUrl) && this.isLottie == contextualTrigger.isLottie && Intrinsics.e(this.strokeColor, contextualTrigger.strokeColor) && Intrinsics.e(this.fillColor, contextualTrigger.fillColor) && Intrinsics.e(this.crossTintColor, contextualTrigger.crossTintColor) && Intrinsics.e(this.titleColor, contextualTrigger.titleColor) && Intrinsics.e(this.subtitleColor, contextualTrigger.subtitleColor) && Intrinsics.e(this.collapsedTitleColor, contextualTrigger.collapsedTitleColor) && Intrinsics.e(this.accessibility, contextualTrigger.accessibility) && this.menuVisits == contextualTrigger.menuVisits && this.numberOfSearches == contextualTrigger.numberOfSearches && this.condition == contextualTrigger.condition && this.hideCrossIcon == contextualTrigger.hideCrossIcon;
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getCollapsedTitle() {
        return this.collapsedTitle;
    }

    @NotNull
    public final String getCollapsedTitleColor() {
        return this.collapsedTitleColor;
    }

    @NotNull
    public final CTType getCondition() {
        return this.condition;
    }

    @NotNull
    public final String getCrossTintColor() {
        return this.crossTintColor;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final String getFillColor() {
        return this.fillColor;
    }

    public final int getHideAfterTime() {
        return this.hideAfterTime;
    }

    public final boolean getHideCrossIcon() {
        return this.hideCrossIcon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    public final int getMenuVisits() {
        return this.menuVisits;
    }

    public final int getNumberOfSearches() {
        return this.numberOfSearches;
    }

    public final int getShowAfterTime() {
        return this.showAfterTime;
    }

    @NotNull
    public final String getStrokeColor() {
        return this.strokeColor;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleColor() {
        return this.titleColor;
    }

    public int hashCode() {
        int iB = l.b(this.showAfterTime, l.b(this.hideAfterTime, w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.subtitle), 31, this.collapsedTitle), 31), 31);
        CTA cta = this.cta;
        int iB2 = w.b(w.b(w.b(w.b(w.b(w.b(w.c(w.b((iB + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.mediaUrl), 31, this.isLottie), 31, this.strokeColor), 31, this.fillColor), 31, this.crossTintColor), 31, this.titleColor), 31, this.subtitleColor), 31, this.collapsedTitleColor);
        AccessibilityData accessibilityData = this.accessibility;
        return Boolean.hashCode(this.hideCrossIcon) + ((this.condition.hashCode() + l.b(this.numberOfSearches, l.b(this.menuVisits, (iB2 + (accessibilityData != null ? accessibilityData.hashCode() : 0)) * 31, 31), 31)) * 31);
    }

    public final boolean isLottie() {
        return this.isLottie;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.collapsedTitle;
        int i2 = this.hideAfterTime;
        int i3 = this.showAfterTime;
        CTA cta = this.cta;
        String str5 = this.mediaUrl;
        boolean z = this.isLottie;
        String str6 = this.strokeColor;
        String str7 = this.fillColor;
        String str8 = this.crossTintColor;
        String str9 = this.titleColor;
        String str10 = this.subtitleColor;
        String str11 = this.collapsedTitleColor;
        AccessibilityData accessibilityData = this.accessibility;
        int i4 = this.menuVisits;
        int i5 = this.numberOfSearches;
        CTType cTType = this.condition;
        boolean z2 = this.hideCrossIcon;
        StringBuilder sbW = w.w("ContextualTrigger(id=", str, ", title=", str2, ", subtitle=");
        a.z(sbW, str3, ", collapsedTitle=", str4, ", hideAfterTime=");
        l.B(i2, i3, ", showAfterTime=", ", cta=", sbW);
        sbW.append(cta);
        sbW.append(", mediaUrl=");
        sbW.append(str5);
        sbW.append(", isLottie=");
        a.B(sbW, z, ", strokeColor=", str6, ", fillColor=");
        a.z(sbW, str7, ", crossTintColor=", str8, ", titleColor=");
        a.z(sbW, str9, ", subtitleColor=", str10, ", collapsedTitleColor=");
        sbW.append(str11);
        sbW.append(", accessibility=");
        sbW.append(accessibilityData);
        sbW.append(", menuVisits=");
        l.B(i4, i5, ", numberOfSearches=", ", condition=", sbW);
        sbW.append(cTType);
        sbW.append(", hideCrossIcon=");
        sbW.append(z2);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ ContextualTrigger(String str, String str2, String str3, String str4, int i2, int i3, CTA cta, String str5, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, AccessibilityData accessibilityData, int i4, int i5, CTType cTType, boolean z2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i2, i3, cta, str5, z, str6, str7, str8, str9, str10, str11, (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : accessibilityData, i4, i5, cTType, z2);
    }
}
