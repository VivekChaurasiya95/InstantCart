package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.h;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.dls.do_component_kit.databinding.i0;
import in.swiggy.dls.do_component_kit.g;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82492d;

    public c(List list) {
        this.f82492d = list;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f82492d.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) this.f82492d.get(i2);
        cVar.getClass();
        i0 i0Var = ((b) w1Var).u;
        View view = i0Var.f10142e;
        view.getClass();
        i0Var.Z(new a(view, cVar, Integer.valueOf(i2)));
        i0Var.j();
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        i0 i0Var = (i0) h.d(LayoutInflater.from(viewGroup.getContext()), g.dls_ck_item_buydeal_slots_holder, viewGroup, false, null);
        i0Var.getClass();
        return new b(i0Var);
    }
}
