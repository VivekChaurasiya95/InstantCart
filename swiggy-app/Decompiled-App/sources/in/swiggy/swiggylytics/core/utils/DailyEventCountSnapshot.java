package in.swiggy.swiggylytics.core.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/DailyEventCountSnapshot;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DailyEventCountSnapshot {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85697a;
    public final PipelineCountSnapshot b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PipelineCountSnapshot f85698c;

    public DailyEventCountSnapshot(String str, PipelineCountSnapshot pipelineCountSnapshot, PipelineCountSnapshot pipelineCountSnapshot2) {
        str.getClass();
        this.f85697a = str;
        this.b = pipelineCountSnapshot;
        this.f85698c = pipelineCountSnapshot2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF85697a() {
        return this.f85697a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PipelineCountSnapshot getF85698c() {
        return this.f85698c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PipelineCountSnapshot getB() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DailyEventCountSnapshot)) {
            return false;
        }
        DailyEventCountSnapshot dailyEventCountSnapshot = (DailyEventCountSnapshot) obj;
        return Intrinsics.e(this.f85697a, dailyEventCountSnapshot.f85697a) && this.b.equals(dailyEventCountSnapshot.b) && this.f85698c.equals(dailyEventCountSnapshot.f85698c);
    }

    public final int hashCode() {
        return this.f85698c.hashCode() + ((this.b.hashCode() + (this.f85697a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DailyEventCountSnapshot(dayKey=" + this.f85697a + ", received=" + this.b + ", networkSuccess=" + this.f85698c + ")";
    }
}
