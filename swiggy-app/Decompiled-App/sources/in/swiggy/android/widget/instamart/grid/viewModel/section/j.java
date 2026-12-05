package in.swiggy.android.widget.instamart.grid.viewModel.section;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.instamart.item.grid.viewModel.p0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.s0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.v0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.multicategory.models.b f73692a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridLayout f73695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.d f73696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f73697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f73699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mvvm.h f73701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BusinessLine f73702l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f73703m;
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a n;
    public final ArrayList o;
    public int p;
    public int q;
    public final Lazy r;

    public j(in.swiggy.android.tejas.im.multicategory.models.b bVar, Map map, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.d dVar, Function1 function1, String str, int i4, String str2, in.swiggy.android.mvvm.h hVar, BusinessLine businessLine, in.swiggy.android.imCart.listeners.k kVar, Function0 function0, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar) {
        bVar.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        aVar.getClass();
        this.f73692a = bVar;
        this.b = map;
        this.f73693c = i2;
        this.f73694d = i3;
        this.f73695e = gridLayout;
        this.f73696f = dVar;
        this.f73697g = function1;
        this.f73698h = str;
        this.f73699i = i4;
        this.f73700j = str2;
        this.f73701k = hVar;
        this.f73702l = businessLine;
        this.f73703m = function0;
        this.n = aVar;
        this.o = new ArrayList();
        this.r = LazyKt.lazy(new s(this, 21));
    }

    public static final void a(j jVar, String str, String str2, ArrayList arrayList) {
        jVar.getClass();
        String strT = x.t(str, "swiggy://stores", "/api/v1", false);
        in.swiggy.android.listingkit.handlers.c cVarA = jVar.n.b.a();
        if (cVarA != null) {
            in.swiggy.android.listingkit.handlers.c.o0(cVarA, "IM_reorder", "store-menu-items-instamart-hc", strT, str2, arrayList, 28);
        }
    }

    public final void b() {
        j jVar;
        in.swiggy.swiggy.mxn_kit.common.d dVar;
        ArrayList arrayList;
        j jVar2 = this;
        in.swiggy.android.tejas.im.multicategory.models.b bVar = jVar2.f73692a;
        ItemStyle style = bVar.getStyle();
        in.swiggy.android.mvvm.h hVar = jVar2.f73701k;
        if (style != null) {
            in.swiggy.swiggy.mxn_kit.common.d dVar2 = new in.swiggy.swiggy.mxn_kit.common.d(jVar2.f73695e, style.getWidth(), style.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
            hVar.a(dVar2);
            jVar2.p = dVar2.e();
            jVar2.q = dVar2.d();
        }
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = jVar2.n;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = aVar.b;
        int i2 = 0;
        for (Object obj : bVar.getItems()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.im.analytics.b bVar2 = (in.swiggy.android.tejas.im.analytics.b) obj;
            int i4 = i.f73691a[bVar.a().ordinal()];
            kotlin.jvm.functions.d dVar3 = jVar2.f73696f;
            ArrayList arrayList2 = jVar2.o;
            GridLayout gridLayout = jVar2.f73695e;
            if (i4 == 1) {
                jVar = jVar2;
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.p;
                GridItemOrdering itemOrdering = gridLayout.getItemOrdering();
                if (itemOrdering == null) {
                    itemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                arrayList2.add(new p0(bVar2, jVar.b, dVar3, aVar3, jVar.f73698h, new in.swiggy.android.widget.instamart.item.kit.b(jVar.f73693c, jVar.f73694d, i2, jVar.f73699i, itemOrdering), jVar.f73703m, jVar.p, jVar.q, jVar.f73700j, aVar2.f74128f, aVar2.f74129g, aVar2.f74130h, b0.f42385e));
            } else if (i4 == 2) {
                jVar = jVar2;
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.p;
                GridItemOrdering itemOrdering2 = gridLayout.getItemOrdering();
                if (itemOrdering2 == null) {
                    itemOrdering2 = GridItemOrdering.COLUMN_WISE;
                }
                arrayList2.add(new y0(bVar2, jVar.b, dVar3, aVar4, jVar.f73698h, jVar.f73702l, new in.swiggy.android.widget.instamart.item.kit.b(jVar.f73693c, jVar.f73694d, i2, jVar.f73699i, itemOrdering2), jVar.f73703m, jVar.p, jVar.q, jVar.f73700j, aVar2.f74128f, aVar2.f74129g, aVar2.f74130h, b0.f42385e));
            } else if (i4 == 3) {
                jVar = jVar2;
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar2.p;
                GridItemOrdering itemOrdering3 = gridLayout.getItemOrdering();
                if (itemOrdering3 == null) {
                    itemOrdering3 = GridItemOrdering.COLUMN_WISE;
                }
                arrayList2.add(new v0(bVar2, jVar.b, dVar3, aVar5, jVar.f73698h, jVar.f73702l, new in.swiggy.android.widget.instamart.item.kit.b(jVar.f73693c, jVar.f73694d, i2, jVar.f73699i, itemOrdering3), jVar.f73703m, jVar.p, jVar.q, jVar.f73700j, aVar2.f74128f, aVar2.f74129g, aVar2.f74130h, new MutiCategorySectionViewModel$createChildViewModels$1$item$3(3, jVar, j.class, "launchSplitPageOverlay", "launchSplitPageOverlay(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", 0), b0.f42385e));
            } else if (i4 != 4) {
                jVar = jVar2;
            } else {
                ItemStyle itemStyleF = bVar2.c().f();
                if (itemStyleF == null) {
                    dVar = null;
                } else {
                    dVar = new in.swiggy.swiggy.mxn_kit.common.d(jVar2.f73695e, itemStyleF.getWidth(), itemStyleF.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                    hVar.a(dVar);
                }
                in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = aVar.b;
                in.swiggy.android.mvvm.base.a s0Var = null;
                int i5 = i.b[bVar2.c().i().ordinal()];
                if (i5 == 1) {
                    jVar = jVar2;
                    arrayList = arrayList2;
                    in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.p;
                    GridItemOrdering itemOrdering4 = gridLayout.getItemOrdering();
                    if (itemOrdering4 == null) {
                        itemOrdering4 = GridItemOrdering.COLUMN_WISE;
                    }
                    s0Var = new s0(bVar2, jVar.b, dVar3, aVar7, jVar.f73698h, jVar.f73702l, new in.swiggy.android.widget.instamart.item.kit.b(jVar.f73693c, jVar.f73694d, i2, jVar.f73699i, itemOrdering4), jVar.f73703m, dVar != null ? dVar.e() : jVar.p, dVar != null ? dVar.d() : jVar.q, jVar.f73700j, aVar6.f74128f, aVar6.f74129g, aVar6.f74130h, b0.f42385e, ((Boolean) jVar.r.getF87262a()).booleanValue());
                } else if (i5 == 2) {
                    jVar = jVar2;
                    arrayList = arrayList2;
                    in.swiggy.android.analytics.interfaces.a aVar8 = aVar6.p;
                    GridItemOrdering itemOrdering5 = gridLayout.getItemOrdering();
                    if (itemOrdering5 == null) {
                        itemOrdering5 = GridItemOrdering.COLUMN_WISE;
                    }
                    s0Var = new in.swiggy.android.mxn.instamart.grid.viewModel.items.a(bVar2, jVar.b, dVar3, aVar8, jVar.f73698h, new in.swiggy.android.widget.instamart.item.kit.b(jVar.f73693c, jVar.f73694d, i2, jVar.f73699i, itemOrdering5), jVar.f73703m, dVar != null ? dVar.e() : jVar.p, dVar != null ? dVar.d() : jVar.q, jVar.f73700j, aVar6.f74128f, aVar6.f74129g, aVar6.f74130h, b0.f42385e);
                } else if (i5 == 3) {
                    j jVar3 = jVar2;
                    arrayList = arrayList2;
                    in.swiggy.android.analytics.interfaces.a aVar9 = aVar6.p;
                    GridItemOrdering itemOrdering6 = gridLayout.getItemOrdering();
                    if (itemOrdering6 == null) {
                        itemOrdering6 = GridItemOrdering.COLUMN_WISE;
                    }
                    jVar = jVar3;
                    s0Var = new in.swiggy.android.mxn.instamart.grid.viewModel.items.b(bVar2, jVar.b, dVar3, aVar9, jVar.f73698h, jVar.f73702l, new in.swiggy.android.widget.instamart.item.kit.b(jVar3.f73693c, jVar3.f73694d, i2, jVar3.f73699i, itemOrdering6), jVar.f73703m, dVar != null ? dVar.e() : jVar.p, dVar != null ? dVar.d() : jVar.q, jVar.f73700j, aVar6.f74128f, aVar6.f74129g, aVar6.f74130h, b0.f42385e);
                } else if (i5 == 4) {
                    in.swiggy.android.analytics.interfaces.a aVar10 = aVar6.p;
                    GridItemOrdering itemOrdering7 = gridLayout.getItemOrdering();
                    if (itemOrdering7 == null) {
                        itemOrdering7 = GridItemOrdering.COLUMN_WISE;
                    }
                    arrayList = arrayList2;
                    j jVar4 = jVar2;
                    s0Var = new v0(bVar2, jVar4.b, dVar3, aVar10, jVar4.f73698h, jVar4.f73702l, new in.swiggy.android.widget.instamart.item.kit.b(jVar2.f73693c, jVar2.f73694d, i2, jVar2.f73699i, itemOrdering7), jVar4.f73703m, dVar != null ? dVar.e() : jVar2.p, dVar != null ? dVar.d() : jVar2.q, jVar4.f73700j, aVar6.f74128f, aVar6.f74129g, aVar6.f74130h, new MutiCategorySectionViewModel$getDynamicMultiCategoryChildViewModel$2(3, jVar2, j.class, "launchSplitPageOverlay", "launchSplitPageOverlay(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", 0), b0.f42385e);
                    jVar = jVar4;
                } else if (i5 != 5) {
                    p.j();
                    return;
                } else {
                    jVar = jVar2;
                    arrayList = arrayList2;
                }
                in.swiggy.android.mvvm.base.a aVar11 = s0Var;
                if (aVar11 != null) {
                    arrayList.add(aVar11);
                }
            }
            jVar2 = jVar;
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
