package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.payu.threedsbase.constants.APIConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53281a;
    public final /* synthetic */ j b;

    public /* synthetic */ g(j jVar, int i2) {
        this.f53281a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer intOrNull;
        String string;
        int i2 = this.f53281a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                j jVar2 = this.b;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = new in.swiggy.android.accounts.fragmentservices.impl.e(new ShoppingListSearchViewModel$searchQueryViewModel$2$1(1, jVar2, j.class, "onQueryChanged", "onQueryChanged(Ljava/lang/String;)V", 0), new g(jVar2, 5), new h(jVar2), new g(jVar2, 6), 16);
                dagger.a aVar = jVar2.f53285e;
                if (aVar != null) {
                    return new in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g(eVar, ((Number) jVar2.f53293m.getF87262a()).intValue(), aVar);
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 1:
                dagger.a aVar2 = jVar.f53287g;
                if (aVar2 != null) {
                    return kotlinx.coroutines.flow.i.c(((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).f59993c);
                }
                Intrinsics.l("searchItemsState");
                throw null;
            case 2:
                String string2 = ((SharedPreferences) jVar.f53284d.get()).getString("im_search_query_length_xp", APIConstants.AUTH_OUTSIDE_PAYU);
                return Integer.valueOf((string2 == null || (intOrNull = StringsKt.toIntOrNull(string2)) == null) ? 2 : intOrNull.intValue());
            case 3:
                Bundle bundle = jVar.f57508a;
                Object obj = bundle != null ? bundle.get("parentData") : null;
                if (obj instanceof ArrayList) {
                    return (ArrayList) obj;
                }
                return null;
            case 4:
                Bundle bundle2 = jVar.f57508a;
                return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
            case 5:
                jVar.b4(c.f53197a);
                return Unit.f87273a;
            default:
                jVar.b4(new e(jVar.f53289i));
                return Unit.f87273a;
        }
    }
}
