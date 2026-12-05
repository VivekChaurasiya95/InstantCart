package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: classes3.dex */
public class h extends g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9129m;

    public h(s sVar) {
        super(sVar);
        if (sVar instanceof m) {
            this.f9121e = DependencyNode$Type.HORIZONTAL_DIMENSION;
        } else {
            this.f9121e = DependencyNode$Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.g
    public final void d(int i2) {
        if (this.f9126j) {
            return;
        }
        this.f9126j = true;
        this.f9123g = i2;
        for (e eVar : this.f9127k) {
            eVar.a(eVar);
        }
    }
}
