package in.swiggy.android.imshoppinglist.shoppingListV2.search.query;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.m;
import androidx.databinding.n;
import com.facebook.appevents.j;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f53301a;

    public f(g gVar) {
        this.f53301a = gVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        g gVar = this.f53301a;
        ObservableField observableField = gVar.f53309i;
        String str = (String) observableField.b;
        if (str == null) {
            str = "";
        }
        in.swiggy.dls.componentkit.searchbar.hint.b bVar = gVar.q;
        bVar.b.f82010a = str.length() == 0;
        gVar.q = bVar;
        if (str.length() > 200) {
            observableField.f(str.substring(0, 200));
            ObservableBoolean observableBoolean = gVar.f53310j;
            observableBoolean.f(true);
            observableBoolean.b();
            return;
        }
        CharSequence charSequence = (CharSequence) observableField.b;
        boolean zC = j.C(Boolean.valueOf(charSequence == null || charSequence.length() == 0));
        gVar.w.f(Boolean.valueOf(zC));
        kotlinx.coroutines.n.w((d0) gVar.n.getF87262a(), null, null, new ShoppingListSearchQueryViewModel$changeCrossButtonVisibility$1(gVar, zC, null), 3);
    }
}
