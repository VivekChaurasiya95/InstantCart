package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.view.x0;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.do_component_kit.databinding.g0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f82635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.orderitemcard.ui.c f82636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f82637f;

    public i(ArrayList arrayList, in.swiggy.dls.componentkit.orderitemcard.ui.c cVar) {
        this.f82635d = arrayList;
        this.f82636e = cVar;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        int iIndexOf = arrayList.indexOf(Integer.valueOf(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f()));
        this.f82637f = iIndexOf == -1 ? -1 : iIndexOf;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f82635d.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        h hVar = (h) w1Var;
        int iIntValue = ((Number) this.f82635d.get(i2)).intValue();
        i iVar = hVar.v;
        g0 g0Var = hVar.u;
        DlsTextView dlsTextView = g0Var.w;
        dlsTextView.setText(String.valueOf(iIntValue));
        Context context = g0Var.f10142e.getContext();
        CardContainer cardContainer = g0Var.x;
        ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_70dp);
            marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
            dlsTextView.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
            cardContainer.setLayoutParams(marginLayoutParams);
        }
        int i3 = iVar.f82637f;
        in.swiggy.android.dls.cardcontainer.h hVar2 = in.swiggy.android.dls.cardcontainer.h.f44054a;
        if (i2 == i3) {
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_BUTTON_SELECTED);
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BORDER_SELECTED, 1.0f), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_10dp), hVar2, CardThemeColor.COLOR_BACKGROUND_SELECTED, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        } else {
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BORDER_SUB_SECONDARY, 1.0f), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_10dp), hVar2, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        }
        cardContainer.setOnClickListener(new f(iVar, i2, iIntValue, 0));
        cardContainer.setContentDescription(cardContainer.getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_combined_inv_guest_count_content_desc, iIntValue, Integer.valueOf(iIntValue)));
        x0.o(cardContainer, new g(i2, iVar, iIntValue));
        g0Var.j();
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        g0 g0Var = (g0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_item_buydeal_guest_counter_item, viewGroup, false, null);
        g0Var.getClass();
        return new h(this, g0Var);
    }
}
