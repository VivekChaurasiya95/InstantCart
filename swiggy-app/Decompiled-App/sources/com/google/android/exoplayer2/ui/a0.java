package com.google.android.exoplayer2.ui;

import android.view.View;
import android.widget.PopupWindow;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.DineoutProceedWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.DealOfferListItem;
import in.swiggy.dls.do_component_kit.dineout.edp.ui.EdpBookNowWidget;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19377a;

    public /* synthetic */ a0(int i2) {
        this.f19377a = i2;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PopupWindow popupWindow;
        PopupWindow popupWindow2;
        switch (this.f19377a) {
            case 0:
                break;
            case 1:
                PopupWindow popupWindow3 = in.swiggy.android.g.b;
                if (popupWindow3 != null && popupWindow3.isShowing() && (popupWindow = in.swiggy.android.g.b) != null) {
                    popupWindow.dismiss();
                    break;
                }
                break;
            case 2:
                break;
            case 3:
                int i2 = ScratchCardsActivity.O;
                break;
            case 4:
                PopupWindow popupWindow4 = in.swiggy.android.menu.adapter.h.f55660a;
                if (popupWindow4 != null && popupWindow4.isShowing() && (popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a) != null) {
                    popupWindow2.dismiss();
                    break;
                }
                break;
            case 5:
                EntityMastHeadWidgetItem.setCorners$lambda$0(view);
                break;
            case 6:
                break;
            case 7:
                int i3 = DealOfferListItem.f82641d;
                Iterator it = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82591h.iterator();
                while (it.hasNext()) {
                    Function0 function0 = ((DineoutProceedWidget) it.next()).f82602a;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                break;
            default:
                int i4 = EdpBookNowWidget.f82745c;
                break;
        }
    }

    public /* synthetic */ a0(Object obj, int i2) {
        this.f19377a = i2;
    }
}
