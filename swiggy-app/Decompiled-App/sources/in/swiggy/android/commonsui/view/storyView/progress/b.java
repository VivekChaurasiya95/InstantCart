package in.swiggy.android.commonsui.view.storyView.progress;

import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends ScaleAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32971a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32972c;

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation, float f2) {
        transformation.getClass();
        if (this.f32972c && this.f32971a == 0) {
            this.f32971a = j2 - getStartTime();
        }
        if (this.f32972c) {
            setStartTime(j2 - this.f32971a);
        }
        return super.getTransformation(j2, transformation, f2);
    }
}
