package in.swiggy.android.compose.screen.host;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionNavEntry$Content$21$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public final void e(boolean z) {
        x7 x7Var = (x7) this.receiver;
        x7Var.r = z;
        kotlinx.coroutines.d0 d0Var = x7Var.f35871g;
        if (!z) {
            kotlinx.coroutines.n.w(d0Var, null, null, new MealTooltipCoordinator$onScrollingChanged$1(x7Var, null), 3);
            return;
        }
        kotlinx.coroutines.n.j(d0Var.getCoroutineContext());
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        in.swiggy.android.instamart_tooltip_kit.u.q();
        x7Var.b();
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e(((Boolean) obj).booleanValue());
        return Unit.f87273a;
    }
}
