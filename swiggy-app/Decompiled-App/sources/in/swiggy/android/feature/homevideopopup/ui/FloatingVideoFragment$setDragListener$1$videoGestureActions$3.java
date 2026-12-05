package in.swiggy.android.feature.homevideopopup.ui;

import android.os.Handler;
import android.widget.FrameLayout;
import in.swiggy.android.commonapp.databinding.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FloatingVideoFragment$setDragListener$1$videoGestureActions$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FloatingVideoFragment floatingVideoFragment = (FloatingVideoFragment) this.receiver;
        Handler handler = floatingVideoFragment.m2;
        FrameLayout frameLayout = ((w1) floatingVideoFragment.t1()).J;
        frameLayout.getClass();
        if (frameLayout.getVisibility() == 0) {
            handler.removeCallbacksAndMessages(null);
            FrameLayout frameLayout2 = ((w1) floatingVideoFragment.t1()).J;
            frameLayout2.getClass();
            androidx.work.impl.utils.a.f(frameLayout2, false);
        } else {
            FrameLayout frameLayout3 = ((w1) floatingVideoFragment.t1()).J;
            frameLayout3.getClass();
            androidx.work.impl.utils.a.q(frameLayout3, false);
            handler.postDelayed(new d(floatingVideoFragment, 1), 5000L);
        }
        return Unit.f87273a;
    }
}
