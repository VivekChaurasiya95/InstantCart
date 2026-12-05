package in.swiggy.android.commons.liteListing;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31887a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f31888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f31889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f31890e;

    public /* synthetic */ f(int i2, k kVar, c cVar, n nVar, t tVar, q qVar) {
        this.f31887a = (i2 & 1) == 0 ? new k() : kVar;
        if ((i2 & 2) == 0) {
            this.b = new c();
        } else {
            this.b = cVar;
        }
        if ((i2 & 4) == 0) {
            this.f31888c = new n();
        } else {
            this.f31888c = nVar;
        }
        if ((i2 & 8) == 0) {
            this.f31889d = new t();
        } else {
            this.f31889d = tVar;
        }
        if ((i2 & 16) == 0) {
            this.f31890e = new q();
        } else {
            this.f31890e = qVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f31887a, fVar.f31887a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f31888c, fVar.f31888c) && Intrinsics.e(this.f31889d, fVar.f31889d) && Intrinsics.e(this.f31890e, fVar.f31890e);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31890e.f31898a) + ((this.f31889d.hashCode() + w.c(w.c(Boolean.hashCode(this.f31887a.f31894a) * 31, 31, this.b.f31885a), 31, this.f31888c.f31896a)) * 31);
    }

    public final String toString() {
        return "LiteListingBehaviorConfig(lottie=" + this.f31887a + ", imageLoading=" + this.b + ", motion=" + this.f31888c + ", startup=" + this.f31889d + ", navigation=" + this.f31890e + ")";
    }

    public f() {
        k kVar = new k();
        c cVar = new c();
        n nVar = new n();
        t tVar = new t();
        q qVar = new q();
        this.f31887a = kVar;
        this.b = cVar;
        this.f31888c = nVar;
        this.f31889d = tVar;
        this.f31890e = qVar;
    }
}
