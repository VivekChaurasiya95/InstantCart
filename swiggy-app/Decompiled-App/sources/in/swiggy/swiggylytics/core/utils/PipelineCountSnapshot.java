package in.swiggy.swiggylytics.core.utils;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/PipelineCountSnapshot;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PipelineCountSnapshot {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85720a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f85721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85723e;

    public PipelineCountSnapshot(long j2, long j3, long j4, long j5, long j6) {
        this.f85720a = j2;
        this.b = j3;
        this.f85721c = j4;
        this.f85722d = j5;
        this.f85723e = j6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getF85721c() {
        return this.f85721c;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getF85723e() {
        return this.f85723e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getF85722d() {
        return this.f85722d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getF85720a() {
        return this.f85720a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PipelineCountSnapshot)) {
            return false;
        }
        PipelineCountSnapshot pipelineCountSnapshot = (PipelineCountSnapshot) obj;
        return this.f85720a == pipelineCountSnapshot.f85720a && this.b == pipelineCountSnapshot.b && this.f85721c == pipelineCountSnapshot.f85721c && this.f85722d == pipelineCountSnapshot.f85722d && this.f85723e == pipelineCountSnapshot.f85723e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f85723e) + l.c(l.c(l.c(Long.hashCode(this.f85720a) * 31, 31, this.b), 31, this.f85721c), 31, this.f85722d);
    }

    public final String toString() {
        StringBuilder sbS = w.s(this.f85720a, "PipelineCountSnapshot(total=", ", realtime=");
        sbS.append(this.b);
        l.C(this.f85721c, ", batched=", ", nonConfig=", sbS);
        sbS.append(this.f85722d);
        return androidx.compose.ui.unit.a.k(this.f85723e, ", highPriority=", ")", sbS);
    }
}
