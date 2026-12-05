package in.swiggy.android.search.query.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63471a;
    public final kotlinx.collections.immutable.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f63472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f63473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f63474e;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, kotlinx.collections.immutable.b bVar, int i2) {
        kotlinx.collections.immutable.b bVar2 = (i2 & 2) != 0 ? kotlinx.collections.immutable.implementations.immutableList.g.b : bVar;
        this(str, bVar2, !bVar2.isEmpty(), false, 0L);
    }

    public static q a(q qVar, String str, boolean z, long j2, int i2) {
        if ((i2 & 1) != 0) {
            str = qVar.f63471a;
        }
        String str2 = str;
        kotlinx.collections.immutable.b bVar = qVar.b;
        boolean z2 = qVar.f63472c;
        if ((i2 & 8) != 0) {
            z = qVar.f63473d;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            j2 = qVar.f63474e;
        }
        qVar.getClass();
        str2.getClass();
        bVar.getClass();
        return new q(str2, bVar, z2, z3, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f63471a, qVar.f63471a) && Intrinsics.e(this.b, qVar.b) && this.f63472c == qVar.f63472c && this.f63473d == qVar.f63473d && this.f63474e == qVar.f63474e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f63474e) + w.c(w.c((this.b.hashCode() + (this.f63471a.hashCode() * 31)) * 31, 31, this.f63472c), 31, this.f63473d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchQueryHintPresentation(fallbackPlaceholderHint=");
        sb.append(this.f63471a);
        sb.append(", hintTokens=");
        sb.append(this.b);
        sb.append(", isHintAnimationEnabled=");
        com.airbnb.lottie.compose.a.A(sb, this.f63472c, ", isHintAnimationPaused=", this.f63473d, ", hintAnimationRestartKey=");
        return w.i(this.f63474e, ")", sb);
    }

    public q(String str, kotlinx.collections.immutable.b bVar, boolean z, boolean z2, long j2) {
        str.getClass();
        bVar.getClass();
        this.f63471a = str;
        this.b = bVar;
        this.f63472c = z;
        this.f63473d = z2;
        this.f63474e = j2;
    }
}
