package in.swiggy.android.instamart;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import in.swiggy.android.mxn.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53408a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53409c;

    public /* synthetic */ b(View view, int i2, int i3) {
        this.f53408a = i3;
        this.b = view;
        this.f53409c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f53408a;
        int i3 = this.f53409c;
        View view = this.b;
        switch (i2) {
            case 0:
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), i3);
                valueAnimatorOfInt.setDuration(100L);
                valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 11));
                valueAnimatorOfInt.start();
                break;
            case 1:
                Object tag = view.getTag(k.smoothly_change_width_animator);
                ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    valueAnimator.cancel();
                }
                view.setTag(k.smoothly_change_width_animator, null);
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(view.getWidth(), i3);
                valueAnimatorOfInt2.setDuration(100L);
                valueAnimatorOfInt2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 17));
                valueAnimatorOfInt2.start();
                view.setTag(k.smoothly_change_width_animator, valueAnimatorOfInt2);
                break;
            case 2:
                if (view.getVisibility() == 0 && Intrinsics.e(view.getTag(in.swiggy.android.smart_filters.c.filter_suggestions_animation_signature_tag), Integer.valueOf(i3))) {
                    float height = view.getContext().getResources().getDisplayMetrics().density * 32.0f;
                    if (view.getHeight() > 0) {
                        height = view.getHeight();
                    }
                    view.setTranslationY(-height);
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator()).start();
                    break;
                }
                break;
            default:
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams.height = i3;
                    view.setLayoutParams(layoutParams);
                }
                break;
        }
    }
}
