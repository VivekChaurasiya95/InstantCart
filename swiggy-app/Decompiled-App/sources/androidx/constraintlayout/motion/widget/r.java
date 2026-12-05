package androidx.constraintlayout.motion.widget;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9386a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ r(int i2, ViewGroup viewGroup) {
        this.f9386a = i2;
        this.b = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9386a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                ((MotionLayout) viewGroup).c0.a();
                break;
            case 1:
                ((MotionLayout) viewGroup).c0.a();
                break;
            default:
                viewGroup.setNestedScrollingEnabled(true);
                break;
        }
    }
}
