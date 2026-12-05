package in.swiggy.android.doeventdetail.ui;

import android.transition.Transition;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47054a;
    public final /* synthetic */ EventsDetailFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f47055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f47056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Interpolator f47057e;

    public /* synthetic */ i(EventsDetailFragment eventsDetailFragment, int i2, long j2, Interpolator interpolator, int i3) {
        this.f47054a = i3;
        this.b = eventsDetailFragment;
        this.f47055c = i2;
        this.f47056d = j2;
        this.f47057e = interpolator;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        int i2 = this.f47054a;
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        int i2 = this.f47054a;
        transition.getClass();
        switch (i2) {
            case 0:
                this.b.c1 = true;
                break;
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        int i2 = this.f47054a;
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        int i2 = this.f47054a;
        transition.getClass();
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        switch (this.f47054a) {
            case 0:
                transition.getClass();
                EventsDetailFragment eventsDetailFragment = this.b;
                View view = eventsDetailFragment.C0;
                Interpolator interpolator = this.f47057e;
                interpolator.getClass();
                EventsDetailFragment.A1(eventsDetailFragment, view, this.f47055c, this.f47056d, interpolator);
                break;
            default:
                EventsDetailFragment eventsDetailFragment2 = this.b;
                transition.getClass();
                try {
                    AppCompatImageView appCompatImageView = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment2.t1()).C;
                    appCompatImageView.getClass();
                    androidx.work.impl.utils.a.q(appCompatImageView, false);
                    ConstraintLayout constraintLayout = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment2.t1()).K;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(4);
                    break;
                } catch (Exception unused) {
                }
                View view2 = eventsDetailFragment2.C0;
                Interpolator interpolator2 = this.f47057e;
                interpolator2.getClass();
                EventsDetailFragment.A1(eventsDetailFragment2, view2, this.f47055c, this.f47056d, interpolator2);
                break;
        }
    }
}
