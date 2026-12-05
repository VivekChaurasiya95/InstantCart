package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88059a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f88060c;

    public /* synthetic */ o(int i2, Object obj, kotlin.f fVar) {
        this.f88059a = i2;
        this.b = obj;
        this.f88060c = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) throws Throwable {
        FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1 flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1;
        Ref$BooleanRef ref$BooleanRef;
        int i2;
        SafeCollector safeCollector;
        Throwable th;
        int i3 = this.f88059a;
        a0 a0Var = a0.f87950a;
        kotlin.f fVar = this.f88060c;
        Object obj = this.b;
        switch (i3) {
            case 0:
                if (dVar instanceof FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1) {
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1 = (FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1) dVar;
                    int i4 = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1(this, dVar);
                    }
                } else {
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1(this, dVar);
                }
                Object obj2 = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87821a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.b;
                if (i5 == 0) {
                    kotlin.l.b(obj2);
                    ref$BooleanRef = new Ref$BooleanRef();
                    ref$BooleanRef.f87424a = true;
                    i2 = 0;
                    p pVar = new p(ref$BooleanRef, hVar, i2);
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87823d = hVar;
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87824e = ref$BooleanRef;
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87826g = 0;
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.b = 1;
                    if (((in.swiggy.android.discovery.pageskeleton.request.d) obj).collect(pVar, flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    safeCollector = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87825f;
                    try {
                        kotlin.l.b(obj2);
                        safeCollector.releaseIntercepted();
                        return Unit.f87273a;
                    } catch (Throwable th2) {
                        th = th2;
                        safeCollector.releaseIntercepted();
                        throw th;
                    }
                }
                int i6 = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87826g;
                ref$BooleanRef = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87824e;
                h hVar2 = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87823d;
                kotlin.l.b(obj2);
                i2 = i6;
                hVar = hVar2;
                if (ref$BooleanRef.f87424a) {
                    SafeCollector safeCollector2 = new SafeCollector(hVar, flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.getContext());
                    try {
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87823d = null;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87824e = null;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87825f = safeCollector2;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.f87826g = i2;
                        flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1.b = 2;
                        if (((Function2) fVar).invoke(safeCollector2, flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1) != coroutineSingletons) {
                            safeCollector = safeCollector2;
                            safeCollector.releaseIntercepted();
                        }
                        return coroutineSingletons;
                    } catch (Throwable th3) {
                        safeCollector = safeCollector2;
                        th = th3;
                        safeCollector.releaseIntercepted();
                        throw th;
                    }
                }
                return Unit.f87273a;
            case 1:
                Object objA = kotlinx.coroutines.flow.internal.l.a(dVar, a0Var, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2(null, (kotlin.jvm.functions.d) fVar), hVar, (g[]) obj);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
            case 2:
                Object objA2 = kotlinx.coroutines.flow.internal.l.a(dVar, a0Var, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2(null, (kotlin.jvm.functions.e) fVar), hVar, (g[]) obj);
                return objA2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA2 : Unit.f87273a;
            default:
                Object objA3 = kotlinx.coroutines.flow.internal.l.a(dVar, a0Var, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2(null, (kotlin.jvm.functions.f) fVar), hVar, (g[]) obj);
                return objA3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA3 : Unit.f87273a;
        }
    }
}
