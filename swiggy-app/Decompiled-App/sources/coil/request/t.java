package coil.request;

import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t {
    public static final t b = new t(p0.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13385a;

    public t(Map map) {
        this.f13385a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return Intrinsics.e(this.f13385a, ((t) obj).f13385a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13385a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f13385a + ')';
    }
}
