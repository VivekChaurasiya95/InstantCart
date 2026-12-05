package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.d0;
import coil.fetch.f;
import coil.fetch.l;
import coil.g;
import coil.memory.MemoryCache$Key;
import coil.request.k;
import coil.request.n;
import coil.size.Scale;
import com.google.android.gms.auth.api.signin.internal.h;
import defpackage.e;
import defpackage.w;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f13281a;
    public final io.ktor.client.plugins.api.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f13282c;

    public b(g gVar, io.ktor.client.plugins.api.c cVar) {
        this.f13281a = gVar;
        this.b = cVar;
        this.f13282c = new h(18, gVar, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:20:0x0090 A[LOOP:0: B:16:0x0072->B:20:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00c3 -> B:27:0x00c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(coil.intercept.b r18, coil.fetch.l r19, coil.b r20, coil.request.k r21, java.lang.Object r22, coil.request.n r23, coil.c r24, kotlin.coroutines.jvm.internal.ContinuationImpl r25) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.b.a(coil.intercept.b, coil.fetch.l, coil.b, coil.request.k, java.lang.Object, coil.request.n, coil.c, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:66:0x018c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0192  */
    /* JADX WARN: Code duplicated, block: B:71:0x0197  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x01da  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ad, code lost:
    
        if (r1 == r7) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(b bVar, k kVar, Object obj, n nVar, coil.c cVar, ContinuationImpl continuationImpl) throws Throwable {
        EngineInterceptor$execute$1 engineInterceptor$execute$1;
        l lVar;
        b bVar2;
        Object obj2;
        coil.c cVar2;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        k kVar2;
        Object obj3;
        k kVar3;
        Ref$ObjectRef ref$ObjectRef5;
        coil.c cVar3;
        b bVar3;
        Ref$ObjectRef ref$ObjectRef6;
        b bVar4;
        a aVar;
        coil.c cVar4;
        k kVar4;
        Object obj4;
        l lVar2;
        n nVar2;
        List list;
        Object obj5;
        Bitmap bitmap;
        if (continuationImpl instanceof EngineInterceptor$execute$1) {
            engineInterceptor$execute$1 = (EngineInterceptor$execute$1) continuationImpl;
            int i2 = engineInterceptor$execute$1.f13235k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$execute$1.f13235k = i2 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$execute$1 = new EngineInterceptor$execute$1(bVar, continuationImpl);
            }
        } else {
            engineInterceptor$execute$1 = new EngineInterceptor$execute$1(bVar, continuationImpl);
        }
        EngineInterceptor$execute$1 engineInterceptor$execute$2 = engineInterceptor$execute$1;
        Object objD = engineInterceptor$execute$2.f13233i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Ref$ObjectRef ref$ObjectRef7 = engineInterceptor$execute$2.f13235k;
        try {
            if (ref$ObjectRef7 == 0) {
                Ref$ObjectRef ref$ObjectRefZ = w.z(objD);
                ref$ObjectRefZ.f87429a = nVar;
                Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
                ref$ObjectRef8.f87429a = bVar.f13281a.f13214i;
                Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
                try {
                    io.ktor.client.plugins.api.c cVar5 = bVar.b;
                    if (d0.x(((n) ref$ObjectRefZ.f87429a).b) && !((in.swiggy.android.foodcartcommons.services.c) cVar5.f85984d).e()) {
                        n nVar3 = (n) ref$ObjectRefZ.f87429a;
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        ref$ObjectRefZ.f87429a = n.a(nVar3);
                    }
                    kVar.getClass();
                    coil.b bVar5 = (coil.b) ref$ObjectRef8.f87429a;
                    n nVar4 = (n) ref$ObjectRefZ.f87429a;
                    engineInterceptor$execute$2.f13226a = bVar;
                    engineInterceptor$execute$2.b = kVar;
                    engineInterceptor$execute$2.f13227c = obj;
                    engineInterceptor$execute$2.f13228d = cVar;
                    engineInterceptor$execute$2.f13229e = ref$ObjectRefZ;
                    engineInterceptor$execute$2.f13230f = ref$ObjectRef8;
                    engineInterceptor$execute$2.f13231g = ref$ObjectRef9;
                    engineInterceptor$execute$2.f13232h = ref$ObjectRef9;
                    engineInterceptor$execute$2.f13235k = 1;
                    Object objC = bVar.c(bVar5, kVar, obj, nVar4, cVar, engineInterceptor$execute$2);
                    if (objC != coroutineSingletons) {
                        bVar2 = bVar;
                        obj2 = obj;
                        cVar2 = cVar;
                        ref$ObjectRef = ref$ObjectRefZ;
                        ref$ObjectRef2 = ref$ObjectRef8;
                        ref$ObjectRef3 = ref$ObjectRef9;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        kVar2 = kVar;
                        obj3 = objC;
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    th = th;
                    ref$ObjectRef7 = ref$ObjectRef9;
                    Object obj6 = ref$ObjectRef7.f87429a;
                    lVar = obj6 instanceof l ? (l) obj6 : null;
                    if (lVar != null) {
                        coil.util.h.a(lVar.f13205a);
                    }
                    throw th;
                }
            }
            if (ref$ObjectRef7 == 1) {
                ref$ObjectRef3 = engineInterceptor$execute$2.f13232h;
                ref$ObjectRef4 = engineInterceptor$execute$2.f13231g;
                Ref$ObjectRef ref$ObjectRef10 = engineInterceptor$execute$2.f13230f;
                Ref$ObjectRef ref$ObjectRef11 = engineInterceptor$execute$2.f13229e;
                coil.c cVar6 = (coil.c) engineInterceptor$execute$2.f13228d;
                Object obj7 = engineInterceptor$execute$2.f13227c;
                kVar2 = engineInterceptor$execute$2.b;
                b bVar6 = engineInterceptor$execute$2.f13226a;
                kotlin.l.b(objD);
                ref$ObjectRef2 = ref$ObjectRef10;
                ref$ObjectRef = ref$ObjectRef11;
                cVar2 = cVar6;
                obj2 = obj7;
                bVar2 = bVar6;
                obj3 = objD;
            } else if (ref$ObjectRef7 == 2) {
                ref$ObjectRef4 = engineInterceptor$execute$2.f13229e;
                ref$ObjectRef6 = (Ref$ObjectRef) engineInterceptor$execute$2.f13228d;
                cVar3 = (coil.c) engineInterceptor$execute$2.f13227c;
                kVar3 = engineInterceptor$execute$2.b;
                bVar4 = engineInterceptor$execute$2.f13226a;
                kotlin.l.b(objD);
                obj5 = objD;
                ref$ObjectRef5 = ref$ObjectRef6;
                bVar3 = bVar4;
                aVar = (a) obj5;
                cVar4 = cVar3;
                kVar4 = kVar3;
                obj4 = ref$ObjectRef4.f87429a;
                if (obj4 instanceof l) {
                    lVar2 = (l) obj4;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    coil.util.h.a(lVar2.f13205a);
                }
                nVar2 = (n) ref$ObjectRef5.f87429a;
                engineInterceptor$execute$2.f13226a = null;
                engineInterceptor$execute$2.b = null;
                engineInterceptor$execute$2.f13227c = null;
                engineInterceptor$execute$2.f13228d = null;
                engineInterceptor$execute$2.f13229e = null;
                engineInterceptor$execute$2.f13230f = null;
                engineInterceptor$execute$2.f13231g = null;
                engineInterceptor$execute$2.f13232h = null;
                engineInterceptor$execute$2.f13235k = 3;
                bVar3.getClass();
                list = kVar4.f13358i;
                objD = aVar;
                if (!list.isEmpty()) {
                    if (aVar.f13278a instanceof BitmapDrawable) {
                        objD = kotlinx.coroutines.n.D(kVar4.w, new EngineInterceptor$transform$3(bVar3, aVar, nVar2, list, cVar4, kVar4, null), engineInterceptor$execute$2);
                    } else {
                        objD = aVar;
                        if (kVar4.f13362m) {
                            objD = kotlinx.coroutines.n.D(kVar4.w, new EngineInterceptor$transform$3(bVar3, aVar, nVar2, list, cVar4, kVar4, null), engineInterceptor$execute$2);
                        }
                    }
                }
            } else {
                if (ref$ObjectRef7 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objD);
            }
            a aVar2 = (a) objD;
            Drawable drawable = aVar2.f13278a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                return aVar2;
            }
            bitmap.prepareToDraw();
            return aVar2;
            ref$ObjectRef3.f87429a = obj3;
            Object obj8 = ref$ObjectRef4.f87429a;
            f fVar = (f) obj8;
            if (fVar instanceof l) {
                z zVar = kVar2.v;
                Ref$ObjectRef ref$ObjectRef12 = ref$ObjectRef4;
                k kVar5 = kVar2;
                try {
                    EngineInterceptor$execute$executeResult$1 engineInterceptor$execute$executeResult$1 = new EngineInterceptor$execute$executeResult$1(bVar2, ref$ObjectRef12, ref$ObjectRef2, kVar5, obj2, ref$ObjectRef, cVar2, null);
                    kVar3 = kVar5;
                    Ref$ObjectRef ref$ObjectRef13 = ref$ObjectRef;
                    cVar3 = cVar2;
                    engineInterceptor$execute$2.f13226a = bVar2;
                    engineInterceptor$execute$2.b = kVar3;
                    engineInterceptor$execute$2.f13227c = cVar3;
                    engineInterceptor$execute$2.f13228d = ref$ObjectRef13;
                    engineInterceptor$execute$2.f13229e = ref$ObjectRef4;
                    engineInterceptor$execute$2.f13230f = null;
                    engineInterceptor$execute$2.f13231g = null;
                    engineInterceptor$execute$2.f13232h = null;
                    engineInterceptor$execute$2.f13235k = 2;
                    Object objD2 = kotlinx.coroutines.n.D(zVar, engineInterceptor$execute$executeResult$1, engineInterceptor$execute$2);
                    if (objD2 != coroutineSingletons) {
                        ref$ObjectRef6 = ref$ObjectRef13;
                        bVar4 = bVar2;
                        obj5 = objD2;
                        ref$ObjectRef5 = ref$ObjectRef6;
                        bVar3 = bVar4;
                        aVar = (a) obj5;
                        cVar4 = cVar3;
                        kVar4 = kVar3;
                        obj4 = ref$ObjectRef4.f87429a;
                        if (obj4 instanceof l) {
                            lVar2 = (l) obj4;
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            coil.util.h.a(lVar2.f13205a);
                        }
                        nVar2 = (n) ref$ObjectRef5.f87429a;
                        engineInterceptor$execute$2.f13226a = null;
                        engineInterceptor$execute$2.b = null;
                        engineInterceptor$execute$2.f13227c = null;
                        engineInterceptor$execute$2.f13228d = null;
                        engineInterceptor$execute$2.f13229e = null;
                        engineInterceptor$execute$2.f13230f = null;
                        engineInterceptor$execute$2.f13231g = null;
                        engineInterceptor$execute$2.f13232h = null;
                        engineInterceptor$execute$2.f13235k = 3;
                        bVar3.getClass();
                        list = kVar4.f13358i;
                        objD = aVar;
                        if (!list.isEmpty()) {
                            if (aVar.f13278a instanceof BitmapDrawable) {
                                objD = aVar;
                                if (kVar4.f13362m) {
                                    objD = kotlinx.coroutines.n.D(kVar4.w, new EngineInterceptor$transform$3(bVar3, aVar, nVar2, list, cVar4, kVar4, null), engineInterceptor$execute$2);
                                }
                            } else {
                                objD = kotlinx.coroutines.n.D(kVar4.w, new EngineInterceptor$transform$3(bVar3, aVar, nVar2, list, cVar4, kVar4, null), engineInterceptor$execute$2);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ref$ObjectRef7 = ref$ObjectRef12;
                    Object obj9 = ref$ObjectRef7.f87429a;
                    if (obj9 instanceof l) {
                    }
                    if (lVar != null) {
                        coil.util.h.a(lVar.f13205a);
                    }
                    throw th;
                }
            } else {
                kVar3 = kVar2;
                ref$ObjectRef5 = ref$ObjectRef;
                cVar3 = cVar2;
                if (!(fVar instanceof coil.fetch.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar3 = bVar2;
                aVar = new a(((coil.fetch.e) obj8).f13196a, ((coil.fetch.e) obj8).b, ((coil.fetch.e) obj8).f13197c, null);
                cVar4 = cVar3;
                kVar4 = kVar3;
                obj4 = ref$ObjectRef4.f87429a;
                if (obj4 instanceof l) {
                    lVar2 = (l) obj4;
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    coil.util.h.a(lVar2.f13205a);
                }
                nVar2 = (n) ref$ObjectRef5.f87429a;
                engineInterceptor$execute$2.f13226a = null;
                engineInterceptor$execute$2.b = null;
                engineInterceptor$execute$2.f13227c = null;
                engineInterceptor$execute$2.f13228d = null;
                engineInterceptor$execute$2.f13229e = null;
                engineInterceptor$execute$2.f13230f = null;
                engineInterceptor$execute$2.f13231g = null;
                engineInterceptor$execute$2.f13232h = null;
                engineInterceptor$execute$2.f13235k = 3;
                bVar3.getClass();
                list = kVar4.f13358i;
                objD = aVar;
                if (!list.isEmpty()) {
                    if (aVar.f13278a instanceof BitmapDrawable) {
                        objD = aVar;
                        if (kVar4.f13362m) {
                            objD = kotlinx.coroutines.n.D(kVar4.w, new EngineInterceptor$transform$3(bVar3, aVar, nVar2, list, cVar4, kVar4, null), engineInterceptor$execute$2);
                        }
                    } else {
                        objD = kotlinx.coroutines.n.D(kVar4.w, new EngineInterceptor$transform$3(bVar3, aVar, nVar2, list, cVar4, kVar4, null), engineInterceptor$execute$2);
                    }
                }
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00de  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0097 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00cf -> B:29:0x00d5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(coil.b r19, coil.request.k r20, java.lang.Object r21, coil.request.n r22, coil.c r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.b.c(coil.b, coil.request.k, java.lang.Object, coil.request.n, coil.c, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(c cVar, ContinuationImpl continuationImpl) throws Throwable {
        EngineInterceptor$intercept$1 engineInterceptor$intercept$1;
        Object objA;
        b bVar = this;
        c cVar2 = cVar;
        h hVar = bVar.f13282c;
        if (continuationImpl instanceof EngineInterceptor$intercept$1) {
            engineInterceptor$intercept$1 = (EngineInterceptor$intercept$1) continuationImpl;
            int i2 = engineInterceptor$intercept$1.f13255e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                engineInterceptor$intercept$1.f13255e = i2 - Integer.MIN_VALUE;
            } else {
                engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(bVar, continuationImpl);
            }
        } else {
            engineInterceptor$intercept$1 = new EngineInterceptor$intercept$1(bVar, continuationImpl);
        }
        EngineInterceptor$intercept$1 engineInterceptor$intercept$2 = engineInterceptor$intercept$1;
        Object obj = engineInterceptor$intercept$2.f13253c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = engineInterceptor$intercept$2.f13255e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            try {
                k kVar = cVar2.f13285d;
                Object obj2 = kVar.b;
                coil.size.f fVar = cVar2.f13286e;
                Bitmap.Config[] configArr = coil.util.h.f13422a;
                coil.c cVar3 = cVar2.f13287f;
                n nVarA0 = bVar.b.a0(kVar, fVar);
                Scale scale = nVarA0.f13366d;
                List list = bVar.f13281a.f13214i.b;
                int size = list.size();
                int i4 = 0;
                while (i4 < size) {
                    int i5 = i4 + 1;
                    Pair pair = (Pair) list.get(i4);
                    coil.map.a aVar = (coil.map.a) pair.f87263a;
                    if (((Class) pair.b).isAssignableFrom(obj2.getClass()) && (objA = aVar.a(obj2, nVarA0)) != null) {
                        obj2 = objA;
                    }
                    i4 = i5;
                }
                MemoryCache$Key memoryCache$KeyU = hVar.U(kVar, obj2, nVarA0, cVar3);
                coil.memory.a aVarJ = memoryCache$KeyU == null ? null : hVar.J(kVar, memoryCache$KeyU, fVar, scale);
                if (aVarJ != null) {
                    return h.W(cVar2, kVar, memoryCache$KeyU, aVarJ);
                }
                z zVar = kVar.u;
                EngineInterceptor$intercept$2 engineInterceptor$intercept$3 = new EngineInterceptor$intercept$2(bVar, kVar, obj2, nVarA0, cVar3, memoryCache$KeyU, cVar2, null);
                engineInterceptor$intercept$2.f13252a = bVar;
                engineInterceptor$intercept$2.b = cVar2;
                engineInterceptor$intercept$2.f13255e = 1;
                Object objD = kotlinx.coroutines.n.D(zVar, engineInterceptor$intercept$3, engineInterceptor$intercept$2);
                return objD == coroutineSingletons ? coroutineSingletons : objD;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c cVar4 = engineInterceptor$intercept$2.b;
            b bVar2 = engineInterceptor$intercept$2.f13252a;
            try {
                kotlin.l.b(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                cVar2 = cVar4;
                bVar = bVar2;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        io.ktor.client.plugins.api.c cVar5 = bVar.b;
        return io.ktor.client.plugins.api.c.K(cVar2.f13285d, th);
    }
}
