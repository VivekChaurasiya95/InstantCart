package in.swiggy.android.widget.meals.compose.factory;

import in.swiggy.android.widget.meals.compose.kit.MealCartMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MealAddButtonComposeSlotFactory$Content$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        g gVar = (g) this.receiver;
        if (!gVar.o && (gVar.f74878j != null || CollectionsKt.p0(gVar.f74877i) != null)) {
            gVar.f74873e.invoke(new in.swiggy.android.widget.meals.compose.kit.b(gVar.f74870a, MealCartMutation.DECREMENT, new in.swiggy.android.widget.instamart.item.component.reels.b(gVar, 5)));
        }
        return Unit.f87273a;
    }
}
