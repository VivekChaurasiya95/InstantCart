package in.swiggy.android.widget.list.paging;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.lc;
import in.swiggy.android.instamart.discovery.landing.compose.screen.o0;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {
    public final kotlinx.coroutines.flow.e0 A;
    public final kotlinx.coroutines.flow.j0 B;
    public final kotlinx.coroutines.flow.j0 C;
    public final q0 D;
    public final q0 E;
    public final kotlinx.coroutines.flow.e0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f74645a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f74646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f74647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f74648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f74649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f74650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function2 f74651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.camera.view.c f74652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0 f74653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f74654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u1 f74656m;
    public ListingCardEntity n;
    public int o;
    public long p;
    public kotlinx.collections.immutable.b q;
    public g r;
    public kotlinx.collections.immutable.b s;
    public kotlinx.collections.immutable.b t;
    public kotlinx.collections.immutable.b u;
    public boolean v;
    public boolean w;
    public String x;
    public lc y;
    public final q0 z;

    public c0(kotlinx.coroutines.d0 d0Var, q qVar, Set set, Set set2, Set set3, p pVar, i0 i0Var, d0 d0Var2, Map map, BusinessLine businessLine, o0 o0Var, int i2) {
        p pVar2;
        Set set4 = (i2 & 8) != 0 ? EmptySet.f87282a : set2;
        Set set5 = (i2 & 16) != 0 ? EmptySet.f87282a : set3;
        if ((i2 & 32) != 0) {
            p.f74699a.getClass();
            pVar2 = o.b;
        } else {
            pVar2 = pVar;
        }
        Map mapC = (i2 & 256) != 0 ? p0.c() : map;
        BusinessLine businessLine2 = (i2 & 512) != 0 ? BusinessLine.Food : businessLine;
        int i3 = (i2 & 1024) != 0 ? 0 : 1;
        o0 o0Var2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : o0Var;
        d0Var.getClass();
        qVar.getClass();
        set.getClass();
        set4.getClass();
        set5.getClass();
        businessLine2.getClass();
        this.f74645a = d0Var;
        this.b = set4;
        this.f74646c = set5;
        this.f74647d = pVar2;
        this.f74648e = i0Var;
        this.f74649f = i3;
        this.f74650g = new r(qVar);
        this.f74651h = o0Var2;
        this.f74652i = new androidx.camera.view.c(set, d0Var2.f74661f, mapC, new WidgetPager$slotMapperEngine$1(1, this, c0.class, "slotMutator", "slotMutator(Ljava/lang/String;)Lin/swiggy/android/widget/compose/kit/ItemSlotMutator;", 0), businessLine2, d0Var2.f74662g);
        this.f74653j = new f0(d0Var2, new in.swiggy.android.widget.instamart.item.component.carousel.c(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 2), businessLine2, d0Var2.f74659d, d0Var2.f74660e), new WidgetPager$pagingController$1(0, i0Var, i0.class, "shouldAddFooter", "shouldAddFooter()Z", 0));
        this.f74654k = new LinkedHashSet();
        kotlinx.collections.immutable.implementations.immutableList.g gVar = kotlinx.collections.immutable.implementations.immutableList.g.b;
        this.q = gVar;
        this.t = gVar;
        this.u = gVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(gVar);
        this.z = q0VarA;
        this.A = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.B = j0VarB;
        this.C = j0VarB;
        this.D = kotlinx.coroutines.flow.i.a(new h());
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.E = q0VarA2;
        this.F = kotlinx.coroutines.flow.i.d(q0VarA2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(c0 c0Var, s sVar, ContinuationImpl continuationImpl) {
        WidgetPager$loadItems$1 widgetPager$loadItems$1;
        v tVar;
        h hVarA;
        k0 k0Var;
        i0 i0Var = c0Var.f74648e;
        if (continuationImpl instanceof WidgetPager$loadItems$1) {
            widgetPager$loadItems$1 = (WidgetPager$loadItems$1) continuationImpl;
            int i2 = widgetPager$loadItems$1.f74635d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                widgetPager$loadItems$1.f74635d = i2 - Integer.MIN_VALUE;
            } else {
                widgetPager$loadItems$1 = new WidgetPager$loadItems$1(c0Var, continuationImpl);
            }
        } else {
            widgetPager$loadItems$1 = new WidgetPager$loadItems$1(c0Var, continuationImpl);
        }
        Object objA = widgetPager$loadItems$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = widgetPager$loadItems$1.f74635d;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    sVar = widgetPager$loadItems$1.f74633a;
                    kotlin.l.b(objA);
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(objA);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(objA);
            c0Var.f74655l = true;
            i0Var.a0(sVar.b);
            r rVar = c0Var.f74650g;
            widgetPager$loadItems$1.f74633a = sVar;
            widgetPager$loadItems$1.f74635d = 1;
            objA = rVar.a(sVar, widgetPager$loadItems$1);
            if (objA == obj) {
                return obj;
            }
            tVar = (v) objA;
        } catch (Throwable th) {
            tVar = new t(new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.r(th.getMessage(), th), null, null, 30));
        }
        if (!kotlinx.coroutines.n.t(widgetPager$loadItems$1.getContext())) {
            return Unit.f87273a;
        }
        if (tVar instanceof u) {
            widgetPager$loadItems$1.f74633a = null;
            widgetPager$loadItems$1.f74635d = 2;
            if (c0Var.f(sVar, (u) tVar, widgetPager$loadItems$1) == obj) {
                return obj;
            }
        } else {
            if (!(tVar instanceof t)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            t tVar2 = (t) tVar;
            f0 f0Var = c0Var.f74653j;
            boolean zE = f0Var.e(sVar);
            WidgetListLoadSource widgetListLoadSource = sVar.b;
            WidgetLoadType widgetLoadType = sVar.f74701a;
            if (zE) {
                c0Var.w = false;
                c0Var.x = null;
            }
            boolean z = widgetLoadType == WidgetLoadType.Refresh && f0Var.f74668d.size() == 0;
            in.swiggy.android.tejas.g gVar = tVar2.f74704a;
            if (sVar.f74703d != f0Var.f74671g) {
                k0Var = null;
            } else {
                f0Var.f74676l = sVar;
                int i4 = e0.f74664a[widgetLoadType.ordinal()];
                if (i4 == 1) {
                    hVarA = h.a(f0Var.o, new w(gVar), null, 2);
                } else {
                    if (i4 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    hVarA = h.a(f0Var.o, null, new w(gVar), 1);
                }
                f0Var.o = hVarA;
                k0Var = new k0(f0Var.c(), false);
            }
            if (k0Var != null) {
                c0Var.s = null;
                kotlinx.collections.immutable.implementations.immutableList.g gVar2 = kotlinx.collections.immutable.implementations.immutableList.g.b;
                c0Var.t = gVar2;
                c0Var.u = gVar2;
                c0Var.v = false;
                c0Var.c(k0Var);
                q0 q0Var = c0Var.E;
                Boolean bool = Boolean.FALSE;
                q0Var.getClass();
                q0Var.l(null, bool);
                i0Var.A1(gVar, widgetListLoadSource, z);
                c0Var.f74647d.getClass();
            }
        }
        return Unit.f87273a;
    }

    public static void k(c0 c0Var, List list, List list2, List list3, String str, boolean z, boolean z2, int i2) {
        boolean z3 = (i2 & 32) == 0;
        if ((i2 & 64) != 0) {
            z2 = false;
        }
        c0Var.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        c0Var.d();
        f0 f0Var = c0Var.f74653j;
        String str2 = null;
        f0.g(f0Var, null);
        c0Var.o(f0Var.b(WidgetListLoadSource.Filter), org.slf4j.helpers.g.j0(list), org.slf4j.helpers.g.j0(list2), org.slf4j.helpers.g.j0(list3), z3);
        c0Var.w = z2;
        if (str != null && z) {
            str2 = str;
        }
        c0Var.x = str2;
        if (!z || str == null) {
            return;
        }
        c0Var.B.a(new b(str, 0));
    }

    public static void p(c0 c0Var, j0 j0Var) {
        kotlinx.collections.immutable.implementations.immutableList.g gVar = kotlinx.collections.immutable.implementations.immutableList.g.b;
        c0Var.o(j0Var, null, gVar, gVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public final void b(kotlinx.collections.immutable.b bVar) {
        g gVar;
        lc lcVar;
        this.q = bVar;
        g gVar2 = this.r;
        if (gVar2 != null) {
            if (bVar == null || !bVar.isEmpty()) {
                Iterator<E> it = bVar.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, gVar2.f74678a)) {
                    }
                }
                gVar = this.r;
                if (gVar != null) {
                    gVar.b.v.invoke();
                }
                this.r = null;
                lcVar = this.y;
                if (lcVar != null) {
                    lcVar.invoke();
                }
            } else {
                gVar = this.r;
                if (gVar != null) {
                    gVar.b.v.invoke();
                }
                this.r = null;
                lcVar = this.y;
                if (lcVar != null) {
                    lcVar.invoke();
                }
            }
        }
        i();
    }

    public final void c(k0 k0Var) {
        kotlinx.collections.immutable.b bVar = k0Var.f74689a;
        l(bVar);
        b(bVar);
        this.D.k(this.f74653j.o);
    }

    public final void d() {
        g gVar = this.r;
        boolean z = gVar != null;
        this.r = null;
        if (gVar != null) {
            gVar.b.v.invoke();
        }
        if (z) {
            i();
        }
        lc lcVar = this.y;
        if (lcVar != null) {
            lcVar.invoke();
        }
    }

    public final void e() {
        u1 u1Var = this.f74656m;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f74656m = null;
        d();
        this.f74654k.clear();
        f0 f0Var = this.f74653j;
        ArrayList arrayList = f0Var.f74668d;
        LinkedHashMap linkedHashMap = f0Var.f74669e;
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList2.add(((f) it.next()).f74665a);
        }
        in.swiggy.android.dovoucher.di.a.d(CollectionsKt.j0(arrayList2, arrayList));
        arrayList.clear();
        linkedHashMap.clear();
        kotlinx.collections.immutable.implementations.immutableList.g gVar = kotlinx.collections.immutable.implementations.immutableList.g.b;
        this.q = gVar;
        this.z.k(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object f(s sVar, u uVar, ContinuationImpl continuationImpl) throws Throwable {
        WidgetPager$handleSuccessResponse$1 widgetPager$handleSuccessResponse$1;
        Iterable iterableJ0;
        boolean z;
        boolean z2;
        k0 k0Var;
        String str;
        s sVar2 = sVar;
        u uVar2 = uVar;
        if (continuationImpl instanceof WidgetPager$handleSuccessResponse$1) {
            widgetPager$handleSuccessResponse$1 = (WidgetPager$handleSuccessResponse$1) continuationImpl;
            int i2 = widgetPager$handleSuccessResponse$1.f74630e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                widgetPager$handleSuccessResponse$1.f74630e = i2 - Integer.MIN_VALUE;
            } else {
                widgetPager$handleSuccessResponse$1 = new WidgetPager$handleSuccessResponse$1(this, continuationImpl);
            }
        } else {
            widgetPager$handleSuccessResponse$1 = new WidgetPager$handleSuccessResponse$1(this, continuationImpl);
        }
        Object objD = widgetPager$handleSuccessResponse$1.f74628c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = widgetPager$handleSuccessResponse$1.f74630e;
        i0 i0Var = this.f74648e;
        f0 f0Var = this.f74653j;
        if (i3 == 0) {
            kotlin.l.b(objD);
            if (!f0Var.e(sVar2)) {
                return Unit.f87273a;
            }
            i0Var.R2(uVar2.f74705a, sVar2.b);
            kotlinx.coroutines.z zVar = in.swiggy.android.commons.utils.f.b().getDefault();
            WidgetPager$handleSuccessResponse$newItems$1 widgetPager$handleSuccessResponse$newItems$1 = new WidgetPager$handleSuccessResponse$newItems$1(this, sVar2, uVar2, null);
            widgetPager$handleSuccessResponse$1.f74627a = sVar2;
            widgetPager$handleSuccessResponse$1.b = uVar2;
            widgetPager$handleSuccessResponse$1.f74630e = 1;
            objD = kotlinx.coroutines.n.D(zVar, widgetPager$handleSuccessResponse$newItems$1, widgetPager$handleSuccessResponse$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u uVar3 = widgetPager$handleSuccessResponse$1.b;
            s sVar3 = widgetPager$handleSuccessResponse$1.f74627a;
            kotlin.l.b(objD);
            uVar2 = uVar3;
            sVar2 = sVar3;
        }
        List listA = (List) objD;
        if (!this.t.isEmpty() || !this.u.isEmpty()) {
            kotlinx.collections.immutable.b bVar = this.u;
            int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(bVar, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : bVar) {
                linkedHashMap.put(((in.swiggy.android.widget.compose.kit.h0) obj).f69889a.getValue().getClass(), obj);
            }
            if (this.v) {
                Iterator it = listA.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    if (linkedHashMap.containsKey(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue().getClass())) {
                        break;
                    }
                    i4++;
                }
                if (i4 >= 0) {
                    listA = CollectionsKt.P(listA, i4 + 1);
                }
            }
            List list = listA;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(((in.swiggy.android.widget.compose.kit.h0) it2.next()).f69889a.getValue().getClass());
            }
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (Iterator it3 = list.iterator(); it3.hasNext(); it3 = it3) {
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) it3.next();
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) linkedHashMap.get(h0Var.f69889a.getValue().getClass());
                if (h0Var2 != null) {
                    h0Var = new in.swiggy.android.widget.compose.kit.h0(h0Var.f69889a, h0Var.t, h0Var.u, null, h0Var.f69890c, h0Var2.f69891d, h0Var.f69892e, h0Var.f69893f, h0Var.f69894g, h0Var.f69895h, null, null, h0Var.v, null, null, null, 60424);
                }
                arrayList.add(h0Var);
            }
            kotlinx.collections.immutable.b bVar2 = this.u;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : bVar2) {
                if (!linkedHashSet.contains(((in.swiggy.android.widget.compose.kit.h0) obj2).f69889a.getValue().getClass())) {
                    arrayList2.add(obj2);
                }
            }
            ListBuilder listBuilderB = kotlin.collections.z.b();
            listBuilderB.addAll(this.t);
            listBuilderB.addAll(arrayList2);
            listBuilderB.addAll(arrayList);
            listA = kotlin.collections.z.a(listBuilderB);
        }
        LinkedHashMap linkedHashMap2 = f0Var.f74669e;
        ArrayList arrayList3 = f0Var.f74668d;
        LinkedHashSet linkedHashSet2 = f0Var.f74670f;
        sVar2.getClass();
        WidgetListLoadSource widgetListLoadSource = sVar2.b;
        uVar2.getClass();
        in.swiggy.android.tejas.feature.listing.l lVar = uVar2.f74708e;
        listA.getClass();
        long j2 = sVar2.f74703d;
        WidgetLoadType widgetLoadType = sVar2.f74701a;
        if (j2 != f0Var.f74671g) {
            k0Var = null;
        } else {
            linkedHashSet2.add(sVar2.f74702c);
            if (widgetLoadType == WidgetLoadType.Refresh) {
                List listE0 = CollectionsKt.E0(arrayList3);
                Collection collectionValues = linkedHashMap2.values();
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(collectionValues, 10));
                Iterator it4 = collectionValues.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((f) it4.next()).f74665a);
                }
                iterableJ0 = CollectionsKt.j0(arrayList4, listE0);
            } else {
                iterableJ0 = EmptyList.f87280a;
            }
            if (widgetLoadType == WidgetLoadType.Refresh) {
                arrayList3.clear();
                linkedHashMap2.clear();
            }
            List list2 = listA;
            arrayList3.addAll(list2);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : iterableJ0) {
                in.swiggy.android.widget.compose.kit.h0 h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj3;
                if (arrayList3 == null || !arrayList3.isEmpty()) {
                    Iterator it5 = arrayList3.iterator();
                    do {
                        if (it5.hasNext()) {
                        }
                    } while (((in.swiggy.android.widget.compose.kit.h0) it5.next()) != h0Var3);
                }
                arrayList5.add(obj3);
            }
            in.swiggy.android.dovoucher.di.a.d(arrayList5);
            f0Var.f74674j = true;
            f0Var.f74676l = null;
            a0 a0Var = uVar2.b;
            boolean z3 = uVar2.f74706c;
            if (z3) {
                a0Var = null;
            }
            boolean z4 = a0Var != null && linkedHashSet2.contains(a0Var);
            if (z4) {
                a0Var = null;
            }
            f0Var.f74672h = a0Var;
            boolean z5 = z3 || a0Var == null || z4;
            f0Var.f74673i = z5;
            d0 d0Var = f0Var.f74666a;
            if (!d0Var.f74658c || z5) {
                z = false;
                f0Var.f74675k = 0;
                z2 = false;
            } else if (list2.isEmpty()) {
                int i5 = f0Var.f74675k + 1;
                f0Var.f74675k = i5;
                boolean z6 = i5 < d0Var.b;
                if (!z6) {
                    f0Var.f74672h = null;
                    f0Var.f74673i = true;
                }
                z2 = z6;
                z = false;
            } else {
                f0Var.f74675k = 0;
                z = false;
                z2 = false;
            }
            f0Var.o = new h(new y(z), new y(f0Var.f74673i));
            k0Var = new k0(f0Var.c(), z2);
        }
        if (k0Var == null) {
            if (f0Var.e(sVar2)) {
                this.w = false;
            }
            return Unit.f87273a;
        }
        this.s = null;
        kotlinx.collections.immutable.implementations.immutableList.g gVar = kotlinx.collections.immutable.implementations.immutableList.g.b;
        this.t = gVar;
        this.u = gVar;
        this.v = false;
        c(k0Var);
        boolean zE = f0Var.e(sVar2);
        kotlinx.coroutines.flow.j0 j0Var = this.B;
        if (zE && this.w) {
            this.w = false;
            j0Var.a(c.f74644a);
            str = null;
            this.x = null;
        } else {
            str = null;
        }
        String str2 = this.x;
        this.x = str;
        if (f0Var.e(sVar2) && str2 != null && !this.w && arrayList3.size() > 0) {
            j0Var.a(new b(str2, 1));
        }
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.E;
        q0Var.getClass();
        q0Var.l(null, bool);
        i0Var.y2(lVar, widgetListLoadSource);
        this.f74647d.getClass();
        if (k0Var.b) {
            h(WidgetListLoadSource.LoadMore);
        }
        return Unit.f87273a;
    }

    public final void g() {
        if (this.f74655l) {
            return;
        }
        f0 f0Var = this.f74653j;
        if (f0Var.f()) {
            return;
        }
        p(this, f0Var.b(WidgetListLoadSource.Initial));
    }

    public final void h(WidgetListLoadSource widgetListLoadSource) {
        j0 j0VarA;
        if (((Boolean) this.E.getValue()).booleanValue()) {
            return;
        }
        f0 f0Var = this.f74653j;
        if (f0Var.f() || (j0VarA = f0Var.a(widgetListLoadSource)) == null) {
            return;
        }
        p(this, j0VarA);
    }

    public final void i() {
        kotlinx.collections.immutable.b bVar = this.s;
        q0 q0Var = this.z;
        if (bVar != null) {
            q0Var.getClass();
            q0Var.l(null, bVar);
            return;
        }
        g gVar = this.r;
        if (gVar == null) {
            q0Var.k(this.q);
            return;
        }
        in.swiggy.android.widget.compose.kit.h0 h0Var = gVar.b;
        Iterator it = this.q.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, gVar.f74678a)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            h0Var.v.invoke();
            this.r = null;
            q0Var.k(this.q);
            lc lcVar = this.y;
            if (lcVar != null) {
                lcVar.invoke();
                return;
            }
            return;
        }
        ListBuilder listBuilderB = kotlin.collections.z.b();
        int i3 = i2 + 1;
        listBuilderB.addAll(this.q.subList(0, i3));
        listBuilderB.add(h0Var);
        kotlinx.collections.immutable.b bVar2 = this.q;
        listBuilderB.addAll(bVar2.subList(i3, bVar2.size()));
        q0Var.k(org.slf4j.helpers.g.j0(kotlin.collections.z.a(listBuilderB)));
    }

    public final void j() {
        q0 q0Var = this.E;
        if (((Boolean) q0Var.getValue()).booleanValue()) {
            return;
        }
        d();
        Boolean bool = Boolean.TRUE;
        q0Var.getClass();
        q0Var.l(null, bool);
        this.f74648e.h3();
        p(this, this.f74653j.b(WidgetListLoadSource.PullToRefresh));
    }

    public final void l(kotlinx.collections.immutable.b bVar) {
        Set setI0 = CollectionsKt.I0(bVar);
        Iterable iterable = (Iterable) this.z.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!setI0.contains((in.swiggy.android.widget.compose.kit.h0) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.compose.kit.h0) it.next()).w.invoke();
        }
    }

    public final void m() {
        f0 f0Var = this.f74653j;
        LinkedHashMap linkedHashMap = f0Var.f74669e;
        ArrayList arrayList = f0Var.f74668d;
        f0Var.f74671g++;
        in.swiggy.android.dovoucher.di.a.d(arrayList);
        arrayList.clear();
        f0Var.f74670f.clear();
        f0Var.f74672h = null;
        f0Var.f74673i = true;
        f0Var.f74674j = false;
        f0Var.f74675k = 0;
        f0Var.f74676l = null;
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList2.add(((f) it.next()).f74665a);
        }
        in.swiggy.android.dovoucher.di.a.d(arrayList2);
        linkedHashMap.clear();
        f0Var.o = new h(new y(false), new y(true));
        kotlinx.collections.immutable.b bVarC = f0Var.c();
        bVarC.getClass();
        l(bVarC);
        b(bVarC);
        this.D.k(f0Var.o);
    }

    public final void n() {
        d();
        p(this, this.f74653j.b(WidgetListLoadSource.Retry));
    }

    public final void o(j0 j0Var, kotlinx.collections.immutable.b bVar, kotlinx.collections.immutable.b bVar2, kotlinx.collections.immutable.b bVar3, boolean z) {
        s sVar = j0Var.f74687a;
        kotlinx.collections.immutable.b bVar4 = j0Var.b;
        if (sVar.f74701a == WidgetLoadType.Refresh) {
            d();
            this.n = null;
            this.f74654k.clear();
            this.w = false;
            this.x = null;
        }
        this.s = bVar;
        this.t = bVar2;
        this.u = bVar3;
        this.v = z;
        l(bVar4);
        b(bVar4);
        this.D.k(this.f74653j.o);
        i();
        u1 u1Var = this.f74656m;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f74656m = kotlinx.coroutines.n.w(this.f74645a, null, null, new WidgetPager$startLoad$1(this, j0Var, null), 3);
    }
}
