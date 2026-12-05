package coil3.network.ktor3.internal;

import io.ktor.utils.io.m;
import io.ktor.utils.io.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f13756a;

    @Override // java.lang.AutoCloseable
    public final void close() {
        n.a(this.f13756a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return Intrinsics.e(this.f13756a, ((c) obj).f13756a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13756a.hashCode();
    }

    public final String toString() {
        return "KtorNetworkResponseBody(channel=" + this.f13756a + ")";
    }
}
