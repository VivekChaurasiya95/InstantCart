package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements kotlin.coroutines.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f88141a;

    public w(ThreadLocal threadLocal) {
        this.f88141a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.e(this.f88141a, ((w) obj).f88141a);
    }

    public final int hashCode() {
        return this.f88141a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f88141a + ')';
    }
}
