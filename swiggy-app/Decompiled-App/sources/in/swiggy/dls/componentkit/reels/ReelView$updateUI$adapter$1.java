package in.swiggy.dls.componentkit.reels;

import android.os.Handler;
import com.payu.threedsui.constants.UIConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ReelView$updateUI$adapter$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final ReelView reelView = (ReelView) this.receiver;
        reelView.isTouchedByUser = true;
        Handler handler = reelView.resetScrollHandler;
        handler.removeCallbacksAndMessages(null);
        reelView.autoScrollHandler.removeCallbacksAndMessages(null);
        handler.postDelayed(new Runnable() { // from class: in.swiggy.dls.componentkit.reels.h
            @Override // java.lang.Runnable
            public final void run() {
                ReelView reelView2 = reelView;
                reelView2.isTouchedByUser = false;
                reelView2.autoScrollHandler.postDelayed(reelView2.n, 3000L);
            }
        }, UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
        return Unit.f87273a;
    }
}
