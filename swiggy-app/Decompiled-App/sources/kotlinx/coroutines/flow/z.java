package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88083a = 1;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f88084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f88085d;

    public z(Object obj, g gVar, kotlin.jvm.functions.c cVar) {
        this.f88085d = obj;
        this.b = gVar;
        this.f88084c = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r2.collect(r11, r0) == r13) goto L23;
     */
    @Override // kotlinx.coroutines.flow.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1;
        h hVar2;
        Ref$ObjectRef ref$ObjectRef;
        int i2 = this.f88083a;
        kotlin.jvm.functions.c cVar = this.f88084c;
        g gVar = this.b;
        Object obj = this.f88085d;
        int i3 = 0;
        switch (i2) {
            case 0:
                Object objA = kotlinx.coroutines.flow.internal.l.a(dVar, a0.f87950a, new FlowKt__ZipKt$combine$1$1(cVar, null), hVar, new g[]{gVar, (g) obj});
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
            default:
                if (dVar instanceof FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1) {
                    flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1 = (FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1) dVar;
                    int i4 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1 = new FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1(this, dVar);
                    }
                } else {
                    flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1 = new FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1(this, dVar);
                }
                Object obj2 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87899a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        i3 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87903f;
                        ref$ObjectRef = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87902e;
                        hVar2 = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87901d;
                        kotlin.l.b(obj2);
                    } else {
                        if (i5 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj2);
                    }
                    return Unit.f87273a;
                }
                Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj2);
                ref$ObjectRefZ.f87429a = obj;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87901d = hVar;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87902e = ref$ObjectRefZ;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87903f = 0;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.b = 1;
                if (hVar.emit(obj, flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1) != coroutineSingletons) {
                    hVar2 = hVar;
                    ref$ObjectRef = ref$ObjectRefZ;
                }
                return coroutineSingletons;
                y yVar = new y(ref$ObjectRef, cVar, hVar2);
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87901d = null;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87902e = null;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.f87903f = i3;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1.b = 2;
                break;
        }
    }

    public z(g gVar, g gVar2, kotlin.jvm.functions.c cVar) {
        this.b = gVar;
        this.f88085d = gVar2;
        this.f88084c = cVar;
    }
}
