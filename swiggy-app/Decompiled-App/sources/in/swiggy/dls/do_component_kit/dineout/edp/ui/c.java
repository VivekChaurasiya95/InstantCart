package in.swiggy.dls.do_component_kit.dineout.edp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.g;
import in.swiggy.android.dls.addbutton.r;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.food.databinding.t;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.h;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.i;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.j;
import in.swiggy.dls.do_component_kit.f;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f82751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82752e;

    public c(h hVar) {
        hVar.getClass();
        this.f82751d = hVar;
        this.f82752e = -1;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f82751d.f82724a.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int i3;
        b bVar = (b) w1Var;
        t tVar = bVar.u;
        c cVar = bVar.v;
        h hVar = cVar.f82751d;
        List list = hVar.f82724a;
        boolean z = hVar.b;
        i iVar = (i) list.get(i2);
        if (i2 != cVar.f82752e && !z && ((AddItemButtonV2) tVar.f50788e).getQuantity() > 0) {
            ((AddItemButtonV2) tVar.f50788e).B(0);
        }
        DlsTextView dlsTextView = (DlsTextView) tVar.f50791h;
        TicketPurchaseTncWidget ticketPurchaseTncWidget = (TicketPurchaseTncWidget) tVar.f50792i;
        DlsTextView dlsTextView2 = tVar.b;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) tVar.f50788e;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) tVar.f50790g;
        DlsTextView dlsTextView3 = tVar.f50786c;
        dlsTextView.setText(iVar.b);
        in.swiggy.dls.do_component_kit.dineout.edp.datamodel.c cVar2 = iVar.f82732f;
        dlsTextView3.setText(cVar2.b);
        dlsStrikethroughTextView.setText(cVar2.f82704c);
        boolean z2 = cVar2.f82705d;
        DoTextInfoV2 doTextInfoV2 = cVar2.f82706e;
        DlsTextView dlsTextView4 = (DlsTextView) tVar.f50791h;
        if (z2) {
            TextColor textColor = TextColor.TEXT_COLOR_DISABLED;
            dlsTextView4.setTextColor(textColor);
            dlsTextView3.setTextColor(textColor);
            dlsStrikethroughTextView.setVisibility(4);
            addItemButtonV2.setVisibility(4);
            androidx.work.impl.utils.a.q(dlsTextView2, false);
            dlsTextView2.setText(doTextInfoV2.f79601a);
            dlsTextView2.setVisibility(doTextInfoV2.f79603d ? 0 : 8);
            dlsTextView2.setTextColor(doTextInfoV2.b);
            TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
            if (textStyleV2 != null) {
                dlsTextView2.setTextStyleV2(textStyleV2);
            }
            i3 = 0;
        } else {
            TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            dlsTextView4.setTextColor(textColor2);
            dlsTextView3.setTextColor(textColor2);
            i3 = 0;
            androidx.work.impl.utils.a.q(dlsStrikethroughTextView, false);
            androidx.work.impl.utils.a.q(addItemButtonV2, false);
            dlsTextView2.setVisibility(4);
        }
        int i4 = cVar2.f82710i;
        if (!z && i4 > 0) {
            cVar.f82752e = bVar.o();
            cVar2.f82710i = i3;
        }
        addItemButtonV2.setDataModel(new g(r.f43982c, new v(tVar, cVar, bVar, cVar2, iVar, 20), new g1(cVar2, tVar, cVar, iVar, 19), null, null, i4, null, ItemEmphasis.LOW, null, null, null, null, null, null, null, null, null, 261952));
        j jVar = iVar.f82730d;
        androidx.work.impl.utils.a.q(ticketPurchaseTncWidget, false);
        in.swiggy.dls.do_component_kit.dineout.edp.datamodel.g gVar = jVar.f82743e;
        if (gVar == null) {
            in.swiggy.dls.do_component_kit.dineout.edp.datamodel.g gVar2 = new in.swiggy.dls.do_component_kit.dineout.edp.datamodel.g(jVar.f82740a, jVar.f82744f, CollectionsKt.S(jVar.b), jVar.f82742d, cVar2.f82705d);
            jVar.f82743e = gVar2;
            gVar = gVar2;
        }
        ticketPurchaseTncWidget.setDataModel(gVar);
        ((View) tVar.f50789f).setVisibility(bVar.o() == a0.i(hVar.f82724a) ? 4 : 0);
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewU;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_ticket_purchase_widget_item, viewGroup, false);
        int i3 = f.add_item_button;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewInflate, i3);
        if (addItemButtonV2 != null) {
            i3 = f.disabled_text_view;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
            if (dlsTextView != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i3 = f.line))) != null) {
                i3 = f.price;
                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                if (dlsTextView2 != null) {
                    i3 = f.strike_through_price;
                    DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewInflate, i3);
                    if (dlsStrikethroughTextView != null) {
                        i3 = f.title;
                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                        if (dlsTextView3 != null) {
                            i3 = f.tnc_widget;
                            TicketPurchaseTncWidget ticketPurchaseTncWidget = (TicketPurchaseTncWidget) com.facebook.appevents.c.u(viewInflate, i3);
                            if (ticketPurchaseTncWidget != null) {
                                return new b(this, new t((ConstraintLayout) viewInflate, addItemButtonV2, dlsTextView, viewU, dlsTextView2, dlsStrikethroughTextView, dlsTextView3, ticketPurchaseTncWidget));
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        return null;
    }
}
