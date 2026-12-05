package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11566a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11567c;

    public v(x xVar) {
        this.f11566a = 0;
        this.f11567c = xVar;
        this.b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f11566a) {
            case 0:
                this.b = true;
                break;
            case 1:
                this.b = true;
                break;
            case 2:
                animator.getClass();
                this.b = true;
                break;
            case 3:
                animator.getClass();
                this.b = true;
                break;
            default:
                animator.getClass();
                this.b = true;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f11566a;
        Object obj = this.f11567c;
        switch (i2) {
            case 0:
                x xVar = (x) obj;
                if (this.b) {
                    this.b = false;
                } else if (((Float) xVar.z.getAnimatedValue()).floatValue() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    xVar.A = 2;
                    xVar.s.invalidate();
                } else {
                    xVar.A = 0;
                    xVar.i(0);
                }
                break;
            case 1:
                com.google.android.material.floatingactionbutton.h hVar = (com.google.android.material.floatingactionbutton.h) obj;
                hVar.s = 0;
                hVar.n = null;
                if (!this.b) {
                    hVar.t.a(4, false);
                }
                break;
            case 2:
                animator.getClass();
                if (!this.b) {
                    ((Function0) ((androidx.compose.runtime.h1) obj).getValue()).invoke();
                }
                break;
            case 3:
                animator.getClass();
                in.swiggy.android.mndutils.litemode.e eVar = (in.swiggy.android.mndutils.litemode.e) obj;
                eVar.o = null;
                if (!this.b) {
                    eVar.R3(1.0f);
                }
                break;
            default:
                in.swiggy.android.widget.instamart.item.component.u0 u0Var = (in.swiggy.android.widget.instamart.item.component.u0) obj;
                animator.getClass();
                if (!this.b) {
                    u0Var.a(true);
                    u0Var.f74104a.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L).withEndAction(new in.swiggy.android.imOverlay.ui.b(u0Var, 28)).start();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f11566a) {
            case 1:
                com.google.android.material.floatingactionbutton.h hVar = (com.google.android.material.floatingactionbutton.h) this.f11567c;
                hVar.t.a(0, false);
                hVar.s = 1;
                hVar.n = animator;
                this.b = false;
                break;
            case 2:
                animator.getClass();
                this.b = false;
                break;
            case 3:
            default:
                super.onAnimationStart(animator);
                break;
            case 4:
                animator.getClass();
                this.b = false;
                break;
        }
    }

    public /* synthetic */ v(Object obj, int i2) {
        this.f11566a = i2;
        this.f11567c = obj;
    }
}
