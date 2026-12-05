package in.swiggy.android.compose.screen.host;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuNavEntry$Content$14$5$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ig igVar = (ig) this.receiver;
        if (igVar.q != zBooleanValue) {
            igVar.q = zBooleanValue;
            if (zBooleanValue) {
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                in.swiggy.android.instamart_tooltip_kit.u.q();
                if (igVar.f35081m) {
                    igVar.f();
                }
            }
        }
        return Unit.f87273a;
    }
}
