package in.swiggy.android.searchcommons;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63481a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f63483d;

    public /* synthetic */ a(View view, int i2, Function0 function0, int i3) {
        this.f63481a = i3;
        this.b = view;
        this.f63482c = i2;
        this.f63483d = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f63481a;
        Function0 lVar = this.f63483d;
        int i3 = this.f63482c;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ViewPropertyAnimator viewPropertyAnimatorTranslationX = view.animate().setStartDelay(300L).setDuration((long) (((double) i3) * 1.6d)).setInterpolator(new LinearInterpolator()).translationX(i3);
                viewPropertyAnimatorTranslationX.getClass();
                viewPropertyAnimatorTranslationX.withEndAction(new a(view, i3, lVar, 1));
                break;
            default:
                view.setX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ViewPropertyAnimator viewPropertyAnimatorTranslationX2 = view.animate().setStartDelay(300L).setDuration((long) (((double) i3) * 1.6d)).setInterpolator(new LinearInterpolator()).translationX(i3);
                viewPropertyAnimatorTranslationX2.getClass();
                if (lVar == null) {
                    lVar = new in.swiggy.android.pnrscan_kit.l(19);
                }
                viewPropertyAnimatorTranslationX2.withEndAction(new androidx.compose.foundation.text.contextmenu.internal.c(10, lVar));
                break;
        }
    }
}
