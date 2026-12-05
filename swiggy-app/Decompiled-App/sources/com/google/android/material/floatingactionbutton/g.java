package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22151a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f22153d;

    public g(j jVar) {
        this.f22153d = jVar;
    }

    public abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f2 = (int) this.f22152c;
        i iVar = this.f22153d.b;
        if (iVar != null) {
            iVar.k(f2);
        }
        this.f22151a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z = this.f22151a;
        j jVar = this.f22153d;
        if (!z) {
            i iVar = jVar.b;
            this.b = iVar == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : iVar.f22313a.f22312m;
            this.f22152c = a();
            this.f22151a = true;
        }
        float f2 = this.b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f22152c - f2)) + f2);
        i iVar2 = jVar.b;
        if (iVar2 != null) {
            iVar2.k(animatedFraction);
        }
    }
}
