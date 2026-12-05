package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f10705a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10708e;

    public f0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f10708e = true;
        this.f10705a = viewGroup;
        this.b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation) {
        this.f10708e = true;
        if (this.f10706c) {
            return !this.f10707d;
        }
        if (!super.getTransformation(j2, transformation)) {
            this.f10706c = true;
            androidx.core.view.z.a(this.f10705a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f10706c;
        ViewGroup viewGroup = this.f10705a;
        if (z || !this.f10708e) {
            viewGroup.endViewTransition(this.b);
            this.f10707d = true;
        } else {
            this.f10708e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation, float f2) {
        this.f10708e = true;
        if (this.f10706c) {
            return !this.f10707d;
        }
        if (!super.getTransformation(j2, transformation, f2)) {
            this.f10706c = true;
            androidx.core.view.z.a(this.f10705a, this);
        }
        return true;
    }
}
