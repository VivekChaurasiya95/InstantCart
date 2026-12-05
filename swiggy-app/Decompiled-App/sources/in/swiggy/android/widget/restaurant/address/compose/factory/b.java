package in.swiggy.android.widget.restaurant.address.compose.factory;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.widget.compose.kit.o;
import java.util.Arrays;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f76766a;

    public b(in.swiggy.android.differentialapps.b bVar, in.swiggy.android.menu.impl.a aVar, k kVar, in.swiggy.android.tejas.feature.menu.restaddress.model.b bVar2) {
        ObservableBoolean observableBoolean;
        kVar.getClass();
        bVar.getClass();
        in.swiggy.android.tejas.feature.menu.restaddress.model.a aVarA = bVar2.a();
        String widgetId = bVar2.getWidgetId();
        boolean z = aVar == null || (observableBoolean = aVar.f56023c) == null || !observableBoolean.b;
        k kVar2 = ((in.swiggy.android.differentialapps.c) bVar).f41486a;
        int iA = kVar2.a(g.slate05);
        int iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_150dp);
        String strC = aVarA.c();
        strC = strC == null ? "" : strC;
        String str = String.format(kVar.getString(a.outlet_text_v4), Arrays.copyOf(new Object[]{aVarA.a()}, 1));
        String strB = aVarA.b();
        this.f76766a = i.d(i.a(new in.swiggy.android.widget.restaurant.address.compose.kit.b(widgetId, new in.swiggy.android.widget.restaurant.address.compose.kit.a(iA, iN, strC, str, strB == null ? "" : strB, z))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76766a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
    }
}
