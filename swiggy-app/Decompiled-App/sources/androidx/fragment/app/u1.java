package androidx.fragment.app;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10798a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10802f;

    public u1(com.google.android.material.transition.platform.g gVar, View view, com.google.android.material.transition.platform.f fVar, View view2, View view3) {
        this.f10802f = gVar;
        this.b = view;
        this.f10799c = fVar;
        this.f10800d = view2;
        this.f10801e = view3;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        int i2 = this.f10798a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        switch (this.f10798a) {
            case 0:
                transition.removeListener(this);
                break;
            default:
                ((com.google.android.material.transition.platform.g) this.f10802f).removeListener(this);
                ((View) this.f10800d).setAlpha(1.0f);
                ((View) this.f10801e).setAlpha(1.0f);
                ((View) this.b).getOverlay().remove((com.google.android.material.transition.platform.f) this.f10799c);
                break;
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        int i2 = this.f10798a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        int i2 = this.f10798a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        int i2 = this.f10798a;
        Object obj = this.f10801e;
        Object obj2 = this.f10800d;
        Object obj3 = this.f10799c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                v1 v1Var = (v1) this.f10802f;
                if (obj4 != null) {
                    v1Var.v(obj4, (ArrayList) obj2, null);
                }
                if (obj3 != null) {
                    v1Var.v(obj3, (ArrayList) obj, null);
                }
                break;
            default:
                ((View) obj4).getOverlay().add((com.google.android.material.transition.platform.f) obj3);
                ((View) obj2).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ((View) obj).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
    }

    public u1(v1 v1Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f10802f = v1Var;
        this.b = obj;
        this.f10800d = arrayList;
        this.f10799c = obj2;
        this.f10801e = arrayList2;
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
}
