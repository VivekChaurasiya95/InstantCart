package in.swiggy.android.searchlanding.helper;

import android.transition.Transition;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.e;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63687a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f63687a = i2;
        this.b = obj;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        int i2 = this.f63687a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        int i2 = this.f63687a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                dVar.f63696j = true;
                View view = dVar.f63694h;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = dVar.f63695i;
                ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
                layoutParams.getClass();
                e eVar = (e) layoutParams;
                eVar.f9456l = dVar.b.f63686e;
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = ((Number) dVar.f63697k.getF87262a()).intValue();
                View view3 = dVar.f63695i;
                if (view3 != null) {
                    view3.setLayoutParams(eVar);
                }
                View view4 = dVar.f63695i;
                if (view4 != null) {
                    view4.requestLayout();
                }
                View view5 = dVar.f63695i;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                dVar.f63690d.invoke(Boolean.FALSE);
                break;
            case 1:
                break;
            case 2:
                d dVar2 = (d) obj;
                dVar2.f63690d.invoke(Boolean.TRUE);
                View view6 = dVar2.f63694h;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
                View view7 = dVar2.f63695i;
                if (view7 != null) {
                    view7.setVisibility(0);
                }
                break;
            case 3:
                break;
            default:
                ((androidx.fragment.app.c) obj).run();
                break;
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        int i2 = this.f63687a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        int i2 = this.f63687a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        View view;
        View view2;
        int i2 = this.f63687a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                d dVar = (d) obj;
                dVar.f63689c.invoke(Boolean.FALSE);
                if (dVar.f63691e && (view = dVar.f63694h) != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 3:
                d dVar2 = (d) obj;
                dVar2.f63689c.invoke(Boolean.TRUE);
                if (dVar2.f63691e && (view2 = dVar2.f63694h) != null) {
                    view2.setVisibility(0);
                    break;
                }
                break;
        }
    }

    private final void a(Transition transition) {
    }

    private final void b(Transition transition) {
    }

    private final void c(Transition transition) {
    }

    private final void d(Transition transition) {
    }

    private final void e(Transition transition) {
    }

    private final void f(Transition transition) {
    }

    private final void g(Transition transition) {
    }

    private final void h(Transition transition) {
    }

    private final void i(Transition transition) {
    }

    private final void j(Transition transition) {
    }

    private final void k(Transition transition) {
    }

    private final void l(Transition transition) {
    }

    private final void m(Transition transition) {
    }

    private final void n(Transition transition) {
    }

    private final void o(Transition transition) {
    }

    private final void p(Transition transition) {
    }

    private final void q(Transition transition) {
    }

    private final void r(Transition transition) {
    }

    private final void s(Transition transition) {
    }

    private final void t(Transition transition) {
    }
}
