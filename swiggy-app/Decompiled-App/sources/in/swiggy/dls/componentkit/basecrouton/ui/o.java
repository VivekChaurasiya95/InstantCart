package in.swiggy.dls.componentkit.basecrouton.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f80227e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(androidx.recyclerview.widget.b bVar, int i2) {
        super(bVar);
        this.f80227e = i2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        switch (this.f80227e) {
            case 0:
                Object objW = w(i2);
                objW.getClass();
                CroutonView croutonView = ((n) w1Var).u;
                croutonView.getLayoutParams().height = -2;
                croutonView.setDataModel((in.swiggy.dls.componentkit.basecrouton.models.i) objW);
                break;
            default:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c cVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c) w(i2);
                in.swiggy.dls.do_component_kit.databinding.a aVar = ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.d) w1Var).u;
                if (cVar != null) {
                    aVar.Z(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.e(cVar));
                    aVar.j();
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        switch (this.f80227e) {
            case 0:
                Context context = viewGroup.getContext();
                context.getClass();
                CroutonView croutonView = new CroutonView(context, attributeSet, 2, objArr == true ? 1 : 0);
                croutonView.setLayoutParams(new e1(-1, -2));
                return new n(croutonView);
            default:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i3 = in.swiggy.dls.do_component_kit.databinding.a.z;
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                in.swiggy.dls.do_component_kit.databinding.a aVar = (in.swiggy.dls.do_component_kit.databinding.a) z.s(layoutInflaterFrom, in.swiggy.dls.do_component_kit.g.deal_offer_list_item, viewGroup, false, null);
                aVar.getClass();
                return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.d(aVar);
        }
    }
}
