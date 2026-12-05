package org.mobilenativefoundation.store.multicast5;

import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f90488j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f90489a;
    public final t b = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.atomicfu.c f90490c = _COROUTINE.a.f(Boolean.FALSE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.restaurantlist.usecase.a f90491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f90492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f90493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f90494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f90495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f90496i;

    public m(n nVar) {
        this.f90496i = nVar;
        StoreRealActor$1 storeRealActor$1 = new StoreRealActor$1(this, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        emptyCoroutineContext.getClass();
        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(0, 6, null);
        kotlinx.coroutines.n.w(b1.f87717a, emptyCoroutineContext, null, new ActorKt$actor$job$1(storeRealActor$1, bVarA, null), 2);
        this.f90489a = bVarA;
        this.f90491d = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(16);
        this.f90495h = new ArrayList();
    }

    public static final void a(m mVar) {
        t tVar = mVar.b;
        kotlinx.coroutines.channels.b bVar = mVar.f90489a;
        if (mVar.f90490c.a(Boolean.FALSE, Boolean.TRUE)) {
            try {
                ArrayList arrayList = mVar.f90495h;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).f90474a.f(null);
                }
                arrayList.clear();
                l lVar = mVar.f90492e;
                if (lVar != null) {
                    lVar.f90487c.e(null);
                }
            } finally {
                bVar.f(null);
                tVar.W(Unit.f87273a);
            }
        }
    }

    public final void b() {
        if (this.f90492e == null) {
            l lVar = new l(new StoreChannelManager$Actor$newProducer$1(2, this, m.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), this.f90496i.b);
            this.f90492e = lVar;
            this.f90493f = false;
            kotlinx.coroutines.n.w(b1.f87717a, null, null, new SharedFlowProducer$start$1(lVar, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(a aVar, ContinuationImpl continuationImpl) {
        StoreChannelManager$Actor$addEntry$1 storeChannelManager$Actor$addEntry$1;
        Iterator it;
        if (continuationImpl instanceof StoreChannelManager$Actor$addEntry$1) {
            storeChannelManager$Actor$addEntry$1 = (StoreChannelManager$Actor$addEntry$1) continuationImpl;
            int i2 = storeChannelManager$Actor$addEntry$1.f90460e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                storeChannelManager$Actor$addEntry$1.f90460e = i2 - Integer.MIN_VALUE;
            } else {
                storeChannelManager$Actor$addEntry$1 = new StoreChannelManager$Actor$addEntry$1(this, continuationImpl);
            }
        } else {
            storeChannelManager$Actor$addEntry$1 = new StoreChannelManager$Actor$addEntry$1(this, continuationImpl);
        }
        Object obj = storeChannelManager$Actor$addEntry$1.f90458c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = storeChannelManager$Actor$addEntry$1.f90460e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            ArrayList<a> arrayList = this.f90495h;
            if (arrayList == null || !arrayList.isEmpty()) {
                for (a aVar2 : arrayList) {
                    aVar2.getClass();
                    aVar.getClass();
                    if (aVar2.f90474a == aVar.f90474a) {
                        throw new IllegalStateException((aVar + " is already in the list.").toString());
                    }
                }
            }
            arrayList.add(aVar);
            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar3 = this.f90491d;
            if (aVar3.h().isEmpty()) {
                t tVar = this.f90494g;
                if (tVar != null) {
                    tVar.W(Unit.f87273a);
                }
            } else {
                it = aVar3.h().iterator();
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = storeChannelManager$Actor$addEntry$1.b;
        aVar = storeChannelManager$Actor$addEntry$1.f90457a;
        kotlin.l.b(obj);
        while (it.hasNext()) {
            e eVar = (e) it.next();
            storeChannelManager$Actor$addEntry$1.f90457a = aVar;
            storeChannelManager$Actor$addEntry$1.b = it;
            storeChannelManager$Actor$addEntry$1.f90460e = 1;
            if (aVar.a(eVar, storeChannelManager$Actor$addEntry$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r6.w(r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ContinuationImpl continuationImpl) {
        StoreRealActor$close$1 storeRealActor$close$1;
        if (continuationImpl instanceof StoreRealActor$close$1) {
            storeRealActor$close$1 = (StoreRealActor$close$1) continuationImpl;
            int i2 = storeRealActor$close$1.f90473d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                storeRealActor$close$1.f90473d = i2 - Integer.MIN_VALUE;
            } else {
                storeRealActor$close$1 = new StoreRealActor$close$1(this, continuationImpl);
            }
        } else {
            storeRealActor$close$1 = new StoreRealActor$close$1(this, continuationImpl);
        }
        Object obj = storeRealActor$close$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = storeRealActor$close$1.f90473d;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.channels.b bVar = this.f90489a;
                Object obj2 = f90488j;
                storeRealActor$close$1.f90471a = this;
                storeRealActor$close$1.f90473d = 1;
                if (bVar.n(obj2, storeRealActor$close$1) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                this = storeRealActor$close$1.f90471a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            t tVar = this.b;
            storeRealActor$close$1.f90471a = null;
            storeRealActor$close$1.f90473d = 2;
        } catch (ClosedSendChannelException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(b bVar, ContinuationImpl continuationImpl) {
        StoreChannelManager$Actor$doAdd$1 storeChannelManager$Actor$doAdd$1;
        if (continuationImpl instanceof StoreChannelManager$Actor$doAdd$1) {
            storeChannelManager$Actor$doAdd$1 = (StoreChannelManager$Actor$doAdd$1) continuationImpl;
            int i2 = storeChannelManager$Actor$doAdd$1.f90464e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                storeChannelManager$Actor$doAdd$1.f90464e = i2 - Integer.MIN_VALUE;
            } else {
                storeChannelManager$Actor$doAdd$1 = new StoreChannelManager$Actor$doAdd$1(this, continuationImpl);
            }
        } else {
            storeChannelManager$Actor$doAdd$1 = new StoreChannelManager$Actor$doAdd$1(this, continuationImpl);
        }
        Object obj = storeChannelManager$Actor$doAdd$1.f90462c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = storeChannelManager$Actor$doAdd$1.f90464e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            a aVar = new a(bVar.f90476a, bVar.b);
            storeChannelManager$Actor$doAdd$1.f90461a = this;
            storeChannelManager$Actor$doAdd$1.b = bVar;
            storeChannelManager$Actor$doAdd$1.f90464e = 1;
            if (c(aVar, storeChannelManager$Actor$doAdd$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar = storeChannelManager$Actor$doAdd$1.b;
            this = storeChannelManager$Actor$doAdd$1.f90461a;
            kotlin.l.b(obj);
        }
        if (!bVar.b) {
            this.b();
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x0079->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r7.invoke(r2, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(e eVar, ContinuationImpl continuationImpl) {
        StoreChannelManager$Actor$doDispatchValue$1 storeChannelManager$Actor$doDispatchValue$1;
        Iterator it;
        a aVar;
        if (continuationImpl instanceof StoreChannelManager$Actor$doDispatchValue$1) {
            storeChannelManager$Actor$doDispatchValue$1 = (StoreChannelManager$Actor$doDispatchValue$1) continuationImpl;
            int i2 = storeChannelManager$Actor$doDispatchValue$1.f90468e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                storeChannelManager$Actor$doDispatchValue$1.f90468e = i2 - Integer.MIN_VALUE;
            } else {
                storeChannelManager$Actor$doDispatchValue$1 = new StoreChannelManager$Actor$doDispatchValue$1(this, continuationImpl);
            }
        } else {
            storeChannelManager$Actor$doDispatchValue$1 = new StoreChannelManager$Actor$doDispatchValue$1(this, continuationImpl);
        }
        Object obj = storeChannelManager$Actor$doDispatchValue$1.f90466c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = storeChannelManager$Actor$doDispatchValue$1.f90468e;
        if (i3 != 0) {
            if (i3 == 1) {
                eVar = (e) storeChannelManager$Actor$doDispatchValue$1.b;
                this = (m) storeChannelManager$Actor$doDispatchValue$1.f90465a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = (Iterator) storeChannelManager$Actor$doDispatchValue$1.b;
                eVar = (e) storeChannelManager$Actor$doDispatchValue$1.f90465a;
                kotlin.l.b(obj);
            }
            while (it.hasNext()) {
                aVar = (a) it.next();
                storeChannelManager$Actor$doDispatchValue$1.f90465a = eVar;
                storeChannelManager$Actor$doDispatchValue$1.b = it;
                storeChannelManager$Actor$doDispatchValue$1.f90468e = 2;
                if (aVar.a(eVar, storeChannelManager$Actor$doDispatchValue$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        Function2 function2 = this.f90496i.f90497a;
        Object obj2 = eVar.f90479a;
        storeChannelManager$Actor$doDispatchValue$1.f90465a = this;
        storeChannelManager$Actor$doDispatchValue$1.b = eVar;
        storeChannelManager$Actor$doDispatchValue$1.f90468e = 1;
        this.f90491d.getClass();
        eVar.getClass();
        this.f90493f = true;
        this.f90491d.h().getClass();
        this.f90494g = eVar.b;
        it = this.f90495h.iterator();
        while (it.hasNext()) {
            aVar = (a) it.next();
            storeChannelManager$Actor$doDispatchValue$1.f90465a = eVar;
            storeChannelManager$Actor$doDispatchValue$1.b = it;
            storeChannelManager$Actor$doDispatchValue$1.f90468e = 2;
            if (aVar.a(eVar, storeChannelManager$Actor$doDispatchValue$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    public final Object g(Object obj, kotlin.coroutines.d dVar) {
        Object objI;
        l lVar;
        h hVar = (h) obj;
        if (hVar instanceof b) {
            Object objE = e((b) hVar, (ContinuationImpl) dVar);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
        }
        boolean z = hVar instanceof g;
        int i2 = 0;
        ArrayList<a> arrayList = this.f90495h;
        if (z) {
            kotlinx.coroutines.channels.b bVar = ((g) hVar).f90480a;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                a aVar = (a) it.next();
                aVar.getClass();
                if (aVar.f90474a == bVar) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                arrayList.remove(i2);
                if (!arrayList.isEmpty() || (lVar = this.f90492e) == null) {
                    objI = Unit.f87273a;
                } else {
                    objI = kotlinx.coroutines.n.i(lVar.f90487c, dVar);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objI != coroutineSingletons) {
                        objI = Unit.f87273a;
                    }
                    if (objI != coroutineSingletons) {
                        objI = Unit.f87273a;
                    }
                }
            } else {
                objI = Unit.f87273a;
            }
            return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f87273a;
        }
        if (hVar instanceof e) {
            Object objF = f((e) hVar, (ContinuationImpl) dVar);
            return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
        }
        if (hVar instanceof c) {
            c cVar = (c) hVar;
            this.f90493f = true;
            for (a aVar2 : arrayList) {
                Throwable th = cVar.f90477a;
                aVar2.getClass();
                th.getClass();
                aVar2.f90475c = false;
                aVar2.f90474a.k(th, false);
            }
        } else {
            if (!(hVar instanceof d)) {
                p.j();
                return null;
            }
            if (this.f90492e == ((d) hVar).f90478a) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (a aVar3 : arrayList) {
                    if (!aVar3.f90475c) {
                        arrayList2.add(aVar3);
                    } else if (this.f90493f) {
                        arrayList3.add(aVar3);
                    } else {
                        arrayList2.add(aVar3);
                    }
                }
                arrayList.clear();
                arrayList.addAll(arrayList3);
                arrayList.addAll(arrayList2);
                this.f90492e = null;
                if (!arrayList3.isEmpty()) {
                    b();
                }
            }
        }
        return Unit.f87273a;
    }
}
