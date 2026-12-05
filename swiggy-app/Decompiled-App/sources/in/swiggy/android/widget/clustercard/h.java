package in.swiggy.android.widget.clustercard;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.DineoutRestaurantHighlightWidgetV2;
import in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.GuestAndDateDropDownWidget;
import java.lang.ref.WeakReference;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69303a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f69303a = i2;
        this.b = obj;
    }

    @Override // androidx.recyclerview.widget.i1
    public void c(RecyclerView recyclerView, int i2) {
        int i3 = this.f69303a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                i iVar = (i) obj;
                if (i2 == 1) {
                    iVar.x1(false);
                }
                if (i2 == 0) {
                    if (iVar.i1()) {
                        iVar.A1(recyclerView);
                    } else {
                        d1 layoutManager = recyclerView.getLayoutManager();
                        Integer numValueOf = null;
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager != null) {
                            int iB1 = linearLayoutManager.b1();
                            int iD1 = linearLayoutManager.d1();
                            if (iB1 != -1 && iB1 <= iD1) {
                                while (true) {
                                    Float fB1 = i.B1(recyclerView, linearLayoutManager, iB1);
                                    if (fB1 != null && fB1.floatValue() >= 1.0f) {
                                        numValueOf = Integer.valueOf(iB1);
                                    } else if (iB1 != iD1) {
                                        iB1++;
                                    }
                                }
                            }
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            iVar.y1(new IntRange(iIntValue, iIntValue, 1));
                        }
                    }
                    iVar.l1();
                }
                break;
            case 2:
                in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) obj;
                int iN = bVar.f76410d.n(in.swiggy.android.dls.h.spacing_medium);
                if (i2 == 0) {
                    bVar.f76419m.f(bVar.t);
                    bVar.n.f(bVar.s - iN);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        View viewC;
        View viewC2;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e eVar;
        int i4 = this.f69303a;
        fValueOf = null;
        Float fValueOf = null;
        Object obj = this.b;
        switch (i4) {
            case 0:
                if (i2 != 0 || i3 != 0) {
                    i iVar = (i) obj;
                    d1 layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        int iB1 = linearLayoutManager.b1();
                        int iD1 = linearLayoutManager.d1();
                        if (iB1 != -1) {
                            iVar.k1(iD1);
                            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (iB1 <= iD1) {
                                float f3 = 0.0f;
                                int i5 = iB1;
                                while (true) {
                                    Float fB1 = i.B1(recyclerView, linearLayoutManager, iB1);
                                    if (fB1 != null) {
                                        float fFloatValue = fB1.floatValue();
                                        if (fFloatValue > f3) {
                                            i5 = iB1;
                                            f3 = fFloatValue;
                                        }
                                    }
                                    if (iB1 != iD1) {
                                        iB1++;
                                    } else {
                                        iB1 = i5;
                                        f2 = f3;
                                    }
                                }
                            }
                            if (f2 >= 0.5f) {
                                Integer num = (Integer) iVar.Y.getValue();
                                if ((num == null || iB1 != num.intValue()) && !iVar.i1()) {
                                    recyclerView.performHapticFeedback(4);
                                }
                                iVar.z1(iB1);
                            }
                            break;
                        }
                    }
                }
                break;
            case 1:
                in.swiggy.android.widget.inlineFilters.viewmodels.c cVar = (in.swiggy.android.widget.inlineFilters.viewmodels.c) obj;
                ObservableBoolean observableBoolean = cVar.f73591g;
                d1 layoutManager2 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                if (linearLayoutManager2 == null || (viewC = linearLayoutManager2.C(cVar.f73590f.b)) == null) {
                    observableBoolean.f(false);
                } else {
                    observableBoolean.f(true);
                    cVar.f73597m.f(viewC.getWidth());
                    cVar.f73594j.f(viewC.getX());
                }
                break;
            case 2:
                in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) obj;
                if (recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                    d1 layoutManager3 = recyclerView.getLayoutManager();
                    layoutManager3.getClass();
                    LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager3;
                    int iB2 = linearLayoutManager3.b1();
                    View viewC3 = linearLayoutManager3.C(iB2);
                    int left = viewC3 != null ? viewC3.getLeft() : 0;
                    bVar.t = iB2;
                    bVar.s = left;
                    if (!bVar.u) {
                        bVar.u = true;
                        bVar.y = new WeakReference(recyclerView);
                        in.swiggy.android.feature.collection.y yVar = bVar.v;
                        if (yVar != null) {
                            yVar.invoke();
                        }
                        bVar.v = null;
                    }
                    break;
                }
                break;
            case 3:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.h hVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.h) obj;
                if (hVar.f78642e.c()) {
                    d1 layoutManager4 = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager4 = layoutManager4 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager4 : null;
                    if (linearLayoutManager4 != null && (viewC2 = linearLayoutManager4.C(hVar.f78646i.b)) != null) {
                        fValueOf = Float.valueOf(viewC2.getX());
                    }
                    ObservableBoolean observableBoolean2 = hVar.s;
                    if (fValueOf == null) {
                        observableBoolean2.f(false);
                    } else {
                        float fFloatValue2 = fValueOf.floatValue();
                        observableBoolean2.f(true);
                        hVar.f78648k.f(fFloatValue2 + ((Number) hVar.w.getF87262a()).intValue());
                    }
                    break;
                }
                break;
            case 4:
                d1 layoutManager5 = recyclerView.getLayoutManager();
                layoutManager5.getClass();
                int iD2 = ((LinearLayoutManager) layoutManager5).d1();
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e eVar2 = ((BuyDealDateSlotWidget) obj).f82621a;
                if (eVar2 != null) {
                    eVar2.b(iD2);
                }
                break;
            case 5:
                int i6 = DineoutRestaurantHighlightWidgetV2.f82771c;
                ((DineoutRestaurantHighlightWidgetV2) obj).l();
                break;
            default:
                d1 layoutManager6 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager5 = layoutManager6 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager6 : null;
                Integer numValueOf = linearLayoutManager5 != null ? Integer.valueOf(linearLayoutManager5.d1()) : null;
                if (numValueOf != null && (eVar = ((GuestAndDateDropDownWidget) obj).f82946d) != null) {
                    eVar.b(numValueOf.intValue());
                    break;
                }
                break;
        }
    }
}
