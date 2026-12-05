package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003Ji\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "", EntityTileTextContainer.TITLE, "", "subtitle", "subtext", "offerLogo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "textColour", "bgColour", "fontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "subTextStyle", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getSubtext", "getOfferLogo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "setOfferLogo", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;)V", "getTextColour", "getBgColour", "getFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getSubTextStyle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocalOfferPresentationV2 {
    private final String bgColour;
    private final LabelFont fontName;
    private LogoCtx offerLogo;
    private final TextInfoV2 subTextStyle;
    private final String subtext;
    private final String subtitle;
    private final String textColour;
    private final String title;

    public /* synthetic */ LocalOfferPresentationV2(String str, String str2, String str3, LogoCtx logoCtx, String str4, String str5, LabelFont labelFont, TextInfoV2 textInfoV2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : logoCtx, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : labelFont, (i2 & 128) != 0 ? null : textInfoV2);
    }

    public static /* synthetic */ LocalOfferPresentationV2 copy$default(LocalOfferPresentationV2 localOfferPresentationV2, String str, String str2, String str3, LogoCtx logoCtx, String str4, String str5, LabelFont labelFont, TextInfoV2 textInfoV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = localOfferPresentationV2.title;
        }
        if ((i2 & 2) != 0) {
            str2 = localOfferPresentationV2.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = localOfferPresentationV2.subtext;
        }
        if ((i2 & 8) != 0) {
            logoCtx = localOfferPresentationV2.offerLogo;
        }
        if ((i2 & 16) != 0) {
            str4 = localOfferPresentationV2.textColour;
        }
        if ((i2 & 32) != 0) {
            str5 = localOfferPresentationV2.bgColour;
        }
        if ((i2 & 64) != 0) {
            labelFont = localOfferPresentationV2.fontName;
        }
        if ((i2 & 128) != 0) {
            textInfoV2 = localOfferPresentationV2.subTextStyle;
        }
        LabelFont labelFont2 = labelFont;
        TextInfoV2 textInfoV3 = textInfoV2;
        String str6 = str4;
        String str7 = str5;
        return localOfferPresentationV2.copy(str, str2, str3, logoCtx, str6, str7, labelFont2, textInfoV3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LogoCtx getOfferLogo() {
        return this.offerLogo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColour() {
        return this.textColour;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBgColour() {
        return this.bgColour;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LabelFont getFontName() {
        return this.fontName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextInfoV2 getSubTextStyle() {
        return this.subTextStyle;
    }

    @NotNull
    public final LocalOfferPresentationV2 copy(String title, String subtitle, String subtext, LogoCtx offerLogo, String textColour, String bgColour, LabelFont fontName, TextInfoV2 subTextStyle) {
        return new LocalOfferPresentationV2(title, subtitle, subtext, offerLogo, textColour, bgColour, fontName, subTextStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalOfferPresentationV2)) {
            return false;
        }
        LocalOfferPresentationV2 localOfferPresentationV2 = (LocalOfferPresentationV2) other;
        return Intrinsics.e(this.title, localOfferPresentationV2.title) && Intrinsics.e(this.subtitle, localOfferPresentationV2.subtitle) && Intrinsics.e(this.subtext, localOfferPresentationV2.subtext) && Intrinsics.e(this.offerLogo, localOfferPresentationV2.offerLogo) && Intrinsics.e(this.textColour, localOfferPresentationV2.textColour) && Intrinsics.e(this.bgColour, localOfferPresentationV2.bgColour) && this.fontName == localOfferPresentationV2.fontName && Intrinsics.e(this.subTextStyle, localOfferPresentationV2.subTextStyle);
    }

    public final String getBgColour() {
        return this.bgColour;
    }

    public final LabelFont getFontName() {
        return this.fontName;
    }

    public final LogoCtx getOfferLogo() {
        return this.offerLogo;
    }

    public final TextInfoV2 getSubTextStyle() {
        return this.subTextStyle;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTextColour() {
        return this.textColour;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtext;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LogoCtx logoCtx = this.offerLogo;
        int iHashCode4 = (iHashCode3 + (logoCtx == null ? 0 : logoCtx.hashCode())) * 31;
        String str4 = this.textColour;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bgColour;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LabelFont labelFont = this.fontName;
        int iHashCode7 = (iHashCode6 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.subTextStyle;
        return iHashCode7 + (textInfoV2 != null ? textInfoV2.hashCode() : 0);
    }

    public final void setOfferLogo(LogoCtx logoCtx) {
        this.offerLogo = logoCtx;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.subtext;
        LogoCtx logoCtx = this.offerLogo;
        String str4 = this.textColour;
        String str5 = this.bgColour;
        LabelFont labelFont = this.fontName;
        TextInfoV2 textInfoV2 = this.subTextStyle;
        StringBuilder sbW = w.w("LocalOfferPresentationV2(title=", str, ", subtitle=", str2, ", subtext=");
        sbW.append(str3);
        sbW.append(", offerLogo=");
        sbW.append(logoCtx);
        sbW.append(", textColour=");
        a.z(sbW, str4, ", bgColour=", str5, ", fontName=");
        sbW.append(labelFont);
        sbW.append(", subTextStyle=");
        sbW.append(textInfoV2);
        sbW.append(")");
        return sbW.toString();
    }

    public LocalOfferPresentationV2(String str, String str2, String str3, LogoCtx logoCtx, String str4, String str5, LabelFont labelFont, TextInfoV2 textInfoV2) {
        this.title = str;
        this.subtitle = str2;
        this.subtext = str3;
        this.offerLogo = logoCtx;
        this.textColour = str4;
        this.bgColour = str5;
        this.fontName = labelFont;
        this.subTextStyle = textInfoV2;
    }

    public LocalOfferPresentationV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
