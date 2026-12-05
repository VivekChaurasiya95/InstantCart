package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends kotlin.coroutines.a {
    public static final a0 b = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87723a;

    public c0(String str) {
        super(b);
        this.f87723a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && Intrinsics.e(this.f87723a, ((c0) obj).f87723a);
    }

    public final int hashCode() {
        return this.f87723a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("CoroutineName("), this.f87723a, ')');
    }
}
