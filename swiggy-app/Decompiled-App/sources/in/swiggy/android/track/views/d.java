package in.swiggy.android.track.views;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67899a;
    public final /* synthetic */ RefreshAnimationView b;

    public /* synthetic */ d(RefreshAnimationView refreshAnimationView, int i2) {
        this.f67899a = i2;
        this.b = refreshAnimationView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f67899a;
        int i3 = 1;
        int i4 = 2;
        RefreshAnimationView refreshAnimationView = this.b;
        switch (i2) {
            case 0:
                int i5 = refreshAnimationView.f67878e + 1;
                refreshAnimationView.f67878e = i5;
                if (i5 == 1) {
                    refreshAnimationView.a();
                } else if (i5 >= 2) {
                    if (!refreshAnimationView.f67880g.f67335a) {
                        refreshAnimationView.f67875a.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withEndAction(new d(refreshAnimationView, i3)).start();
                    } else {
                        refreshAnimationView.a();
                    }
                }
                break;
            case 1:
                ImageView imageView = refreshAnimationView.f67875a;
                imageView.setVisibility(8);
                imageView.setAlpha(1.0f);
                ImageView imageView2 = refreshAnimationView.b;
                imageView2.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                imageView2.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                imageView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (refreshAnimationView.f67880g.b) {
                    TextView textView = refreshAnimationView.f67876c;
                    Property property = View.ALPHA;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat.setDuration(250L);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(refreshAnimationView.f67877d, (Property<TextView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    objectAnimatorOfFloat2.setDuration(250L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat);
                    animatorSet.play(objectAnimatorOfFloat2).after(objectAnimatorOfFloat);
                    animatorSet.start();
                    objectAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(refreshAnimationView, 20));
                }
                imageView2.setVisibility(0);
                imageView2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).withStartAction(new d(refreshAnimationView, i4)).withEndAction(new d(refreshAnimationView, 3)).start();
                break;
            case 2:
                in.swiggy.android.widget.grid.meals.view.di.a.C(refreshAnimationView.b, refreshAnimationView.f67882i);
                break;
            case 3:
                refreshAnimationView.b.postDelayed(new d(refreshAnimationView, 4), 1000L);
                break;
            case 4:
                refreshAnimationView.b.animate().scaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).scaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withStartAction(new d(refreshAnimationView, 5)).withEndAction(new d(refreshAnimationView, 6)).start();
                break;
            case 5:
                if (refreshAnimationView.f67880g.b) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(refreshAnimationView.getWidth(), refreshAnimationView.getPaddingEnd() + refreshAnimationView.getPaddingStart() + refreshAnimationView.f67875a.getWidth());
                    valueAnimatorOfInt.setStartDelay(150L);
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.setInterpolator(new androidx.interpolator.view.animation.b());
                    valueAnimatorOfInt.addUpdateListener(new e(refreshAnimationView, 1));
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(refreshAnimationView.f67877d, (Property<TextView, Float>) View.ALPHA, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat3.setDuration(300L);
                    objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.play(objectAnimatorOfFloat3).with(valueAnimatorOfInt);
                    animatorSet2.start();
                }
                break;
            default:
                refreshAnimationView.b.setVisibility(8);
                ImageView imageView3 = refreshAnimationView.f67875a;
                imageView3.setRotation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                imageView3.setVisibility(0);
                refreshAnimationView.f67879f = false;
                Function0 function0 = refreshAnimationView.f67881h;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
