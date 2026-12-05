package in.swiggy.android.track.addressUpdate.models;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/track/addressUpdate/models/f;", "", "", "a", "Ljava/lang/String;", "getEntityId", "()Ljava/lang/String;", "entityId", "Lin/swiggy/android/track/addressUpdate/models/c;", "b", "Lin/swiggy/android/track/addressUpdate/models/c;", "getLocation", "()Lin/swiggy/android/track/addressUpdate/models/c;", FirebaseAnalytics.Param.LOCATION, "", "c", "F", "getRadiusKm", "()F", "radiusKm", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getSelectedAddressId", "selectedAddressId", "Lin/swiggy/android/track/addressUpdate/models/d;", "e", "Lin/swiggy/android/track/addressUpdate/models/d;", "getRequestContext", "()Lin/swiggy/android/track/addressUpdate/models/d;", "requestContext", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("entity_id")
    @NotNull
    private final String entityId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    @NotNull
    private final c location;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("radius_km")
    private final float radiusKm;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("selected_address_id")
    @NotNull
    private final String selectedAddressId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("request_context")
    private final d requestContext;

    public f(String str, c cVar, float f2, String str2) {
        str.getClass();
        str2.getClass();
        this.entityId = str;
        this.location = cVar;
        this.radiusKm = f2;
        this.selectedAddressId = str2;
        this.requestContext = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.entityId, fVar.entityId) && Intrinsics.e(this.location, fVar.location) && Float.compare(this.radiusKm, fVar.radiusKm) == 0 && Intrinsics.e(this.selectedAddressId, fVar.selectedAddressId) && Intrinsics.e(this.requestContext, fVar.requestContext);
    }

    public final int hashCode() {
        int iB = w.b(a1.c(this.radiusKm, (this.location.hashCode() + (this.entityId.hashCode() * 31)) * 31, 31), 31, this.selectedAddressId);
        d dVar = this.requestContext;
        return iB + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "EligibleAddressesRequest(entityId=" + this.entityId + ", location=" + this.location + ", radiusKm=" + this.radiusKm + ", selectedAddressId=" + this.selectedAddressId + ", requestContext=" + this.requestContext + ")";
    }
}
