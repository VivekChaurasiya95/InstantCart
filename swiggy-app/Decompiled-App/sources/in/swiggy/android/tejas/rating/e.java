package in.swiggy.android.tejas.rating;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/rating/e;", "", "", "entityId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "entityType", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "entityName", "c", "entityIcon", "a", "Lin/swiggy/android/tejas/feature/edm/model/g;", "ratingDisposition", "Lin/swiggy/android/tejas/feature/edm/model/g;", "f", "()Lin/swiggy/android/tejas/feature/edm/model/g;", "Lin/swiggy/android/tejas/feature/edm/model/f;", "instamartInfo", "Lin/swiggy/android/tejas/feature/edm/model/f;", "e", "()Lin/swiggy/android/tejas/feature/edm/model/f;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("entityIcon")
    @NotNull
    private final String entityIcon;

    @SerializedName("entityId")
    @NotNull
    private final String entityId;

    @SerializedName("entityName")
    @NotNull
    private final String entityName;

    @SerializedName("entityType")
    @NotNull
    private final String entityType;

    @SerializedName("instamartInfo")
    private final in.swiggy.android.tejas.feature.edm.model.f instamartInfo;

    @SerializedName("ratingDisposition")
    private final in.swiggy.android.tejas.feature.edm.model.g ratingDisposition;

    public e(String str, String str2, String str3, String str4, in.swiggy.android.tejas.feature.edm.model.g gVar, in.swiggy.android.tejas.feature.edm.model.f fVar) {
        this.entityId = str;
        this.entityType = str2;
        this.entityName = str3;
        this.entityIcon = str4;
        this.ratingDisposition = gVar;
        this.instamartInfo = fVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEntityIcon() {
        return this.entityIcon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEntityName() {
        return this.entityName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final in.swiggy.android.tejas.feature.edm.model.f getInstamartInfo() {
        return this.instamartInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.entityId, eVar.entityId) && Intrinsics.e(this.entityType, eVar.entityType) && Intrinsics.e(this.entityName, eVar.entityName) && Intrinsics.e(this.entityIcon, eVar.entityIcon) && Intrinsics.e(this.ratingDisposition, eVar.ratingDisposition) && Intrinsics.e(this.instamartInfo, eVar.instamartInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final in.swiggy.android.tejas.feature.edm.model.g getRatingDisposition() {
        return this.ratingDisposition;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.entityId.hashCode() * 31, 31, this.entityType), 31, this.entityName), 31, this.entityIcon);
        in.swiggy.android.tejas.feature.edm.model.g gVar = this.ratingDisposition;
        int iHashCode = (iB + (gVar == null ? 0 : gVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.edm.model.f fVar = this.instamartInfo;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.entityId;
        String str2 = this.entityType;
        String str3 = this.entityName;
        String str4 = this.entityIcon;
        in.swiggy.android.tejas.feature.edm.model.g gVar = this.ratingDisposition;
        in.swiggy.android.tejas.feature.edm.model.f fVar = this.instamartInfo;
        StringBuilder sbW = w.w("RatingEntityData(entityId=", str, ", entityType=", str2, ", entityName=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", entityIcon=", str4, ", ratingDisposition=");
        sbW.append(gVar);
        sbW.append(", instamartInfo=");
        sbW.append(fVar);
        sbW.append(")");
        return sbW.toString();
    }
}
