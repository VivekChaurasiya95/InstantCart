package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ShoppingListSearchViewModel$searchQueryViewModel$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        j jVar = (j) this.receiver;
        dagger.a aVar = jVar.f53288h;
        if (aVar == null) {
            Intrinsics.l("topFragmentProvider");
            throw null;
        }
        ShoppingListSearchFragmentName shoppingListSearchFragmentNameL = ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar.get())).l();
        if (str.length() == 0 && shoppingListSearchFragmentNameL == ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_AUTO_SUGGEST) {
            jVar.b4(c.f53197a);
        } else if (str.length() >= ((Number) jVar.f53293m.getF87262a()).intValue()) {
            jVar.f53289i = "store-menu-search-suggestion-list-instamart";
            n.w(ViewModelKt.getViewModelScope(jVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ShoppingListSearchViewModel$onQueryChanged$$inlined$ioScope$1(null, jVar, str), 2);
            ShoppingListSearchFragmentName shoppingListSearchFragmentName = ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_AUTO_SUGGEST;
            if (shoppingListSearchFragmentNameL != shoppingListSearchFragmentName) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("parentData", (ArrayList) jVar.s.getF87262a());
                jVar.b4(new b(shoppingListSearchFragmentName, bundle));
            }
        }
        return Unit.f87273a;
    }
}
