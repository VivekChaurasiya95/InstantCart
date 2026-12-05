package in.swiggy.dls.componentkit.menuitem;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/DealRushOfferDataModel;", "Ljava/io/Serializable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealRushOfferDataModel implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80924a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f80927e;

    public DealRushOfferDataModel(String str, String str2, String str3, boolean z, String str4) {
        androidx.compose.ui.unit.a.u(str2, str3, str4);
        this.f80924a = str;
        this.b = str2;
        this.f80925c = str3;
        this.f80926d = str4;
        this.f80927e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DealRushOfferDataModel)) {
            return false;
        }
        DealRushOfferDataModel dealRushOfferDataModel = (DealRushOfferDataModel) obj;
        return this.f80924a.equals(dealRushOfferDataModel.f80924a) && Intrinsics.e(this.b, dealRushOfferDataModel.b) && Intrinsics.e(this.f80925c, dealRushOfferDataModel.f80925c) && Intrinsics.e(this.f80926d, dealRushOfferDataModel.f80926d) && this.f80927e == dealRushOfferDataModel.f80927e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f80927e) + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f80924a.hashCode() * 31, 31, this.b), 31, this.f80925c), 31, this.f80926d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DealRushOfferDataModel(initialPrice=", this.f80924a, ", finalPrice=", this.b, ", offerHeader=");
        androidx.compose.ui.unit.a.z(sbW, this.f80925c, ", offerSubHeader=", this.f80926d, ", strikeFinalPrice=");
        return defpackage.w.q(sbW, this.f80927e, ")");
    }
}
