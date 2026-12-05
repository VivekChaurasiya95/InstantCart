package in.swiggy.android.dineout.api;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/dineout/api/a;", "", "", "a", "Ljava/lang/String;", "getRestaurantId", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "b", "getTableId", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "c", "getParentOrderId", "parentOrderId", "dineout-api"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)
    @NotNull
    private final String restaurantId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID)
    private final String tableId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("parentOrderId")
    private final String parentOrderId;

    public a(String str, String str2, String str3) {
        str.getClass();
        this.restaurantId = str;
        this.tableId = str2;
        this.parentOrderId = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.restaurantId, aVar.restaurantId) && Intrinsics.e(this.tableId, aVar.tableId) && Intrinsics.e(this.parentOrderId, aVar.parentOrderId);
    }

    public final int hashCode() {
        int iHashCode = this.restaurantId.hashCode() * 31;
        String str = this.tableId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parentOrderId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.restaurantId;
        String str2 = this.tableId;
        return l.v(w.w("GetBillRequestBody(restaurantId=", str, ", tableId=", str2, ", parentOrderId="), this.parentOrderId, ")");
    }
}
