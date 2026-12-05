package in.swiggy.swiggylytics.core.metadata;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/MetaSnapshotRow;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MetaSnapshotRow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f85583a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85586e;

    public MetaSnapshotRow(int i2, int i3, int i4, String str, boolean z) {
        this.f85583a = z;
        this.b = str;
        this.f85584c = i2;
        this.f85585d = i3;
        this.f85586e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaSnapshotRow)) {
            return false;
        }
        MetaSnapshotRow metaSnapshotRow = (MetaSnapshotRow) obj;
        return this.f85583a == metaSnapshotRow.f85583a && Intrinsics.e(this.b, metaSnapshotRow.b) && this.f85584c == metaSnapshotRow.f85584c && this.f85585d == metaSnapshotRow.f85585d && this.f85586e == metaSnapshotRow.f85586e;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f85583a) * 31;
        String str = this.b;
        return Integer.hashCode(this.f85586e) + l.b(this.f85585d, l.b(this.f85584c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("MetaSnapshotRow(hasMetadata=", ", lastReason=", this.b, this.f85583a, ", dbReadCount=");
        l.B(this.f85584c, this.f85585d, ", networkAttemptCount=", ", networkFailureCount=", sbH);
        return l.r(sbH, this.f85586e, ")");
    }
}
