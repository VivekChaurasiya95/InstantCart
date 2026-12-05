package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.h1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$SyncHorizontalScrollState$4$1", f = "DiscoveryFacetsRenderer.kt", l = {1180, 1190, 1192, 1197, 1198, 1201, 1228, 1229}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFacetsRendererKt$SyncHorizontalScrollState$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f70513a;
    public Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f70514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f70515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f70516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f70518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f70519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f70520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ DiscoveryFacetsRowType f70521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p0 f70522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f70523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f70524m;
    public final /* synthetic */ List n;
    public final /* synthetic */ int o;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 p;
    public final /* synthetic */ Function1 q;
    public final /* synthetic */ s r;
    public final /* synthetic */ h1 s;
    public final /* synthetic */ h1 t;
    public final /* synthetic */ h1 u;
    public final /* synthetic */ h1 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFacetsRendererKt$SyncHorizontalScrollState$4$1(t tVar, DiscoveryFacetsRowType discoveryFacetsRowType, p0 p0Var, boolean z, boolean z2, List list, int i2, androidx.compose.foundation.lazy.d0 d0Var, Function1 function1, s sVar, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f70520i = tVar;
        this.f70521j = discoveryFacetsRowType;
        this.f70522k = p0Var;
        this.f70523l = z;
        this.f70524m = z2;
        this.n = list;
        this.o = i2;
        this.p = d0Var;
        this.q = function1;
        this.r = sVar;
        this.s = h1Var;
        this.t = h1Var2;
        this.u = h1Var3;
        this.v = h1Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$4$1(this.f70520i, this.f70521j, this.f70522k, this.f70523l, this.f70524m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFacetsRendererKt$SyncHorizontalScrollState$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:110:0x0204 A[LOOP:0: B:108:0x01fe->B:110:0x0204, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x0229  */
    /* JADX WARN: Code duplicated, block: B:117:0x023e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0241 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #1 {all -> 0x0034, blocks: (B:9:0x002f, B:126:0x0263, B:128:0x026b, B:119:0x0241, B:123:0x0249, B:131:0x0288), top: B:180:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x026b A[Catch: all -> 0x0034, TryCatch #1 {all -> 0x0034, blocks: (B:9:0x002f, B:126:0x0263, B:128:0x026b, B:119:0x0241, B:123:0x0249, B:131:0x0288), top: B:180:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0286  */
    /* JADX WARN: Code duplicated, block: B:171:0x0352  */
    /* JADX WARN: Code duplicated, block: B:83:0x0192  */
    /* JADX WARN: Code duplicated, block: B:85:0x0195  */
    /* JADX WARN: Code duplicated, block: B:86:0x0197  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b5  */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02a0, code lost:
    
        if (r2.k(r4, 0, r23) == r7) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0354, code lost:
    
        if (r2 == r7) goto L173;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r7;
        androidx.compose.foundation.lazy.d0 d0Var;
        int i2;
        int iD;
        t tVar;
        int i3;
        Function0 cVar;
        List list;
        androidx.compose.foundation.lazy.d0 d0Var2;
        int i4;
        int i5;
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar;
        int i6;
        int i7;
        int i8;
        int size;
        int iD2;
        t tVar2;
        Function0 function0;
        ArrayList arrayList;
        Iterator it;
        Function0 function1;
        int i9;
        int i10;
        Object objJ;
        Object objC;
        ?? r1 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.f70519h;
        h1 h1Var = this.s;
        androidx.compose.foundation.lazy.d0 d0Var3 = this.p;
        List list2 = this.n;
        try {
            switch (i11) {
                case 0:
                    kotlin.l.b(obj);
                    t tVar3 = this.f70520i;
                    if (tVar3 == null) {
                        return Unit.f87273a;
                    }
                    int i12 = tVar3.f70727c;
                    String str = tVar3.b;
                    DiscoveryFacetsRowType discoveryFacetsRowType = tVar3.f70726a;
                    DiscoveryFacetsRowType discoveryFacetsRowType2 = this.f70521j;
                    if (discoveryFacetsRowType == discoveryFacetsRowType2) {
                        p0 p0Var = tVar3.f70728d;
                        p0 p0Var2 = this.f70522k;
                        if (p0Var != p0Var2) {
                            if (!this.f70523l) {
                                return Unit.f87273a;
                            }
                            int i13 = -1;
                            if (this.f70524m) {
                                s sVar = this.r;
                                androidx.compose.foundation.lazy.d0 d0Var4 = this.p;
                                List list3 = this.n;
                                list = list2;
                                d0Var2 = d0Var3;
                                cVar = new in.swiggy.android.menupage.menuprogressbar.c(p0Var2, tVar3, sVar, discoveryFacetsRowType2, d0Var4, list3, this.q, h1Var, this.t, this.u, this.v);
                                if (str != null) {
                                    Iterator it2 = list3.iterator();
                                    int i14 = 0;
                                    while (it2.hasNext()) {
                                        if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it2.next()).y, str)) {
                                            i13 = i14;
                                        } else {
                                            i14++;
                                        }
                                    }
                                }
                                i4 = i13;
                                i5 = (i12 < 0 || i4 < 0) ? 1 : 0;
                                if (str != null && i5 != 0 && i12 < 0) {
                                    List list4 = list;
                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                        Iterator it3 = list4.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) it3.next()).f70649j == DiscoveryFacetChipType.More) {
                                                    r7 = r1;
                                                    bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) CollectionsKt.W(i4, list);
                                                    if (bVar == null) {
                                                        i6 = 0;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    if (i6 != 0) {
                                                        i7 = i4;
                                                    } else {
                                                        i7 = i12;
                                                    }
                                                    if (str == null) {
                                                        i8 = 0;
                                                    } else {
                                                        i8 = 0;
                                                    }
                                                    size = list.size() - 1;
                                                    if (size < 0) {
                                                        size = 0;
                                                    }
                                                    iD2 = kotlin.ranges.r.d(i8, 0, size);
                                                    this.f70513a = tVar3;
                                                    this.b = cVar;
                                                    this.f70514c = i4;
                                                    this.f70515d = i5;
                                                    this.f70516e = i6;
                                                    this.f70517f = i7;
                                                    this.f70518g = iD2;
                                                    this.f70519h = 2;
                                                    if (kotlinx.coroutines.n.l(300L, this) != r7) {
                                                        tVar2 = tVar3;
                                                        r7 = r7;
                                                        if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                                                            return Unit.f87273a;
                                                        }
                                                        List list5 = list;
                                                        arrayList = new ArrayList(b0.q(list5, 10));
                                                        it = list5.iterator();
                                                        while (it.hasNext()) {
                                                            arrayList.add(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70641a);
                                                        }
                                                        this.f70513a = tVar2;
                                                        this.b = cVar;
                                                        this.f70514c = i4;
                                                        this.f70515d = i5;
                                                        this.f70516e = i6;
                                                        this.f70517f = i7;
                                                        this.f70518g = iD2;
                                                        this.f70519h = 3;
                                                        if (q.i(d0Var2, arrayList, this) != r7) {
                                                            function1 = cVar;
                                                            i9 = i7;
                                                            i10 = i4;
                                                            r7 = r7;
                                                            if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                                                                return Unit.f87273a;
                                                            }
                                                            if (tVar2.b == null) {
                                                            }
                                                            this.f70513a = null;
                                                            this.b = function1;
                                                            this.f70514c = i10;
                                                            this.f70515d = i5;
                                                            this.f70516e = i6;
                                                            this.f70517f = i9;
                                                            this.f70518g = iD2;
                                                            this.f70519h = 4;
                                                            androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    if (this.o > 0) {
                                        ArrayList arrayList2 = new ArrayList(b0.q(list4, 10));
                                        Iterator it4 = list4.iterator();
                                        while (it4.hasNext()) {
                                            arrayList2.add(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it4.next()).f70641a);
                                        }
                                        this.f70513a = null;
                                        this.b = cVar;
                                        this.f70514c = i4;
                                        this.f70515d = i5;
                                        this.f70519h = 1;
                                        r7 = r1;
                                        if (q.i(d0Var2, arrayList2, this) != r7) {
                                            function0 = cVar;
                                            cVar = function0;
                                        }
                                    }
                                    cVar.invoke();
                                    return Unit.f87273a;
                                }
                                r7 = r1;
                                bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) CollectionsKt.W(i4, list);
                                if (bVar == null && bVar.f70645f) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                if (i6 != 0) {
                                    i7 = i4;
                                } else {
                                    i7 = i12;
                                }
                                if (str == null && i5 == 0) {
                                    i8 = (i6 == 0 || i7 == list.size() - 1) ? i7 : i7 - 1;
                                } else {
                                    i8 = 0;
                                }
                                size = list.size() - 1;
                                if (size < 0) {
                                    size = 0;
                                }
                                iD2 = kotlin.ranges.r.d(i8, 0, size);
                                this.f70513a = tVar3;
                                this.b = cVar;
                                this.f70514c = i4;
                                this.f70515d = i5;
                                this.f70516e = i6;
                                this.f70517f = i7;
                                this.f70518g = iD2;
                                this.f70519h = 2;
                                if (kotlinx.coroutines.n.l(300L, this) != r7) {
                                    tVar2 = tVar3;
                                    r7 = r7;
                                    if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                                        return Unit.f87273a;
                                    }
                                    List list6 = list;
                                    arrayList = new ArrayList(b0.q(list6, 10));
                                    it = list6.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70641a);
                                    }
                                    this.f70513a = tVar2;
                                    this.b = cVar;
                                    this.f70514c = i4;
                                    this.f70515d = i5;
                                    this.f70516e = i6;
                                    this.f70517f = i7;
                                    this.f70518g = iD2;
                                    this.f70519h = 3;
                                    if (q.i(d0Var2, arrayList, this) != r7) {
                                        function1 = cVar;
                                        i9 = i7;
                                        i10 = i4;
                                        r7 = r7;
                                        if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                                            return Unit.f87273a;
                                        }
                                        if (tVar2.b == null && i5 == 0) {
                                            this.f70513a = null;
                                            this.b = function1;
                                            this.f70514c = i10;
                                            this.f70515d = i5;
                                            this.f70516e = i6;
                                            this.f70517f = i9;
                                            this.f70518g = iD2;
                                            this.f70519h = 5;
                                            objJ = q.j(d0Var2, iD2, this);
                                            r7 = r7;
                                            if (objJ != r7) {
                                                if (!((Boolean) objJ).booleanValue()) {
                                                    this.f70513a = null;
                                                    this.b = function1;
                                                    this.f70514c = i10;
                                                    this.f70515d = i5;
                                                    this.f70516e = i6;
                                                    this.f70517f = i9;
                                                    this.f70518g = iD2;
                                                    this.f70519h = 6;
                                                    androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.d0.y;
                                                    if (d0Var2.f(iD2, 0, this) == r7) {
                                                    }
                                                }
                                                function1.invoke();
                                                return Unit.f87273a;
                                            }
                                        } else {
                                            this.f70513a = null;
                                            this.b = function1;
                                            this.f70514c = i10;
                                            this.f70515d = i5;
                                            this.f70516e = i6;
                                            this.f70517f = i9;
                                            this.f70518g = iD2;
                                            this.f70519h = 4;
                                            androidx.work.impl.model.e eVar3 = androidx.compose.foundation.lazy.d0.y;
                                        }
                                    }
                                }
                                break;
                            } else {
                                r7 = r1;
                                d0Var = d0Var3;
                                Iterator it5 = list2.iterator();
                                int i15 = 0;
                                while (true) {
                                    if (!it5.hasNext()) {
                                        i15 = -1;
                                    } else if (!Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it5.next()).f70641a, str)) {
                                        i15++;
                                    }
                                }
                                if (i15 < 0) {
                                    i2 = 0;
                                } else {
                                    boolean z = ((in.swiggy.android.widget.discovery.facets.compose.kit.b) list2.get(i15)).f70645f;
                                    if (z) {
                                        iD = i15;
                                        i2 = 0;
                                    } else {
                                        i2 = 0;
                                        iD = kotlin.ranges.r.d(i12, 0, list2.size() - 1);
                                    }
                                    if (!z || iD == list2.size() - 1) {
                                        i2 = iD;
                                    } else {
                                        int i16 = iD - 1;
                                        if (i16 >= 0) {
                                            i2 = i16;
                                        }
                                    }
                                }
                                List list7 = list2;
                                ArrayList arrayList3 = new ArrayList(b0.q(list7, 10));
                                Iterator it6 = list7.iterator();
                                while (it6.hasNext()) {
                                    arrayList3.add(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it6.next()).f70641a);
                                }
                                this.f70513a = tVar3;
                                this.f70514c = i15;
                                this.f70515d = i2;
                                this.f70519h = 7;
                                if (q.i(d0Var, arrayList3, this) != r7) {
                                    tVar = tVar3;
                                    i3 = i15;
                                    r7 = r7;
                                    this.f70513a = tVar;
                                    this.f70514c = i3;
                                    this.f70515d = i2;
                                    this.f70519h = 8;
                                    objC = d0Var.c(MutatePriority.Default, new DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2(i2, d0Var, null), this);
                                    if (objC != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                        objC = Unit.f87273a;
                                    }
                                }
                                break;
                            }
                            return r7;
                        }
                    }
                    return Unit.f87273a;
                case 1:
                    function0 = this.b;
                    kotlin.l.b(obj);
                    cVar = function0;
                    cVar.invoke();
                    return Unit.f87273a;
                case 2:
                    int i17 = this.f70518g;
                    int i18 = this.f70517f;
                    i6 = this.f70516e;
                    int i19 = this.f70515d;
                    i4 = this.f70514c;
                    Function0 function2 = this.b;
                    t tVar4 = this.f70513a;
                    kotlin.l.b(obj);
                    iD2 = i17;
                    d0Var2 = d0Var3;
                    i5 = i19;
                    cVar = function2;
                    tVar2 = tVar4;
                    i7 = i18;
                    r7 = r1;
                    list = list2;
                    if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                        return Unit.f87273a;
                    }
                    List list8 = list;
                    arrayList = new ArrayList(b0.q(list8, 10));
                    it = list8.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70641a);
                    }
                    this.f70513a = tVar2;
                    this.b = cVar;
                    this.f70514c = i4;
                    this.f70515d = i5;
                    this.f70516e = i6;
                    this.f70517f = i7;
                    this.f70518g = iD2;
                    this.f70519h = 3;
                    if (q.i(d0Var2, arrayList, this) != r7) {
                        function1 = cVar;
                        i9 = i7;
                        i10 = i4;
                        r7 = r7;
                        if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                            return Unit.f87273a;
                        }
                        if (tVar2.b == null) {
                        }
                        this.f70513a = null;
                        this.b = function1;
                        this.f70514c = i10;
                        this.f70515d = i5;
                        this.f70516e = i6;
                        this.f70517f = i9;
                        this.f70518g = iD2;
                        this.f70519h = 4;
                        androidx.work.impl.model.e eVar4 = androidx.compose.foundation.lazy.d0.y;
                        break;
                    }
                    return r7;
                case 3:
                    int i20 = this.f70518g;
                    i9 = this.f70517f;
                    int i21 = this.f70516e;
                    int i22 = this.f70515d;
                    i10 = this.f70514c;
                    Function0 function3 = this.b;
                    tVar2 = this.f70513a;
                    kotlin.l.b(obj);
                    iD2 = i20;
                    d0Var2 = d0Var3;
                    i5 = i22;
                    i6 = i21;
                    r7 = r1;
                    function1 = function3;
                    if (!((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                        return Unit.f87273a;
                    }
                    if (tVar2.b == null) {
                    }
                    this.f70513a = null;
                    this.b = function1;
                    this.f70514c = i10;
                    this.f70515d = i5;
                    this.f70516e = i6;
                    this.f70517f = i9;
                    this.f70518g = iD2;
                    this.f70519h = 4;
                    androidx.work.impl.model.e eVar5 = androidx.compose.foundation.lazy.d0.y;
                    break;
                case 4:
                case 6:
                    function1 = this.b;
                    kotlin.l.b(obj);
                    function1.invoke();
                    return Unit.f87273a;
                case 5:
                    int i23 = this.f70518g;
                    i9 = this.f70517f;
                    int i24 = this.f70516e;
                    int i25 = this.f70515d;
                    i10 = this.f70514c;
                    Function0 function4 = this.b;
                    try {
                        kotlin.l.b(obj);
                        iD2 = i23;
                        d0Var2 = d0Var3;
                        i5 = i25;
                        objJ = obj;
                        i6 = i24;
                        r7 = r1;
                        function1 = function4;
                        if (!((Boolean) objJ).booleanValue()) {
                            this.f70513a = null;
                            this.b = function1;
                            this.f70514c = i10;
                            this.f70515d = i5;
                            this.f70516e = i6;
                            this.f70517f = i9;
                            this.f70518g = iD2;
                            this.f70519h = 6;
                            androidx.work.impl.model.e eVar6 = androidx.compose.foundation.lazy.d0.y;
                            if (d0Var2.f(iD2, 0, this) == r7) {
                                return r7;
                            }
                        }
                        function1.invoke();
                        return Unit.f87273a;
                    } catch (Throwable th) {
                        th = th;
                        r1 = function4;
                        r1.invoke();
                        throw th;
                    }
                case 7:
                    int i26 = this.f70515d;
                    i3 = this.f70514c;
                    t tVar5 = this.f70513a;
                    kotlin.l.b(obj);
                    r7 = r1;
                    i2 = i26;
                    d0Var = d0Var3;
                    tVar = tVar5;
                    this.f70513a = tVar;
                    this.f70514c = i3;
                    this.f70515d = i2;
                    this.f70519h = 8;
                    objC = d0Var.c(MutatePriority.Default, new DiscoveryFacetsRendererKt$animateDiscoveryFacetScroll$2(i2, d0Var, null), this);
                    if (objC != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objC = Unit.f87273a;
                    }
                    break;
                case 8:
                    tVar = this.f70513a;
                    kotlin.l.b(obj);
                    this.q.invoke(tVar);
                    return Unit.f87273a;
                default:
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
