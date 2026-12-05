package in.swiggy.klytics.model.input;

import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f84632a;

    public /* synthetic */ e() {
        this(p0.c());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f84632a, ((e) obj).f84632a);
    }

    public final int hashCode() {
        this.f84632a.getClass();
        return 0;
    }

    public final String toString() {
        return "ExtraParams(requestId=null, otherData=" + this.f84632a + ')';
    }

    public e(Map map) {
        this.f84632a = map;
    }
}
