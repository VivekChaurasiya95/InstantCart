package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83595a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f83596c;

    public /* synthetic */ w(View view, float f2, int i2) {
        this.f83595a = i2;
        this.b = view;
        this.f83596c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f83595a;
        float f2 = this.f83596c;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                ((FrameLayout) view).setScaleX(f2);
                break;
            case 1:
                animator.getClass();
                ((FrameLayout) view).setScaleY(f2);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f83595a) {
            case 2:
                animator.getClass();
                int i2 = in.swiggy.android.widget_instamart_item.e.switch_health_tag_animator;
                View view = this.b;
                if (view.getTag(i2) == animator) {
                    view.setTag(in.swiggy.android.widget_instamart_item.e.switch_health_tag_animator, null);
                    if (this.f83596c == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        in.swiggy.android.imPdp.i.b(view);
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }
}
