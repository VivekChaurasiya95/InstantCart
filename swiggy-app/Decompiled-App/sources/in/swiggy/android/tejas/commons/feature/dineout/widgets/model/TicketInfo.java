package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.google.android.gms.internal.ads.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TicketInfo;", "", "offers", "", "", "ctaColor", "ctaText", "headerText", "footerText", "backgroundColor", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getOffers", "()Ljava/util/List;", "getCtaColor", "()Ljava/lang/String;", "getCtaText", "getHeaderText", "getFooterText", "getBackgroundColor", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TicketInfo {

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final CTA cta;

    @NotNull
    private final String ctaColor;

    @NotNull
    private final String ctaText;

    @NotNull
    private final String footerText;

    @NotNull
    private final String headerText;

    @NotNull
    private final List<String> offers;

    public TicketInfo(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull CTA cta) {
        list.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        cta.getClass();
        this.offers = list;
        this.ctaColor = str;
        this.ctaText = str2;
        this.headerText = str3;
        this.footerText = str4;
        this.backgroundColor = str5;
        this.cta = cta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TicketInfo copy$default(TicketInfo ticketInfo, List list, String str, String str2, String str3, String str4, String str5, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = ticketInfo.offers;
        }
        if ((i2 & 2) != 0) {
            str = ticketInfo.ctaColor;
        }
        if ((i2 & 4) != 0) {
            str2 = ticketInfo.ctaText;
        }
        if ((i2 & 8) != 0) {
            str3 = ticketInfo.headerText;
        }
        if ((i2 & 16) != 0) {
            str4 = ticketInfo.footerText;
        }
        if ((i2 & 32) != 0) {
            str5 = ticketInfo.backgroundColor;
        }
        if ((i2 & 64) != 0) {
            cta = ticketInfo.cta;
        }
        String str6 = str5;
        CTA cta2 = cta;
        String str7 = str4;
        String str8 = str2;
        return ticketInfo.copy(list, str, str8, str3, str7, str6, cta2);
    }

    @NotNull
    public final List<String> component1() {
        return this.offers;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaColor() {
        return this.ctaColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final TicketInfo copy(@NotNull List<String> offers, @NotNull String ctaColor, @NotNull String ctaText, @NotNull String headerText, @NotNull String footerText, @NotNull String backgroundColor, @NotNull CTA cta) {
        offers.getClass();
        ctaColor.getClass();
        ctaText.getClass();
        headerText.getClass();
        footerText.getClass();
        backgroundColor.getClass();
        cta.getClass();
        return new TicketInfo(offers, ctaColor, ctaText, headerText, footerText, backgroundColor, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketInfo)) {
            return false;
        }
        TicketInfo ticketInfo = (TicketInfo) other;
        return Intrinsics.e(this.offers, ticketInfo.offers) && Intrinsics.e(this.ctaColor, ticketInfo.ctaColor) && Intrinsics.e(this.ctaText, ticketInfo.ctaText) && Intrinsics.e(this.headerText, ticketInfo.headerText) && Intrinsics.e(this.footerText, ticketInfo.footerText) && Intrinsics.e(this.backgroundColor, ticketInfo.backgroundColor) && Intrinsics.e(this.cta, ticketInfo.cta);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final String getCtaColor() {
        return this.ctaColor;
    }

    @NotNull
    public final String getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final String getFooterText() {
        return this.footerText;
    }

    @NotNull
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public final List<String> getOffers() {
        return this.offers;
    }

    public int hashCode() {
        return this.cta.hashCode() + w.b(w.b(w.b(w.b(w.b(this.offers.hashCode() * 31, 31, this.ctaColor), 31, this.ctaText), 31, this.headerText), 31, this.footerText), 31, this.backgroundColor);
    }

    @NotNull
    public String toString() {
        List<String> list = this.offers;
        String str = this.ctaColor;
        String str2 = this.ctaText;
        String str3 = this.headerText;
        String str4 = this.footerText;
        String str5 = this.backgroundColor;
        CTA cta = this.cta;
        StringBuilder sbK = a.k("TicketInfo(offers=", ", ctaColor=", str, list, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbK, str2, ", headerText=", str3, ", footerText=");
        androidx.compose.ui.unit.a.z(sbK, str4, ", backgroundColor=", str5, ", cta=");
        sbK.append(cta);
        sbK.append(")");
        return sbK.toString();
    }
}
