package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.android.d;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f27447a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f27448c;

    public g(d dVar, z zVar, z zVar2) {
        dVar.getClass();
        zVar.getClass();
        zVar2.getClass();
        this.f27447a = dVar;
        this.b = zVar;
        this.f27448c = zVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f27447a, gVar.f27447a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f27448c, gVar.f27448c);
    }

    public final int hashCode() {
        return this.f27448c.hashCode() + ((this.b.hashCode() + (this.f27447a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CoroutineDispatchers(mainDispatcher=" + this.f27447a + ", defaultDispatcher=" + this.b + ", ioDispatcher=" + this.f27448c + ")";
    }
}
