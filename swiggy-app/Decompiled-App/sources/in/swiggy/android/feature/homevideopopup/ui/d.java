package in.swiggy.android.feature.homevideopopup.ui;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.commonapp.databinding.w1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49170a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f49170a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f49170a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                FloatingVideoFragment floatingVideoFragment = (FloatingVideoFragment) obj;
                Object parent = ((w1) floatingVideoFragment.t1()).G.getParent();
                if (parent instanceof View) {
                    View view = (View) parent;
                    in.swiggy.android.feature.homevideopopup.model.b bVar = new in.swiggy.android.feature.homevideopopup.model.b(view.getBottom(), view.getRight());
                    org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(23, new FloatingVideoFragment$setDragListener$1$videoGestureActions$1(2, floatingVideoFragment, FloatingVideoFragment.class, "exitPlayer", "exitPlayer(ZLin/swiggy/android/feature/homevideopopup/model/VideoEndReason;)V", 0), new FloatingVideoFragment$setDragListener$1$videoGestureActions$2(0, floatingVideoFragment, FloatingVideoFragment.class, "expandPlayer", "expandPlayer()V", 0), new FloatingVideoFragment$setDragListener$1$videoGestureActions$3(0, floatingVideoFragment, FloatingVideoFragment.class, "togglePlayPauseButton", "togglePlayPauseButton()V", 0));
                    in.swiggy.android.feature.homevideopopup.d dVar = floatingVideoFragment.g1;
                    if (dVar == null) {
                        Intrinsics.l("mediaPlayerWrapper");
                        throw null;
                    }
                    in.swiggy.android.feature.homevideopopup.gesture.a aVar = new in.swiggy.android.feature.homevideopopup.gesture.a(dVar, eVar, floatingVideoFragment.H1(), floatingVideoFragment.I1().b4().getRequestId(), floatingVideoFragment.f2);
                    in.swiggy.android.feature.dbbpopup.view.adapter.e eVar2 = new in.swiggy.android.feature.dbbpopup.view.adapter.e(aVar, bVar, floatingVideoFragment.I1().f49123h, floatingVideoFragment.L1());
                    Context context = floatingVideoFragment.getF30397e();
                    if (context != null) {
                        ((w1) floatingVideoFragment.t1()).G.setOnTouchListener(new in.swiggy.android.feature.homevideopopup.gesture.b(new GestureDetector(context, eVar2), bVar, floatingVideoFragment.I1().f49123h, new FloatingVideoFragment$setDragListener$1$1$videoViewTouchListener$1(1, aVar, in.swiggy.android.feature.homevideopopup.gesture.a.class, "pauseVideo", "pauseVideo(Z)V", 0)));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout = ((w1) ((FloatingVideoFragment) obj).t1()).J;
                frameLayout.getClass();
                androidx.work.impl.utils.a.f(frameLayout, false);
                return;
            case 2:
                ((FloatingVideoFragment) obj).V1();
                return;
            case 3:
                ((FloatingVideoFragment) obj).P1();
                return;
            default:
                int i3 = RoundCornerProgressBarView.f49158j;
                ((RoundCornerProgressBarView) obj).b();
                return;
        }
    }
}
