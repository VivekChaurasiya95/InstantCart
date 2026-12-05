package arrow.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12914a;

    public b(Object obj) {
        this.f12914a = obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof b) && Intrinsics.e(this.f12914a, ((b) obj).f12914a);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f12914a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return androidx.activity.a.o(new StringBuilder("Right(b="), this.f12914a, ")");
    }
}
