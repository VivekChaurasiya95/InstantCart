package in.swiggy.android.widget.instamart.grid.viewModel.section;

import android.content.Context;
import android.os.Handler;
import androidx.concurrent.futures.q;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f73667a;
    public final in.swiggy.android.tejas.im.reels.models.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f73668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridLayout f73671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.functions.d f73672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f73674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.h f73675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f73676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f73677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.d f73678m;
    public final ArrayList n;
    public int o;
    public int p;
    public final Lazy q;
    public final Lazy r;
    public final in.swiggy.android.widget.instamart.item.autoplay.b s;
    public final in.swiggy.android.widget.instamart.item.component.reels.e t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final q y;
    public u1 z;

    public g(List list, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.tejas.im.reels.models.b bVar, Map map, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.d dVar, String str, int i4, in.swiggy.android.mvvm.h hVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar, in.swiggy.android.instamart.repository.d dVar2) {
        list.getClass();
        cVar.getClass();
        bVar.getClass();
        gridLayout.getClass();
        str.getClass();
        aVar.getClass();
        this.f73667a = list;
        this.b = bVar;
        this.f73668c = map;
        this.f73669d = i2;
        this.f73670e = i3;
        this.f73671f = gridLayout;
        this.f73672g = dVar;
        this.f73673h = str;
        this.f73674i = i4;
        this.f73675j = hVar;
        this.f73676k = function0;
        this.f73677l = aVar;
        this.f73678m = dVar2;
        this.n = new ArrayList();
        this.q = LazyKt.lazy(new f(this, 0));
        this.r = LazyKt.lazy(new f(this, 1));
        this.s = new in.swiggy.android.widget.instamart.item.autoplay.b(cVar, new f(this, 2));
        this.t = new in.swiggy.android.widget.instamart.item.component.reels.e();
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.y = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
    }

    public final in.swiggy.android.perfkit.mediapolicy.c a() {
        in.swiggy.android.perfkit.mediapolicy.c cVarA = ((in.swiggy.android.perfkit.mediapolicy.e) this.q.getF87262a()).a(MediaIntent.AUTOMATIC);
        in.swiggy.android.widget.commons.mediapolicy.i iVar = (in.swiggy.android.widget.commons.mediapolicy.i) this.r.getF87262a();
        if (iVar != null) {
            iVar.a(cVarA.f61921a);
        }
        return cVarA;
    }

    public final void b() {
        g gVar;
        ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9;
        g gVar2 = this;
        if (gVar2.w) {
            return;
        }
        gVar2.w = true;
        gVar2.x = false;
        ItemStyle style = gVar2.b.getStyle();
        if (style != null) {
            in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gVar2.f73671f, style.getWidth(), style.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
            gVar2.f73675j.a(dVar);
            gVar2.o = dVar.e();
            gVar2.p = dVar.d();
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = gVar2.f73677l.b;
        List list = gVar2.f73667a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.im.analytics.a aVar2 = (in.swiggy.android.tejas.im.analytics.a) obj;
            int i4 = gVar2.o;
            int i5 = gVar2.p;
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$1 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$1 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$1(1, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "onVideoEnded", "onVideoEnded(I)V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$2 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$2 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$2(1, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "onVideoPlaybackFailed", "onVideoPlaybackFailed(I)V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$3 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$3 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$3(1, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "onItemBecameVisible", "onItemBecameVisible(I)V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$4 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$4 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$4(1, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "onItemBecameHidden", "onItemBecameHidden(I)V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$5 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$5 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$5(1, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "onItemFullyVisible", "onItemFullyVisible(I)V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$6 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$6 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$6(1, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "onItemNotFullyVisible", "onItemNotFullyVisible(I)V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$7 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$7 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$7(0, gVar2.s, in.swiggy.android.widget.instamart.item.autoplay.b.class, "pauseForNavigation", "pauseForNavigation()V", 0);
            ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$8 imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$8 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$8(2, gVar2, g.class, "precacheUpcomingFor", "precacheUpcomingFor(ILandroid/content/Context;)V", 0);
            in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = aVar;
            if (i2 == 0) {
                gVar = this;
                imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9 = new ImReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9(2, this, g.class, "warmFirstReelOnApproach", "warmFirstReelOnApproach(ILandroid/content/Context;)V", 0);
            } else {
                gVar = this;
                imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9 = null;
            }
            GridItemOrdering itemOrdering = gVar.f73671f.getItemOrdering();
            if (itemOrdering == null) {
                itemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            GridItemOrdering gridItemOrdering = itemOrdering;
            g gVar3 = gVar;
            int i6 = i2;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d(aVar2, i6, i4, i5, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$1, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$2, gVar3.f73672g, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$3, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$4, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$5, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$6, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$7, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$8, imReelsCollectionSectionViewModel$createChildViewModels$childVms$1$9, new in.swiggy.android.widget.instamart.item.kit.b(gVar.f73669d, gVar.f73670e, i6, gVar.f73674i, gridItemOrdering), gVar3.f73673h, gVar3.f73668c, gVar3.f73676k, aVar3));
            gVar2 = gVar3;
            arrayList = arrayList2;
            aVar = aVar3;
            i2 = i3;
        }
        g gVar4 = gVar2;
        ArrayList arrayList3 = gVar4.n;
        arrayList3.addAll(arrayList);
        in.swiggy.android.widget.instamart.item.autoplay.b bVar = gVar4.s;
        bVar.getClass();
        bVar.f73740c = arrayList3;
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d) it.next()).init();
        }
        gVar4.c();
    }

    public final void c() {
        in.swiggy.android.instamart.repository.d dVar = this.f73678m;
        if (dVar == null) {
            return;
        }
        this.z = kotlinx.coroutines.n.w(this.y, null, null, new ImReelsCollectionSectionViewModel$subscribeSessionSeenIfNeeded$1(dVar, this, null), 3);
    }

    public final void e(Context context) {
        List list = this.f73667a;
        if (!list.isEmpty() && this.o > 0 && this.p > 0) {
            String strB = ((in.swiggy.android.tejas.im.analytics.a) list.get(0)).d().b();
            String string = strB != null ? StringsKt.u0(strB).toString() : null;
            if (string == null) {
                string = "";
            }
            String str = string;
            if (str.length() == 0) {
                return;
            }
            String strS = in.swiggy.android.commons.utils.imageutil.g.s(str, context, this.p, this.o, false, BusinessLine.Instamart, false, 80);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            this.t.b(applicationContext, z.c(strS));
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final void onRelease() {
        List listE0;
        u1 u1Var = this.z;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.z = null;
        if (this.x) {
            return;
        }
        this.x = true;
        in.swiggy.android.widget.instamart.item.autoplay.b bVar = this.s;
        bVar.f73747j = 0;
        bVar.v = false;
        bVar.u = false;
        bVar.f73748k = false;
        bVar.n = -1;
        bVar.p = false;
        bVar.q = false;
        bVar.g();
        Handler handler = bVar.w;
        handler.removeCallbacks(bVar.z);
        handler.removeCallbacks(bVar.x);
        handler.removeCallbacks(bVar.y);
        bVar.i();
        bVar.f73741d = null;
        in.swiggy.android.commonsui.exoplayerpool.c cVar = bVar.f73739a;
        cVar.c(bVar);
        cVar.e(bVar);
        in.swiggy.android.widget.instamart.item.component.reels.e eVar = this.t;
        synchronized (eVar.b) {
            listE0 = CollectionsKt.E0(eVar.b.values());
            eVar.b.clear();
        }
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            ((g1) it.next()).e(null);
        }
        this.u = false;
    }
}
