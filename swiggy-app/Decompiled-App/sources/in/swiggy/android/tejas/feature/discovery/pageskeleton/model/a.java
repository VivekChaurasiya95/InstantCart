package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/a;", "", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/i;", "skeletonResponse", "Lin/swiggy/android/tejas/f;", "c", "()Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/j;", "preferredBl", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/j;", "a", "()Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/j;", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/aggregated/a;", "metaFields", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/aggregated/a;", "getMetaFields", "()Lin/swiggy/android/tejas/feature/discovery/pageskeleton/aggregated/a;", "", "selectedTab", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("meta_fields")
    private final in.swiggy.android.tejas.feature.discovery.pageskeleton.aggregated.a metaFields;

    @SerializedName("preferred_bl_response")
    private final j preferredBl;

    @SerializedName("selected_tab")
    private final String selectedTab;

    @SerializedName("skeleton_response")
    private final in.swiggy.android.tejas.f skeletonResponse;

    public a(in.swiggy.android.tejas.f fVar, j jVar, in.swiggy.android.tejas.feature.discovery.pageskeleton.aggregated.a aVar, String str) {
        this.skeletonResponse = fVar;
        this.preferredBl = jVar;
        this.metaFields = aVar;
        this.selectedTab = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getPreferredBl() {
        return this.preferredBl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSelectedTab() {
        return this.selectedTab;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final in.swiggy.android.tejas.f getSkeletonResponse() {
        return this.skeletonResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.skeletonResponse, aVar.skeletonResponse) && Intrinsics.e(this.preferredBl, aVar.preferredBl) && Intrinsics.e(this.metaFields, aVar.metaFields) && Intrinsics.e(this.selectedTab, aVar.selectedTab);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.f fVar = this.skeletonResponse;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        j jVar = this.preferredBl;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.discovery.pageskeleton.aggregated.a aVar = this.metaFields;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str = this.selectedTab;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AggregatedResponse(skeletonResponse=" + this.skeletonResponse + ", preferredBl=" + this.preferredBl + ", metaFields=" + this.metaFields + ", selectedTab=" + this.selectedTab + ")";
    }

    public a() {
        this(null, null, null, null);
    }
}
