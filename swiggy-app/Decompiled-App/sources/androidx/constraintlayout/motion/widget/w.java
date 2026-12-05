package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9409a = Float.NaN;
    public float b = Float.NaN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9410c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9411d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f9412e;

    public w(MotionLayout motionLayout) {
        this.f9412e = motionLayout;
    }

    public final void a() {
        int i2 = this.f9410c;
        MotionLayout motionLayout = this.f9412e;
        if (i2 != -1 || this.f9411d != -1) {
            int i3 = this.f9411d;
            if (i2 == -1) {
                motionLayout.F(i3);
            } else if (i3 == -1) {
                motionLayout.setState(i2, -1, -1);
            } else {
                motionLayout.C(i2, i3);
            }
            motionLayout.setState(MotionLayout.TransitionState.SETUP);
        }
        boolean zIsNaN = Float.isNaN(this.b);
        float f2 = this.f9409a;
        if (zIsNaN) {
            if (Float.isNaN(f2)) {
                return;
            }
            motionLayout.setProgress(this.f9409a);
            return;
        }
        float f3 = this.b;
        if (motionLayout.isAttachedToWindow()) {
            motionLayout.setProgress(f2);
            motionLayout.setState(MotionLayout.TransitionState.MOVING);
            motionLayout.f9236d = f3;
            float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (f3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f4 = 1.0f;
                }
                motionLayout.q(f4);
            } else if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 != 1.0f) {
                if (f2 > 0.5f) {
                    f4 = 1.0f;
                }
                motionLayout.q(f4);
            }
        } else {
            if (motionLayout.c0 == null) {
                motionLayout.c0 = new w(motionLayout);
            }
            w wVar = motionLayout.c0;
            wVar.f9409a = f2;
            wVar.b = f3;
        }
        this.f9409a = Float.NaN;
        this.b = Float.NaN;
        this.f9410c = -1;
        this.f9411d = -1;
    }
}
