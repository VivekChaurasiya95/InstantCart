package in.swiggy.android.feature.collection;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragmentViewModel$onPopupFacetSelected$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        HashMap map = (HashMap) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        map.getClass();
        k0 k0Var = (k0) this.receiver;
        k0Var.getClass();
        if (zBooleanValue) {
            k0Var.X5 = new HashMap();
        }
        in.swiggy.android.facets.a.Y(k0Var, map, str, null, false, 24);
        return Unit.f87273a;
    }
}
