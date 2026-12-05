package in.swiggy.android.mxn.feature.container;

import android.animation.Animator;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.mxn.feature.container.model.AnimationStatus;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58443a;
    public final /* synthetic */ CardContainerWidget b;

    public /* synthetic */ d(CardContainerWidget cardContainerWidget, int i2) {
        this.f58443a = i2;
        this.b = cardContainerWidget;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f58443a) {
            case 0:
            case 1:
                break;
            default:
                animator.getClass();
                in.swiggy.android.mxn.feature.container.model.b bVar = this.b.v;
                if (bVar != null) {
                    bVar.a(AnimationStatus.COMPLETED);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f58443a;
        CardContainerWidget cardContainerWidget = this.b;
        switch (i2) {
            case 0:
                cardContainerWidget.w.z.setBackgroundColor(0);
                break;
            case 1:
                cardContainerWidget.w.z.setBackgroundColor(0);
                break;
            default:
                animator.getClass();
                in.swiggy.android.mxn.feature.container.model.b bVar = cardContainerWidget.v;
                if (bVar != null) {
                    bVar.a(AnimationStatus.COMPLETED);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f58443a) {
            case 0:
            case 1:
                break;
            default:
                animator.getClass();
                in.swiggy.android.mxn.feature.container.model.b bVar = this.b.v;
                if (bVar != null) {
                    bVar.a(AnimationStatus.COMPLETED);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f58443a;
        CardContainerWidget cardContainerWidget = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = cardContainerWidget.w.z;
                recyclerView.getClass();
                androidx.work.impl.utils.a.q(recyclerView, false);
                break;
            case 1:
                RecyclerView recyclerView2 = cardContainerWidget.w.z;
                recyclerView2.getClass();
                androidx.work.impl.utils.a.q(recyclerView2, false);
                break;
            default:
                animator.getClass();
                in.swiggy.android.mxn.feature.container.model.b bVar = cardContainerWidget.v;
                if (bVar != null) {
                    bVar.a(AnimationStatus.COMPLETED);
                }
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }
}
