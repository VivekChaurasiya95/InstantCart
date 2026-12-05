package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36556a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f36557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36558d;

    public b(String str, long j2, b0 b0Var, long j3) {
        str.getClass();
        b0Var.getClass();
        this.f36556a = str;
        this.b = j2;
        this.f36557c = b0Var;
        this.f36558d = j3;
    }

    @Override // in.swiggy.android.compose.search.result.e
    public final long a() {
        return this.b;
    }

    @Override // in.swiggy.android.compose.search.result.e
    public final String b() {
        return this.f36556a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f36556a, bVar.f36556a) && this.b == bVar.b && Intrinsics.e(this.f36557c, bVar.f36557c) && this.f36558d == bVar.f36558d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36558d) + ((this.f36557c.hashCode() + androidx.camera.camera2.internal.l.c(this.f36556a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "NavigateBack(launchId=", this.f36556a, ", sessionId=");
        sbO.append(", request=");
        sbO.append(this.f36557c);
        sbO.append(", redirectionGeneration=");
        return defpackage.w.i(this.f36558d, ")", sbO);
    }
}
