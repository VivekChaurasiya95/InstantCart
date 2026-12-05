package in.swiggy.android.feature.homevideopopup.ui;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import androidx.camera.view.n;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.r;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49174a;
    public final /* synthetic */ FloatingVideoFragment b;

    public /* synthetic */ h(FloatingVideoFragment floatingVideoFragment, int i2) {
        this.f49174a = i2;
        this.b = floatingVideoFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Window window;
        int i2 = this.f49174a;
        FloatingVideoFragment floatingVideoFragment = this.b;
        switch (i2) {
            case 0:
                floatingVideoFragment.U1();
                FragmentActivity activity = floatingVideoFragment.getActivity();
                HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                if (homeActivity != null && (window = homeActivity.getWindow()) != null) {
                    com.facebook.appevents.c.b0(window, false);
                    window.setStatusBarColor(0);
                    window.setNavigationBarColor(0);
                }
                in.swiggy.android.feature.homevideopopup.b bVar = floatingVideoFragment.y1;
                if (bVar != null) {
                    ((HomeActivity) bVar).w1().M.setVisibility(8);
                }
                floatingVideoFragment.R1(true);
                Path path = new Path();
                path.reset();
                path.moveTo(((w1) floatingVideoFragment.t1()).G.getX(), ((w1) floatingVideoFragment.t1()).G.getY());
                try {
                    androidx.compose.material.pullrefresh.a aVar = floatingVideoFragment.e2;
                    if (aVar == null) {
                        Intrinsics.l("ctrlPoint2");
                        throw null;
                    }
                    float f2 = aVar.f5831a;
                    if (aVar == null) {
                        Intrinsics.l("ctrlPoint2");
                        throw null;
                    }
                    float f3 = aVar.b;
                    androidx.compose.material.pullrefresh.a aVar2 = floatingVideoFragment.d2;
                    if (aVar2 == null) {
                        Intrinsics.l("ctrlPoint1");
                        throw null;
                    }
                    float f4 = aVar2.f5831a;
                    if (aVar2 == null) {
                        Intrinsics.l("ctrlPoint1");
                        throw null;
                    }
                    path.cubicTo(f2, f3, f4, aVar2.b, floatingVideoFragment.b2, floatingVideoFragment.c2);
                    ObjectAnimator duration = ObjectAnimator.ofMultiInt(floatingVideoFragment, "popupPosition", path).setDuration(300L);
                    duration.getClass();
                    duration.setInterpolator(new DecelerateInterpolator());
                    duration.start();
                    duration.addListener(new n(floatingVideoFragment, 14));
                    return;
                } catch (Exception e2) {
                    w.e("FloatingVideoFragment", e2.toString());
                    path.moveTo(floatingVideoFragment.b2, floatingVideoFragment.c2);
                }
                break;
            default:
                r rVar = floatingVideoFragment.P;
                if (rVar == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                rVar.v(true);
                FloatingVideoFragment.x1(floatingVideoFragment);
                return;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
