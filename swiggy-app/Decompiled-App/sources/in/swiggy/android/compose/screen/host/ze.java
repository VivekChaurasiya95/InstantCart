package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ze implements cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NudgeData f36012a;

    public ze(NudgeData nudgeData) {
        nudgeData.getClass();
        this.f36012a = nudgeData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ze) && Intrinsics.e(this.f36012a, ((ze) obj).f36012a);
    }

    public final int hashCode() {
        return this.f36012a.hashCode();
    }

    public final String toString() {
        return "ContentNudge(nudgeData=" + this.f36012a + ")";
    }
}
