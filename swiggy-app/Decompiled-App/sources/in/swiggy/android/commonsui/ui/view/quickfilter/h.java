package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32538a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.databinding.j f32539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.facebook.appevents.codeless.i f32540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.dropdown.d f32541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f32542f;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, g gVar, int i2) {
        View viewU;
        View viewU2;
        View viewInflate = LayoutInflater.from(context).inflate(l.layout_quick_filter_window, (ViewGroup) null);
        viewInflate.getClass();
        context.getClass();
        super(viewInflate, i2, -2, true);
        this.f32538a = context;
        this.b = gVar;
        int i3 = in.swiggy.android.commonsui.ui.j.action_button;
        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewInflate, i3);
        if (linearLayout != null) {
            i3 = in.swiggy.android.commonsui.ui.j.action_button_text;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
            if (dlsTextView != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i3 = in.swiggy.android.commonsui.ui.j.dropdown_window_checkbox_divider))) != null) {
                i3 = in.swiggy.android.commonsui.ui.j.dropdown_window_checkbox_list;
                RecyclerView recyclerView = (RecyclerView) com.facebook.appevents.c.u(viewInflate, i3);
                if (recyclerView != null) {
                    i3 = in.swiggy.android.commonsui.ui.j.dropdown_window_radio_group;
                    RadioGroup radioGroup = (RadioGroup) com.facebook.appevents.c.u(viewInflate, i3);
                    if (radioGroup != null && (viewU2 = com.facebook.appevents.c.u(viewInflate, (i3 = in.swiggy.android.commonsui.ui.j.quick_filter_action_button_divider))) != null) {
                        this.f32539c = new in.swiggy.android.commonsui.ui.databinding.j((LinearLayout) viewInflate, linearLayout, dlsTextView, viewU, recyclerView, radioGroup, viewU2);
                        int i4 = 0;
                        in.swiggy.android.dls.filterchip.dropdown.d dVar = new in.swiggy.android.dls.filterchip.dropdown.d(context, new d(this, i4));
                        this.f32541e = dVar;
                        this.f32542f = new e(this, i4);
                        recyclerView.setAdapter(dVar);
                        linearLayout.setOnClickListener(new b0(this, 11));
                        setElevation(context.getResources().getDimension(in.swiggy.android.dls.h.spacing_xx_small));
                        setBackgroundDrawable(com.bumptech.glide.e.q(context, in.swiggy.android.dls.i.dropdown_popup_background));
                        return;
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        throw null;
    }

    public final void a() {
        com.facebook.appevents.codeless.i iVar = this.f32540d;
        iVar.getClass();
        QuickFilterChip quickFilterChip = (QuickFilterChip) this.b;
        quickFilterChip.getClass();
        c cVar = quickFilterChip.f32531c;
        if (cVar != null) {
            in.swiggy.android.widget.list.expandable.cta.di.a aVar = cVar.b;
            if (aVar instanceof i) {
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = ((i) aVar).f32544e;
                aVar2.i(iVar);
                in.swiggy.android.dls.filterchip.dropdown.f fVarX = aVar2.x(iVar);
                quickFilterChip.f32531c = new c(new a(fVarX.f45055c, fVarX.f45056d), aVar);
                quickFilterChip.m();
            }
        }
        dismiss();
    }

    public final void b() {
        com.facebook.appevents.codeless.i iVar = this.f32540d;
        iVar.getClass();
        QuickFilterChip quickFilterChip = (QuickFilterChip) this.b;
        quickFilterChip.getClass();
        c cVar = quickFilterChip.f32531c;
        if (cVar != null) {
            in.swiggy.android.widget.list.expandable.cta.di.a aVar = cVar.b;
            if (aVar instanceof i) {
                ((i) aVar).f32544e.q(iVar);
            }
        }
        dismiss();
    }
}
