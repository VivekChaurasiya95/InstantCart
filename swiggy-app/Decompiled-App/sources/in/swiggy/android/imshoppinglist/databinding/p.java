package in.swiggy.android.imshoppinglist.databinding;

import androidx.databinding.ObservableBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53050a;
    public in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f53050a) {
            case 0:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVar = this.b;
                gVar.f53311k.f(false);
                gVar.f53306f.f(false);
                String str = (String) gVar.f53309i.b;
                String strA = str != null ? str : "";
                for (in.swiggy.android.searchcommons.emoji.a aVar : gVar.f53304d) {
                    aVar.getClass();
                    strA.getClass();
                    strA = aVar.a(strA, true);
                }
                gVar.f53308h.f(strA);
                if (strA.length() >= gVar.b && StringsKt.u0(strA).toString().length() > 0) {
                    ((in.swiggy.android.imshoppinglist.shoppingListV2.search.h) gVar.f53302a.f29599d).invoke(strA, gVar.f53303c);
                }
                break;
            case 1:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVar2 = this.b;
                ObservableBoolean observableBoolean = gVar2.f53311k;
                observableBoolean.f(false);
                observableBoolean.b();
                ((in.swiggy.android.imshoppinglist.shoppingListV2.search.g) gVar2.f53302a.f29600e).invoke();
                break;
            default:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVar3 = this.b;
                gVar3.f53311k.f(false);
                gVar3.f53306f.f(false);
                String str2 = (String) gVar3.f53309i.b;
                gVar3.a(str2 != null ? str2 : "", true);
                break;
        }
        return null;
    }
}
