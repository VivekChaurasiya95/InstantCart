package in.swiggy.android.dash.orderdetails.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableFloat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableArrayList f40889a;

    public c(ArrayList arrayList, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.dash.orderdetails.a aVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f40889a = new ObservableArrayList();
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.dash.timeline.list.viewModel.x xVar = new in.swiggy.android.dash.timeline.list.viewModel.x((String) obj, kVar, cVar, false, false, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_64dp), true, new a(aVar, kVar, 1));
            ObservableFloat observableFloat = xVar.f41197d;
            if (i2 == 0) {
                observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            } else {
                observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            }
            int size = arrayList.size() - 1;
            ObservableFloat observableFloat2 = xVar.f41198e;
            if (i2 == size) {
                observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            } else {
                observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            }
            this.f40889a.add(xVar);
            i2 = i3;
        }
    }
}
