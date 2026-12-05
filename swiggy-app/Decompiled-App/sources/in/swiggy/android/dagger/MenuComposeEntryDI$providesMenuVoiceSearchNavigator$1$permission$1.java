package in.swiggy.android.dagger;

import in.swiggy.android.compose.screen.host.xd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeEntryDI$providesMenuVoiceSearchNavigator$1$permission$1 extends FunctionReferenceImpl implements Function1<Function1<? super Boolean, ? extends Unit>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Function1 function1 = (Function1) obj;
        function1.getClass();
        xd xdVar = (xd) this.receiver;
        androidx.compose.runtime.h1 h1Var = xdVar.f35907a;
        androidx.activity.compose.r rVar = xdVar.b;
        h1Var.setValue(function1);
        rVar.a("android.permission.RECORD_AUDIO");
        return Unit.f87273a;
    }
}
