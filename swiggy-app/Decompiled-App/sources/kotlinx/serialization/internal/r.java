package kotlinx.serialization.internal;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements v1, i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f88567a = new s();
    public final kotlin.f b;

    public r(Function1 function1) {
        this.b = function1;
    }

    @Override // kotlinx.serialization.internal.i1
    public Object a(kotlin.reflect.c cVar, ArrayList arrayList) {
        Object failure;
        Object obj = this.f88567a.get(com.facebook.appevents.internal.e.u(cVar));
        obj.getClass();
        b1 b1Var = (b1) obj;
        Object h1Var = b1Var.f88510a.get();
        if (h1Var == null) {
            synchronized (b1Var) {
                h1Var = b1Var.f88510a.get();
                if (h1Var == null) {
                    h1Var = new h1();
                    b1Var.f88510a = new SoftReference(h1Var);
                }
            }
        }
        h1 h1Var2 = (h1) h1Var;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new p0((kotlin.reflect.l) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = h1Var2.f88529a;
        Object obj2 = concurrentHashMap.get(arrayList2);
        if (obj2 == null) {
            try {
                kotlin.k kVar = Result.b;
                failure = (KSerializer) ((Function2) this.b).invoke(cVar, arrayList);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Result result = new Result(failure);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, result);
            obj2 = objPutIfAbsent == null ? result : objPutIfAbsent;
        }
        return ((Result) obj2).f87264a;
    }

    @Override // kotlinx.serialization.internal.v1
    public KSerializer e(kotlin.reflect.c cVar) {
        Object obj = this.f88567a.get(com.facebook.appevents.internal.e.u(cVar));
        obj.getClass();
        b1 b1Var = (b1) obj;
        Object lVar = b1Var.f88510a.get();
        if (lVar == null) {
            synchronized (b1Var) {
                lVar = b1Var.f88510a.get();
                if (lVar == null) {
                    lVar = new l((KSerializer) ((Function1) this.b).invoke(cVar));
                    b1Var.f88510a = new SoftReference(lVar);
                }
            }
        }
        return ((l) lVar).f88541a;
    }

    public r(Function2 function2) {
        this.b = function2;
    }
}
