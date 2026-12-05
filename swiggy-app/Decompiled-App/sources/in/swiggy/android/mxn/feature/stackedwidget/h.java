package in.swiggy.android.mxn.feature.stackedwidget;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/mxn/feature/stackedwidget/h;", "", "", "a", "I", "getNumOfSessionsForShimmer", "()I", "numOfSessionsForShimmer", "b", "numOfSeqForShimmerAnim", "Lin/swiggy/android/apputils/models/c;", "c", "Lin/swiggy/android/apputils/models/c;", "()Lin/swiggy/android/apputils/models/c;", "numOfSessionsForShimmerV2", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("numOfSessionsForShimmerAnim")
    private final int numOfSessionsForShimmer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("numOfSeqForShimmerAnim")
    private final int numOfSeqForShimmerAnim;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("numOfSessionsForShimmerAnimV2")
    @NotNull
    private final in.swiggy.android.apputils.models.c<Integer> numOfSessionsForShimmerV2;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getNumOfSeqForShimmerAnim() {
        return this.numOfSeqForShimmerAnim;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final in.swiggy.android.apputils.models.c getNumOfSessionsForShimmerV2() {
        return this.numOfSessionsForShimmerV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.numOfSessionsForShimmer == hVar.numOfSessionsForShimmer && this.numOfSeqForShimmerAnim == hVar.numOfSeqForShimmerAnim && Intrinsics.e(this.numOfSessionsForShimmerV2, hVar.numOfSessionsForShimmerV2);
    }

    public final int hashCode() {
        return this.numOfSessionsForShimmerV2.hashCode() + androidx.camera.camera2.internal.l.b(this.numOfSeqForShimmerAnim, Integer.hashCode(this.numOfSessionsForShimmer) * 31, 31);
    }

    public final String toString() {
        int i2 = this.numOfSessionsForShimmer;
        int i3 = this.numOfSeqForShimmerAnim;
        in.swiggy.android.apputils.models.c<Integer> cVar = this.numOfSessionsForShimmerV2;
        StringBuilder sbU = w.u("StackedWidgetConfig(numOfSessionsForShimmer=", ", numOfSeqForShimmerAnim=", i2, i3, ", numOfSessionsForShimmerV2=");
        sbU.append(cVar);
        sbU.append(")");
        return sbU.toString();
    }
}
