package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9387a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public float b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f9389d;

    public s(MotionLayout motionLayout) {
        this.f9389d = motionLayout;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.f9389d.f9236d;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        float f3 = this.f9387a;
        float f4 = this.f9388c;
        MotionLayout motionLayout = this.f9389d;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f5 = f3 / f4;
            if (f5 < f2) {
                f2 = f5;
            }
            float f6 = f4 * f2;
            motionLayout.f9236d = f3 - f6;
            return ((f3 * f2) - ((f6 * f2) / 2.0f)) + this.b;
        }
        float f7 = (-f3) / f4;
        if (f7 < f2) {
            f2 = f7;
        }
        float f8 = f4 * f2;
        motionLayout.f9236d = f8 + f3;
        return ((f8 * f2) / 2.0f) + (f3 * f2) + this.b;
    }
}
