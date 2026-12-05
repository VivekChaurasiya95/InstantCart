package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.y2;
import com.google.android.exoplayer2.ui.TrackSelectionView;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragmentV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f229a;
    public Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f229a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z = false;
        Message messageObtain = null;
        messageObtain = null;
        switch (this.f229a) {
            case 0:
                h hVar = (h) this.b;
                if (view == hVar.f257i && (message3 = hVar.f259k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == hVar.f260l && (message2 = hVar.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == hVar.o && (message = hVar.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                hVar.E.obtainMessage(1, hVar.b).sendToTarget();
                return;
            case 1:
                ((androidx.appcompat.view.b) this.b).a();
                return;
            case 2:
                y2 y2Var = ((Toolbar) this.b).M;
                androidx.appcompat.view.menu.p pVar = y2Var != null ? y2Var.b : null;
                if (pVar != null) {
                    pVar.collapseActionView();
                    return;
                }
                return;
            case 3:
                TrackSelectionView trackSelectionView = (TrackSelectionView) this.b;
                CheckedTextView checkedTextView = trackSelectionView.b;
                SparseArray sparseArray = trackSelectionView.f19373c;
                CheckedTextView checkedTextView2 = trackSelectionView.f19372a;
                if (view == checkedTextView2) {
                    trackSelectionView.f19376f = true;
                    sparseArray.clear();
                } else {
                    if (view != checkedTextView) {
                        trackSelectionView.f19376f = false;
                        view.getTag().getClass();
                        throw new ClassCastException();
                    }
                    trackSelectionView.f19376f = false;
                    sparseArray.clear();
                }
                checkedTextView2.setChecked(trackSelectionView.f19376f);
                if (!trackSelectionView.f19376f && sparseArray.size() == 0) {
                    z = true;
                }
                checkedTextView.setChecked(z);
                throw null;
            case 4:
                com.google.android.material.bottomsheet.g gVar = (com.google.android.material.bottomsheet.g) this.b;
                if (gVar.f21963l && gVar.isShowing()) {
                    if (!gVar.n) {
                        TypedArray typedArrayObtainStyledAttributes = gVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        gVar.f21964m = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        gVar.n = true;
                    }
                    if (gVar.f21964m) {
                        gVar.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((com.wibmo.threeds2.sdk.ui.m) this.b).a();
                return;
            case 6:
                in.swiggy.android.discovery.pageviewmodels.k kVar = ((in.swiggy.android.commonapp.databinding.r0) this.b).K;
                if (kVar == null || (o0VarT4 = kVar.t4()) == null) {
                    return;
                }
                o0VarT4.Q4();
                return;
            case 7:
                in.swiggy.android.mvvm.view.bottomsheet.b bVar = (in.swiggy.android.mvvm.view.bottomsheet.b) this.b;
                if (bVar.f57968m && bVar.f57964i && bVar.isShowing()) {
                    if (!bVar.f57966k) {
                        TypedArray typedArrayObtainStyledAttributes2 = bVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        bVar.f57965j = typedArrayObtainStyledAttributes2.getBoolean(0, true);
                        typedArrayObtainStyledAttributes2.recycle();
                        bVar.f57966k = true;
                    }
                    if (bVar.f57965j) {
                        in.swiggy.android.tejas.payment.manager.b bVar2 = bVar.n;
                        if (bVar2 != null) {
                            try {
                                in.swiggy.android.web.intentChooser.d dVar = ((CustomIntentChooserBottomSheetFragmentV2) bVar2.b).Z;
                                if (dVar != null) {
                                    dVar.f68564c.a(2, -1, null);
                                    ((CustomIntentChooserBottomSheetFragmentV2) dVar.b.b).dismiss();
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            break;
                        }
                        bVar.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                in.swiggy.android.mxn.feature.stackedwidget.tabs.n nVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.n) this.b;
                nVar.getClass();
                view.getClass();
                if (!nVar.f59287h.b) {
                    nVar.N(true);
                    nVar.onClick();
                }
                nVar.f59285f.invoke(nVar.f59281a.getId());
                return;
            case 9:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.d dVar2 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.d) this.b;
                in.swiggy.dls.do_component_kit.databinding.f0 f0Var = dVar2.b;
                view.getClass();
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = dVar2.f82628a;
                int i2 = aVar.f82514d;
                if (i2 <= 0) {
                    String quantityString = f0Var.f10142e.getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_slot_group_disabled_msg, i2 > 1 ? i2 : 1, Integer.valueOf(aVar.f82514d));
                    quantityString.getClass();
                    new androidx.compose.foundation.lazy.staggeredgrid.j(f0Var.f10142e, new in.swiggy.dls.common_component_kit.model.l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(quantityString);
                    return;
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                boolean zE = Intrinsics.e(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b, aVar);
                if (aVar.f82518h.isEmpty()) {
                    aVar.f82519i.invoke(aVar);
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.h(aVar, Integer.valueOf(dVar2.f82629c));
                if (zE) {
                    return;
                }
                do {
                    if (!((view != null ? view.getParent() : null) instanceof View)) {
                        return;
                    }
                    ViewParent parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                    viewFindViewById = view != null ? view.findViewById(in.swiggy.dls.do_component_kit.f.buy_deal_secondary_title) : null;
                } while (viewFindViewById == null);
                viewFindViewById.setVisibility(8);
                viewFindViewById.setImportantForAccessibility(1);
                viewFindViewById.setFocusable(true);
                viewFindViewById.setFocusableInTouchMode(true);
                viewFindViewById.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(viewFindViewById, 26), 300L);
                return;
            default:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.a aVar3 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.a) this.b;
                aVar3.getClass();
                view.getClass();
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = aVar3.b;
                if (cVar.n) {
                    int i3 = in.swiggy.dls.do_component_kit.j.dls_ck_buy_deal_slot_full_msg;
                    androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j(view, new in.swiggy.dls.common_component_kit.model.l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1);
                    Context context = view.getContext();
                    jVar.P(context != null ? context.getString(i3) : null);
                    return;
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.k(cVar, aVar3.f82491c);
                cVar.f82541l.invoke();
                do {
                    if (!((view != null ? view.getParent() : null) instanceof View)) {
                        return;
                    }
                    ViewParent parent2 = view.getParent();
                    view = parent2 instanceof View ? (View) parent2 : null;
                    viewFindViewById2 = view != null ? view.findViewById(in.swiggy.dls.do_component_kit.f.booking_offer_root_container) : null;
                } while (viewFindViewById2 == null);
                viewFindViewById2.setVisibility(0);
                viewFindViewById2.setImportantForAccessibility(1);
                viewFindViewById2.setFocusable(true);
                viewFindViewById2.setFocusableInTouchMode(true);
                View viewFindViewById3 = view != null ? view.findViewById(in.swiggy.dls.do_component_kit.f.date_root_container) : null;
                for (View view2 : kotlin.collections.z.c(viewFindViewById3)) {
                    if (view2 != null) {
                        view2.setImportantForAccessibility(2);
                    }
                    if (view2 != null) {
                        view2.setFocusable(false);
                    }
                }
                viewFindViewById2.postDelayed(new in.swiggy.android.splashrevamped.helper.e(23, viewFindViewById2, viewFindViewById3), 300L);
                return;
        }
    }

    public /* synthetic */ c(int i2) {
        this.f229a = i2;
    }
}
