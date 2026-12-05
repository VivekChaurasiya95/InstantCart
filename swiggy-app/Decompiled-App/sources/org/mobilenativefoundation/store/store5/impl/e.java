package org.mobilenativefoundation.store.store5.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f90605a;
    public final kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f90606c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f90607d = kotlinx.coroutines.sync.d.a();

    public e(Function2 function2, kotlin.jvm.functions.c cVar) {
        this.f90605a = function2;
        this.b = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, ContinuationImpl continuationImpl) throws Throwable {
        RefCountedResource$acquire$1 refCountedResource$acquire$1;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Object dVar;
        Object obj2;
        Map map;
        if (continuationImpl instanceof RefCountedResource$acquire$1) {
            refCountedResource$acquire$1 = (RefCountedResource$acquire$1) continuationImpl;
            int i2 = refCountedResource$acquire$1.f90577f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                refCountedResource$acquire$1.f90577f = i2 - Integer.MIN_VALUE;
            } else {
                refCountedResource$acquire$1 = new RefCountedResource$acquire$1(this, continuationImpl);
            }
        } else {
            refCountedResource$acquire$1 = new RefCountedResource$acquire$1(this, continuationImpl);
        }
        Object obj3 = refCountedResource$acquire$1.f90575d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = refCountedResource$acquire$1.f90577f;
        try {
            if (i3 == 0) {
                l.b(obj3);
                refCountedResource$acquire$1.f90573a = this;
                refCountedResource$acquire$1.b = obj;
                aVar = this.f90607d;
                refCountedResource$acquire$1.f90574c = aVar;
                refCountedResource$acquire$1.f90577f = 1;
                if (aVar.a(refCountedResource$acquire$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                map = (Map) refCountedResource$acquire$1.f90574c;
                aVar2 = (kotlinx.coroutines.sync.a) refCountedResource$acquire$1.b;
                obj2 = refCountedResource$acquire$1.f90573a;
                try {
                    l.b(obj3);
                    dVar = new d(obj3);
                    map.put(obj2, dVar);
                    ((d) dVar).b++;
                    Object obj4 = ((d) dVar).f90604a;
                    aVar2.e(null);
                    return obj4;
                } catch (Throwable th) {
                    th = th;
                    aVar2.e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) refCountedResource$acquire$1.f90574c;
            obj = refCountedResource$acquire$1.b;
            e eVar = (e) refCountedResource$acquire$1.f90573a;
            l.b(obj3);
            aVar = aVar3;
            this = eVar;
            LinkedHashMap linkedHashMap = this.f90606c;
            dVar = linkedHashMap.get(obj);
            if (dVar == null) {
                Function2 function2 = this.f90605a;
                refCountedResource$acquire$1.f90573a = obj;
                refCountedResource$acquire$1.b = aVar;
                refCountedResource$acquire$1.f90574c = linkedHashMap;
                refCountedResource$acquire$1.f90577f = 2;
                Object objInvoke = function2.invoke(obj, refCountedResource$acquire$1);
                if (objInvoke != coroutineSingletons) {
                    obj2 = obj;
                    aVar2 = aVar;
                    obj3 = objInvoke;
                    map = linkedHashMap;
                    dVar = new d(obj3);
                    map.put(obj2, dVar);
                }
                return coroutineSingletons;
            }
            aVar2 = aVar;
            ((d) dVar).b++;
            Object obj5 = ((d) dVar).f90604a;
            aVar2.e(null);
            return obj5;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            aVar2.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        if (r8.invoke(r9, r10, r1) == r2) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, Object obj2, ContinuationImpl continuationImpl) throws Throwable {
        RefCountedResource$release$1 refCountedResource$release$1;
        kotlinx.coroutines.sync.c cVar;
        kotlinx.coroutines.sync.a aVar;
        if (continuationImpl instanceof RefCountedResource$release$1) {
            refCountedResource$release$1 = (RefCountedResource$release$1) continuationImpl;
            int i2 = refCountedResource$release$1.f90583g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                refCountedResource$release$1.f90583g = i2 - Integer.MIN_VALUE;
            } else {
                refCountedResource$release$1 = new RefCountedResource$release$1(this, continuationImpl);
            }
        } else {
            refCountedResource$release$1 = new RefCountedResource$release$1(this, continuationImpl);
        }
        Object obj3 = refCountedResource$release$1.f90581e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = refCountedResource$release$1.f90583g;
        try {
            if (i3 == 0) {
                l.b(obj3);
                refCountedResource$release$1.f90578a = this;
                refCountedResource$release$1.b = obj;
                refCountedResource$release$1.f90579c = obj2;
                cVar = this.f90607d;
                refCountedResource$release$1.f90580d = cVar;
                refCountedResource$release$1.f90583g = 1;
                if (cVar.a(refCountedResource$release$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar = (kotlinx.coroutines.sync.a) refCountedResource$release$1.f90578a;
                try {
                    l.b(obj3);
                    Unit unit = Unit.f87273a;
                    aVar.e(null);
                    return unit;
                } catch (Throwable th) {
                    th = th;
                    aVar.e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.c cVar2 = refCountedResource$release$1.f90580d;
            obj2 = refCountedResource$release$1.f90579c;
            obj = refCountedResource$release$1.b;
            e eVar = (e) refCountedResource$release$1.f90578a;
            l.b(obj3);
            cVar = cVar2;
            this = eVar;
            d dVar = (d) this.f90606c.get(obj);
            if (dVar == null || dVar.f90604a != obj2) {
                throw new IllegalStateException(("inconsistent release, seems like " + obj2 + " was leaked or never acquired").toString());
            }
            int i4 = dVar.b - 1;
            dVar.b = i4;
            if (i4 < 1) {
                this.f90606c.remove(obj);
                kotlin.jvm.functions.c cVar3 = this.b;
                if (cVar3 != null) {
                    refCountedResource$release$1.f90578a = cVar;
                    refCountedResource$release$1.b = null;
                    refCountedResource$release$1.f90579c = null;
                    refCountedResource$release$1.f90580d = null;
                    refCountedResource$release$1.f90583g = 2;
                }
            }
            aVar = cVar;
            Unit unit2 = Unit.f87273a;
            aVar.e(null);
            return unit2;
        } catch (Throwable th2) {
            th = th2;
            aVar = cVar;
            aVar.e(null);
            throw th;
        }
    }
}
