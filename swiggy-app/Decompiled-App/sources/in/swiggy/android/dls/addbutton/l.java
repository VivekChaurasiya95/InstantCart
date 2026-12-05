package in.swiggy.android.dls.addbutton;

import android.animation.Animator;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43970a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f43971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f43972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.viewbinding.a f43973e;

    public l(AddItemButtonV2 addItemButtonV2, ConstraintLayout constraintLayout, in.swiggy.android.clusterwidget.databinding.g gVar, int i2) {
        this.f43971c = addItemButtonV2;
        this.f43972d = constraintLayout;
        this.f43973e = gVar;
        this.b = i2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f43970a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f43970a;
        androidx.viewbinding.a aVar = this.f43973e;
        int i3 = this.b;
        Object obj = this.f43971c;
        Object obj2 = this.f43972d;
        switch (i2) {
            case 0:
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) obj;
                addItemButtonV2.f43921j = false;
                ((ConstraintLayout) obj2).setVisibility(8);
                ((DLSLottieAnimationView) ((in.swiggy.android.clusterwidget.databinding.g) aVar).f31142d).setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (!addItemButtonV2.f43923l) {
                    addItemButtonV2.B(i3);
                }
                break;
            default:
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) obj2;
                if (((in.swiggy.android.track.v4.service.l) obj).p()) {
                    eVar.setMargins(0, 0, 16, i3);
                    ((in.swiggy.android.track.databinding.h) aVar).B.f10142e.setLayoutParams(eVar);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f43970a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f43970a;
    }

    public l(in.swiggy.android.track.v4.service.l lVar, androidx.constraintlayout.widget.e eVar, int i2, in.swiggy.android.track.databinding.h hVar) {
        this.f43971c = lVar;
        this.f43972d = eVar;
        this.b = i2;
        this.f43973e = hVar;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }
}
