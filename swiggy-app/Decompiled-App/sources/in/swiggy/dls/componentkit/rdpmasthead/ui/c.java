package in.swiggy.dls.componentkit.rdpmasthead.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.h;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.componentkit.databinding.l;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.i;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f81649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f81650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f81651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f81652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f81653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f81654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f81655k;

    public c(List list, int i2, int i3, int i4, boolean z, boolean z2, Function0 function0) {
        list.getClass();
        this.f81648d = i2;
        this.f81649e = i3;
        this.f81650f = i4;
        this.f81651g = z;
        this.f81652h = z2;
        this.f81653i = function0;
        this.f81654j = true;
        this.f81655k = list;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        boolean z = this.f81654j;
        List list = this.f81655k;
        if (!z || list.size() <= 1) {
            return list.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int i3;
        int i4;
        b bVar = (b) w1Var;
        c cVar = bVar.v;
        boolean z = this.f81654j;
        List list = this.f81655k;
        if (z) {
            i2 %= list.size();
        }
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar2 = (in.swiggy.dls.componentkit.rdpmasthead.datamodels.c) list.get(i2);
        cVar2.getClass();
        l lVar = bVar.u;
        ImageView imageView = lVar.w;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i5 = cVar.f81649e;
        layoutParams.height = i5;
        lVar.x.getLayoutParams().height = cVar.f81650f;
        Function0 function0 = cVar.f81653i;
        if (function0 != null) {
            lVar.f10142e.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(19, function0));
        }
        e eVar = cVar2.f81625a;
        try {
            com.bumptech.glide.l lVarX = com.bumptech.glide.c.e(imageView).k().X(eVar.b.b(i5, cVar.f81648d, eVar.f45173a));
            boolean z2 = cVar.f81651g;
            boolean z3 = cVar.f81652h;
            if (z2) {
                i3 = z3 ? f.dls_ck_events_placeholder_dark : f.dls_ck_events_placeholder;
            } else {
                i3 = z3 ? f.dls_ck_rdpmasthead_dark_placeholder : f.dls_ck_bg_dinersone_rx_placeholder;
            }
            com.bumptech.glide.l lVar2 = (com.bumptech.glide.l) lVarX.v(i3);
            boolean z4 = cVar.f81651g;
            boolean z5 = cVar.f81652h;
            if (z4) {
                i4 = z5 ? f.dls_ck_events_placeholder_dark : f.dls_ck_events_placeholder;
            } else {
                i4 = z5 ? f.dls_ck_rdpmasthead_dark_placeholder : f.dls_ck_bg_dinersone_rx_placeholder;
            }
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) lVar2.j(i4)).R(new a(cVar2, bVar, cVar)).c()).P(imageView);
        } catch (Exception e2) {
            String strR = g.r(e2);
            kotlin.jvm.functions.c cVar3 = cVar2.f81628e;
            if (cVar3 != null) {
                cVar3.invoke(Integer.valueOf(bVar.p()), strR, Boolean.FALSE);
            }
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        l lVar = (l) h.d(LayoutInflater.from(viewGroup.getContext()), i.dls_ck_dineout_rdp_detail_image_item, viewGroup, false, null);
        lVar.getClass();
        return new b(this, lVar);
    }
}
