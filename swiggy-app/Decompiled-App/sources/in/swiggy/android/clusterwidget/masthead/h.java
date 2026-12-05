package in.swiggy.android.clusterwidget.masthead;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31252a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f31253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f31254d;

    public /* synthetic */ h(View view, i iVar, View view2, int i2) {
        this.f31252a = i2;
        this.b = view;
        this.f31253c = iVar;
        this.f31254d = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f31252a;
        i iVar = this.f31253c;
        View view = this.f31254d;
        switch (i2) {
            case 0:
                if (iVar.y.b && view.isAttachedToWindow()) {
                    iVar.A(view);
                    iVar.C();
                    break;
                }
                break;
            default:
                if (iVar.y.b && view.isAttachedToWindow()) {
                    iVar.A(view);
                    iVar.C();
                    break;
                }
                break;
        }
    }
}
