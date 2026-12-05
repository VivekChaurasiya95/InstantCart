package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f863a;
    public final /* synthetic */ d2 b;

    public /* synthetic */ z1(d2 d2Var, int i2) {
        this.f863a = i2;
        this.b = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f863a;
        d2 d2Var = this.b;
        switch (i2) {
            case 0:
                r1 r1Var = d2Var.f648c;
                if (r1Var != null) {
                    r1Var.setListSelectionHidden(true);
                    r1Var.requestLayout();
                }
                break;
            default:
                r1 r1Var2 = d2Var.f648c;
                if (r1Var2 != null && r1Var2.isAttachedToWindow() && d2Var.f648c.getCount() > d2Var.f648c.getChildCount() && d2Var.f648c.getChildCount() <= d2Var.f658m) {
                    d2Var.y.setInputMethodMode(2);
                    d2Var.m();
                    break;
                }
                break;
        }
    }
}
