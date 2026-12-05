package in.swiggy.android.cappingsdk.data.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/cappingsdk/data/models/e;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "entityId", "c", "entityType", "", "I", "()I", "count", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "lastSeenUjId", "frequency-capping"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("entity_id")
    @NotNull
    private final String entityId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("entity_type")
    @NotNull
    private final String entityType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("count")
    private final int count;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("last_seen_uj_id")
    private final String lastSeenUjId;

    public e(int i2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.entityId = str;
        this.entityType = str2;
        this.count = i2;
        this.lastSeenUjId = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLastSeenUjId() {
        return this.lastSeenUjId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.entityId, eVar.entityId) && Intrinsics.e(this.entityType, eVar.entityType) && this.count == eVar.count && Intrinsics.e(this.lastSeenUjId, eVar.lastSeenUjId);
    }

    public final int hashCode() {
        int iB = l.b(this.count, w.b(this.entityId.hashCode() * 31, 31, this.entityType), 31);
        String str = this.lastSeenUjId;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.entityId;
        String str2 = this.entityType;
        return com.google.android.gms.internal.ads.a.h(w.w("EntityCounter(entityId=", str, ", entityType=", str2, ", count="), this.count, ", lastSeenUjId=", this.lastSeenUjId, ")");
    }
}
