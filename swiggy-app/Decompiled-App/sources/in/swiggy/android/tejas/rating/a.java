package in.swiggy.android.tejas.rating;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.edm.model.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/rating/a;", "", "Lin/swiggy/android/tejas/rating/e;", "entity", "Lin/swiggy/android/tejas/rating/e;", "a", "()Lin/swiggy/android/tejas/rating/e;", "Lin/swiggy/android/tejas/feature/edm/model/i;", "reviewInfo", "Lin/swiggy/android/tejas/feature/edm/model/i;", "b", "()Lin/swiggy/android/tejas/feature/edm/model/i;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("entityInfo")
    @NotNull
    private final e entity;

    @SerializedName("reviewInfo")
    private final i reviewInfo;

    public a(e eVar, i iVar) {
        this.entity = eVar;
        this.reviewInfo = iVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getEntity() {
        return this.entity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final i getReviewInfo() {
        return this.reviewInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.entity, aVar.entity) && Intrinsics.e(this.reviewInfo, aVar.reviewInfo);
    }

    public final int hashCode() {
        int iHashCode = this.entity.hashCode() * 31;
        i iVar = this.reviewInfo;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return "MetaEntitiesData(entity=" + this.entity + ", reviewInfo=" + this.reviewInfo + ")";
    }
}
