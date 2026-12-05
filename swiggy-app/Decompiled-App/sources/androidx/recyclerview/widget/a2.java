package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11385a = false;
    public final /* synthetic */ b2 b;

    public a2(b2 b2Var) {
        this.b = b2Var;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 == 0 && this.f11385a) {
            this.f11385a = false;
            this.b.i();
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.f11385a = true;
    }
}
