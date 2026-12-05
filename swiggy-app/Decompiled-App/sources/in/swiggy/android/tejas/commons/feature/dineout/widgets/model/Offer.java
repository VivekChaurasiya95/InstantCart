package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.airbnb.lottie.compose.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Offer;", "", "logo", "", "showSeparator", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "icon", "backgroundColor", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "<init>", "(Ljava/lang/String;ZLin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;)V", "getLogo", "()Ljava/lang/String;", "getShowSeparator", "()Z", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getIcon", "getBackgroundColor", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Offer {

    @NotNull
    private final String backgroundColor;
    private final CornerRadius cornerRadius;

    @NotNull
    private final String icon;

    @NotNull
    private final String logo;
    private final boolean showSeparator;
    private final TextInfoV2 text;

    public /* synthetic */ Offer(String str, boolean z, TextInfoV2 textInfoV2, String str2, String str3, CornerRadius cornerRadius, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : textInfoV2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : cornerRadius);
    }

    public static /* synthetic */ Offer copy$default(Offer offer, String str, boolean z, TextInfoV2 textInfoV2, String str2, String str3, CornerRadius cornerRadius, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offer.logo;
        }
        if ((i2 & 2) != 0) {
            z = offer.showSeparator;
        }
        if ((i2 & 4) != 0) {
            textInfoV2 = offer.text;
        }
        if ((i2 & 8) != 0) {
            str2 = offer.icon;
        }
        if ((i2 & 16) != 0) {
            str3 = offer.backgroundColor;
        }
        if ((i2 & 32) != 0) {
            cornerRadius = offer.cornerRadius;
        }
        String str4 = str3;
        CornerRadius cornerRadius2 = cornerRadius;
        return offer.copy(str, z, textInfoV2, str2, str4, cornerRadius2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final Offer copy(@NotNull String logo, boolean showSeparator, TextInfoV2 text, @NotNull String icon, @NotNull String backgroundColor, CornerRadius cornerRadius) {
        logo.getClass();
        icon.getClass();
        backgroundColor.getClass();
        return new Offer(logo, showSeparator, text, icon, backgroundColor, cornerRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return Intrinsics.e(this.logo, offer.logo) && this.showSeparator == offer.showSeparator && Intrinsics.e(this.text, offer.text) && Intrinsics.e(this.icon, offer.icon) && Intrinsics.e(this.backgroundColor, offer.backgroundColor) && Intrinsics.e(this.cornerRadius, offer.cornerRadius);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        int iC = w.c(this.logo.hashCode() * 31, 31, this.showSeparator);
        TextInfoV2 textInfoV2 = this.text;
        int iB = w.b(w.b((iC + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31, 31, this.icon), 31, this.backgroundColor);
        CornerRadius cornerRadius = this.cornerRadius;
        return iB + (cornerRadius != null ? cornerRadius.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.logo;
        boolean z = this.showSeparator;
        TextInfoV2 textInfoV2 = this.text;
        String str2 = this.icon;
        String str3 = this.backgroundColor;
        CornerRadius cornerRadius = this.cornerRadius;
        StringBuilder sbR = a.r("Offer(logo=", str, ", showSeparator=", z, ", text=");
        sbR.append(textInfoV2);
        sbR.append(", icon=");
        sbR.append(str2);
        sbR.append(", backgroundColor=");
        sbR.append(str3);
        sbR.append(", cornerRadius=");
        sbR.append(cornerRadius);
        sbR.append(")");
        return sbR.toString();
    }

    public Offer(@NotNull String str, boolean z, TextInfoV2 textInfoV2, @NotNull String str2, @NotNull String str3, CornerRadius cornerRadius) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.logo = str;
        this.showSeparator = z;
        this.text = textInfoV2;
        this.icon = str2;
        this.backgroundColor = str3;
        this.cornerRadius = cornerRadius;
    }

    public Offer() {
        this(null, false, null, null, null, null, 63, null);
    }
}
