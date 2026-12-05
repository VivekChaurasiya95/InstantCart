package arrow.core;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12917a;

    public g(Object obj) {
        this.f12917a = obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof g) && Intrinsics.e(this.f12917a, ((g) obj).f12917a);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f12917a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return l.s(new StringBuilder("Some("), this.f12917a, ')');
    }
}
