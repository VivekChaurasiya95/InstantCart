package in.swiggy.android.tejas.feature.launch.model.consumable;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/consumable/b;", "", "", "spinId", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "productId", "c", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "a", "name", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    @NotNull
    private final String image;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("product_id")
    @NotNull
    private final String productId;

    @SerializedName("spin_id")
    @NotNull
    private final String spinId;

    public b(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.spinId = str;
        this.productId = str2;
        this.image = str3;
        this.name = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSpinId() {
        return this.spinId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.spinId, bVar.spinId) && Intrinsics.e(this.productId, bVar.productId) && Intrinsics.e(this.image, bVar.image) && Intrinsics.e(this.name, bVar.name);
    }

    public final int hashCode() {
        return this.name.hashCode() + w.b(w.b(this.spinId.hashCode() * 31, 31, this.productId), 31, this.image);
    }

    public final String toString() {
        String str = this.spinId;
        String str2 = this.productId;
        return l.w(w.w("ImRatingItem(spinId=", str, ", productId=", str2, ", image="), this.image, ", name=", this.name, ")");
    }

    public b() {
        this("", "", "", "");
    }
}
