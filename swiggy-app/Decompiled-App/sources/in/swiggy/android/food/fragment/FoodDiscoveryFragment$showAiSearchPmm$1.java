package in.swiggy.android.food.fragment;

import android.view.View;
import androidx.databinding.z;
import in.swiggy.android.food.databinding.k;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.s;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragment$showAiSearchPmm$1 extends FunctionReferenceImpl implements Function0<View> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.food.databinding.g gVar;
        in.swiggy.android.food.databinding.f fVar;
        in.swiggy.android.food.databinding.g gVar2;
        in.swiggy.android.food.databinding.f fVar2;
        FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) this.receiver;
        int i2 = FoodDiscoveryFragment.m2;
        z zVar = (z) ((k) foodDiscoveryFragment.t1()).G.b;
        Object obj = null;
        in.swiggy.android.food.databinding.a aVar = zVar instanceof in.swiggy.android.food.databinding.a ? (in.swiggy.android.food.databinding.a) zVar : null;
        z zVar2 = (z) ((k) foodDiscoveryFragment.t1()).H.b;
        in.swiggy.android.food.databinding.b bVar = zVar2 instanceof in.swiggy.android.food.databinding.b ? (in.swiggy.android.food.databinding.b) zVar2 : null;
        kotlin.sequences.f fVar3 = new kotlin.sequences.f(s.g(x.r(new SearchBarItem[]{(aVar == null || (gVar2 = aVar.C) == null || (fVar2 = gVar2.w) == null) ? null : fVar2.x, (bVar == null || (gVar = bVar.A) == null || (fVar = gVar.w) == null) ? null : fVar.x})));
        while (fVar3.hasNext()) {
            Object next = fVar3.next();
            SearchBarItem searchBarItem = (SearchBarItem) next;
            if (searchBarItem.isShown() && searchBarItem.getWidth() > 0 && searchBarItem.getHeight() > 0) {
                obj = next;
                break;
            }
        }
        return (View) obj;
    }
}
