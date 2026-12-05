package in.swiggy.matchhours.ui.animation.expand;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.matchhours.ui.animation.i;
import java.util.Arrays;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.k;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.matchhours.ui.animation.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f85185a;
    public final in.swiggy.matchhours.ui.animation.crossIcon.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.matchhours.ui.animation.message.a f85186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f85187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f85188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObjectAnimator f85189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AnimatorSet f85190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f85191h;

    public b(c cVar, in.swiggy.matchhours.ui.animation.crossIcon.a aVar, in.swiggy.matchhours.ui.animation.message.a aVar2) {
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f85185a = cVar;
        this.b = aVar;
        this.f85186c = aVar2;
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void a() {
        try {
            k kVar = Result.b;
            for (Animator animator : a0.j(this.f85188e, this.f85189f, this.f85190g, this.f85187d, this.f85191h)) {
                if (animator instanceof ObjectAnimator) {
                    ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                    objectAnimator.removeAllListeners();
                    objectAnimator.end();
                    objectAnimator.cancel();
                } else if (animator instanceof AnimatorSet) {
                    b0.v((AnimatorSet) animator);
                }
            }
            this.f85188e = null;
            this.f85189f = null;
            this.f85190g = null;
            this.f85187d = null;
            this.f85191h = null;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void b() {
        View view = this.f85185a.f85192a;
        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setPivotX(view.getWidth());
        this.b.b();
        in.swiggy.matchhours.ui.animation.b.f85178a.remove(this);
    }

    public final void c(i iVar) {
        c cVar = this.f85185a;
        View view = cVar.f85192a;
        View view2 = cVar.f85192a;
        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setPivotX(view.getWidth());
        TextView textView = cVar.b;
        textView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        textView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        AnimatorSet animatorSet = this.f85187d;
        if (animatorSet != null) {
            animatorSet.end();
        }
        ObjectAnimator objectAnimator = this.f85188e;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "scaleX", Arrays.copyOf(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 2));
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f85188e = objectAnimatorOfFloat;
        ObjectAnimator objectAnimator2 = this.f85189f;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", Arrays.copyOf(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 2));
        objectAnimatorOfFloat2.getClass();
        objectAnimatorOfFloat2.setDuration(200L);
        this.f85189f = objectAnimatorOfFloat2;
        AnimatorSet animatorSet2 = this.f85190g;
        if (animatorSet2 != null) {
            animatorSet2.end();
        }
        in.swiggy.matchhours.ui.animation.message.a aVar = this.f85186c;
        in.swiggy.matchhours.ui.animation.message.b bVar = aVar.f85213a;
        AnimatorSet animatorSet3 = aVar.f85215d;
        if (animatorSet3 != null) {
            animatorSet3.end();
        }
        TextView textView2 = bVar.f85216a;
        textView2.setTranslationX(textView2.getWidth() * 0.1f);
        textView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView2, "translationX", Arrays.copyOf(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 1));
        objectAnimatorOfFloat3.getClass();
        objectAnimatorOfFloat3.setDuration(400L);
        objectAnimatorOfFloat3.setStartDelay(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView2, "alpha", Arrays.copyOf(new float[]{1.0f}, 1));
        objectAnimatorOfFloat4.getClass();
        objectAnimatorOfFloat4.setDuration(300L);
        objectAnimatorOfFloat4.setStartDelay(200L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat3);
        aVar.f85215d = animatorSet4;
        this.f85190g = animatorSet4;
        animatorSet4.addListener(new a(iVar, 0));
        AnimatorSet animatorSet5 = this.f85191h;
        if (animatorSet5 != null) {
            animatorSet5.end();
        }
        this.f85191h = this.b.c();
        ObjectAnimator objectAnimator3 = this.f85188e;
        if (objectAnimator3 != null) {
            objectAnimator3.addListener(new androidx.appcompat.widget.c(this, 28));
        }
        AnimatorSet animatorSet6 = new AnimatorSet();
        animatorSet6.playTogether(this.f85189f);
        animatorSet6.play(this.f85190g).after(this.f85188e);
        this.f85187d = animatorSet6;
        animatorSet6.start();
    }
}
