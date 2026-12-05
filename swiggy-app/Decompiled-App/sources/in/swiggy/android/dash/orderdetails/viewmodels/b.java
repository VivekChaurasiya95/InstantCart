package in.swiggy.android.dash.orderdetails.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40884a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableArrayList f40885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f40886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f40887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f40888f;

    public b(String str, String str2, List list, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.dash.orderdetails.a aVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f40884a = str;
        this.b = str2;
        this.f40885c = new ObservableArrayList();
        ObservableInt observableInt = new ObservableInt(8);
        this.f40886d = observableInt;
        ObservableInt observableInt2 = new ObservableInt(8);
        this.f40887e = observableInt2;
        ObservableInt observableInt3 = new ObservableInt(8);
        this.f40888f = observableInt3;
        if (str != null) {
            observableInt.f(0);
        } else {
            observableInt.f(8);
        }
        if (str2 != null) {
            observableInt2.f(0);
        } else {
            observableInt2.f(8);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            observableInt3.f(8);
            return;
        }
        observableInt3.f(0);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.dash.timeline.list.viewModel.x xVar = new in.swiggy.android.dash.timeline.list.viewModel.x((String) obj, kVar, cVar, false, false, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp), true, new a(aVar, kVar, 0));
            ObservableFloat observableFloat = xVar.f41197d;
            if (i2 == 0) {
                observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            } else {
                observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            }
            int size = list.size() - 1;
            ObservableFloat observableFloat2 = xVar.f41198e;
            if (i2 == size) {
                observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            } else {
                observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            }
            this.f40885c.add(xVar);
            i2 = i3;
        }
    }
}
