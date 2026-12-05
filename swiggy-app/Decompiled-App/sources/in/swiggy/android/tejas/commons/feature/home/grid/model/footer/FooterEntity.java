package in.swiggy.android.tejas.commons.feature.home.grid.model.footer;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Je\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "", Constants.ScionAnalytics.PARAM_LABEL, "Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "footerTextColor", "animationConfig", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "backgroundColor", "footerTypography", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Ljava/lang/String;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "getLabel", "()Lin/swiggy/android/tejas/commons/feature/listing/label/model/LabelEntity;", "getText", "()Ljava/lang/String;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getFooterTextColor", "getAnimationConfig", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getBackgroundColor", "getFooterTypography", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FooterEntity {
    private final ContainerAnimation animationConfig;
    private final String backgroundColor;
    private final CTA cta;

    @NotNull
    private final String footerTextColor;
    private final LabelFont footerTypography;
    private final LabelEntity label;
    private final Padding padding;

    @NotNull
    private final String text;

    public FooterEntity(LabelEntity labelEntity, @NotNull String str, CTA cta, Padding padding, @NotNull String str2, ContainerAnimation containerAnimation, String str3, LabelFont labelFont) {
        str.getClass();
        str2.getClass();
        this.label = labelEntity;
        this.text = str;
        this.cta = cta;
        this.padding = padding;
        this.footerTextColor = str2;
        this.animationConfig = containerAnimation;
        this.backgroundColor = str3;
        this.footerTypography = labelFont;
    }

    public static /* synthetic */ FooterEntity copy$default(FooterEntity footerEntity, LabelEntity labelEntity, String str, CTA cta, Padding padding, String str2, ContainerAnimation containerAnimation, String str3, LabelFont labelFont, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            labelEntity = footerEntity.label;
        }
        if ((i2 & 2) != 0) {
            str = footerEntity.text;
        }
        if ((i2 & 4) != 0) {
            cta = footerEntity.cta;
        }
        if ((i2 & 8) != 0) {
            padding = footerEntity.padding;
        }
        if ((i2 & 16) != 0) {
            str2 = footerEntity.footerTextColor;
        }
        if ((i2 & 32) != 0) {
            containerAnimation = footerEntity.animationConfig;
        }
        if ((i2 & 64) != 0) {
            str3 = footerEntity.backgroundColor;
        }
        if ((i2 & 128) != 0) {
            labelFont = footerEntity.footerTypography;
        }
        String str4 = str3;
        LabelFont labelFont2 = labelFont;
        String str5 = str2;
        ContainerAnimation containerAnimation2 = containerAnimation;
        return footerEntity.copy(labelEntity, str, cta, padding, str5, containerAnimation2, str4, labelFont2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LabelEntity getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFooterTextColor() {
        return this.footerTextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LabelFont getFooterTypography() {
        return this.footerTypography;
    }

    @NotNull
    public final FooterEntity copy(LabelEntity label, @NotNull String text, CTA cta, Padding padding, @NotNull String footerTextColor, ContainerAnimation animationConfig, String backgroundColor, LabelFont footerTypography) {
        text.getClass();
        footerTextColor.getClass();
        return new FooterEntity(label, text, cta, padding, footerTextColor, animationConfig, backgroundColor, footerTypography);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FooterEntity)) {
            return false;
        }
        FooterEntity footerEntity = (FooterEntity) other;
        return Intrinsics.e(this.label, footerEntity.label) && Intrinsics.e(this.text, footerEntity.text) && Intrinsics.e(this.cta, footerEntity.cta) && Intrinsics.e(this.padding, footerEntity.padding) && Intrinsics.e(this.footerTextColor, footerEntity.footerTextColor) && Intrinsics.e(this.animationConfig, footerEntity.animationConfig) && Intrinsics.e(this.backgroundColor, footerEntity.backgroundColor) && this.footerTypography == footerEntity.footerTypography;
    }

    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final String getFooterTextColor() {
        return this.footerTextColor;
    }

    public final LabelFont getFooterTypography() {
        return this.footerTypography;
    }

    public final LabelEntity getLabel() {
        return this.label;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        LabelEntity labelEntity = this.label;
        int iB = w.b((labelEntity == null ? 0 : labelEntity.hashCode()) * 31, 31, this.text);
        CTA cta = this.cta;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        Padding padding = this.padding;
        int iB2 = w.b((iHashCode + (padding == null ? 0 : padding.hashCode())) * 31, 31, this.footerTextColor);
        ContainerAnimation containerAnimation = this.animationConfig;
        int iHashCode2 = (iB2 + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31;
        String str = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        LabelFont labelFont = this.footerTypography;
        return iHashCode3 + (labelFont != null ? labelFont.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FooterEntity(label=" + this.label + ", text=" + this.text + ", cta=" + this.cta + ", padding=" + this.padding + ", footerTextColor=" + this.footerTextColor + ", animationConfig=" + this.animationConfig + ", backgroundColor=" + this.backgroundColor + ", footerTypography=" + this.footerTypography + ")";
    }

    public /* synthetic */ FooterEntity(LabelEntity labelEntity, String str, CTA cta, Padding padding, String str2, ContainerAnimation containerAnimation, String str3, LabelFont labelFont, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(labelEntity, str, cta, padding, str2, (i2 & 32) != 0 ? null : containerAnimation, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? null : labelFont);
    }
}
