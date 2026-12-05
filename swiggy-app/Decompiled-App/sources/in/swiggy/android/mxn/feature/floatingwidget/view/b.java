package in.swiggy.android.mxn.feature.floatingwidget.view;

import android.view.animation.Animation;
import in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58854a;
    public final /* synthetic */ FloatyWidgetView b;

    public /* synthetic */ b(FloatyWidgetView floatyWidgetView, int i2) {
        this.f58854a = i2;
        this.b = floatyWidgetView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.f58854a;
        FloatyWidgetView floatyWidgetView = this.b;
        switch (i2) {
            case 0:
                floatyWidgetView.setEnabled(true);
                floatyWidgetView.setVisibility(8);
                break;
            default:
                e eVar = floatyWidgetView.f58851c;
                if (eVar != null) {
                    eVar.f58860c.f(true);
                }
                floatyWidgetView.setEnabled(true);
                floatyWidgetView.f58850a = false;
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.f58854a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f58854a;
        FloatyWidgetView floatyWidgetView = this.b;
        switch (i2) {
            case 0:
                floatyWidgetView.setEnabled(false);
                floatyWidgetView.setVisibility(0);
                break;
            default:
                e eVar = floatyWidgetView.f58851c;
                if (eVar != null) {
                    eVar.f58860c.f(false);
                }
                floatyWidgetView.setEnabled(false);
                floatyWidgetView.setVisibility(0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
