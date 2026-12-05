package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84427a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f84429d;

    public /* synthetic */ i(int i2, int i3, r rVar, String str, p0 p0Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, g.f84424a.getDescriptor());
            throw null;
        }
        this.f84427a = i3;
        this.b = rVar;
        this.f84428c = str;
        this.f84429d = p0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f84427a == iVar.f84427a && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f84428c, iVar.f84428c) && Intrinsics.e(this.f84429d, iVar.f84429d);
    }

    public final int hashCode() {
        return this.f84429d.hashCode() + defpackage.w.b((this.b.hashCode() + (Integer.hashCode(this.f84427a) * 31)) * 31, 31, this.f84428c);
    }

    public final String toString() {
        return "CreateGroupHalfCard(ftueCapping=" + this.f84427a + ", ftueScreen=" + this.b + ", loadingTitle=" + this.f84428c + ", qrScreen=" + this.f84429d + ")";
    }
}
