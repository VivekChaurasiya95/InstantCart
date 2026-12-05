package in.swiggy.android.dish.dishviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DishDetailsDataModel$addItemButtonDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        j jVar = (j) this.receiver;
        int i2 = jVar.b.b;
        t tVar = jVar.f43581c;
        if (i2 == 0) {
            tVar.a();
        } else {
            tVar.c();
        }
        return Unit.f87273a;
    }
}
