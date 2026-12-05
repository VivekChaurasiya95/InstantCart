package in.swiggy.android.feature.rating.sampling.data;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/data/d;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "productId", "b", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "itemName", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"product_id"}, value = "productId")
    private final String productId = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final String image = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {FirebaseAnalytics.Param.ITEM_NAME}, value = "itemName")
    private final String itemName = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.productId, dVar.productId) && Intrinsics.e(this.image, dVar.image) && Intrinsics.e(this.itemName, dVar.itemName);
    }

    public final int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.image;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.productId;
        String str2 = this.image;
        return l.v(w.w("RatingSampleItemDetail(productId=", str, ", image=", str2, ", itemName="), this.itemName, ")");
    }
}
