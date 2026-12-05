package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeViewModel$createMenuLoadingState$loaderViewModel$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        in.swiggy.android.analytics.interfaces.a aVar = ((pb) this.receiver).p;
        aVar.a(aVar.v(9999, "menu", "menu_loader_event", "", kotlin.collections.p0.i(new Pair("is_low_end_device", String.valueOf(zBooleanValue)))));
        return Unit.f87273a;
    }
}
