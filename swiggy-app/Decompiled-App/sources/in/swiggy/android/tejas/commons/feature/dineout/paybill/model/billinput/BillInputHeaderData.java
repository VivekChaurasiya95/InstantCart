package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputHeaderData;", "", EntityTileTextContainer.TITLE, "", "subtitle", "styling", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getStyling", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BillInputHeaderData {
    private final HeaderStyling styling;
    private final String subtitle;
    private final String title;

    public BillInputHeaderData(String str, String str2, HeaderStyling headerStyling) {
        this.title = str;
        this.subtitle = str2;
        this.styling = headerStyling;
    }

    public static /* synthetic */ BillInputHeaderData copy$default(BillInputHeaderData billInputHeaderData, String str, String str2, HeaderStyling headerStyling, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = billInputHeaderData.title;
        }
        if ((i2 & 2) != 0) {
            str2 = billInputHeaderData.subtitle;
        }
        if ((i2 & 4) != 0) {
            headerStyling = billInputHeaderData.styling;
        }
        return billInputHeaderData.copy(str, str2, headerStyling);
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
    public final HeaderStyling getStyling() {
        return this.styling;
    }

    @NotNull
    public final BillInputHeaderData copy(String title, String subtitle, HeaderStyling styling) {
        return new BillInputHeaderData(title, subtitle, styling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillInputHeaderData)) {
            return false;
        }
        BillInputHeaderData billInputHeaderData = (BillInputHeaderData) other;
        return Intrinsics.e(this.title, billInputHeaderData.title) && Intrinsics.e(this.subtitle, billInputHeaderData.subtitle) && Intrinsics.e(this.styling, billInputHeaderData.styling);
    }

    public final HeaderStyling getStyling() {
        return this.styling;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        HeaderStyling headerStyling = this.styling;
        return iHashCode2 + (headerStyling != null ? headerStyling.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        HeaderStyling headerStyling = this.styling;
        StringBuilder sbW = w.w("BillInputHeaderData(title=", str, ", subtitle=", str2, ", styling=");
        sbW.append(headerStyling);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ BillInputHeaderData(String str, String str2, HeaderStyling headerStyling, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : headerStyling);
    }
}
