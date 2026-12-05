package in.swiggy.android.swiggylynx.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LynxPluginHelperKt$initCorePlugin$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        LynxActivity lynxActivity = (LynxActivity) this.receiver;
        lynxActivity.getClass();
        if (StringsKt.K(str, "explore", false)) {
            io.reactivex.processors.c cVar = lynxActivity.G;
            if (cVar == null) {
                Intrinsics.l("searchSubmitFeedback");
                throw null;
            }
            cVar.t(str);
            lynxActivity.finish();
        } else if (StringsKt.K(str, "food-page", false)) {
            io.reactivex.processors.c cVar2 = lynxActivity.H;
            if (cVar2 == null) {
                Intrinsics.l("hideRestoSubmitFeedback");
                throw null;
            }
            cVar2.t(str);
            lynxActivity.finish();
        }
        return Unit.f87273a;
    }
}
