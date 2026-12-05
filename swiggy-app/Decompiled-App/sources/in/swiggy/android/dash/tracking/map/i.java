package in.swiggy.android.dash.tracking.map;

import android.animation.Animator;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41338a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41339c;

    public /* synthetic */ i(Object obj, int i2, int i3) {
        this.f41338a = i3;
        this.f41339c = obj;
        this.b = i2;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f41338a) {
            case 0:
                animator.getClass();
                animator.removeAllListeners();
                MapViewModel mapViewModel = (MapViewModel) this.f41339c;
                com.google.android.gms.maps.g gVar = mapViewModel.f41301g;
                int i2 = this.b;
                if (gVar != null) {
                    gVar.q(mapViewModel.f41306l, mapViewModel.f41307m, mapViewModel.o, i2);
                }
                mapViewModel.n = i2;
                break;
            case 1:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 2:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 3:
                animator.getClass();
                animator.removeAllListeners();
                break;
            default:
                animator.removeAllListeners();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f41338a;
        int i3 = this.b;
        Object obj = this.f41339c;
        switch (i2) {
            case 0:
                animator.getClass();
                ((MapViewModel) obj).n = i3;
                break;
            case 1:
                animator.getClass();
                super/*android.view.View*/.setVisibility(i3);
                break;
            case 2:
                animator.getClass();
                super/*android.view.View*/.setVisibility(i3);
                break;
            case 3:
                animator.getClass();
                super/*android.view.View*/.setVisibility(i3);
                break;
            default:
                super/*android.view.View*/.setVisibility(i3);
                break;
        }
    }
}
