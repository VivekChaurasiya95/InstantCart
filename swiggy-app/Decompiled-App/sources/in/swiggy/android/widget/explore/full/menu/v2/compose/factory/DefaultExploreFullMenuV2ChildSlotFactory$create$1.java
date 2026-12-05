package in.swiggy.android.widget.explore.full.menu.v2.compose.factory;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultExploreFullMenuV2ChildSlotFactory$create$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        b bVar2 = (b) this.receiver;
        in.swiggy.android.widget.explore.full.menu.v2.compose.kit.b bVar3 = bVar2.f71387a;
        if (bVar.equals(in.swiggy.android.widget.explore.full.menu.v2.compose.kit.c.f71402a)) {
            bVar3.f71401h.invoke();
            Map map = bVar2.f71389d;
            if (map != null && bVar3.f71399f != null) {
                bVar2.b.d(bVar2.b.s("explore", "click-favorite-restaurant-item-see-all", "", 10000, "explore", map));
            }
        }
        return Unit.f87273a;
    }
}
