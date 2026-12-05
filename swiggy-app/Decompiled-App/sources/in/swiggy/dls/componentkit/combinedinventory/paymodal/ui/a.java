package in.swiggy.dls.componentkit.combinedinventory.paymodal.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.e;
import in.swiggy.dls.do_component_kit.offerwidget.model.d;
import in.swiggy.dls.do_component_kit.offerwidget.model.g;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80289a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f80290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f80291d;

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f80289a = i2;
        this.b = obj;
        this.f80290c = obj2;
        this.f80291d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        int i2 = this.f80289a;
        Object obj = this.f80291d;
        Object obj2 = this.f80290c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj3;
                in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b bVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b) obj2;
                PayModalOfferWidget payModalOfferWidget = (PayModalOfferWidget) obj;
                int i3 = PayModalOfferWidget.f80285e;
                ArrayList arrayList = bVar.f80266a;
                int width = payModalOfferWidget.b.A.getWidth();
                recyclerView.getClass();
                recyclerView.setAdapter(new e(arrayList, width, recyclerView, new q0(6, bVar, payModalOfferWidget), new a0(payModalOfferWidget, 29)));
                break;
            case 1:
                OfferPanelV2.b((in.swiggy.dls.do_component_kit.offerwidget.model.e) obj3, (OfferPanelV2) obj2, (g) obj);
                break;
            case 2:
                OfferPanelV3.d((in.swiggy.dls.do_component_kit.offerwidget.model.e) obj3, (OfferPanelV3) obj2, (g) obj);
                break;
            default:
                View view = (View) obj3;
                j jVar = (j) obj2;
                g gVar = (g) obj;
                if (view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0 && (dVar = (d) CollectionsKt.firstOrNull(jVar.f83011e)) != null) {
                    jVar.f83017k.invoke(gVar.f82984a, dVar.f82961a);
                    break;
                }
                break;
        }
    }
}
