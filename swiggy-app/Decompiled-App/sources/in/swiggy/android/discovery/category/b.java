package in.swiggy.android.discovery.category;

import androidx.databinding.ObservableArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b extends in.swiggy.android.commonsui.bindingadapters.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f41662a;

    public b(c cVar) {
        this.f41662a = cVar;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.h
    public final void b(int i2) {
        c cVar = this.f41662a;
        ObservableArrayList observableArrayList = cVar.v;
        if (((i2 < 0 || i2 >= observableArrayList.size()) ? null : observableArrayList) != null) {
            dagger.a aVar = cVar.f41663e;
            in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
            in.swiggy.android.bottombar.j jVar = (in.swiggy.android.bottombar.j) CollectionsKt.W(cVar.w.b, observableArrayList);
            String strU3 = c.U3(jVar != null ? jVar.f() : null);
            if (strU3 == null) {
                strU3 = "";
            }
            int i3 = i2 + 1;
            in.swiggy.android.bottombar.j jVar2 = (in.swiggy.android.bottombar.j) CollectionsKt.W(i2, observableArrayList);
            String strU4 = c.U3(jVar2 != null ? jVar2.f() : null);
            in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(strU3, "impression-bottom-bar", "category_bar", i3, strU4 == null ? "" : strU4, cVar.V3(i2));
            cVarS.getClass();
            ((in.swiggy.android.analytics.interfaces.a) aVar.get()).a(cVarS);
        }
    }
}
