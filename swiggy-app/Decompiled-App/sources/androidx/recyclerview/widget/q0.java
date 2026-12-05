package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11534a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ q0(RecyclerView recyclerView, int i2) {
        this.f11534a = i2;
        this.b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f11534a;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                if (recyclerView.u && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.s) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.x) {
                        recyclerView.s();
                    } else {
                        recyclerView.w = true;
                    }
                    break;
                }
                break;
            default:
                a1 a1Var = recyclerView.M;
                if (a1Var != null) {
                    a1Var.h();
                }
                recyclerView.U1 = false;
                break;
        }
    }
}
