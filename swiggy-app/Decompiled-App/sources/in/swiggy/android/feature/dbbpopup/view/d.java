package in.swiggy.android.feature.dbbpopup.view;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FYICrouton f48407a;
    public final /* synthetic */ boolean b;

    public d(FYICrouton fYICrouton, boolean z) {
        this.f48407a = fYICrouton;
        this.b = z;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        FYICrouton fYICrouton = this.f48407a;
        in.swiggy.android.feature.dbbpopup.datamodel.e eVar = fYICrouton.b;
        if (eVar != null) {
            eVar.f48315g.invoke(Boolean.valueOf(this.b));
        }
        fYICrouton.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
