package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer;

import android.view.View;
import androidx.core.view.accessibility.e;
import in.swiggy.dls.do_component_kit.j;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82647a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DealOfferListItem f82648c;

    public b(String str, boolean z, DealOfferListItem dealOfferListItem) {
        this.f82647a = str;
        this.b = z;
        this.f82648c = dealOfferListItem;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, e eVar) {
        view.getClass();
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        eVar.r(this.f82647a);
        if (!this.b) {
            eVar.b(new androidx.core.view.accessibility.b(16, this.f82648c.getContext().getString(j.dls_ck_double_tap_to_select)));
            view.setClickable(true);
            eVar.o(true);
            return;
        }
        eVar.z(true);
        ArrayList arrayListD = eVar.d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListD) {
            if (((androidx.core.view.accessibility.b) obj).a() == 16) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            eVar.j((androidx.core.view.accessibility.b) it.next());
        }
        eVar.o(false);
        view.setClickable(true);
    }
}
