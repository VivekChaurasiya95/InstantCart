package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter;

import android.view.View;
import in.swiggy.dls.do_component_kit.j;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82633a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f82634c;

    public g(int i2, i iVar, int i3) {
        this.f82633a = i2;
        this.b = iVar;
        this.f82634c = i3;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        view.getClass();
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        int i2 = this.b.f82637f;
        int i3 = this.f82634c;
        if (this.f82633a != i2) {
            eVar.r(view.getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_combined_inv_guest_count_content_desc, i3, Integer.valueOf(i3)));
            eVar.b(new androidx.core.view.accessibility.b(16, view.getContext().getString(j.dls_ck_double_tap_to_select)));
            view.setClickable(true);
            eVar.o(true);
            return;
        }
        eVar.r(view.getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_combined_inv_guest_count_content_desc, i3, Integer.valueOf(i3)));
        eVar.z(true);
        view.setClickable(false);
        eVar.o(false);
        eVar.j(androidx.core.view.accessibility.b.f9870f);
    }
}
