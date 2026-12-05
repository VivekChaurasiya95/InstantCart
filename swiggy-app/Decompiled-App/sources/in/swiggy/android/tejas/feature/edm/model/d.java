package in.swiggy.android.tejas.feature.edm.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/d;", "", "Lin/swiggy/android/tejas/feature/edm/model/h;", "entity", "Lin/swiggy/android/tejas/feature/edm/model/h;", "b", "()Lin/swiggy/android/tejas/feature/edm/model/h;", "Lin/swiggy/android/tejas/feature/edm/model/i;", "reviewInfo", "Lin/swiggy/android/tejas/feature/edm/model/i;", "c", "()Lin/swiggy/android/tejas/feature/edm/model/i;", "", "skipRating", "Z", "getSkipRating", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("entity")
    @NotNull
    private final h entity;

    @SerializedName("reviewInfo")
    @NotNull
    private final i reviewInfo;

    @SerializedName("skipRating")
    private final boolean skipRating;

    public d(h hVar, i iVar, boolean z) {
        this.entity = hVar;
        this.reviewInfo = iVar;
        this.skipRating = z;
    }

    public static d a(d dVar, h hVar) {
        i iVar = dVar.reviewInfo;
        boolean z = dVar.skipRating;
        iVar.getClass();
        return new d(hVar, iVar, z);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final h getEntity() {
        return this.entity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final i getReviewInfo() {
        return this.reviewInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.entity, dVar.entity) && Intrinsics.e(this.reviewInfo, dVar.reviewInfo) && this.skipRating == dVar.skipRating;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.skipRating) + ((this.reviewInfo.hashCode() + (this.entity.hashCode() * 31)) * 31);
    }

    public final String toString() {
        h hVar = this.entity;
        i iVar = this.reviewInfo;
        boolean z = this.skipRating;
        StringBuilder sb = new StringBuilder("Feedback(entity=");
        sb.append(hVar);
        sb.append(", reviewInfo=");
        sb.append(iVar);
        sb.append(", skipRating=");
        return w.q(sb, z, ")");
    }
}
