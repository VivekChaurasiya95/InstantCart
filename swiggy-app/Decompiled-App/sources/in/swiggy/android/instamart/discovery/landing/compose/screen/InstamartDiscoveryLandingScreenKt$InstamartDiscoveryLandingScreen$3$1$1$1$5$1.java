package in.swiggy.android.instamart.discovery.landing.compose.screen;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartDiscoveryLandingScreenKt$InstamartDiscoveryLandingScreen$3$1$1$1$5$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z1 z1VarU3 = ((g2) this.receiver).U3();
        if (z1VarU3.n != zBooleanValue) {
            z1VarU3.n = zBooleanValue;
            if (zBooleanValue) {
                kotlinx.coroutines.u1 u1Var = z1VarU3.f53943l;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                z1VarU3.f53933a.getClass();
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                in.swiggy.android.instamart_tooltip_kit.u.q();
                if (z1VarU3.f53938g.getValue() != null) {
                    z1VarU3.a(SpotlightDismissReason.SCROLL);
                }
            } else {
                z1VarU3.b();
            }
        }
        return Unit.f87273a;
    }
}
