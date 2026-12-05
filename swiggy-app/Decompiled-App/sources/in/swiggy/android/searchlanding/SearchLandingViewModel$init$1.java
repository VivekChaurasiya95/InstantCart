package in.swiggy.android.searchlanding;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchLandingViewModel$init$1 extends FunctionReferenceImpl implements Function2<List<? extends in.swiggy.android.mvvm.base.a>, Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        list.getClass();
        ((y) this.receiver).l4(list, zBooleanValue);
        return Unit.f87273a;
    }
}
