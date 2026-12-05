package in.swiggy.android.instamartcommons.imReels.adapter;

import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.instamart_widgets.databinding.w;
import in.swiggy.android.instamartcommons.databinding.h;
import in.swiggy.android.instamartcommons.imReels.model.ReelItemState;
import in.swiggy.android.instamartcommons.imReels.view.ImReelItemView;
import in.swiggy.android.mxn.databinding.x;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.im.reels.ImReelWidgetEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends v0 {
    public static final in.swiggy.android.dls.filterchip.dropdown.c p = new in.swiggy.android.dls.filterchip.dropdown.c(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.factory.a f55124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f55126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.fragment.b f55127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f55128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f55129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f55130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RecyclerView f55131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.instamartcommons.imReels.fragment.b f55132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.recyclerview.widget.d f55133m;
    public List n;
    public g o;

    public c(in.swiggy.android.instamartcommons.imReels.factory.a aVar, int i2, j jVar, in.swiggy.android.instamartcommons.imReels.fragment.b bVar) {
        aVar.getClass();
        jVar.getClass();
        this.f55124d = aVar;
        this.f55125e = i2;
        this.f55126f = jVar;
        this.f55127g = bVar;
        this.f55129i = new LinkedHashMap();
        this.f55130j = new LinkedHashMap();
        this.f55133m = new androidx.recyclerview.widget.d(this, p);
        this.n = EmptyList.f87280a;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f55133m.f11413f.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        g gVar = (g) this.f55133m.f11413f.get(i2);
        if (gVar instanceof f) {
            return 0;
        }
        if (Intrinsics.e(gVar, e.f55135a)) {
            return 1;
        }
        if (Intrinsics.e(gVar, d.f55134a)) {
            return 2;
        }
        p.j();
        return 0;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void m(RecyclerView recyclerView) {
        this.f55131k = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    /* JADX WARN: Code duplicated, block: B:47:0x0136  */
    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        u uVar;
        u uVar2;
        ObservableField observableField;
        if (!(w1Var instanceof b)) {
            if (w1Var instanceof a) {
                w1Var.f11577a.findViewById(in.swiggy.android.instamartcommons.d.btn_retry).setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 15));
                return;
            }
            return;
        }
        b bVar = (b) w1Var;
        Object obj = this.f55133m.f11413f.get(i2);
        obj.getClass();
        in.swiggy.android.instamartcommons.imReels.model.a aVar = ((f) obj).f55136a;
        in.swiggy.android.instamartcommons.databinding.f fVar = bVar.u;
        aVar.getClass();
        ObservableField observableField2 = aVar.f55180e;
        ImReelWidgetEntity imReelWidgetEntity = aVar.f55179d;
        observableField2.f(ReelItemState.THUMBNAIL);
        c cVar = bVar.v;
        LinkedHashMap linkedHashMap = cVar.f55130j;
        String str = aVar.f55177a;
        Pair pair = (Pair) linkedHashMap.get(str);
        if (pair == null || !Intrinsics.e(pair.f87263a, aVar)) {
            in.swiggy.android.instamartcommons.imReels.factory.a aVar2 = cVar.f55124d;
            in.swiggy.android.instamartcommons.imReels.fragment.b bVar2 = cVar.f55127g;
            aVar2.getClass();
            GridEntity gridEntityB = imReelWidgetEntity.getData().b();
            if (gridEntityB == null) {
                uVar = null;
            } else {
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(aVar2.f55137a, 0, gridEntityB, EmptyList.f87280a, p0.e(new Pair(q.a(u.class), WidgetVariant.VARIANT_IM_REELS)), BusinessLine.Instamart, bVar2, null, 64);
                if (aVarB instanceof u) {
                    uVar = (u) aVarB;
                } else {
                    uVar = null;
                }
            }
            if (uVar == null) {
                uVar2 = null;
            } else {
                linkedHashMap.put(str, new Pair(aVar, uVar));
                uVar2 = uVar;
            }
        } else {
            uVar2 = (u) pair.b;
        }
        u uVar3 = uVar2 != null ? uVar2 : null;
        if (uVar3 != null && (observableField = uVar3.K2) != null) {
            observableField.f(0);
        }
        fVar.Z(aVar);
        View view = fVar.f10142e;
        view.getClass();
        ImReelItemView imReelItemView = (ImReelItemView) view;
        LinkedHashMap linkedHashMap2 = cVar.f55129i;
        Object obj2 = linkedHashMap2.get(str);
        if (obj2 == null) {
            in.swiggy.android.tejas.im.reels.c cVarC = imReelWidgetEntity.getData().c();
            String strD = cVarC.d();
            String strE = cVarC.e();
            String str2 = !StringsKt.T(strE) ? strE : null;
            List listC = cVarC.c();
            String strB = cVarC.b();
            String str3 = !StringsKt.T(strB) ? strB : null;
            String strA = cVarC.a();
            in.swiggy.android.instamart_widgets.headerwidget.d dVar = new in.swiggy.android.instamart_widgets.headerwidget.d(new in.swiggy.android.tejas.im.headerwidget.a(strD, str2, str3, listC, !StringsKt.T(strA) ? strA : null), cVar.f55126f);
            linkedHashMap2.put(str, dVar);
            obj2 = dVar;
        }
        in.swiggy.android.instamart_widgets.headerwidget.d dVar2 = (in.swiggy.android.instamart_widgets.headerwidget.d) obj2;
        in.swiggy.android.commonsui.ui.databinding.j jVar = imReelItemView.f55241a;
        ImageView imageView = (ImageView) jVar.f32423f;
        w wVar = (w) jVar.f32424g;
        x xVar = (x) jVar.f32422e;
        in.swiggy.android.dls.imageloading.e eVar = aVar.f55178c;
        if (eVar != null) {
            String str4 = eVar.f45173a;
            if (StringsKt.T(str4)) {
                imageView.setImageDrawable(null);
            } else {
                DisplayMetrics displayMetrics = imageView.getResources().getDisplayMetrics();
                eVar.f45174c.a(eVar.b.b(displayMetrics.heightPixels, displayMetrics.widthPixels, str4), imageView, new in.swiggy.android.commonapp.navigator.a(25));
            }
        } else {
            imageView.setImageDrawable(null);
        }
        wVar.Z(dVar2);
        wVar.j();
        xVar.Z(uVar2);
        xVar.j();
        xVar.f10142e.setVisibility(uVar2 == null ? 8 : 0);
        fVar.j();
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 1) {
            int i3 = h.A;
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
            h hVar = (h) z.s(layoutInflaterFrom, in.swiggy.android.instamartcommons.e.layout_reels_shimmer, viewGroup, false, null);
            hVar.getClass();
            return new in.swiggy.android.dinersone.dineoutHalfCard.d(hVar.f10142e);
        }
        if (i2 == 2) {
            View viewInflate = layoutInflaterFrom.inflate(in.swiggy.android.instamartcommons.e.layout_reels_error, viewGroup, false);
            viewInflate.getClass();
            return new a(viewInflate);
        }
        int i4 = in.swiggy.android.instamartcommons.databinding.f.z;
        DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
        in.swiggy.android.instamartcommons.databinding.f fVar = (in.swiggy.android.instamartcommons.databinding.f) z.s(layoutInflaterFrom, in.swiggy.android.instamartcommons.e.item_video_feed, viewGroup, false, null);
        fVar.getClass();
        return new b(this, fVar);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        this.f55131k = null;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        w1Var.getClass();
        if (w1Var instanceof b) {
            ((b) w1Var).Q(null);
        }
    }

    public final void w(r rVar, int i2, boolean z) {
        rVar.getClass();
        RecyclerView recyclerView = this.f55131k;
        w1 w1VarL = recyclerView != null ? recyclerView.L(i2) : null;
        b bVar = w1VarL instanceof b ? (b) w1VarL : null;
        if (bVar == null) {
            return;
        }
        if (z) {
            bVar.Q(null);
        } else {
            bVar.Q(rVar);
        }
    }

    public final ArrayList x() {
        List list = this.n;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new f((in.swiggy.android.instamartcommons.imReels.model.a) it.next()));
        }
        return CollectionsKt.j0(a0.k(this.o), arrayList);
    }

    public final in.swiggy.android.instamartcommons.imReels.model.a y(int i2) {
        List list = this.f55133m.f11413f;
        list.getClass();
        Object objW = CollectionsKt.W(i2, list);
        f fVar = objW instanceof f ? (f) objW : null;
        if (fVar != null) {
            return fVar.f55136a;
        }
        return null;
    }

    public final void z(boolean z) {
        in.swiggy.android.instamartcommons.imReels.model.a aVar;
        List list = this.f55133m.f11413f;
        list.getClass();
        Object objW = CollectionsKt.W(this.f55128h, list);
        f fVar = objW instanceof f ? (f) objW : null;
        if (fVar == null || (aVar = fVar.f55136a) == null) {
            return;
        }
        ObservableField observableField = aVar.f55180e;
        ReelItemState reelItemState = (ReelItemState) observableField.b;
        if (reelItemState == null) {
            return;
        }
        if (z) {
            observableField.f(ReelItemState.BUFFER);
        } else if (reelItemState == ReelItemState.BUFFER) {
            observableField.f(ReelItemState.THUMBNAIL);
        }
    }
}
