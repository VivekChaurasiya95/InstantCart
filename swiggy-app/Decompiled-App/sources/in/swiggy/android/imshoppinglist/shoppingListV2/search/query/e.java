package in.swiggy.android.imshoppinglist.shoppingListV2.search.query;

import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import androidx.databinding.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f53300a;

    public e(g gVar) {
        this.f53300a = gVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        g gVar = this.f53300a;
        boolean z = gVar.f53306f.b;
        ObservableInt observableInt = gVar.f53305e;
        if (z) {
            observableInt.f(in.swiggy.android.commonapp_kit.c.im_search_bar_bg);
        } else {
            observableInt.f(in.swiggy.android.commonapp_kit.c.im_search_bar_bg);
        }
    }
}
