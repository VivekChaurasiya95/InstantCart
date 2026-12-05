package in.swiggy.android.imPdp.views;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.p0;
import in.swiggy.android.imPdp.viewmodels.u;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IMPdpFragment f53037a;
    public final /* synthetic */ p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f53038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f53039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mxn.instamart.pdp.b f53040e;

    public l(IMPdpFragment iMPdpFragment, p0 p0Var, LinearLayoutManager linearLayoutManager, Ref$IntRef ref$IntRef, in.swiggy.android.mxn.instamart.pdp.b bVar) {
        this.f53037a = iMPdpFragment;
        this.b = p0Var;
        this.f53038c = linearLayoutManager;
        this.f53039d = ref$IntRef;
        this.f53040e = bVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        View viewG;
        IMPdpFragment iMPdpFragment = this.f53037a;
        if (i2 == 0 && iMPdpFragment.Y1 && iMPdpFragment.a2 && (viewG = this.b.g(this.f53038c)) != null) {
            int iS = ((e1) viewG.getLayoutParams()).f11439a.s() - 1;
            if (iS < 0) {
                iS = 0;
            }
            Ref$IntRef ref$IntRef = this.f53039d;
            if (ref$IntRef.f87427a != iS && iS != ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).f52872j) {
                in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1();
                int i3 = hVar.f52872j;
                hVar.f52873k = i3;
                hVar.f52874l = iS;
                Pair pairT3 = hVar.T3(iS, i3);
                String str = (String) pairT3.f87263a;
                String str2 = (String) pairT3.b;
                Object objW = CollectionsKt.W(iS, hVar.f52867e);
                u uVar = objW instanceof u ? (u) objW : null;
                if (uVar != null) {
                    hVar.l4(uVar, str, str2, "pdp-floating-item-icon-swipe");
                }
                ref$IntRef.f87427a = iS;
            }
            ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).F.y0(iS);
        }
        if (i2 == 1) {
            iMPdpFragment.Z1 = false;
            iMPdpFragment.a2 = true;
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        this.f53040e.f(recyclerView);
    }
}
