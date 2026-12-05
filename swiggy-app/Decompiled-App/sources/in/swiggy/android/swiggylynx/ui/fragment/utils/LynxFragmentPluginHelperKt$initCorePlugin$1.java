package in.swiggy.android.swiggylynx.ui.fragment.utils;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import io.reactivex.processors.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LynxFragmentPluginHelperKt$initCorePlugin$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String str = (String) obj;
        str.getClass();
        LynxFragment lynxFragment = (LynxFragment) this.receiver;
        lynxFragment.getClass();
        if (StringsKt.K(str, "explore", false)) {
            c cVar = lynxFragment.T1;
            if (cVar == null) {
                Intrinsics.l("searchSubmitFeedback");
                throw null;
            }
            cVar.t(str);
            lynxFragment.e0();
        } else if (StringsKt.K(str, "food-page", false)) {
            c cVar2 = lynxFragment.U1;
            if (cVar2 == null) {
                Intrinsics.l("hideRestoSubmitFeedback");
                throw null;
            }
            cVar2.t(str);
            lynxFragment.e0();
        } else {
            if (LynxFragment.class.isAnonymousClass()) {
                name = LynxFragment.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "LynxFragment";
            }
            w.l(name, new Exception("Invalid screen name for submit feedback"));
            lynxFragment.e0();
        }
        return Unit.f87273a;
    }
}
