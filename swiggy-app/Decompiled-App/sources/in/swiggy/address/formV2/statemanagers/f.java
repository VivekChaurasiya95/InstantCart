package in.swiggy.address.formV2.statemanagers;

import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f28011a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f28012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f28013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f28014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f28015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.o f28016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f28017h;

    public f(e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, e0 e0Var6, kotlinx.coroutines.flow.o oVar, e0 e0Var7) {
        this.f28011a = e0Var;
        this.b = e0Var2;
        this.f28012c = e0Var3;
        this.f28013d = e0Var4;
        this.f28014e = e0Var5;
        this.f28015f = e0Var6;
        this.f28016g = oVar;
        this.f28017h = e0Var7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f28011a == fVar.f28011a && this.b == fVar.b && this.f28012c == fVar.f28012c && this.f28013d == fVar.f28013d && this.f28014e == fVar.f28014e && this.f28015f == fVar.f28015f && this.f28016g == fVar.f28016g && this.f28017h == fVar.f28017h;
    }

    public final int hashCode() {
        return this.f28017h.hashCode() + ((this.f28016g.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.f28015f, com.swiggy.gandalf.widgets.v2.h.e(this.f28014e, com.swiggy.gandalf.widgets.v2.h.e(this.f28013d, com.swiggy.gandalf.widgets.v2.h.e(this.f28012c, com.swiggy.gandalf.widgets.v2.h.e(this.b, this.f28011a.hashCode() * 31, 31), 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "LocationDetailsComponentState(addressLine1State=" + this.f28011a + ", addressLine2State=" + this.b + ", floorState=" + this.f28012c + ", areaState=" + this.f28013d + ", changeAreaVisibleState=" + this.f28014e + ", selectedTagState=" + this.f28015f + ", isValidState=" + this.f28016g + ", selectedTowerInfo=" + this.f28017h + ")";
    }
}
