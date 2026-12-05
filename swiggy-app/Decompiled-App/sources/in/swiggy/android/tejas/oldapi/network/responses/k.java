package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/k;", "", "", "type", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "imageId", "b", EntityTileTextContainer.TITLE, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "subTitle", "c", "Lin/swiggy/android/tejas/oldapi/network/responses/a;", "attributeTxt", "Lin/swiggy/android/tejas/oldapi/network/responses/a;", "a", "()Lin/swiggy/android/tejas/oldapi/network/responses/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("attributed_text")
    private final a attributeTxt;

    @SerializedName("image_id")
    @NotNull
    private final String imageId;

    @SerializedName("subtitle")
    @NotNull
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAttributeTxt() {
        return this.attributeTxt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.type, kVar.type) && Intrinsics.e(this.imageId, kVar.imageId) && Intrinsics.e(this.title, kVar.title) && Intrinsics.e(this.subTitle, kVar.subTitle) && Intrinsics.e(this.attributeTxt, kVar.attributeTxt);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(this.type.hashCode() * 31, 31, this.imageId), 31, this.title), 31, this.subTitle);
        a aVar = this.attributeTxt;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.imageId;
        String str3 = this.title;
        String str4 = this.subTitle;
        a aVar = this.attributeTxt;
        StringBuilder sbW = defpackage.w.w("GiftIntrigueData(type=", str, ", imageId=", str2, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subTitle=", str4, ", attributeTxt=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }
}
