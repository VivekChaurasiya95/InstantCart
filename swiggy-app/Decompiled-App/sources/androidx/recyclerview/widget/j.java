package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11482a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f11483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f11484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f11485e;

    public /* synthetic */ j(m mVar, k kVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i2) {
        this.f11482a = i2;
        this.f11485e = mVar;
        this.b = kVar;
        this.f11483c = viewPropertyAnimator;
        this.f11484d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f11482a;
        k kVar = this.b;
        m mVar = this.f11485e;
        View view = this.f11484d;
        ViewPropertyAnimator viewPropertyAnimator = this.f11483c;
        switch (i2) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                mVar.c(kVar.f11490a);
                mVar.r.remove(kVar.f11490a);
                mVar.n();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                mVar.c(kVar.b);
                mVar.r.remove(kVar.b);
                mVar.n();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f11482a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
