package in.swiggy.android.activities;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivity$initComposeHeaderView$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public HomeActivity$initComposeHeaderView$1(in.swiggy.android.feature.header.e eVar) {
        super(0, eVar, in.swiggy.android.feature.header.e.class, "onAnimationComplete", "onAnimationComplete()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((in.swiggy.android.feature.header.e) this.receiver).d();
        return Unit.f87273a;
    }
}
