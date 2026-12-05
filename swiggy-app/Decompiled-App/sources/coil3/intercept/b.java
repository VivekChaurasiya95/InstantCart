package coil3.intercept;

import android.graphics.Bitmap;
import coil3.decode.DataSource;
import coil3.decode.n;
import coil3.fetch.g;
import coil3.fetch.k;
import coil3.j;
import coil3.o;
import coil3.request.f;
import coil3.request.l;
import coil3.size.Scale;
import coil3.t;
import com.google.android.gms.auth.api.signin.internal.h;
import defpackage.e;
import defpackage.w;
import in.swiggy.android.mndutils.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f13666a;
    public final androidx.browser.customtabs.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f13667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f13668d;

    public b(o oVar, androidx.browser.customtabs.d dVar, m mVar) {
        this.f13666a = oVar;
        this.b = dVar;
        this.f13667c = mVar;
        this.f13668d = new h(19, oVar, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x0072 A[LOOP:0: B:16:0x0052->B:20:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009f -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(coil3.intercept.b r6, coil3.fetch.k r7, coil3.d r8, coil3.request.f r9, java.lang.Object r10, coil3.request.l r11, coil3.f r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.b.a(coil3.intercept.b, coil3.fetch.k, coil3.d, coil3.request.f, java.lang.Object, coil3.request.l, coil3.f, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0228  */
    /* JADX WARN: Code duplicated, block: B:103:0x022c  */
    /* JADX WARN: Code duplicated, block: B:54:0x017f A[Catch: all -> 0x01af, TRY_LEAVE, TryCatch #10 {all -> 0x01af, blocks: (B:52:0x0174, B:54:0x017f), top: B:124:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b3 A[Catch: all -> 0x01ac, TryCatch #6 {all -> 0x01ac, blocks: (B:60:0x01a6, B:56:0x0188, B:66:0x01b3, B:68:0x01b8), top: B:119:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8 A[Catch: all -> 0x01ac, TRY_LEAVE, TryCatch #6 {all -> 0x01ac, blocks: (B:60:0x01a6, B:56:0x0188, B:66:0x01b3, B:68:0x01b8), top: B:119:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0214  */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01fd, code lost:
    
        if (r1 == r9) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [coil3.fetch.k] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r23v0, types: [coil3.intercept.b] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v17, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(b bVar, f fVar, Object obj, l lVar, coil3.f fVar2, ContinuationImpl continuationImpl) throws Throwable {
        EngineInterceptor$execute$1 engineInterceptor$execute$1;
        ?? r2;
        Ref$ObjectRef ref$ObjectRef;
        Object obj2;
        ?? r12;
        n nVar;
        f fVar3;
        Object obj3;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        coil3.f fVar4;
        Object obj4;
        g gVar;
        a aVar;
        Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        coil3.f fVar5;
        ?? r3;
        Object obj5;
        k kVar;
        n nVar2;
        ?? r4;
        f fVar6 = fVar;
        if (continuationImpl instanceof EngineInterceptor$execute$1) {
            engineInterceptor$execute$1 = (EngineInterceptor$execute$1) continuationImpl;
            int i2 = engineInterceptor$execute$1.f13626j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$execute$1.f13626j = i2 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$execute$1 = new EngineInterceptor$execute$1(bVar, continuationImpl);
            }
        } else {
            engineInterceptor$execute$1 = new EngineInterceptor$execute$1(bVar, continuationImpl);
        }
        EngineInterceptor$execute$1 engineInterceptor$execute$2 = engineInterceptor$execute$1;
        Object objC = engineInterceptor$execute$2.f13624h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = engineInterceptor$execute$2.f13626j;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        r2 = engineInterceptor$execute$2.f13622f;
                        ref$ObjectRef6 = engineInterceptor$execute$2.f13620d;
                        fVar5 = engineInterceptor$execute$2.f13619c;
                        fVar3 = engineInterceptor$execute$2.f13618a;
                        try {
                            kotlin.l.b(objC);
                            engineInterceptor$execute$2 = engineInterceptor$execute$2;
                            r4 = r2;
                            aVar = (a) objC;
                            ref$ObjectRef2 = ref$ObjectRef6;
                            fVar4 = fVar5;
                            r3 = r4;
                            obj5 = r3.f87429a;
                            if (obj5 instanceof k) {
                                kVar = (k) obj5;
                            } else {
                                kVar = null;
                            }
                            if (kVar != null && (nVar2 = kVar.f13604a) != null) {
                                try {
                                    androidx.compose.ui.unit.a.t(nVar2);
                                } catch (RuntimeException e2) {
                                    throw e2;
                                } catch (Exception unused) {
                                }
                            }
                            l lVar2 = (l) ref$ObjectRef2.f87429a;
                            engineInterceptor$execute$2.f13618a = null;
                            engineInterceptor$execute$2.b = null;
                            engineInterceptor$execute$2.f13619c = null;
                            engineInterceptor$execute$2.f13620d = null;
                            engineInterceptor$execute$2.f13621e = null;
                            engineInterceptor$execute$2.f13622f = null;
                            engineInterceptor$execute$2.f13623g = null;
                            engineInterceptor$execute$2.f13626j = 3;
                            objC = c.a(aVar, fVar3, lVar2, fVar4, engineInterceptor$execute$2);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } else {
                        if (i3 != 3) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(objC);
                    }
                    a aVar2 = (a) objC;
                    j jVar = aVar2.f13663a;
                    Bitmap.Config[] configArr = coil3.util.l.f13891a;
                    if (jVar instanceof coil3.a) {
                        ((coil3.a) jVar).f13451a.prepareToDraw();
                    }
                    return aVar2;
                }
                ref$ObjectRef3 = engineInterceptor$execute$2.f13623g;
                ref$ObjectRef4 = engineInterceptor$execute$2.f13622f;
                Ref$ObjectRef ref$ObjectRef7 = engineInterceptor$execute$2.f13621e;
                Ref$ObjectRef ref$ObjectRef8 = engineInterceptor$execute$2.f13620d;
                fVar4 = engineInterceptor$execute$2.f13619c;
                Object obj6 = engineInterceptor$execute$2.b;
                f fVar7 = engineInterceptor$execute$2.f13618a;
                try {
                    kotlin.l.b(objC);
                    ref$ObjectRef2 = ref$ObjectRef8;
                    obj3 = obj6;
                    ref$ObjectRef = ref$ObjectRef7;
                    fVar3 = fVar7;
                    try {
                        ref$ObjectRef3.f87429a = objC;
                        obj4 = ref$ObjectRef4.f87429a;
                        gVar = (g) obj4;
                        if (gVar instanceof k) {
                            CoroutineContext coroutineContext = fVar3.f13814i;
                            ref$ObjectRef5 = ref$ObjectRef4;
                            EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$1 = new EngineInterceptor$execute$executeResult$1(bVar, ref$ObjectRef5, ref$ObjectRef, fVar3, obj3, ref$ObjectRef2, fVar4, null);
                            engineInterceptor$execute$2.f13618a = fVar3;
                            engineInterceptor$execute$2.b = null;
                            engineInterceptor$execute$2.f13619c = fVar4;
                            engineInterceptor$execute$2.f13620d = ref$ObjectRef2;
                            engineInterceptor$execute$2.f13621e = null;
                            engineInterceptor$execute$2.f13622f = ref$ObjectRef5;
                            engineInterceptor$execute$2.f13623g = null;
                            engineInterceptor$execute$2.f13626j = 2;
                            objC = kotlinx.coroutines.n.D(coroutineContext, engineInterceptor$execute$executeResult$1, engineInterceptor$execute$2);
                            if (objC == coroutineSingletons) {
                                ref$ObjectRef6 = ref$ObjectRef2;
                                fVar5 = fVar4;
                                r4 = ref$ObjectRef5;
                                aVar = (a) objC;
                                ref$ObjectRef2 = ref$ObjectRef6;
                                fVar4 = fVar5;
                                r3 = r4;
                                obj5 = r3.f87429a;
                                if (obj5 instanceof k) {
                                    kVar = (k) obj5;
                                } else {
                                    kVar = null;
                                }
                                if (kVar != null) {
                                    androidx.compose.ui.unit.a.t(nVar2);
                                }
                                l lVar3 = (l) ref$ObjectRef2.f87429a;
                                engineInterceptor$execute$2.f13618a = null;
                                engineInterceptor$execute$2.b = null;
                                engineInterceptor$execute$2.f13619c = null;
                                engineInterceptor$execute$2.f13620d = null;
                                engineInterceptor$execute$2.f13621e = null;
                                engineInterceptor$execute$2.f13622f = null;
                                engineInterceptor$execute$2.f13623g = null;
                                engineInterceptor$execute$2.f13626j = 3;
                                objC = c.a(aVar, fVar3, lVar3, fVar4, engineInterceptor$execute$2);
                            }
                        } else {
                            r2 = ref$ObjectRef4;
                            try {
                                if (gVar instanceof coil3.fetch.j) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                aVar = new a(((coil3.fetch.j) obj4).f13602a, ((coil3.fetch.j) obj4).b, ((coil3.fetch.j) obj4).f13603c, null);
                                r3 = r2;
                                obj5 = r3.f87429a;
                                if (obj5 instanceof k) {
                                    kVar = (k) obj5;
                                } else {
                                    kVar = null;
                                }
                                if (kVar != null) {
                                    androidx.compose.ui.unit.a.t(nVar2);
                                }
                                l lVar4 = (l) ref$ObjectRef2.f87429a;
                                engineInterceptor$execute$2.f13618a = null;
                                engineInterceptor$execute$2.b = null;
                                engineInterceptor$execute$2.f13619c = null;
                                engineInterceptor$execute$2.f13620d = null;
                                engineInterceptor$execute$2.f13621e = null;
                                engineInterceptor$execute$2.f13622f = null;
                                engineInterceptor$execute$2.f13623g = null;
                                engineInterceptor$execute$2.f13626j = 3;
                                objC = c.a(aVar, fVar3, lVar4, fVar4, engineInterceptor$execute$2);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        return coroutineSingletons;
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = ref$ObjectRef4;
                        ref$ObjectRef = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r2 = ref$ObjectRef4;
                    ref$ObjectRef = null;
                }
                ref$ObjectRef = null;
                obj2 = r2.f87429a;
                if (obj2 instanceof k) {
                    r12 = (k) obj2;
                } else {
                    r12 = ref$ObjectRef;
                }
                if (r12 != 0 && (nVar = r12.f13604a) != null) {
                    try {
                        androidx.compose.ui.unit.a.t(nVar);
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            Ref$ObjectRef ref$ObjectRefZ = w.z(objC);
            ref$ObjectRefZ.f87429a = lVar;
            ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = bVar.f13666a.f13768c;
            Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
            try {
                ref$ObjectRefZ.f87429a = bVar.f13667c.w((l) ref$ObjectRefZ.f87429a);
                fVar6.getClass();
                coil3.decode.h hVar = fVar6.f13811f;
                if (hVar != null) {
                    try {
                        coil3.d dVar = (coil3.d) ref$ObjectRef.f87429a;
                        dVar.getClass();
                        ArrayList arrayListG0 = CollectionsKt.G0(dVar.f13521a);
                        ArrayList arrayListG1 = CollectionsKt.G0(dVar.b);
                        ArrayList arrayListG2 = CollectionsKt.G0(dVar.f13522c);
                        List list = (List) dVar.f13525f.getF87262a();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new androidx.activity.e((Pair) it.next(), 25));
                        }
                        List list2 = (List) dVar.f13526g.getF87262a();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new coil3.c((coil3.decode.h) it2.next(), 0));
                        }
                        if (hVar != null) {
                            arrayList2.add(0, new coil3.c(hVar, 2));
                        }
                        ref$ObjectRef.f87429a = new coil3.d(in.swiggy.android.orderdetails.utils.b.j0(arrayListG0), in.swiggy.android.orderdetails.utils.b.j0(arrayListG1), in.swiggy.android.orderdetails.utils.b.j0(arrayListG2), in.swiggy.android.orderdetails.utils.b.j0(arrayList), in.swiggy.android.orderdetails.utils.b.j0(arrayList2));
                    } catch (Throwable th5) {
                        th = th5;
                        r2 = ref$ObjectRef9;
                        ref$ObjectRef = null;
                        obj2 = r2.f87429a;
                        if (obj2 instanceof k) {
                            r12 = (k) obj2;
                        } else {
                            r12 = ref$ObjectRef;
                        }
                        if (r12 != 0) {
                            androidx.compose.ui.unit.a.t(nVar);
                        }
                        throw th;
                    }
                }
                try {
                    coil3.d dVar2 = (coil3.d) ref$ObjectRef.f87429a;
                    l lVar5 = (l) ref$ObjectRefZ.f87429a;
                    engineInterceptor$execute$2.f13618a = fVar6;
                    engineInterceptor$execute$2.b = obj;
                    engineInterceptor$execute$2.f13619c = fVar2;
                    engineInterceptor$execute$2.f13620d = ref$ObjectRefZ;
                    engineInterceptor$execute$2.f13621e = ref$ObjectRef;
                    engineInterceptor$execute$2.f13622f = ref$ObjectRef9;
                    engineInterceptor$execute$2.f13623g = ref$ObjectRef9;
                    engineInterceptor$execute$2.f13626j = 1;
                    objC = bVar.c(dVar2, fVar6, obj, lVar5, fVar2, engineInterceptor$execute$2);
                    if (objC != coroutineSingletons) {
                        fVar3 = fVar;
                        obj3 = obj;
                        ref$ObjectRef2 = ref$ObjectRefZ;
                        ref$ObjectRef3 = ref$ObjectRef9;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        fVar4 = fVar2;
                        ref$ObjectRef3.f87429a = objC;
                        obj4 = ref$ObjectRef4.f87429a;
                        gVar = (g) obj4;
                        if (gVar instanceof k) {
                            CoroutineContext coroutineContext2 = fVar3.f13814i;
                            ref$ObjectRef5 = ref$ObjectRef4;
                            EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$2 = new EngineInterceptor$execute$executeResult$1(bVar, ref$ObjectRef5, ref$ObjectRef, fVar3, obj3, ref$ObjectRef2, fVar4, null);
                            engineInterceptor$execute$2.f13618a = fVar3;
                            engineInterceptor$execute$2.b = null;
                            engineInterceptor$execute$2.f13619c = fVar4;
                            engineInterceptor$execute$2.f13620d = ref$ObjectRef2;
                            engineInterceptor$execute$2.f13621e = null;
                            engineInterceptor$execute$2.f13622f = ref$ObjectRef5;
                            engineInterceptor$execute$2.f13623g = null;
                            engineInterceptor$execute$2.f13626j = 2;
                            objC = kotlinx.coroutines.n.D(coroutineContext2, engineInterceptor$execute$executeResult$2, engineInterceptor$execute$2);
                            if (objC == coroutineSingletons) {
                                ref$ObjectRef6 = ref$ObjectRef2;
                                fVar5 = fVar4;
                                r4 = ref$ObjectRef5;
                                aVar = (a) objC;
                                ref$ObjectRef2 = ref$ObjectRef6;
                                fVar4 = fVar5;
                                r3 = r4;
                                obj5 = r3.f87429a;
                                if (obj5 instanceof k) {
                                    kVar = (k) obj5;
                                } else {
                                    kVar = null;
                                }
                                if (kVar != null) {
                                    androidx.compose.ui.unit.a.t(nVar2);
                                }
                                l lVar6 = (l) ref$ObjectRef2.f87429a;
                                engineInterceptor$execute$2.f13618a = null;
                                engineInterceptor$execute$2.b = null;
                                engineInterceptor$execute$2.f13619c = null;
                                engineInterceptor$execute$2.f13620d = null;
                                engineInterceptor$execute$2.f13621e = null;
                                engineInterceptor$execute$2.f13622f = null;
                                engineInterceptor$execute$2.f13623g = null;
                                engineInterceptor$execute$2.f13626j = 3;
                                objC = c.a(aVar, fVar3, lVar6, fVar4, engineInterceptor$execute$2);
                            }
                        } else {
                            r2 = ref$ObjectRef4;
                            if (gVar instanceof coil3.fetch.j) {
                                throw new NoWhenBranchMatchedException();
                            }
                            aVar = new a(((coil3.fetch.j) obj4).f13602a, ((coil3.fetch.j) obj4).b, ((coil3.fetch.j) obj4).f13603c, null);
                            r3 = r2;
                            obj5 = r3.f87429a;
                            if (obj5 instanceof k) {
                                kVar = (k) obj5;
                            } else {
                                kVar = null;
                            }
                            if (kVar != null) {
                                androidx.compose.ui.unit.a.t(nVar2);
                            }
                            l lVar7 = (l) ref$ObjectRef2.f87429a;
                            engineInterceptor$execute$2.f13618a = null;
                            engineInterceptor$execute$2.b = null;
                            engineInterceptor$execute$2.f13619c = null;
                            engineInterceptor$execute$2.f13620d = null;
                            engineInterceptor$execute$2.f13621e = null;
                            engineInterceptor$execute$2.f13622f = null;
                            engineInterceptor$execute$2.f13623g = null;
                            engineInterceptor$execute$2.f13626j = 3;
                            objC = c.a(aVar, fVar3, lVar7, fVar4, engineInterceptor$execute$2);
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th6) {
                    th = th6;
                    ref$ObjectRef = null;
                    r2 = ref$ObjectRef9;
                }
            } catch (Throwable th7) {
                th = th7;
                ref$ObjectRef = null;
            }
        } catch (Throwable th8) {
            th = th8;
            r2 = fVar6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b1 -> B:28:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(coil3.d r9, coil3.request.f r10, java.lang.Object r11, coil3.request.l r12, coil3.f r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.b.c(coil3.d, coil3.request.f, java.lang.Object, coil3.request.l, coil3.f, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(d dVar, ContinuationImpl continuationImpl) throws Throwable {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        d dVar2 = dVar;
        h hVar = this.f13668d;
        if (continuationImpl instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuationImpl;
            int i2 = engineInterceptor$intercept$1.f13644d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.f13644d = i2 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuationImpl);
            }
        } else {
            engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(this, continuationImpl);
        }
        EngineInterceptor$intercept$1 engineInterceptor$intercept$2 = engineInterceptor$intercept$1;
        Object obj = engineInterceptor$intercept$2.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = engineInterceptor$intercept$2.f13644d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            try {
                f fVar = dVar2.f13671d;
                Object obj2 = fVar.b;
                coil3.size.f fVar2 = dVar2.f13672e;
                coil3.f fVar3 = dVar2.f13673f;
                l lVarQ = this.f13667c.q(fVar, fVar2);
                Scale scale = lVarQ.f13831c;
                List list = this.f13666a.f13768c.b;
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Pair pair = (Pair) list.get(i4);
                    coil3.map.a aVar = (coil3.map.a) pair.f87263a;
                    if (((kotlin.jvm.internal.f) ((kotlin.reflect.c) pair.b)).g(obj2)) {
                        aVar.getClass();
                        t tVarA = aVar.a(obj2, lVarQ);
                        if (tVarA != null) {
                            obj2 = tVarA;
                        }
                    }
                }
                coil3.memory.a aVarV = hVar.V(fVar, obj2, lVarQ, fVar3);
                coil3.memory.b bVarK = aVarV != null ? hVar.K(fVar, aVarV, fVar2, scale) : null;
                if (bVarK == null) {
                    CoroutineContext coroutineContext = fVar.f13813h;
                    EngineInterceptor$intercept$2 engineInterceptor$intercept$3 = new EngineInterceptor$intercept$2(this, fVar, obj2, lVarQ, fVar3, aVarV, dVar2, null);
                    engineInterceptor$intercept$2.f13642a = dVar2;
                    engineInterceptor$intercept$2.f13644d = 1;
                    Object objD = kotlinx.coroutines.n.D(coroutineContext, engineInterceptor$intercept$3, engineInterceptor$intercept$2);
                    return objD == coroutineSingletons ? coroutineSingletons : objD;
                }
                Map map = bVarK.b;
                j jVar = bVarK.f13683a;
                DataSource dataSource = DataSource.MEMORY_CACHE;
                Object obj3 = map.get("coil#disk_cache_key");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get("coil#is_sampled");
                Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                return new coil3.request.n(jVar, fVar, dataSource, aVarV, str, bool != null ? bool.booleanValue() : false, dVar2.f13674g);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d dVar3 = engineInterceptor$intercept$2.f13642a;
            try {
                kotlin.l.b(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                dVar2 = dVar3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return in.swiggy.android.restaurantlistingpage.repeatitems.e.c(dVar2.f13671d, th);
    }
}
