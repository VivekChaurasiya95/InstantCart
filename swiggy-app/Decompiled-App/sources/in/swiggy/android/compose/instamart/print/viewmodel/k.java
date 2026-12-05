package in.swiggy.android.compose.instamart.print.viewmodel;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.illustration.Action;
import in.swiggy.android.compose.screen.host.DocPreviewRouteItem;
import in.swiggy.android.compose.screen.host.DocUploadStatusRouteItem;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a {
    public final q0 A;
    public final Lazy A0;
    public final kotlinx.coroutines.flow.e0 B;
    public final q0 C;
    public final String C0;
    public final kotlinx.coroutines.flow.e0 D;
    public final j0 E;
    public final kotlinx.coroutines.flow.d0 F;
    public final q0 G;
    public final kotlinx.coroutines.flow.e0 H;
    public final j0 I;
    public final kotlinx.coroutines.flow.d0 J;
    public int K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public u1 P;
    public u1 Q;
    public final boolean R;
    public io.reactivex.disposables.a S;
    public String T;
    public String U;
    public String V;
    public final LinkedHashMap W;
    public final Lazy X;
    public final Lazy Y;
    public final Lazy Z;
    public final Lazy c0;
    public final String c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.print.c f33694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.print.d f33695e;
    public final MapBuilder e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f33696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f33697g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f33698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f33699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f33700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SharedPreferences f33701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IFeatureFlags f33702l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f33703m;
    public final in.swiggy.android.commonsui.utils.dls.j n;
    public final in.swiggy.android.repositories.interfaces.a o;
    public final in.swiggy.android.commonsui.view.illustration.o p;
    public final Lazy p0;
    public final HashMap p1;
    public final SharedPreferences q;
    public final in.swiggy.android.compose.instamart.print.result.b r;
    public final a2 s;
    public final List t;
    public final List u;
    public final in.swiggy.android.commons.utils.a v;
    public final q0 w;
    public final kotlinx.coroutines.flow.e0 x;
    public final q0 y;
    public final kotlinx.coroutines.flow.e0 z;

    public k(in.swiggy.android.feature.print.c cVar, in.swiggy.android.feature.print.d dVar, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar3, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.commonsui.view.illustration.o oVar, SharedPreferences sharedPreferences2, in.swiggy.android.compose.instamart.print.result.b bVar, a2 a2Var, String str, String str2, List list, List list2, in.swiggy.android.commons.utils.a aVar3) {
        cVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        cVar2.getClass();
        yVar.getClass();
        kVar3.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        jVar.getClass();
        aVar2.getClass();
        oVar.getClass();
        sharedPreferences2.getClass();
        bVar.getClass();
        a2Var.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        aVar3.getClass();
        this.f33694d = cVar;
        this.f33695e = dVar;
        this.f33696f = kVar;
        this.f33697g = kVar2;
        this.f33698h = cVar2;
        this.f33699i = yVar;
        this.f33700j = kVar3;
        this.f33701k = sharedPreferences;
        this.f33702l = iFeatureFlags;
        this.f33703m = aVar;
        this.n = jVar;
        this.o = aVar2;
        this.p = oVar;
        this.q = sharedPreferences2;
        this.r = bVar;
        this.s = a2Var;
        this.t = list;
        this.u = list2;
        this.v = aVar3;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(d0.f33674a);
        this.w = q0VarA;
        this.x = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new z("", "", "", false, true));
        this.y = q0VarA2;
        this.z = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.A = q0VarA3;
        this.B = kotlinx.coroutines.flow.i.d(q0VarA3);
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(null);
        this.C = q0VarA4;
        this.D = kotlinx.coroutines.flow.i.d(q0VarA4);
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.E = j0VarB;
        this.F = kotlinx.coroutines.flow.i.c(j0VarB);
        q0 q0VarA5 = kotlinx.coroutines.flow.i.a(0);
        this.G = q0VarA5;
        this.H = kotlinx.coroutines.flow.i.d(q0VarA5);
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.I = j0VarB2;
        this.J = kotlinx.coroutines.flow.i.c(j0VarB2);
        this.W = new LinkedHashMap();
        this.X = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.l(this, 1));
        this.Y = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.l(this, 2));
        this.Z = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.l(this, 3));
        this.c0 = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.l(this, 4));
        this.p0 = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.l(this, 5));
        this.A0 = LazyKt.lazy(new in.swiggy.android.compose.instamart.print.composable.l(this, 6));
        this.C0 = "compose-print";
        this.c1 = "store-menu-print-customize-instamart";
        MapBuilder mapBuilder = new MapBuilder();
        String str3 = !StringsKt.T(str) ? str : null;
        if (str3 != null) {
            mapBuilder.put("storeID", str3);
        }
        String str4 = !StringsKt.T(str2) ? str2 : null;
        if (str4 != null) {
            mapBuilder.put("docID", str4);
        }
        this.e1 = mapBuilder.b();
        if (!this.R) {
            this.R = true;
            kVar.f54095e = str;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$observeUploadResults$1(this, null), 3);
            this.L = str2.length() > 0 ? str2 : null;
            o4(list2);
            List list3 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (Iterator it = list3.iterator(); it.hasNext(); it = it) {
                DocPreviewRouteItem docPreviewRouteItem = (DocPreviewRouteItem) it.next();
                in.swiggy.android.feature.print.d dVar2 = this.f33695e;
                DocumentMetaInfo documentMetaInfo = new DocumentMetaInfo(docPreviewRouteItem.f33910f, docPreviewRouteItem.f33911g, docPreviewRouteItem.f33907c, docPreviewRouteItem.b, docPreviewRouteItem.f33908d, docPreviewRouteItem.f33909e, docPreviewRouteItem.f33906a, docPreviewRouteItem.f33912h, docPreviewRouteItem.f33913i, docPreviewRouteItem.f33914j);
                dVar2.getClass();
                arrayList.add(in.swiggy.android.feature.print.d.a(documentMetaInfo));
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$startPreviewLoad$2(this, arrayList, null), 3);
            in.swiggy.android.analytics.interfaces.a aVar4 = this.f33703m;
            aVar4.p(aVar4.v(9999, "store-menu-print-customize-instamart", "-", "-", p0.e(new Pair("bl", "IM"))));
        }
        this.g1 = LazyKt.lazy(new in.swiggy.android.commonsui.view.illustration.g(24));
        this.p1 = p0.e(new Pair("bl", "IM"));
    }

    public static /* synthetic */ Object X3(k kVar, ArrayList arrayList, kotlin.coroutines.d dVar, int i2) {
        if ((i2 & 1) != 0) {
            arrayList = null;
        }
        return kVar.W3(arrayList, null, null, dVar);
    }

    public static /* synthetic */ void j4(k kVar, EventType eventType, String str, Map map, int i2) {
        if ((i2 & 4) != 0) {
            map = p0.c();
        }
        kVar.i4(eventType, str, map, 9999);
    }

    public final String R3() {
        int i2;
        List listT3 = T3();
        if ((listT3 instanceof Collection) && listT3.isEmpty()) {
            i2 = in.swiggy.android.print.v.add_to_cart;
        } else {
            Iterator it = listT3.iterator();
            while (it.hasNext()) {
                if (((in.swiggy.android.imCart.data.l) it.next()).f52274c.isPrintItem()) {
                    i2 = in.swiggy.android.print.v.update_cart;
                }
            }
            i2 = in.swiggy.android.print.v.add_to_cart;
        }
        return this.f33697g.getString(i2);
    }

    public final void S3(String str, in.swiggy.android.feature.print.model.i iVar) {
        String strE;
        String strC;
        String strValueOf;
        if (iVar instanceof in.swiggy.android.feature.print.model.h) {
            return;
        }
        in.swiggy.android.feature.print.c cVar = this.f33694d;
        cVar.d(str, iVar);
        in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) cVar.f49719f.get(str);
        in.swiggy.android.tejas.feature.print.c cVarA = aVar != null ? aVar.a() : null;
        EventType eventType = EventType.CLICK;
        Pair pair = new Pair("docID", str);
        String str2 = "";
        if (cVarA == null || (strE = cVarA.e()) == null) {
            strE = "";
        }
        Pair pair2 = new Pair("printType", strE);
        if (cVarA == null || (strC = cVarA.c()) == null) {
            strC = "";
        }
        Pair pair3 = new Pair("orientation", strC);
        if (cVarA != null && (strValueOf = String.valueOf(cVarA.b())) != null) {
            str2 = strValueOf;
        }
        i4(eventType, "click-configuration", p0.g(pair, pair2, pair3, new Pair("totalCopies", str2), new Pair("printBothSides", String.valueOf(cVarA != null ? cVarA.d() : false))), this.K + 1);
        q0 q0Var = this.w;
        Object value = q0Var.getValue();
        b0 b0Var = value instanceof b0 ? (b0) value : null;
        if (b0Var != null) {
            List<g> list = b0Var.f33663a;
            int i2 = 10;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (g gVarA : list) {
                if (Intrinsics.e(gVarA.f33681a, str)) {
                    if (iVar instanceof in.swiggy.android.feature.print.model.e) {
                        gVarA = g.a(gVarA, Intrinsics.e(((in.swiggy.android.feature.print.model.e) iVar).f49737a, "PRINT_COLOR_BLACK_AND_WHITE"), false, 95);
                    } else if (iVar instanceof in.swiggy.android.feature.print.model.d) {
                        gVarA = g.a(gVarA, false, Intrinsics.e(((in.swiggy.android.feature.print.model.d) iVar).f49736a, "ORIENTATION_PORTRAIT"), 63);
                    }
                }
                arrayList.add(gVarA);
            }
            List<a> list2 = b0Var.b;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (a aVarA : list2) {
                if (Intrinsics.e(aVarA.f33652a, str)) {
                    f fVar = aVarA.f33656f;
                    if (fVar instanceof d) {
                        if (iVar instanceof in.swiggy.android.feature.print.model.c) {
                            d dVar = (d) fVar;
                            aVarA = a.a(aVarA, new d(((in.swiggy.android.feature.print.model.c) iVar).f49735a, dVar.b, dVar.f33673c));
                        }
                    } else if (fVar instanceof e) {
                        if (iVar instanceof in.swiggy.android.feature.print.model.f) {
                            aVarA = a.a(aVarA, new e(((in.swiggy.android.feature.print.model.f) iVar).f49738a));
                        }
                    } else if (fVar instanceof c) {
                        String str3 = iVar instanceof in.swiggy.android.feature.print.model.d ? ((in.swiggy.android.feature.print.model.d) iVar).f49736a : iVar instanceof in.swiggy.android.feature.print.model.e ? ((in.swiggy.android.feature.print.model.e) iVar).f49737a : null;
                        if (str3 != null) {
                            ArrayList<f0> arrayList3 = ((c) fVar).f33667a;
                            if (!arrayList3.isEmpty()) {
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.e(((f0) it.next()).b, str3)) {
                                        ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayList3, i2));
                                        for (f0 f0Var : arrayList3) {
                                            boolean zE = Intrinsics.e(f0Var.b, str3);
                                            String str4 = f0Var.f33676a;
                                            String str5 = f0Var.b;
                                            String str6 = f0Var.f33677c;
                                            String str7 = f0Var.f33678d;
                                            String str8 = f0Var.f33679e;
                                            str4.getClass();
                                            str5.getClass();
                                            str6.getClass();
                                            str7.getClass();
                                            str8.getClass();
                                            arrayList4.add(new f0(str4, str5, str6, str7, zE, str8));
                                        }
                                        aVarA = a.a(aVarA, new c(arrayList4));
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (!fVar.equals(b.f33662a)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                }
                arrayList2.add(aVarA);
                i2 = 10;
            }
            q0Var.l(null, b0.a(b0Var, arrayList, arrayList2, false, false, false, 60));
        }
        n4();
        g4();
        e4();
    }

    public final List T3() {
        List list;
        in.swiggy.android.imCart.e0 cart = this.f33699i.getCart();
        in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
        return (c0Var == null || (list = c0Var.f52017a.b) == null) ? EmptyList.f87280a : list;
    }

    public final String U3() {
        in.swiggy.android.tejas.print.data.o oVar;
        String strA;
        in.swiggy.android.feature.print.c cVar = this.f33694d;
        in.swiggy.android.feature.print.model.k kVar = cVar.f49717d;
        if (kVar != null) {
            in.swiggy.android.feature.print.model.b bVar = (in.swiggy.android.feature.print.model.b) CollectionsKt.W(this.K, kVar.f49742a);
            if (bVar != null && (oVar = bVar.b) != null && (strA = oVar.a()) != null) {
                return strA;
            }
        }
        Set setKeySet = cVar.f49719f.keySet();
        setKeySet.getClass();
        return (String) CollectionsKt.V(setKeySet);
    }

    public final String V3() {
        Collection collectionValues = this.f33694d.f49719f.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            String strB = in.swiggy.android.print.q.b(((in.swiggy.android.tejas.feature.print.a) it.next()).c());
            if (strB != null) {
                arrayList.add(strB);
            }
        }
        return in.swiggy.android.print.q.d(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v62, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75, types: [in.swiggy.android.compose.instamart.print.viewmodel.b0] */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78, types: [in.swiggy.android.compose.instamart.print.viewmodel.b0] */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81, types: [in.swiggy.android.compose.instamart.print.viewmodel.b0] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v13 */
    public final Object W3(Collection collection, j jVar, j jVar2, kotlin.coroutines.d dVar) throws Throwable {
        InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1 instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1;
        j jVar3;
        j jVar4;
        String str;
        int iIntValue;
        in.swiggy.android.commonsui.view.illustration.m mVar;
        in.swiggy.android.commonsui.view.illustration.m mVar2;
        String strB;
        ArrayList arrayList;
        String str2;
        String str3;
        in.swiggy.android.compose.instamart.print.composable.common.f fVar;
        List<Pair> listC;
        Iterator it;
        String str4;
        Collection collection2 = collection;
        if (dVar instanceof InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1) {
            instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1 = (InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1) dVar;
            int i2 = instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33599f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33599f = i2 - Integer.MIN_VALUE;
            } else {
                instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1 = new InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1(this, dVar);
            }
        } else {
            instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1 = new InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1(this, dVar);
        }
        Object objW = instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33597d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33599f;
        String str5 = null;
        int i4 = 0;
        in.swiggy.android.feature.print.c cVar = this.f33694d;
        ?? r9 = 1;
        if (i3 == 0) {
            kotlin.l.b(objW);
            kotlinx.coroutines.j0 j0VarA = cVar.a(ViewModelKt.getViewModelScope(this), cVar.b(!(collection2 == null || collection2.isEmpty()) || this.M, collection2));
            instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33595a = collection2;
            instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.b = jVar;
            jVar3 = jVar2;
            instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33596c = jVar3;
            instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33599f = 1;
            objW = j0VarA.w(instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1);
            if (objW == coroutineSingletons) {
                return coroutineSingletons;
            }
            jVar4 = jVar;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j jVar5 = instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33596c;
            jVar4 = instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.b;
            Collection collection3 = instamartPrintPreviewViewModel$fetchDataAndUpdateUI$1.f33595a;
            kotlin.l.b(objW);
            jVar3 = jVar5;
            collection2 = collection3;
        }
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objW;
        boolean z = fVar2 instanceof in.swiggy.android.tejas.h;
        q0 q0Var = this.y;
        in.swiggy.android.mvvm.services.k kVar = this.f33697g;
        q0 q0Var2 = this.w;
        if (z) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar2;
            if (!this.O) {
                this.O = true;
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "compose-print", p0.i(new Pair("storeId", this.f33696f.d()))));
            }
            Iterator it2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().iterator();
            while (it2.hasNext()) {
                ListingCardEntity listingCardEntity = (ListingCardEntity) it2.next();
                if (listingCardEntity instanceof in.swiggy.android.tejas.print.data.v) {
                    cVar.e(((in.swiggy.android.tejas.print.data.v) listingCardEntity).a().a());
                    in.swiggy.android.feature.print.model.k kVar2 = cVar.f49717d;
                    if (kVar2 == null) {
                        it = it2;
                    } else {
                        ArrayList<in.swiggy.android.feature.print.model.j> arrayList2 = kVar2.b;
                        if (arrayList2.isEmpty()) {
                            it = it2;
                        } else {
                            LinkedHashMap linkedHashMap = this.W;
                            linkedHashMap.clear();
                            for (in.swiggy.android.feature.print.model.j jVar6 : arrayList2) {
                                linkedHashMap.put(jVar6.f49741a.b(), jVar6.f49741a.d());
                            }
                            String str6 = this.L;
                            if (str6 != null) {
                                Iterator it3 = arrayList2.iterator();
                                int i5 = i4;
                                while (true) {
                                    if (!it3.hasNext()) {
                                        i5 = -1;
                                        break;
                                    }
                                    if (Intrinsics.e(((in.swiggy.android.feature.print.model.j) it3.next()).f49741a.b(), str6)) {
                                        break;
                                    }
                                    i5++;
                                }
                                if (i5 >= 0) {
                                    this.K = i5;
                                    this.L = str5;
                                }
                            }
                            int iD = kotlin.ranges.r.d(this.K, i4, arrayList2.size() - r9);
                            this.K = iD;
                            Integer numValueOf = Integer.valueOf(iD);
                            q0 q0Var3 = this.G;
                            q0Var3.getClass();
                            q0Var3.l(str5, numValueOf);
                            this.N = r9;
                            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
                            int i6 = i4;
                            for (Object obj : arrayList2) {
                                int i7 = i6 + 1;
                                if (i6 < 0) {
                                    ?? r20 = str5;
                                    kotlin.collections.a0.p();
                                    throw r20;
                                }
                                in.swiggy.android.feature.print.model.j jVar7 = (in.swiggy.android.feature.print.model.j) obj;
                                int size = arrayList2.size();
                                ArrayList arrayList4 = jVar7.b;
                                String str7 = str5;
                                in.swiggy.android.tejas.print.data.i iVar = jVar7.f49741a;
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj2 : arrayList4) {
                                    Iterator it4 = it2;
                                    ArrayList arrayList6 = arrayList2;
                                    if (obj2 instanceof in.swiggy.android.feature.print.model.d) {
                                        arrayList5.add(obj2);
                                    }
                                    it2 = it4;
                                    arrayList2 = arrayList6;
                                }
                                Iterator it5 = it2;
                                ArrayList arrayList7 = arrayList2;
                                in.swiggy.android.feature.print.model.d dVar2 = (in.swiggy.android.feature.print.model.d) CollectionsKt.firstOrNull(arrayList5);
                                ArrayList arrayList8 = jVar7.b;
                                ArrayList arrayList9 = new ArrayList();
                                for (Object obj3 : arrayList8) {
                                    if (obj3 instanceof in.swiggy.android.feature.print.model.e) {
                                        arrayList9.add(obj3);
                                    }
                                }
                                in.swiggy.android.feature.print.model.e eVar = (in.swiggy.android.feature.print.model.e) CollectionsKt.firstOrNull(arrayList9);
                                arrayList3.add(new g(iVar.b(), iVar.c(), iVar.f(), Intrinsics.e(eVar != null ? eVar.f49737a : str7, "PRINT_COLOR_BLACK_AND_WHITE"), iVar.e(), kVar.d(in.swiggy.android.print.v.dot_separated_strings, kVar.d(in.swiggy.android.print.v.document_index, Integer.valueOf(i7), Integer.valueOf(size)), kVar.j(in.swiggy.android.print.u.page_count, iVar.e())), (dVar2 == null || (str4 = dVar2.f49736a) == null) ? true : str4.equals("ORIENTATION_PORTRAIT")));
                                it2 = it5;
                                i6 = i7;
                                arrayList2 = arrayList7;
                                str5 = str7;
                            }
                            it = it2;
                            String str8 = str5;
                            ArrayList arrayListP4 = p4((in.swiggy.android.feature.print.model.b) kVar2.f49742a.get(this.K));
                            Object value = q0Var2.getValue();
                            ?? r0 = value instanceof b0 ? (b0) value : str8;
                            boolean z2 = r0 != 0 && r0.f33664c;
                            Object value2 = q0Var2.getValue();
                            ?? r1 = value2 instanceof b0 ? (b0) value2 : str8;
                            boolean z3 = r1 != 0 && r1.f33665d;
                            Object value3 = q0Var2.getValue();
                            ?? r2 = value3 instanceof b0 ? (b0) value3 : str8;
                            b0 b0Var = new b0(arrayList3, arrayListP4, z2, z3, !((r2 == 0 || r2.f33666e) ? false : true));
                            q0Var2.getClass();
                            q0Var2.l(str8, b0Var);
                            g4();
                        }
                    }
                } else {
                    it = it2;
                    if (listingCardEntity instanceof in.swiggy.android.tejas.print.data.b) {
                        in.swiggy.android.tejas.print.data.b bVar2 = (in.swiggy.android.tejas.print.data.b) listingCardEntity;
                        q0Var.l(null, z.a((z) q0Var.getValue(), false, false, bVar2.a().a(), bVar2.a().b(), R3(), 3));
                        m4();
                    }
                }
                it2 = it;
                str5 = null;
                i4 = 0;
                r9 = 1;
            }
            this.M = i4;
            if (jVar4 != null) {
                jVar4.invoke();
            }
        } else {
            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            if (collection2 != null) {
                cVar.c(collection2);
            }
            if (!cVar.f49719f.isEmpty()) {
                in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar2;
                boolean z4 = this.N;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f33698h;
                if (z4) {
                    boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).J();
                    q0 q0Var4 = this.A;
                    if (zJ) {
                        String string = kVar.getString(in.swiggy.android.print.v.something_went_wrong_exclamation);
                        a0 a0Var = new a0(PrintPreviewDialogState$Kind.SERVER_ERROR, string, kVar.getString(in.swiggy.android.print.v.ours_best_minds_are_on_this), kVar.getString(in.swiggy.android.print.v.retry), kVar.getString(in.swiggy.android.commonsui.ui.n.go_back), 32);
                        q0Var4.getClass();
                        q0Var4.l(null, a0Var);
                        j4(this, EventType.IMPRESSION, "impression-error-popup", p0.g(new Pair("errorType", "server error"), new Pair(EntityTileTextContainer.TITLE, string)), 8);
                    } else {
                        String string2 = kVar.getString(in.swiggy.android.print.v.you_re_offline);
                        a0 a0Var2 = new a0(PrintPreviewDialogState$Kind.OFFLINE, string2, kVar.getString(in.swiggy.android.print.v.looks_like_no_internet), kVar.getString(in.swiggy.android.commonsui.ui.n.go_back), (String) null, 48);
                        q0Var4.getClass();
                        q0Var4.l(null, a0Var2);
                        j4(this, EventType.IMPRESSION, "impression-error-popup", p0.g(new Pair("errorType", AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE), new Pair(EntityTileTextContainer.TITLE, string2)), 8);
                    }
                } else {
                    in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
                    boolean z5 = sVarA instanceof in.swiggy.android.tejas.commons.error.j;
                    if (!z5) {
                        String str9 = "internet-error";
                        if (sVarA instanceof in.swiggy.android.tejas.commons.error.g) {
                            str = "internal-server-error";
                        } else if (z5) {
                            str = "click-location-unserviceable-retry";
                        } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.c) {
                            str = "service-error";
                        } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.l) {
                            str = "internet-error";
                        } else {
                            str = sVarA instanceof in.swiggy.android.tejas.commons.error.o ? "throttle-error" : "miscellaneous_error";
                        }
                        if (!(sVarA instanceof in.swiggy.android.tejas.commons.error.q) || ((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()) {
                            Integer numC = gVar.c();
                            if (numC != null) {
                                iIntValue = numC.intValue();
                            } else {
                                in.swiggy.android.tejas.commons.error.c cVar3 = sVarA instanceof in.swiggy.android.tejas.commons.error.c ? (in.swiggy.android.tejas.commons.error.c) sVarA : null;
                                Integer numValueOf2 = cVar3 != null ? Integer.valueOf(cVar3.a()) : null;
                                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
                            }
                            in.swiggy.android.commonsui.view.illustration.n nVarA = this.p.a(iIntValue, (String) this.A0.getF87262a(), in.swiggy.android.constants.e.a("store-menu-instamart"));
                            if (((in.swiggy.android.repositories.saveablecontexts.f) this.o).T()) {
                                if (nVarA != null) {
                                    mVar = nVarA.f32856a;
                                } else {
                                    mVar = null;
                                }
                            } else if (nVarA != null && (mVar2 = nVarA.b) != null) {
                                mVar = mVar2;
                            } else if (nVarA != null) {
                                mVar = nVarA.f32856a;
                            } else {
                                mVar = null;
                            }
                            if (mVar == null) {
                                mVar = in.swiggy.android.constants.e.b;
                            }
                            in.swiggy.android.commonsui.view.illustration.m mVar3 = mVar;
                            String str10 = mVar3.b;
                            String str11 = mVar3.f32853c;
                            String str12 = mVar3.f32854d;
                            if (str12 == null) {
                                str12 = "InstamartAssets/Somethingwentwrong.png";
                            }
                            try {
                                strB = ((in.swiggy.android.dls.imageloading.h) this.c0.getF87262a()).b(((Number) this.p0.getF87262a()).intValue(), 0, str12);
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.h("InstamartPrintPreviewViewModel", e2.getMessage());
                                strB = "";
                            }
                            in.swiggy.android.compose.instamart.print.composable.common.e eVar2 = new in.swiggy.android.compose.instamart.print.composable.common.e(strB);
                            List list = mVar3.f32855e;
                            if (list != null) {
                                List<in.swiggy.android.commonsui.view.illustration.c> list2 = list;
                                arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                for (in.swiggy.android.commonsui.view.illustration.c cVar4 : list2) {
                                    arrayList.add(new Pair(cVar4.f32841a, cVar4.b));
                                }
                            } else {
                                arrayList = null;
                            }
                            str2 = str10;
                            str3 = str11;
                            fVar = eVar2;
                            str9 = str;
                            listC = arrayList == null ? EmptyList.f87280a : arrayList;
                        } else {
                            String string3 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet);
                            String string4 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet_description);
                            in.swiggy.android.compose.instamart.print.composable.common.d dVar3 = new in.swiggy.android.compose.instamart.print.composable.common.d(in.swiggy.android.viewmodelfactoryutils.h.no_internet);
                            listC = kotlin.collections.z.c(new Pair(kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.refresh), Action.REFRESH_PAGE.getKey()));
                            str2 = string3;
                            str3 = string4;
                            fVar = dVar3;
                        }
                        this.V = str9;
                        Lazy lazy = this.g1;
                        in.swiggy.android.logging.error.a aVar = (in.swiggy.android.logging.error.a) lazy.getF87262a();
                        in.swiggy.android.analytics.interfaces.a aVar2 = this.f33703m;
                        HashMap map = this.p1;
                        String str13 = str9;
                        in.swiggy.android.logging.error.b.e(aVar2, str2, str3, str13, aVar, map, null, 64);
                        this.T = null;
                        this.U = null;
                        String str14 = null;
                        String str15 = null;
                        for (Pair pair : listC) {
                            String str16 = (String) pair.f87263a;
                            String str17 = (String) pair.b;
                            if (str16 != null && !StringsKt.T(str16)) {
                                String str18 = str13;
                                HashMap map2 = map;
                                in.swiggy.android.logging.error.b.c(this.f33703m, str2, str3, str16, str18, (in.swiggy.android.logging.error.a) lazy.getF87262a(), map2);
                                str13 = str18;
                                map = map2;
                                if (Intrinsics.e(str17, Action.LOGIN_WITH_PHONE_NUMBER.getKey())) {
                                    this.T = str17;
                                    str14 = str16;
                                } else if (Intrinsics.e(str17, Action.CHANGE_LOCATION.getKey()) || Intrinsics.e(str17, Action.REFRESH_PAGE.getKey())) {
                                    this.U = str17;
                                    str15 = str16;
                                }
                            }
                        }
                        c0 c0Var = new c0(str2 == null ? "" : str2, str3 == null ? "" : str3, fVar, str14, str15);
                        q0Var2.getClass();
                        q0Var2.l(null, c0Var);
                    }
                }
                if (this.N) {
                    m4();
                } else {
                    q0Var.l(null, z.a((z) q0Var.getValue(), false, false, null, null, null, 30));
                }
            }
            this.M = true;
            if (jVar3 != null) {
                jVar3.invoke();
            }
        }
        return Unit.f87273a;
    }

    public final void Y3(String str, String str2, boolean z, boolean z2) {
        Object next;
        in.swiggy.android.tejas.print.data.o oVar = (in.swiggy.android.tejas.print.data.o) this.W.get(str);
        if (oVar != null) {
            in.swiggy.android.imCart.listeners.k kVar = (in.swiggy.android.imCart.listeners.k) this.X.getF87262a();
            String strB = oVar.b();
            String strD = oVar.d();
            Iterator it = T3().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) next).f52274c.getItemId(), str));
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) next;
            kVar.o(new in.swiggy.android.imCart.operations.e(strB, str, lVar != null ? lVar.b : 0, 16, strD, null));
        }
        if (!z2 && z) {
            this.I.a(this.f33697g.d(in.swiggy.android.print.v.file_name_success_deletion, str2));
        }
        if (z2) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$handleCartOnDelete$2(this, null), 3);
        }
    }

    public final boolean Z3(String str) {
        Object next;
        in.swiggy.android.feature.print.model.k kVar = this.f33694d.f49717d;
        if (kVar == null) {
            return false;
        }
        Iterator it = kVar.f49742a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.feature.print.model.b) next).b.a(), str));
        in.swiggy.android.feature.print.model.b bVar = (in.swiggy.android.feature.print.model.b) next;
        if (bVar == null) {
            return false;
        }
        ArrayList<in.swiggy.android.feature.print.model.a> arrayList = bVar.f49734a;
        if (arrayList.isEmpty()) {
            return false;
        }
        for (in.swiggy.android.feature.print.model.a aVar : arrayList) {
            if ((aVar.f49730c instanceof in.swiggy.android.feature.print.viewmodels.l) && (aVar.f49733f instanceof in.swiggy.android.feature.print.model.f)) {
                return true;
            }
        }
        return false;
    }

    public final void a4(boolean z) {
        in.swiggy.android.tejas.feature.print.a aVar;
        in.swiggy.android.tejas.feature.print.c cVarA;
        if (z) {
            in.swiggy.android.feature.print.c cVar = this.f33694d;
            LinkedHashMap linkedHashMap = cVar.f49719f;
            q0 q0Var = this.w;
            Object value = q0Var.getValue();
            b0 b0Var = value instanceof b0 ? (b0) value : null;
            if (b0Var != null) {
                b0 b0VarA = b0.a(b0Var, null, null, false, true, false, 39);
                q0Var.getClass();
                q0Var.l(null, b0VarA);
            }
            j4(this, EventType.CLICK, "click-apply-customization-alldocs", p0.g(new Pair("doc_type", V3()), new Pair("total_no_of_docs", String.valueOf(linkedHashMap.size()))), 8);
            LinkedHashMap linkedHashMap2 = cVar.f49719f;
            String strU3 = U3();
            if (strU3 == null || (aVar = (in.swiggy.android.tejas.feature.print.a) linkedHashMap2.get(strU3)) == null || (cVarA = aVar.a()) == null) {
                return;
            }
            boolean zZ3 = Z3(strU3);
            boolean z2 = false;
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str = (String) entry.getKey();
                in.swiggy.android.tejas.feature.print.c cVarA2 = ((in.swiggy.android.tejas.feature.print.a) entry.getValue()).a();
                if (!Intrinsics.e(str, strU3) && cVarA2 != null) {
                    boolean z3 = true;
                    if (cVarA2.b() != cVarA.b()) {
                        cVar.d(str, new in.swiggy.android.feature.print.model.c(cVarA.b()));
                        z2 = true;
                    }
                    if (!Intrinsics.e(cVarA2.c(), cVarA.c())) {
                        cVar.d(str, new in.swiggy.android.feature.print.model.d(cVarA.c()));
                        z2 = true;
                    }
                    if (!Intrinsics.e(cVarA2.e(), cVarA.e())) {
                        cVar.d(str, new in.swiggy.android.feature.print.model.e(cVarA.e()));
                        z2 = true;
                    }
                    if (cVarA2.d() == cVarA.d() || !zZ3) {
                        z3 = z2;
                    } else {
                        cVar.d(str, new in.swiggy.android.feature.print.model.f(cVarA.d()));
                    }
                    z2 = z3;
                }
            }
            if (!z2) {
                g4();
            } else {
                n4();
                e4();
            }
        }
    }

    public final void b4() {
        j4(this, EventType.CLICK, "click-leave", null, 12);
        List listT3 = T3();
        boolean z = false;
        if (!(listT3 instanceof Collection) || !listT3.isEmpty()) {
            Iterator it = listT3.iterator();
            while (it.hasNext()) {
                if (in.swiggy.android.widget.list.label.di.a.A(((in.swiggy.android.imCart.data.l) it.next()).f52278g)) {
                    z = true;
                    break;
                }
            }
        }
        PrintPreviewDialogState$Kind printPreviewDialogState$Kind = PrintPreviewDialogState$Kind.LEAVE;
        int i2 = in.swiggy.android.print.v.are_you_sure;
        in.swiggy.android.mvvm.services.k kVar = this.f33697g;
        a0 a0Var = new a0(printPreviewDialogState$Kind, kVar.getString(i2), kVar.getString(z ? in.swiggy.android.print.v.warning_while_cart_have_print_items : in.swiggy.android.print.v.warning_while_uploading_doc), kVar.getString(in.swiggy.android.print.v.yes_leave), kVar.getString(in.swiggy.android.print.v.cancel), 32);
        q0 q0Var = this.A;
        q0Var.getClass();
        q0Var.l(null, a0Var);
        j4(this, EventType.IMPRESSION, "impression-leave-reconfirm", null, 12);
    }

    public final void c4() {
        String strC;
        q0 q0Var = this.A;
        a0 a0Var = (a0) q0Var.getValue();
        if (a0Var == null) {
            return;
        }
        String str = a0Var.f33659d;
        String str2 = a0Var.b;
        q0Var.k(null);
        int i2 = i.f33690a[a0Var.f33657a.ordinal()];
        in.swiggy.android.compose.screen.host.u1 u1Var = in.swiggy.android.compose.screen.host.u1.f35670a;
        a2 a2Var = this.s;
        if (i2 == 1) {
            k4(str, str2);
            a2Var.f34619a.a(u1Var);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                h4("server error", str2, str);
                e4();
                return;
            } else if (i2 == 4) {
                h4(AnalyticsAttribute.OFFLINE_NAME_ATTRIBUTE, str2, str);
                a2Var.f34619a.a(u1Var);
                return;
            } else if (i2 == 5) {
                h4("compliance", str2, str);
                return;
            } else {
                androidx.work.impl.model.p.j();
                return;
            }
        }
        k4(str, str2);
        String str3 = a0Var.f33661f;
        if (str3 != null) {
            in.swiggy.android.feature.print.c cVar = this.f33694d;
            in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) cVar.f49719f.get(str3);
            if (aVar == null || (strC = aVar.c()) == null) {
                strC = "";
            }
            String str4 = strC;
            Collection collectionValues = cVar.f49719f.values();
            collectionValues.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (!Intrinsics.e(((in.swiggy.android.tejas.feature.print.a) obj).b(), str3)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                Y3(str3, str4, true, true);
            } else {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$confirmDeleteDocument$1(this, arrayList, str3, str4, null), 3);
            }
        }
    }

    public final void d4(String str, String str2) {
        Object value = this.w.getValue();
        c0 c0Var = value instanceof c0 ? (c0) value : null;
        if (c0Var == null) {
            return;
        }
        if (Intrinsics.e(str, Action.REFRESH_PAGE.getKey())) {
            e4();
        } else if (!Intrinsics.e(str, Action.CHANGE_LOCATION.getKey()) && Intrinsics.e(str, Action.LOGIN_WITH_PHONE_NUMBER.getKey())) {
            in.swiggy.android.listingkit.interfaces.k.v(this.f33700j, "login", null, p0.e(new Pair("screen_name", "store-menu-print-customize-instamart")), 2);
            io.reactivex.disposables.a aVar = this.S;
            if (aVar != null) {
                aVar.dispose();
            }
            io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
            this.S = aVar2;
            aVar2.b(((in.swiggy.android.repositories.saveablecontexts.f) this.o).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).k(new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.commonsui.ui.arch.c(this, 7), 1)));
        }
        in.swiggy.android.logging.error.b.b(this.f33703m, c0Var.f33668a, c0Var.b, str2, this.V, (in.swiggy.android.logging.error.a) this.g1.getF87262a(), this.p1);
    }

    public final void e4() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$reInitViewData$1(this, null), 3);
    }

    public final void f4(String str) {
        String strC;
        in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) this.f33694d.f49719f.get(str);
        if (aVar == null || (strC = aVar.c()) == null) {
            strC = "";
        }
        PrintPreviewDialogState$Kind printPreviewDialogState$Kind = PrintPreviewDialogState$Kind.DELETE;
        in.swiggy.android.mvvm.services.k kVar = this.f33697g;
        a0 a0Var = new a0(printPreviewDialogState$Kind, kVar.d(in.swiggy.android.print.v.delete_with_name, strC), kVar.getString(in.swiggy.android.print.v.deletion_warning_msg), kVar.getString(in.swiggy.android.print.v.yes_delete_affirmation), kVar.getString(in.swiggy.android.print.v.cancel), str);
        q0 q0Var = this.A;
        q0Var.getClass();
        q0Var.l(null, a0Var);
        j4(this, EventType.IMPRESSION, "impression-delete-reconfirm", null, 12);
    }

    public final void g4() {
        u1 u1Var = this.Q;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.Q = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$scheduleApplyToAllVisibilityCheck$1(this, null), 3);
    }

    public final void h4(String str, String str2, String str3) {
        j4(this, EventType.CLICK, "click-error-cta", p0.g(new Pair("errorType", str), new Pair(EntityTileTextContainer.TITLE, str2), new Pair("action", str3)), 8);
    }

    public final void i4(EventType eventType, String str, Map map, int i2) {
        HashMap mapE = p0.e(new Pair("bl", "IM"), new Pair("storeID", this.f33696f.d()));
        mapE.putAll(map);
        in.swiggy.android.analytics.interfaces.a aVar = this.f33703m;
        in.swiggy.android.analytics.gtm.c cVarV = aVar.v(i2, this.c1, str, "-", mapE);
        int i3 = i.b[eventType.ordinal()];
        if (i3 == 1) {
            aVar.a(cVarV);
        } else if (i3 == 2) {
            aVar.d(cVarV);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    public final void k4(String str, String str2) {
        j4(this, EventType.CLICK, "click-reconfirm-cta", p0.g(new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str), new Pair(EntityTileTextContainer.TITLE, str2)), 8);
    }

    public final void l4(EventType eventType, String str, List list) {
        int i2;
        Pair pair = new Pair("total_no_of_docs", String.valueOf(list.size()));
        List<DocUploadStatusRouteItem> list2 = list;
        boolean z = list2 instanceof Collection;
        int i3 = 0;
        if (z && list2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = list2.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((DocUploadStatusRouteItem) it.next()).b && (i2 = i2 + 1) < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
        }
        Pair pair2 = new Pair("successful_docs_uploaded", String.valueOf(i2));
        if (!z || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((DocUploadStatusRouteItem) it2.next()).b && (i3 = i3 + 1) < 0) {
                    kotlin.collections.a0.o();
                    throw null;
                }
            }
        }
        Pair pair3 = new Pair("failed_docs_upload", String.valueOf(i3));
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (DocUploadStatusRouteItem docUploadStatusRouteItem : list2) {
            String str2 = docUploadStatusRouteItem.f33917d;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            Pair pair4 = new Pair("doc_id", str2);
            String str4 = docUploadStatusRouteItem.f33918e;
            if (str4 != null) {
                str3 = str4;
            }
            arrayList.add(p0.g(pair4, new Pair("doc_type", str3), new Pair("is_success", Boolean.valueOf(docUploadStatusRouteItem.b)), new Pair("error_type", docUploadStatusRouteItem.f33919f)));
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
        strC.getClass();
        j4(this, eventType, str, p0.g(pair, pair2, pair3, new Pair("upload_result", strC)), 8);
    }

    public final void m4() {
        u1 u1Var = this.P;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.P = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartPrintPreviewViewModel$showCartCrouton$1(this, null), 3);
        q0 q0Var = this.y;
        z zVarA = z.a((z) q0Var.getValue(), true, false, null, null, R3(), 14);
        q0Var.getClass();
        q0Var.l(null, zVarA);
    }

    public final void n4() {
        u1 u1Var = this.P;
        if (u1Var != null) {
            u1Var.e(null);
        }
        q0 q0Var = this.y;
        z zVarA = z.a((z) q0Var.getValue(), true, true, null, null, null, 28);
        q0Var.getClass();
        q0Var.l(null, zVarA);
    }

    public final void o4(List list) {
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (!((DocUploadStatusRouteItem) it.next()).b) {
                this.C.k(list);
                l4(EventType.IMPRESSION, "impression-upload-summary", list);
                return;
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        u1 u1Var = this.P;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.Q;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        io.reactivex.disposables.a aVar = this.S;
        if (aVar != null) {
            aVar.dispose();
        }
        super.onCleared();
    }

    public final ArrayList p4(in.swiggy.android.feature.print.model.b bVar) {
        f eVar;
        f cVar;
        Iterator it;
        ArrayList arrayList = bVar.f49734a;
        int i2 = 10;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.feature.print.model.a aVar = (in.swiggy.android.feature.print.model.a) it2.next();
            String strA = aVar.f49732e.a();
            String strA2 = aVar.f49732e.a();
            String str = aVar.f49729a;
            String str2 = aVar.b;
            boolean z = aVar.f49731d;
            in.swiggy.android.widget.instamart.grid.di.a aVar2 = aVar.f49730c;
            if (aVar2 instanceof in.swiggy.android.feature.print.viewmodels.i) {
                in.swiggy.android.tejas.print.data.g gVar = ((in.swiggy.android.feature.print.viewmodels.i) aVar2).f49811a;
                eVar = new d(gVar.a(), gVar.c(), gVar.b());
            } else {
                if (aVar2 instanceof in.swiggy.android.feature.print.viewmodels.l) {
                    eVar = new e(((in.swiggy.android.feature.print.viewmodels.l) aVar2).f49814a.a());
                } else if (aVar2 instanceof in.swiggy.android.feature.print.viewmodels.j) {
                    List<in.swiggy.android.tejas.print.data.z> list = ((in.swiggy.android.feature.print.viewmodels.j) aVar2).f49812a;
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list, i2));
                    for (in.swiggy.android.tejas.print.data.z zVar : list) {
                        String strD = zVar.d();
                        String strG = zVar.g();
                        String strF = zVar.f();
                        String strE = zVar.e();
                        String strC = zVar.h() ? zVar.c() : zVar.a();
                        String strB = "";
                        if (strC.length() == 0) {
                            it = it2;
                        } else {
                            try {
                                it = it2;
                                try {
                                    strB = ((in.swiggy.android.dls.imageloading.h) this.Y.getF87262a()).b(((Number) this.Z.getF87262a()).intValue(), 0, strC);
                                } catch (Exception e2) {
                                    e = e2;
                                    in.swiggy.android.commons.utils.w.h("InstamartPrintPreviewViewModel", e.getMessage());
                                }
                            } catch (Exception e3) {
                                e = e3;
                                it = it2;
                            }
                        }
                        arrayList3.add(new f0(strD, strG, strF, strE, zVar.h(), strB));
                        this = this;
                        it2 = it;
                    }
                    it2 = it2;
                    cVar = new c(arrayList3);
                } else {
                    if (!Intrinsics.e(aVar2, in.swiggy.android.feature.print.viewmodels.k.f49813a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    eVar = b.f33662a;
                    cVar = eVar;
                }
                arrayList2.add(new a(strA, strA2, str, str2, z, cVar));
                i2 = 10;
                it2 = it2;
            }
            cVar = eVar;
            arrayList2.add(new a(strA, strA2, str, str2, z, cVar));
            i2 = 10;
            it2 = it2;
        }
        return arrayList2;
    }
}
