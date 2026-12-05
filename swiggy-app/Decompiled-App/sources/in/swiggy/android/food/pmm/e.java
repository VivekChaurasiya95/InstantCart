package in.swiggy.android.food.pmm;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.food.databinding.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51029a;
    public final /* synthetic */ i b;

    public /* synthetic */ e(i iVar, int i2) {
        this.f51029a = i2;
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        int i3 = this.f51029a;
        i iVar = this.b;
        switch (i3) {
            case 0:
                iVar.d(AiSearchPmmAction.AUTO_DISMISS);
                break;
            case 1:
                boolean z = iVar.f51036c;
                t tVar = iVar.f51035a;
                if (!z && iVar.isAttachedToWindow()) {
                    Function0 function0 = iVar.f51038e;
                    if ((function0 != null ? (View) function0.invoke() : null) == null && (i2 = iVar.f51040g) < 20) {
                        iVar.f51040g = i2 + 1;
                        iVar.postDelayed(iVar.r, 50L);
                    } else {
                        iVar.g();
                        e eVar = iVar.q;
                        long j2 = iVar.b - 300;
                        if (j2 < 0) {
                            j2 = 0;
                        }
                        iVar.postDelayed(eVar, j2);
                        h hVar = iVar.f51042i;
                        if (hVar != null) {
                            h hVar2 = iVar.f51041h != null ? hVar : null;
                            if (hVar2 != null) {
                                iVar.a(hVar2, 603L);
                            }
                        }
                        ViewPropertyAnimator duration = iVar.animate().alpha(1.0f).setDuration(603L);
                        PathInterpolator pathInterpolator = i.s;
                        duration.setInterpolator(pathInterpolator).start();
                        ((FrameLayout) tVar.f50788e).animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(500L).setDuration(300L).setInterpolator(pathInterpolator).start();
                        tVar.f50786c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(600L).setDuration(300L).setInterpolator(pathInterpolator).withEndAction(new e(iVar, 3)).start();
                    }
                    break;
                }
                break;
            case 2:
                if (!iVar.f51036c) {
                    iVar.g();
                }
                break;
            default:
                t tVar2 = iVar.f51035a;
                if (!iVar.f51036c && iVar.isAttachedToWindow()) {
                    ((DLSLottieAnimationView) tVar2.f50789f).j();
                    final AiSearchPmmNeonBorderView aiSearchPmmNeonBorderView = (AiSearchPmmNeonBorderView) tVar2.f50792i;
                    ValueAnimator valueAnimator = aiSearchPmmNeonBorderView.f51006i;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    aiSearchPmmNeonBorderView.f51005h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    valueAnimatorOfFloat.setDuration(1200L);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.food.pmm.d
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            int i4 = AiSearchPmmNeonBorderView.f50998l;
                            float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator2)).floatValue();
                            AiSearchPmmNeonBorderView aiSearchPmmNeonBorderView2 = aiSearchPmmNeonBorderView;
                            aiSearchPmmNeonBorderView2.f51005h = fFloatValue;
                            aiSearchPmmNeonBorderView2.invalidate();
                        }
                    });
                    valueAnimatorOfFloat.start();
                    aiSearchPmmNeonBorderView.f51006i = valueAnimatorOfFloat;
                    break;
                }
                break;
        }
    }
}
