package in.swiggy.android.widget.stackedDiscovery.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78576a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f78577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f78578d;

    public f(float f2, d dVar, g gVar) {
        this.f78577c = gVar;
        this.f78578d = dVar;
        this.b = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f78576a;
        Object obj = this.f78578d;
        float f2 = this.b;
        Object obj2 = this.f78577c;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                animator.getClass();
                g gVar = (g) obj2;
                if (!gVar.f78583e) {
                    gVar.e().getClass();
                    dVar.a(i.c(1.0f, f2));
                    dVar.c();
                    if (!gVar.f78582d) {
                        gVar.f78582d = true;
                        gVar.f78580a.invoke();
                    }
                    dVar.g();
                    break;
                }
                break;
            default:
                animator.getClass();
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) obj2;
                eVar.E = f2;
                ((FrameLayout) obj).setLayoutParams(eVar);
                break;
        }
    }

    public f(androidx.constraintlayout.widget.e eVar, float f2, FrameLayout frameLayout) {
        this.f78577c = eVar;
        this.b = f2;
        this.f78578d = frameLayout;
    }
}
