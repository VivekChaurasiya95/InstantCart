package in.swiggy.android.fragments.dynamicWidget;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicWidgetFragment$initWebViewBanner$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public DynamicWidgetFragment$initWebViewBanner$2(DynamicWidgetFragment dynamicWidgetFragment) {
        super(1, dynamicWidgetFragment, DynamicWidgetFragment.class, "dismissAfterDelay", "dismissAfterDelay(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
        dynamicWidgetFragment.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.commonsui.swipeslider.e(dynamicWidgetFragment, 27), jLongValue);
        return Unit.f87273a;
    }
}
