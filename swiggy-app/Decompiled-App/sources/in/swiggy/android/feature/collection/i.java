package in.swiggy.android.feature.collection;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import java.util.HashMap;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48058a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48061e;

    public /* synthetic */ i(View view, int i2, RecyclerView recyclerView, in.swiggy.android.imPdp.viewmodels.l0 l0Var) {
        this.f48058a = 2;
        this.f48060d = view;
        this.f48059c = i2;
        this.f48061e = recyclerView;
        this.b = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewC;
        int[] iArrC;
        int i2;
        int i3 = this.f48058a;
        int i4 = this.f48059c;
        Object obj = this.f48061e;
        Object obj2 = this.b;
        Object obj3 = this.f48060d;
        switch (i3) {
            case 0:
                k.f((LinearLayoutManager) obj2, i4, ((k) obj3).b.B6(i4), (SwiggyCommonRecyclerView) obj);
                break;
            case 1:
                IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) obj3;
                NestedScrollView nestedScrollView = (NestedScrollView) obj;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj2;
                View childAt = nestedScrollView.getChildAt(0);
                if (childAt != null && (viewC = linearLayoutManager.C(i4)) != null) {
                    int top = 0;
                    while (viewC != null && !viewC.equals(childAt)) {
                        top += viewC.getTop();
                        Object parent = viewC.getParent();
                        viewC = parent instanceof View ? (View) parent : null;
                    }
                    int iB = kotlin.math.c.b(80.0f * nestedScrollView.getResources().getDisplayMetrics().density);
                    int height = childAt.getHeight() - nestedScrollView.getHeight();
                    if (height < 0) {
                        height = 0;
                    }
                    int iD = kotlin.ranges.r.d(top - iB, 0, height);
                    if (height >= 100 && iD < 100) {
                        iD = 100;
                    }
                    if (iMPdpChildLayout != null) {
                        iMPdpChildLayout.v(iD);
                    }
                    nestedScrollView.v(iD);
                }
                break;
            case 2:
                View view = (View) obj3;
                RecyclerView recyclerView = (RecyclerView) obj;
                in.swiggy.android.imPdp.viewmodels.l0 l0Var = (in.swiggy.android.imPdp.viewmodels.l0) obj2;
                view.setVisibility(i4 <= recyclerView.getHeight() ? 0 : 8);
                if (i4 <= recyclerView.getHeight()) {
                    HashMap map = l0Var.f52911l;
                    if (map.get(Integer.valueOf(l0Var.n)) == null) {
                        l0Var.S3("impression-show-more", true);
                        map.put(Integer.valueOf(l0Var.n), Boolean.TRUE);
                    }
                }
                recyclerView.setPadding(0, 0, 0, i4 < recyclerView.getHeight() ? view.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_24dp) : view.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                break;
            case 3:
                View view2 = (View) obj;
                ViewGroup viewGroup = (ViewGroup) obj2;
                float translationX = view2.getTranslationX();
                ((Ref$FloatRef) obj3).f87426a = translationX;
                view2.setTag(in.swiggy.android.mxn.bindingadapters.w.f58362a, Float.valueOf(translationX));
                viewGroup.setTranslationX(viewGroup.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                view2.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(view2, 15), ((long) i4) * 180);
                break;
            case 4:
                in.swiggy.android.reels.player.impl.d dVar = (in.swiggy.android.reels.player.impl.d) obj3;
                com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) obj;
                String str = (String) obj2;
                try {
                    in.swiggy.android.commons.utils.w.d("Retrying video load for mediaIndex: " + i4 + ", mediaId: " + str);
                    rVar.e0();
                    boolean zA0 = rVar.a0();
                    int[] iArrF = dVar.f();
                    in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                    String strS = in.swiggy.android.commons.utils.imageutil.g.s(str, dVar.b, iArrF[1], iArrF[0], false, dVar.f62485c, ((Boolean) dVar.f62490h.getF87262a()).booleanValue(), 16);
                    com.google.android.exoplayer2.upstream.cache.p pVar = dVar.f62493k;
                    if (pVar != null) {
                        pVar.m(strS);
                    }
                    rVar.b();
                    if (zA0) {
                        rVar.v(true);
                    }
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.g("Failed to retry video load: " + e2.getMessage());
                    dVar.g(i4, str);
                    return;
                }
                break;
            default:
                RecyclerView recyclerView2 = (RecyclerView) obj3;
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) obj2;
                in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) obj;
                Object tag = recyclerView2.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_snap_helper_tag);
                in.swiggy.android.widget.clustercard.s sVar = tag instanceof in.swiggy.android.widget.clustercard.s ? (in.swiggy.android.widget.clustercard.s) tag : null;
                View viewG = sVar != null ? sVar.g(linearLayoutManager2) : null;
                if (sVar != null && viewG != null && ((i2 = (iArrC = sVar.c(linearLayoutManager2, viewG))[0]) != 0 || iArrC[1] != 0)) {
                    recyclerView2.scrollBy(i2, iArrC[1]);
                }
                iVar.getClass();
                if (!iVar.i1()) {
                    iVar.y1(new IntRange(i4, i4, 1));
                } else {
                    iVar.A1(recyclerView2);
                }
                break;
        }
    }

    public /* synthetic */ i(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, in.swiggy.android.widget.clustercard.i iVar, int i2) {
        this.f48058a = 5;
        this.f48060d = recyclerView;
        this.b = linearLayoutManager;
        this.f48061e = iVar;
        this.f48059c = i2;
    }

    public /* synthetic */ i(in.swiggy.android.reels.player.impl.d dVar, com.google.android.exoplayer2.r rVar, int i2, String str) {
        this.f48058a = 4;
        this.f48060d = dVar;
        this.f48061e = rVar;
        this.f48059c = i2;
        this.b = str;
    }

    public /* synthetic */ i(Object obj, View view, Object obj2, int i2, int i3) {
        this.f48058a = i3;
        this.f48060d = obj;
        this.f48061e = view;
        this.b = obj2;
        this.f48059c = i2;
    }
}
