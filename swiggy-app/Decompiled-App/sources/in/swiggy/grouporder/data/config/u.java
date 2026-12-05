package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class u {

    @NotNull
    public static final t Companion = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f84461a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f84462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f84463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f84464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g0 f84465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f84466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f84467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f84468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f84469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m0 f84470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s0 f84471l;

    public /* synthetic */ u(int i2, f fVar, c cVar, i iVar, l lVar, o oVar, g0 g0Var, x xVar, a0 a0Var, d0 d0Var, j0 j0Var, m0 m0Var, s0 s0Var) {
        if (4095 != (i2 & 4095)) {
            a2.b(i2, 4095, s.f84458a.getDescriptor());
            throw null;
        }
        this.f84461a = fVar;
        this.b = cVar;
        this.f84462c = iVar;
        this.f84463d = lVar;
        this.f84464e = oVar;
        this.f84465f = g0Var;
        this.f84466g = xVar;
        this.f84467h = a0Var;
        this.f84468i = d0Var;
        this.f84469j = j0Var;
        this.f84470k = m0Var;
        this.f84471l = s0Var;
    }

    public final c a() {
        return this.b;
    }

    public final f b() {
        return this.f84461a;
    }

    public final m0 c() {
        return this.f84470k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f84461a, uVar.f84461a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f84462c, uVar.f84462c) && Intrinsics.e(this.f84463d, uVar.f84463d) && Intrinsics.e(this.f84464e, uVar.f84464e) && Intrinsics.e(this.f84465f, uVar.f84465f) && Intrinsics.e(this.f84466g, uVar.f84466g) && Intrinsics.e(this.f84467h, uVar.f84467h) && Intrinsics.e(this.f84468i, uVar.f84468i) && Intrinsics.e(this.f84469j, uVar.f84469j) && Intrinsics.e(this.f84470k, uVar.f84470k) && Intrinsics.e(this.f84471l, uVar.f84471l);
    }

    public final int hashCode() {
        return this.f84471l.hashCode() + ((this.f84470k.hashCode() + ((this.f84469j.hashCode() + ((this.f84468i.hashCode() + ((this.f84467h.hashCode() + ((this.f84466g.hashCode() + defpackage.w.b((this.f84464e.hashCode() + ((this.f84463d.hashCode() + ((this.f84462c.hashCode() + ((this.b.hashCode() + (this.f84461a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f84465f.f84425a)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GroupCartConfig(config=" + this.f84461a + ", cartNudge=" + this.b + ", createGroupHalfCard=" + this.f84462c + ", deleteGroupHalfCard=" + this.f84463d + ", errors=" + this.f84464e + ", loaders=" + this.f84465f + ", homeCrouton=" + this.f84466g + ", joinGroupHalfCard=" + this.f84467h + ", leaveGroupHalfCard=" + this.f84468i + ", menuCrouton=" + this.f84469j + ", menuHeader=" + this.f84470k + ", toast=" + this.f84471l + ")";
    }
}
