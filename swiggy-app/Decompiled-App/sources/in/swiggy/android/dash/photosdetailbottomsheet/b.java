package in.swiggy.android.dash.photosdetailbottomsheet;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.timeline.list.viewModel.x;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableArrayList f40934a;

    public b(List list, k kVar, c cVar, a aVar) {
        list.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f40934a = new ObservableArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            x xVar = new x(((Image) obj).getId(), kVar, cVar, false, false, kVar.n(g.dimen_88dp), true, new in.swiggy.android.commonsui.ui.arch.c(aVar, 23));
            ObservableFloat observableFloat = xVar.f41197d;
            if (i2 == 0) {
                observableFloat.f(kVar.s(g.dimen_16dp));
            } else {
                observableFloat.f(kVar.s(g.dimen_4dp));
            }
            int size = list.size() - 1;
            ObservableFloat observableFloat2 = xVar.f41198e;
            if (i2 == size) {
                observableFloat2.f(kVar.s(g.dimen_16dp));
            } else {
                observableFloat2.f(kVar.s(g.dimen_4dp));
            }
            this.f40934a.add(xVar);
            i2 = i3;
        }
    }
}
