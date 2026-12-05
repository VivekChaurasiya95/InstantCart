package in.swiggy.android.compose.screen.host;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuNavEntry$Content$14$1$1 extends FunctionReferenceImpl implements Function2<MenuTooltipObstruction, in.swiggy.android.widget.compose.kit.c, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MenuTooltipObstruction menuTooltipObstruction = (MenuTooltipObstruction) obj;
        in.swiggy.android.widget.compose.kit.c cVar = (in.swiggy.android.widget.compose.kit.c) obj2;
        menuTooltipObstruction.getClass();
        ig igVar = (ig) this.receiver;
        igVar.getClass();
        LinkedHashMap linkedHashMap = igVar.f35079k;
        if (cVar == null) {
            linkedHashMap.remove(menuTooltipObstruction);
        } else {
            linkedHashMap.put(menuTooltipObstruction, cVar);
        }
        return Unit.f87273a;
    }
}
