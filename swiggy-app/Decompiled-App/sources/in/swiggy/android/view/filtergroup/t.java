package in.swiggy.android.view.filtergroup;

import android.content.Context;
import androidx.databinding.ObservableInt;
import in.swiggy.android.filters_kit.FilterUiType;

/* JADX INFO: loaded from: classes7.dex */
public abstract class t {
    public static final e a(in.swiggy.android.viewmodels.a aVar, Context context) {
        aVar.getClass();
        context.getClass();
        return (!aVar.f68452k || aVar.f68453l == FilterUiType.New) ? new e(aVar.R3(context), aVar.f68445d, aVar.y, new FilterGroupItemViewModelKt$toItem$7(0, aVar, in.swiggy.android.viewmodels.a.class, "onClick", "onClick()V", 0), aVar) : new n(aVar.R3(context), aVar.f68445d, aVar.y, new FilterGroupItemViewModelKt$toItem$6(0, aVar, in.swiggy.android.viewmodels.a.class, "onClick", "onClick()V", 0));
    }

    public static final f b(b bVar) {
        bVar.getClass();
        return new f(bVar.getLabel(), bVar.getId(), bVar.d2(), bVar.T0(), bVar.a2(), bVar.C0(), bVar.l3(), new FilterGroupItemViewModelKt$toItem$5(0, bVar, b.class, "onClick", "onClick()V", 0), (a) bVar);
    }

    public static final k c(d dVar, Context context) {
        dVar.getClass();
        context.getClass();
        return dVar.m() ? new p(dVar.V(context), dVar.isChecked(), new FilterGroupItemViewModelKt$toItem$2(0, dVar, d.class, "onClick", "onClick()V", 0), null, dVar.r0(), dVar.getId()) : new k(dVar.V(context), dVar.isChecked(), new FilterGroupItemViewModelKt$toItem$3(0, dVar, d.class, "onClick", "onClick()V", 0), null, dVar.r0(), new ObservableInt(-1), dVar.getId());
    }

    public static final l d(in.swiggy.android.feature.search.facets.p pVar, Context context) {
        pVar.getClass();
        context.getClass();
        return new l(pVar.V(context), new FilterGroupItemViewModelKt$toItem$4(0, pVar, in.swiggy.android.feature.search.facets.p.class, "onClick", "onClick()V", 0));
    }
}
