package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import defpackage.w;
import in.swiggy.address.formV2.statemanagers.q;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f27933a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f27935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f27936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f27937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f27938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f27939h;

    public d(e0 e0Var, e0 e0Var2, boolean z, q qVar, e0 e0Var3, e0 e0Var4, e0 e0Var5, e0 e0Var6) {
        this.f27933a = e0Var;
        this.b = e0Var2;
        this.f27934c = z;
        this.f27935d = qVar;
        this.f27936e = e0Var3;
        this.f27937f = e0Var4;
        this.f27938g = e0Var5;
        this.f27939h = e0Var6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f27933a == dVar.f27933a && this.b == dVar.b && this.f27934c == dVar.f27934c && this.f27935d == dVar.f27935d && this.f27936e == dVar.f27936e && this.f27937f == dVar.f27937f && this.f27938g == dVar.f27938g && this.f27939h == dVar.f27939h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27939h.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.f27938g, com.swiggy.gandalf.widgets.v2.h.e(this.f27937f, com.swiggy.gandalf.widgets.v2.h.e(this.f27936e, (this.f27935d.hashCode() + w.c(com.swiggy.gandalf.widgets.v2.h.e(this.b, this.f27933a.hashCode() * 31, 31), 31, this.f27934c)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "BuildingPhotoComponentState(title=" + this.f27933a + ", images=" + this.b + ", isFeatureEnabled=" + this.f27934c + ", isValidState=" + this.f27935d + ", showCameraPermissionDialog=" + this.f27936e + ", photoDeleteTarget=" + this.f27937f + ", isViewerOpen=" + this.f27938g + ", viewerContent=" + this.f27939h + ")";
    }
}
