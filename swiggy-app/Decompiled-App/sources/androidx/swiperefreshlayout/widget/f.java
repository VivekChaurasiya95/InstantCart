package androidx.swiperefreshlayout.widget;

import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12048a;
    public final /* synthetic */ View b;

    public /* synthetic */ f(View view, int i2) {
        this.f12048a = i2;
        this.b = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        l lVar;
        switch (this.f12048a) {
            case 0:
                m mVar = (m) this.b;
                if (!mVar.f12056c) {
                    mVar.f();
                } else {
                    mVar.y.setAlpha(255);
                    mVar.y.start();
                    if (mVar.D && (lVar = mVar.b) != null) {
                        lVar.a();
                    }
                    mVar.f12066m = mVar.s.getTop();
                }
                break;
            default:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.f12048a) {
            case 0:
                break;
            default:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.f12048a) {
            case 0:
                break;
            default:
                animation.getClass();
                this.b.setVisibility(0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
