package in.swiggy.android.feature.dbbpopup.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.commonapp.databinding.d3;
import in.swiggy.android.commonapp.databinding.f3;
import in.swiggy.android.commonapp.databinding.j3;
import in.swiggy.android.commonapp.databinding.l3;
import in.swiggy.android.commonapp.databinding.m3;
import in.swiggy.android.commonapp.databinding.o3;
import in.swiggy.android.commonapp.databinding.p3;
import in.swiggy.android.feature.dbbpopup.view.viewmodel.k;
import in.swiggy.android.feature.dbbpopup.view.viewmodel.m;
import in.swiggy.android.feature.dbbpopup.view.viewmodel.p;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f48400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f48401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.datamodel.a f48402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f48403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f48404h;

    public j(Context context, ArrayList arrayList, Function2 function2, in.swiggy.android.feature.dbbpopup.datamodel.a aVar, Function0 function0) {
        context.getClass();
        this.f48400d = context;
        this.f48401e = function2;
        this.f48402f = aVar;
        this.f48403g = function0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        this.f48404h = arrayList2;
    }

    public static final void w(j jVar, String str, int i2, ActionScrollToWidgetType actionScrollToWidgetType) {
        Function2 function2 = jVar.f48401e;
        if (function2 != null) {
            function2.invoke(str, actionScrollToWidgetType);
        }
        in.swiggy.android.feature.dbbpopup.datamodel.a aVar = jVar.f48402f;
        if (aVar != null) {
            aVar.f48290d.invoke(Integer.valueOf(i2));
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f48404h.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        ArrayList arrayList = this.f48404h;
        if (((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48338h == BannerType.OFFER_BUNDLE || ((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48338h == BannerType.CHURN_MANAGEMENT || ((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48338h == BannerType.HABIT_FORMING) {
            return 3;
        }
        int i3 = i.f48398a[((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48336f.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return 2;
            }
            BannerType bannerType = ((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48338h;
            return (bannerType != null ? i.f48399c[bannerType.ordinal()] : -1) == 1 ? 6 : 1;
        }
        BottomToolTipCardType bottomToolTipCardType = ((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48339i;
        if (BannerType.BG_IMAGE == ((in.swiggy.android.feature.dbbpopup.datamodel.i) arrayList.get(i2)).f48338h) {
            return 7;
        }
        int i4 = bottomToolTipCardType != null ? i.b[bottomToolTipCardType.ordinal()] : -1;
        if (i4 == 1 || i4 == 2) {
            return 0;
        }
        if (i4 != 3) {
            return i4 != 4 ? 0 : 5;
        }
        return 4;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        in.swiggy.android.feature.dbbpopup.datamodel.i iVar = (in.swiggy.android.feature.dbbpopup.datamodel.i) this.f48404h.get(i2);
        boolean z = w1Var instanceof h;
        Function0 function0 = this.f48403g;
        if (z) {
            m mVar = new m(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$1(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            j3 j3Var = ((h) w1Var).u;
            j3Var.Z(mVar);
            j3Var.j();
            return;
        }
        if (w1Var instanceof d) {
            in.swiggy.android.feature.dbbpopup.view.viewmodel.i iVar2 = new in.swiggy.android.feature.dbbpopup.view.viewmodel.i(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$2(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            m3 m3Var = ((d) w1Var).u;
            m3Var.Z(iVar2);
            m3Var.j();
            return;
        }
        if (w1Var instanceof g) {
            k kVar = new k(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$3(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            p3 p3Var = ((g) w1Var).u;
            p3Var.Z(kVar);
            p3Var.j();
            return;
        }
        if (w1Var instanceof b) {
            p pVar = new p(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$4(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            f3 f3Var = ((b) w1Var).u;
            f3Var.Z(pVar);
            f3Var.j();
            return;
        }
        if (w1Var instanceof a) {
            p pVar2 = new p(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$5(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            d3 d3Var = ((a) w1Var).u;
            d3Var.Z(pVar2);
            d3Var.j();
            return;
        }
        if (w1Var instanceof c) {
            in.swiggy.android.feature.dbbpopup.view.viewmodel.h hVar = new in.swiggy.android.feature.dbbpopup.view.viewmodel.h(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$6(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            l3 l3Var = ((c) w1Var).u;
            l3Var.Z(hVar);
            l3Var.j();
            return;
        }
        if (w1Var instanceof f) {
            in.swiggy.android.feature.dbbpopup.view.viewmodel.j jVar = new in.swiggy.android.feature.dbbpopup.view.viewmodel.j(this.f48400d, i2, iVar, new ScrollAdapter$onBindViewHolder$7(3, this, j.class, "onCtaClick", "onCtaClick(Ljava/lang/String;ILin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), function0);
            o3 o3Var = ((f) w1Var).u;
            o3Var.Z(jVar);
            o3Var.j();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 0) {
            int i3 = m3.A;
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
            m3 m3Var = (m3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_dbb_popup_image, viewGroup, false, null);
            m3Var.getClass();
            return new d(m3Var);
        }
        if (i2 == 3) {
            int i4 = j3.A;
            DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
            j3 j3Var = (j3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_dbb_popup_generic_ui, viewGroup, false, null);
            j3Var.getClass();
            return new h(j3Var);
        }
        if (i2 == 4) {
            int i5 = f3.z;
            DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
            f3 f3Var = (f3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_cbcc_card_small, viewGroup, false, null);
            f3Var.getClass();
            return new b(f3Var);
        }
        if (i2 == 5) {
            int i6 = d3.z;
            DataBinderMapperImpl dataBinderMapperImpl4 = androidx.databinding.h.f10124a;
            d3 d3Var = (d3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_cbcc_card_medium, viewGroup, false, null);
            d3Var.getClass();
            return new a(d3Var);
        }
        if (i2 == 6) {
            int i7 = o3.B;
            DataBinderMapperImpl dataBinderMapperImpl5 = androidx.databinding.h.f10124a;
            o3 o3Var = (o3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_dbb_popup_lottie_bg, viewGroup, false, null);
            o3Var.getClass();
            return new f(o3Var);
        }
        if (i2 != 7) {
            int i8 = p3.A;
            DataBinderMapperImpl dataBinderMapperImpl6 = androidx.databinding.h.f10124a;
            p3 p3Var = (p3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_dbb_popup_lottie, viewGroup, false, null);
            p3Var.getClass();
            return new g(p3Var);
        }
        int i9 = l3.B;
        DataBinderMapperImpl dataBinderMapperImpl7 = androidx.databinding.h.f10124a;
        l3 l3Var = (l3) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.item_dbb_popup_image_bg, viewGroup, false, null);
        l3Var.getClass();
        return new c(l3Var);
    }
}
