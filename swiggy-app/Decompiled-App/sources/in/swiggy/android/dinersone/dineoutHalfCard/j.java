package in.swiggy.android.dinersone.dineoutHalfCard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.l;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.ui.a0;
import in.swiggy.android.databinding.e1;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.t;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.SlotDateDisplayType;
import in.swiggy.dls.do_component_kit.databinding.f0;
import in.swiggy.dls.do_component_kit.databinding.j0;
import in.swiggy.dls.do_component_kit.databinding.k0;
import in.swiggy.dls.do_component_kit.databinding.k1;
import in.swiggy.dls.do_component_kit.databinding.l0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f41557e;

    public /* synthetic */ j(int i2, ArrayList arrayList) {
        this.f41556d = i2;
        this.f41557e = arrayList;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        switch (this.f41556d) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.f41557e.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public int g(int i2) {
        switch (this.f41556d) {
            case 2:
                SlotDateDisplayType slotDateDisplayType = ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) this.f41557e.get(i2)).f82520j;
                int i3 = slotDateDisplayType == null ? -1 : in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.c.f82627a[slotDateDisplayType.ordinal()];
                return (i3 == 1 || i3 != 2) ? 1 : 2;
            default:
                return super.g(i2);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int i3 = this.f41556d;
        ArrayList arrayList = this.f41557e;
        switch (i3) {
            case 0:
                DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) arrayList.get(i2);
                doTextInfoV2.getClass();
                e1 e1Var = ((i) w1Var).u;
                e1Var.Z(doTextInfoV2);
                e1Var.j();
                break;
            case 1:
                in.swiggy.dls.do_component_kit.aireviewsummary.adapter.a aVar = (in.swiggy.dls.do_component_kit.aireviewsummary.adapter.a) w1Var;
                in.swiggy.android.dls.imageloading.e eVar = (in.swiggy.android.dls.imageloading.e) arrayList.get(i2);
                eVar.getClass();
                k1 k1Var = aVar.u;
                int dimensionPixelSize = k1Var.f10142e.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_128dp);
                View view = k1Var.f10142e;
                String strB = eVar.b.b(view.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_161dp), dimensionPixelSize, eVar.f45173a);
                in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
                AppCompatImageView appCompatImageView = k1Var.w;
                appCompatImageView.getClass();
                gVar.a(strB, appCompatImageView, aVar.v);
                view.setOnClickListener(new a0(aVar.w, 6));
                break;
            case 2:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar2 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) arrayList.get(i2);
                SlotDateDisplayType slotDateDisplayType = ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) arrayList.get(i2)).f82520j;
                int i4 = slotDateDisplayType != null ? in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.c.f82627a[slotDateDisplayType.ordinal()] : -1;
                if (i4 == 1) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a aVar3 = w1Var instanceof in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a) w1Var : null;
                    if (aVar3 != null) {
                        aVar2.getClass();
                        f0 f0Var = aVar3.u;
                        f0Var.Z(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.d(aVar2, f0Var, i2));
                        f0Var.j();
                    }
                } else if (i4 == 2) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.b bVar = w1Var instanceof in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.b ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.b) w1Var : null;
                    if (bVar != null) {
                        String str = aVar2.f82521k;
                        if (str == null) {
                            str = "";
                        }
                        k0 k0Var = bVar.u;
                        k0Var.x.setText(str);
                        k0Var.w.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BORDER_SECONDARY, 2.0f), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp), in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
                    }
                } else {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a aVar4 = w1Var instanceof in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a) w1Var : null;
                    if (aVar4 != null) {
                        aVar2.getClass();
                        f0 f0Var2 = aVar4.u;
                        f0Var2.Z(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.d(aVar2, f0Var2, i2));
                        f0Var2.j();
                    }
                }
                break;
            case 3:
                in.swiggy.dls.do_component_kit.dineout.rdp.ui.a aVar5 = (in.swiggy.dls.do_component_kit.dineout.rdp.ui.a) w1Var;
                j0 j0Var = aVar5.u;
                int dimensionPixelSize2 = j0Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp);
                in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.c cVar = (in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.c) aVar5.v.f41557e.get(i2);
                in.swiggy.android.dls.imageloading.e eVar2 = cVar.b;
                String strB2 = eVar2.b.b(dimensionPixelSize2, dimensionPixelSize2, eVar2.f45173a);
                in.swiggy.android.dls.imageloading.g gVar2 = cVar.b.f45174c;
                AppCompatImageView appCompatImageView2 = j0Var.x;
                appCompatImageView2.getClass();
                gVar2.a(strB2, appCompatImageView2, new in.swiggy.dls.componentkit.view.recycler.c(1));
                DlsTextView dlsTextView = j0Var.w;
                dlsTextView.setText(cVar.f82764a);
                ViewGroup.LayoutParams layoutParams = j0Var.f10142e.getLayoutParams();
                dlsTextView.post(new in.swiggy.android.splashrevamped.helper.e(25, aVar5, layoutParams instanceof b0 ? (b0) layoutParams : null));
                break;
            default:
                in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.d dVar = (in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.d) arrayList.get(i2);
                dVar.getClass();
                l0 l0Var = ((in.swiggy.dls.do_component_kit.dineout.rdp.ui.b) w1Var).u;
                DlsTextView dlsTextView2 = l0Var.y;
                dlsTextView2.getClass();
                DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView2, dVar.f82766c);
                DlsTextView dlsTextView3 = l0Var.x;
                dlsTextView3.getClass();
                DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView3, dVar.f82767d);
                in.swiggy.dls.common_component_kit.model.g gVar3 = dVar.f82768e;
                int i5 = gVar3.f79647a;
                int i6 = gVar3.b;
                in.swiggy.android.dls.imageloading.e eVar3 = dVar.b;
                AppCompatImageView appCompatImageView3 = l0Var.w;
                ViewGroup.LayoutParams layoutParams2 = appCompatImageView3.getLayoutParams();
                layoutParams2.width = i5;
                layoutParams2.height = i6;
                appCompatImageView3.setLayoutParams(layoutParams2);
                eVar3.f45174c.a(eVar3.b.b(-1, -1, eVar3.f45173a), appCompatImageView3, new in.swiggy.android.dls.titleBar.delegate.f(appCompatImageView3, 27));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        switch (this.f41556d) {
            case 0:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i3 = e1.z;
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                e1 e1Var = (e1) z.s(layoutInflaterFrom, t.item_outlet_timing_time_item, viewGroup, false, null);
                e1Var.getClass();
                return new i(e1Var);
            case 1:
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
                int i4 = k1.y;
                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                k1 k1Var = (k1) z.s(layoutInflaterFrom2, in.swiggy.dls.do_component_kit.g.dls_ck_review_image_item, viewGroup, false, null);
                k1Var.getClass();
                return new in.swiggy.dls.do_component_kit.aireviewsummary.adapter.a(this, k1Var);
            case 2:
                if (i2 == 1) {
                    f0 f0Var = (f0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_item_buydeal_date_holder, viewGroup, false, null);
                    f0Var.getClass();
                    return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.a(f0Var);
                }
                if (i2 != 2) {
                    com.google.gson.internal.c.t(l.i(i2, "Unknown view type: "));
                    return null;
                }
                k0 k0Var = (k0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_item_month_pill, viewGroup, false, null);
                k0Var.getClass();
                return new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.b(k0Var);
            case 3:
                j0 j0Var = (j0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_item_dineout_rx_features, viewGroup, false, null);
                j0Var.getClass();
                return new in.swiggy.dls.do_component_kit.dineout.rdp.ui.a(this, j0Var);
            default:
                l0 l0Var = (l0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_item_v2_dineout_rx_features, viewGroup, false, null);
                l0Var.getClass();
                return new in.swiggy.dls.do_component_kit.dineout.rdp.ui.b(l0Var);
        }
    }
}
