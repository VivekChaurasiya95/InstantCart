package in.swiggy.android.compose.search.presearch;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.presearch.SearchPreSearchDelegate$startRemoteSections$1", f = "SearchPreSearchDelegate.kt", l = {MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 213, 227}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchPreSearchDelegate$startRemoteSections$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36445a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f36446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonapp.search.compose.presearch.c f36448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f36449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f36450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f36451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f36452i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreSearchDelegate$startRemoteSections$1(in.swiggy.android.commonapp.search.compose.presearch.c cVar, g gVar, long j2, long j3, Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36448e = cVar;
        this.f36449f = gVar;
        this.f36450g = j2;
        this.f36451h = j3;
        this.f36452i = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchPreSearchDelegate$startRemoteSections$1(this.f36448e, this.f36449f, this.f36450g, this.f36451h, this.f36452i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchPreSearchDelegate$startRemoteSections$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x012d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0136  */
    /* JADX WARN: Code duplicated, block: B:115:0x013f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0143  */
    /* JADX WARN: Code duplicated, block: B:119:0x0147  */
    /* JADX WARN: Code duplicated, block: B:129:0x0157 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x0165 A[LOOP:0: B:131:0x015f->B:133:0x0165, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x0175  */
    /* JADX WARN: Code duplicated, block: B:138:0x0179  */
    /* JADX WARN: Code duplicated, block: B:140:0x017d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab A[Catch: all -> 0x00a3, CancellationException -> 0x00a6, Exception -> 0x00ae, TRY_LEAVE, TryCatch #13 {CancellationException -> 0x00a6, Exception -> 0x00ae, blocks: (B:46:0x0093, B:48:0x0097, B:52:0x009e, B:59:0x00ab), top: B:158:0x0093, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb A[Catch: all -> 0x00d1, TryCatch #8 {all -> 0x00d1, blocks: (B:73:0x00d6, B:75:0x00da, B:77:0x00e0, B:80:0x00e7, B:93:0x0103, B:63:0x00b2, B:65:0x00bb), top: B:153:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da A[Catch: all -> 0x00d1, TryCatch #8 {all -> 0x00d1, blocks: (B:73:0x00d6, B:75:0x00da, B:77:0x00e0, B:80:0x00e7, B:93:0x0103, B:63:0x00b2, B:65:0x00bb), top: B:153:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0115 A[LOOP:1: B:97:0x010f->B:99:0x0115, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.commonapp.search.compose.presearch.a aVar;
        List listA;
        Unit unit;
        g1 g1Var;
        Object obj2;
        int i2;
        List list;
        int i3;
        List list2;
        g1 g1Var2;
        Object obj3;
        Iterator it;
        Unit unit2;
        g1 g1Var3;
        Object obj4;
        Iterator it2;
        g1 g1Var4;
        Object obj5;
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f36447d;
        long j2 = this.f36451h;
        long j3 = this.f36450g;
        String str = "job";
        Ref$ObjectRef ref$ObjectRef = this.f36452i;
        int i5 = 1;
        g gVar = this.f36449f;
        try {
            try {
                try {
                    try {
                        if (i4 == 0) {
                            l.b(obj);
                            i4 = 0;
                            try {
                                in.swiggy.android.commonapp.search.compose.presearch.c cVar = this.f36448e;
                                this.f36445a = 0;
                                this.f36447d = 1;
                                objA = cVar.a(this);
                                if (objA == coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            } catch (CancellationException e2) {
                                e = e2;
                                i5 = 0;
                                try {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    listA = null;
                                    if (i5 == 0) {
                                        it = listA.iterator();
                                        while (it.hasNext()) {
                                            g.m((h0) it.next());
                                        }
                                    }
                                    g1Var2 = gVar.x;
                                    obj3 = ref$ObjectRef.f87429a;
                                    if (obj3 != null) {
                                        Intrinsics.l(str);
                                        throw null;
                                    }
                                    if (g1Var2 == ((g1) obj3)) {
                                        gVar.x = null;
                                    }
                                    throw th;
                                }
                            }
                        }
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                i3 = this.f36445a;
                                list2 = (List) this.f36446c;
                                List list3 = (List) this.b;
                                try {
                                    l.b(obj);
                                    listA = list3;
                                    str = "job";
                                    list = list2;
                                    i4 = i3;
                                    if (!gVar.s && gVar.f36468j == j3 && j2 == gVar.p) {
                                        g.c(gVar, list);
                                        try {
                                            gVar.o = true;
                                            g1Var4 = gVar.x;
                                            obj5 = ref$ObjectRef.f87429a;
                                            if (obj5 == null) {
                                                Intrinsics.l(str);
                                                throw null;
                                            }
                                            if (g1Var4 == ((g1) obj5)) {
                                                gVar.x = null;
                                            }
                                            return Unit.f87273a;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (i5 == 0 && listA != null) {
                                                it = listA.iterator();
                                                while (it.hasNext()) {
                                                    g.m((h0) it.next());
                                                }
                                            }
                                            g1Var2 = gVar.x;
                                            obj3 = ref$ObjectRef.f87429a;
                                            if (obj3 != null) {
                                                Intrinsics.l(str);
                                                throw null;
                                            }
                                            if (g1Var2 == ((g1) obj3)) {
                                                gVar.x = null;
                                            }
                                            throw th;
                                        }
                                    }
                                    unit2 = Unit.f87273a;
                                    if (i4 == 0 && listA != null) {
                                        it2 = listA.iterator();
                                        while (it2.hasNext()) {
                                            g.m((h0) it2.next());
                                        }
                                    }
                                    g1Var3 = gVar.x;
                                    obj4 = ref$ObjectRef.f87429a;
                                    if (obj4 == null) {
                                        Intrinsics.l(str);
                                        throw null;
                                    }
                                    if (g1Var3 == ((g1) obj4)) {
                                        gVar.x = null;
                                    }
                                    return unit2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    i5 = i3;
                                    listA = list3;
                                    str = "job";
                                    if (i5 == 0) {
                                        it = listA.iterator();
                                        while (it.hasNext()) {
                                            g.m((h0) it.next());
                                        }
                                    }
                                    g1Var2 = gVar.x;
                                    obj3 = ref$ObjectRef.f87429a;
                                    if (obj3 != null) {
                                        Intrinsics.l(str);
                                        throw null;
                                    }
                                    if (g1Var2 == ((g1) obj3)) {
                                        gVar.x = null;
                                    }
                                    throw th;
                                }
                            }
                            i4 = this.f36445a;
                            aVar = (in.swiggy.android.commonapp.search.compose.presearch.a) this.b;
                            l.b(obj);
                            if (gVar.s) {
                                str = "job";
                            } else {
                                str = "job";
                                try {
                                    if (gVar.f36468j == j3 && j2 == gVar.p) {
                                        try {
                                            if (aVar != null) {
                                                try {
                                                    if (gVar.f36465g || gVar.t == null) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = 2;
                                                    }
                                                    listA = aVar.a(i2);
                                                } catch (CancellationException e3) {
                                                    throw e3;
                                                } catch (Exception unused) {
                                                    listA = EmptyList.f87280a;
                                                }
                                            } else {
                                                listA = null;
                                            }
                                            if (listA == null) {
                                                listA = EmptyList.f87280a;
                                            }
                                            try {
                                                if (!listA.isEmpty()) {
                                                    this.b = listA;
                                                    this.f36446c = listA;
                                                    this.f36445a = i4;
                                                    this.f36447d = 3;
                                                    if (n.l(300L, this) != coroutineSingletons) {
                                                        i3 = i4;
                                                        list2 = listA;
                                                        list = list2;
                                                        i4 = i3;
                                                    }
                                                    return coroutineSingletons;
                                                }
                                                list = listA;
                                                if (!gVar.s) {
                                                    g.c(gVar, list);
                                                    gVar.o = true;
                                                    g1Var4 = gVar.x;
                                                    obj5 = ref$ObjectRef.f87429a;
                                                    if (obj5 == null) {
                                                        Intrinsics.l(str);
                                                        throw null;
                                                    }
                                                    if (g1Var4 == ((g1) obj5)) {
                                                        gVar.x = null;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                                unit2 = Unit.f87273a;
                                                if (i4 == 0) {
                                                    it2 = listA.iterator();
                                                    while (it2.hasNext()) {
                                                        g.m((h0) it2.next());
                                                    }
                                                }
                                                g1Var3 = gVar.x;
                                                obj4 = ref$ObjectRef.f87429a;
                                                if (obj4 == null) {
                                                    Intrinsics.l(str);
                                                    throw null;
                                                }
                                                if (g1Var3 == ((g1) obj4)) {
                                                    gVar.x = null;
                                                }
                                                return unit2;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                i5 = i4;
                                                if (i5 == 0) {
                                                    it = listA.iterator();
                                                    while (it.hasNext()) {
                                                        g.m((h0) it.next());
                                                    }
                                                }
                                                g1Var2 = gVar.x;
                                                obj3 = ref$ObjectRef.f87429a;
                                                if (obj3 != null) {
                                                    Intrinsics.l(str);
                                                    throw null;
                                                }
                                                if (g1Var2 == ((g1) obj3)) {
                                                    gVar.x = null;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            i5 = i4;
                                            listA = null;
                                            if (i5 == 0) {
                                                it = listA.iterator();
                                                while (it.hasNext()) {
                                                    g.m((h0) it.next());
                                                }
                                            }
                                            g1Var2 = gVar.x;
                                            obj3 = ref$ObjectRef.f87429a;
                                            if (obj3 != null) {
                                                Intrinsics.l(str);
                                                throw null;
                                            }
                                            if (g1Var2 == ((g1) obj3)) {
                                                gVar.x = null;
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    i5 = i4;
                                    listA = null;
                                    if (i5 == 0) {
                                        it = listA.iterator();
                                        while (it.hasNext()) {
                                            g.m((h0) it.next());
                                        }
                                    }
                                    g1Var2 = gVar.x;
                                    obj3 = ref$ObjectRef.f87429a;
                                    if (obj3 != null) {
                                        Intrinsics.l(str);
                                        throw null;
                                    }
                                    if (g1Var2 == ((g1) obj3)) {
                                        gVar.x = null;
                                    }
                                    throw th;
                                }
                            }
                            unit = Unit.f87273a;
                            g1Var = gVar.x;
                            obj2 = ref$ObjectRef.f87429a;
                            if (obj2 != null) {
                                Intrinsics.l(str);
                                throw null;
                            }
                            if (g1Var == ((g1) obj2)) {
                                gVar.x = null;
                            }
                            return unit;
                        }
                        i4 = this.f36445a;
                        l.b(obj);
                        objA = obj;
                        t tVar = gVar.r;
                        this.b = aVar;
                        this.f36445a = i4;
                        this.f36447d = 2;
                        Object objW = tVar.w(this);
                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objW != coroutineSingletons) {
                            if (gVar.s) {
                                str = "job";
                                if (gVar.f36468j == j3) {
                                    if (aVar != null) {
                                        if (gVar.f36465g) {
                                            i2 = 1;
                                        } else {
                                            i2 = 1;
                                        }
                                        listA = aVar.a(i2);
                                    } else {
                                        listA = null;
                                    }
                                    if (listA == null) {
                                        listA = EmptyList.f87280a;
                                    }
                                    if (!listA.isEmpty()) {
                                        this.b = listA;
                                        this.f36446c = listA;
                                        this.f36445a = i4;
                                        this.f36447d = 3;
                                        if (n.l(300L, this) != coroutineSingletons) {
                                            i3 = i4;
                                            list2 = listA;
                                            list = list2;
                                            i4 = i3;
                                        }
                                    } else {
                                        list = listA;
                                    }
                                    if (!gVar.s) {
                                        g.c(gVar, list);
                                        gVar.o = true;
                                        g1Var4 = gVar.x;
                                        obj5 = ref$ObjectRef.f87429a;
                                        if (obj5 == null) {
                                            Intrinsics.l(str);
                                            throw null;
                                        }
                                        if (g1Var4 == ((g1) obj5)) {
                                            gVar.x = null;
                                        }
                                        return Unit.f87273a;
                                    }
                                    unit2 = Unit.f87273a;
                                    if (i4 == 0) {
                                        it2 = listA.iterator();
                                        while (it2.hasNext()) {
                                            g.m((h0) it2.next());
                                        }
                                    }
                                    g1Var3 = gVar.x;
                                    obj4 = ref$ObjectRef.f87429a;
                                    if (obj4 == null) {
                                        Intrinsics.l(str);
                                        throw null;
                                    }
                                    if (g1Var3 == ((g1) obj4)) {
                                        gVar.x = null;
                                    }
                                    return unit2;
                                }
                            } else {
                                str = "job";
                            }
                            unit = Unit.f87273a;
                            g1Var = gVar.x;
                            obj2 = ref$ObjectRef.f87429a;
                            if (obj2 != null) {
                                Intrinsics.l(str);
                                throw null;
                            }
                            if (g1Var == ((g1) obj2)) {
                                gVar.x = null;
                            }
                            return unit;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th7) {
                        th = th7;
                        str = "job";
                        i5 = i4;
                        listA = null;
                        if (i5 == 0) {
                            it = listA.iterator();
                            while (it.hasNext()) {
                                g.m((h0) it.next());
                            }
                        }
                        g1Var2 = gVar.x;
                        obj3 = ref$ObjectRef.f87429a;
                        if (obj3 != null) {
                            Intrinsics.l(str);
                            throw null;
                        }
                        if (g1Var2 == ((g1) obj3)) {
                            gVar.x = null;
                        }
                        throw th;
                    }
                    aVar = (in.swiggy.android.commonapp.search.compose.presearch.a) objA;
                } catch (Exception unused2) {
                    aVar = null;
                }
            } catch (Throwable th8) {
                th = th8;
                i5 = i4;
                str = "job";
                listA = null;
                if (i5 == 0) {
                    it = listA.iterator();
                    while (it.hasNext()) {
                        g.m((h0) it.next());
                    }
                }
                g1Var2 = gVar.x;
                obj3 = ref$ObjectRef.f87429a;
                if (obj3 != null) {
                    Intrinsics.l(str);
                    throw null;
                }
                if (g1Var2 == ((g1) obj3)) {
                    gVar.x = null;
                }
                throw th;
            }
        } catch (CancellationException e4) {
            e = e4;
            i5 = i4;
        }
    }
}
