package in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.lazy.b0;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.ui.g0;
import in.swiggy.android.discovery.usecases.z0;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.common_component_kit.model.q;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.databinding.f0;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f80259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f80260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RecyclerView f80261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f80262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f80263h;

    public e(ArrayList arrayList, int i2, RecyclerView recyclerView, q0 q0Var, a0 a0Var) {
        recyclerView.getClass();
        this.f80259d = arrayList;
        this.f80260e = i2;
        this.f80261f = recyclerView;
        this.f80262g = q0Var;
        this.f80263h = a0Var;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f80259d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int i3;
        d dVar = (d) w1Var;
        e eVar = dVar.v;
        ArrayList arrayList = eVar.f80259d;
        int i4 = eVar.f80260e;
        int size = arrayList.size();
        f0 f0Var = dVar.u;
        if (size == 1) {
            f0Var.z.setTextAlignment(4);
            f0Var.y.getLayoutParams().width = i4;
            i3 = 0;
        } else {
            f0Var.y.getLayoutParams().width = i4 / 2;
            i3 = 1;
        }
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c cVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c) CollectionsKt.W(i2, arrayList);
        if (cVar != null) {
            ArrayList arrayList2 = cVar.b;
            q qVar = cVar.f80269c;
            ArrayList arrayList3 = cVar.f80270d;
            AutoScrollRecyclerView autoScrollRecyclerView = f0Var.w;
            DotIndicator dotIndicator = f0Var.x;
            autoScrollRecyclerView.D0();
            autoScrollRecyclerView.setAdapter(new g0(arrayList2, i3, arrayList3, new in.swiggy.android.widget_item_textbanner.c(dVar, 6), eVar.f80263h, new b0(dVar, i2, 17)));
            autoScrollRecyclerView.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(eVar, 12));
            int size2 = arrayList2.size() <= 3 ? arrayList2.size() : 3;
            View view = dVar.f11577a;
            dotIndicator.setDataModel(new in.swiggy.dls.common_component_kit.view.dotIndicator.model.f(size2, 0, 4.0f, null, Boolean.FALSE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(view.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_primary), 6.0f, 1.0f, 56), new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(view.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_drop_shadow), 3.0f, 1.0f, 56), null, false, 3304));
            if (arrayList2.size() > 1) {
                int size3 = arrayList2.size();
                AutoScrollRecyclerView autoScrollRecyclerView2 = f0Var.w;
                autoScrollRecyclerView2.l(new z0(autoScrollRecyclerView2, size3, dVar, 2));
                if (Intrinsics.e(qVar.f79679a, Boolean.TRUE)) {
                    Integer num = qVar.b;
                    if (num != null) {
                        autoScrollRecyclerView.s2 = num.intValue();
                        autoScrollRecyclerView.t2 = i3 ^ 1;
                    }
                    autoScrollRecyclerView.F0();
                }
            } else {
                autoScrollRecyclerView.E0();
                dotIndicator.setVisibility(4);
            }
        }
        f0Var.y.setPadding(i2 == 0 ? f0Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp) : f0Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp), 0, f0Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 0);
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        f0 f0Var = (f0) h.d(LayoutInflater.from(viewGroup.getContext()), i.dls_ck_item_pay_modal_offer, viewGroup, false, null);
        f0Var.getClass();
        return new d(this, f0Var);
    }
}
