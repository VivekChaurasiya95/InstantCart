package kotlinx.coroutines.reactive;

import androidx.compose.foundation.text.h2;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.internal.t;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends kotlinx.coroutines.flow.internal.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.reactivestreams.a f88201d;

    public f(org.reactivestreams.a aVar, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.f88201d = aVar;
    }

    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        CoroutineContext context = dVar.getContext();
        Boolean bool = Boolean.FALSE;
        h2 h2Var = new h2(7);
        CoroutineContext coroutineContext = this.f88025a;
        if (Intrinsics.e(!((Boolean) coroutineContext.fold(bool, h2Var)).booleanValue() ? context.plus(coroutineContext) : x.a(context, coroutineContext, false), context)) {
            Object objJ = j(hVar, dVar);
            return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f87273a;
        }
        Object objCollect = super.collect(hVar, dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(n nVar, kotlin.coroutines.d dVar) {
        CoroutineContext coroutineContext = ((kotlinx.coroutines.a) nVar).f87707c;
        Object objJ = j(new t((m) nVar), dVar);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.flow.internal.d g(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new f(this.f88201d, coroutineContext, i2, bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #0 {all -> 0x003b, blocks: (B:13:0x0035, B:39:0x00a4, B:25:0x006c, B:36:0x008e, B:41:0x00af, B:43:0x00b3, B:44:0x00ba, B:45:0x00bd, B:20:0x004a), top: B:54:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
    
        if (r13.emit(r1, r2) == r3) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v8, types: [kotlinx.coroutines.reactive.h] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a1 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        PublisherAsFlow$collectImpl$1 publisherAsFlow$collectImpl$1;
        h hVar2;
        long j2;
        kotlinx.coroutines.flow.h hVar3;
        kotlinx.coroutines.flow.h hVar4;
        h hVar5;
        org.reactivestreams.c cVar;
        Object objA;
        if (dVar instanceof PublisherAsFlow$collectImpl$1) {
            publisherAsFlow$collectImpl$1 = (PublisherAsFlow$collectImpl$1) dVar;
            int i2 = publisherAsFlow$collectImpl$1.f88191f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                publisherAsFlow$collectImpl$1.f88191f = i2 - Integer.MIN_VALUE;
            } else {
                publisherAsFlow$collectImpl$1 = new PublisherAsFlow$collectImpl$1(this, dVar);
            }
        } else {
            publisherAsFlow$collectImpl$1 = new PublisherAsFlow$collectImpl$1(this, dVar);
        }
        Object obj = publisherAsFlow$collectImpl$1.f88189d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        h hVar6 = publisherAsFlow$collectImpl$1.f88191f;
        try {
            if (hVar6 == 0) {
                l.b(obj);
                h hVar7 = new h(this.b, this.f88026c, k());
                a[] aVarArr = g.f88202a;
                if (aVarArr.length > 0) {
                    a aVar = aVarArr[0];
                    throw null;
                }
                this.f88201d.a(hVar7);
                hVar2 = hVar7;
                j2 = 0;
                hVar3 = hVar;
                publisherAsFlow$collectImpl$1.f88187a = hVar3;
                publisherAsFlow$collectImpl$1.b = hVar2;
                publisherAsFlow$collectImpl$1.f88188c = j2;
                publisherAsFlow$collectImpl$1.f88191f = 1;
                objA = hVar2.a(publisherAsFlow$collectImpl$1);
                if (objA != coroutineSingletons) {
                    hVar4 = hVar3;
                    obj = objA;
                    hVar5 = hVar2;
                    if (obj == null) {
                        cVar = hVar5.b;
                        if (cVar != null) {
                            cVar.cancel();
                            return Unit.f87273a;
                        }
                        Intrinsics.l("subscription");
                        throw null;
                    }
                    kotlinx.coroutines.n.n(publisherAsFlow$collectImpl$1.getContext());
                    publisherAsFlow$collectImpl$1.f88187a = hVar4;
                    publisherAsFlow$collectImpl$1.b = hVar5;
                    publisherAsFlow$collectImpl$1.f88188c = j2;
                    publisherAsFlow$collectImpl$1.f88191f = 2;
                    hVar6 = hVar5;
                }
                return coroutineSingletons;
            }
            if (hVar6 == 1) {
                j2 = publisherAsFlow$collectImpl$1.f88188c;
                h hVar8 = publisherAsFlow$collectImpl$1.b;
                hVar4 = publisherAsFlow$collectImpl$1.f88187a;
                l.b(obj);
                hVar5 = hVar8;
                if (obj == null) {
                    cVar = hVar5.b;
                    if (cVar != null) {
                        cVar.cancel();
                        return Unit.f87273a;
                    }
                    Intrinsics.l("subscription");
                    throw null;
                }
                kotlinx.coroutines.n.n(publisherAsFlow$collectImpl$1.getContext());
                publisherAsFlow$collectImpl$1.f88187a = hVar4;
                publisherAsFlow$collectImpl$1.b = hVar5;
                publisherAsFlow$collectImpl$1.f88188c = j2;
                publisherAsFlow$collectImpl$1.f88191f = 2;
                hVar6 = hVar5;
            } else {
                if (hVar6 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = publisherAsFlow$collectImpl$1.f88188c;
                h hVar9 = publisherAsFlow$collectImpl$1.b;
                hVar4 = publisherAsFlow$collectImpl$1.f88187a;
                l.b(obj);
                hVar6 = hVar9;
            }
            hVar3 = hVar4;
            j2++;
            hVar2 = hVar6;
            if (j2 == k()) {
                org.reactivestreams.c cVar2 = hVar6.b;
                if (cVar2 == null) {
                    Intrinsics.l("subscription");
                    throw null;
                }
                cVar2.request(hVar6.f88203a);
                j2 = 0;
                hVar2 = hVar6;
            }
            publisherAsFlow$collectImpl$1.f88187a = hVar3;
            publisherAsFlow$collectImpl$1.b = hVar2;
            publisherAsFlow$collectImpl$1.f88188c = j2;
            publisherAsFlow$collectImpl$1.f88191f = 1;
            objA = hVar2.a(publisherAsFlow$collectImpl$1);
            if (objA != coroutineSingletons) {
                hVar4 = hVar3;
                obj = objA;
                hVar5 = hVar2;
                if (obj == null) {
                    cVar = hVar5.b;
                    if (cVar != null) {
                        cVar.cancel();
                        return Unit.f87273a;
                    }
                    Intrinsics.l("subscription");
                    throw null;
                }
                kotlinx.coroutines.n.n(publisherAsFlow$collectImpl$1.getContext());
                publisherAsFlow$collectImpl$1.f88187a = hVar4;
                publisherAsFlow$collectImpl$1.b = hVar5;
                publisherAsFlow$collectImpl$1.f88188c = j2;
                publisherAsFlow$collectImpl$1.f88191f = 2;
                hVar6 = hVar5;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            org.reactivestreams.c cVar3 = hVar6.b;
            if (cVar3 != null) {
                cVar3.cancel();
                throw th;
            }
            Intrinsics.l("subscription");
            throw null;
        }
    }

    public final long k() {
        if (this.f88026c != BufferOverflow.SUSPEND) {
            return Long.MAX_VALUE;
        }
        int i2 = this.b;
        if (i2 == -2) {
            kotlinx.coroutines.channels.e.j1.getClass();
            return kotlinx.coroutines.channels.d.b;
        }
        if (i2 == 0) {
            return 1L;
        }
        if (i2 == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        long j2 = i2;
        if (j2 >= 1) {
            return j2;
        }
        defpackage.e.f("Check failed.");
        return 0L;
    }
}
