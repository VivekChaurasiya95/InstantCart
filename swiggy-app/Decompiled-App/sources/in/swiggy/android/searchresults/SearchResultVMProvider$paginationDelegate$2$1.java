package in.swiggy.android.searchresults;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchResultVMProvider$paginationDelegate$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        o0 o0Var = (o0) this.receiver;
        o0Var.E3 = false;
        if (!o0Var.D3 && (o0Var.p.p() instanceof o0)) {
            String strC4 = o0Var.C4();
            if (strC4.length() == 0) {
                strC4 = o0Var.s3;
                if (strC4 == null) {
                    strC4 = null;
                }
                if (strC4 == null) {
                    strC4 = "";
                }
            }
            String str = o0Var.F2;
            String str2 = o0Var.o3;
            Map mapC = o0Var.t3;
            if (mapC == null) {
                mapC = kotlin.collections.p0.c();
            }
            Map map = mapC;
            String str3 = o0Var.p3;
            String str4 = (String) o0Var.l3.invoke();
            o0.j5(o0Var, str, strC4, o0Var.N2, str2, map, null, false, str3, str4 == null ? "" : str4, null, o0Var.K2, false, o0Var.w3, o0Var.x3, false, null, o0Var.u3, null, null, false, null, 66031816);
        }
        return Unit.f87273a;
    }
}
