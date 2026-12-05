package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88064a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f88065c;

    public q(Function2 function2, g gVar) {
        this.f88064a = 0;
        this.f88065c = function2;
        this.b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ed, code lost:
    
        if (r6.collect(r11, r0) == r12) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlinx.coroutines.flow.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1;
        int i2;
        FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1;
        t tVar;
        AbortFlowException e2;
        int i3 = this.f88064a;
        ?? r1 = "call to 'resume' before 'invoke' with coroutine";
        Function2 function2 = this.f88065c;
        g gVar = this.b;
        switch (i3) {
            case 0:
                if (dVar instanceof FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1) {
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1) dVar;
                    int i4 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1(this, dVar);
                    }
                } else {
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1(this, dVar);
                }
                Object obj = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87829a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.b;
                try {
                    if (i5 == 0) {
                        kotlin.l.b(obj);
                        SafeCollector safeCollector = new SafeCollector(hVar, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.getContext());
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87831d = hVar;
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87832e = safeCollector;
                        i2 = 0;
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87833f = 0;
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.b = 1;
                        Object objInvoke = function2.invoke(safeCollector, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1);
                        r1 = safeCollector;
                        if (objInvoke != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i5 == 1) {
                        int i6 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87833f;
                        SafeCollector safeCollector2 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87832e;
                        h hVar2 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87831d;
                        kotlin.l.b(obj);
                        i2 = i6;
                        hVar = hVar2;
                        r1 = safeCollector2;
                    } else {
                        if (i5 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                    return Unit.f87273a;
                    r1.releaseIntercepted();
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87831d = null;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87832e = null;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.f87833f = i2;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.b = 2;
                } catch (Throwable th) {
                    r1.releaseIntercepted();
                    throw th;
                }
                break;
            case 1:
                Object objCollect = gVar.collect(new d(new Ref$BooleanRef(), hVar, function2), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 2:
                if (dVar instanceof FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) {
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 = (FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) dVar;
                    int i7 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.b;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.b = i7 - Integer.MIN_VALUE;
                    } else {
                        flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1(this, dVar);
                    }
                } else {
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1(this, dVar);
                }
                Object obj2 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.f87858a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i8 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.b;
                if (i8 != 0) {
                    if (i8 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tVar = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.f87860d;
                    try {
                        kotlin.l.b(obj2);
                    } catch (AbortFlowException e3) {
                        e2 = e3;
                        if (e2.f87968a == tVar) {
                            throw e2;
                        }
                        kotlinx.coroutines.n.n(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.getContext());
                    }
                    break;
                } else {
                    kotlin.l.b(obj2);
                    t tVar2 = new t(function2, hVar);
                    try {
                        flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.f87860d = tVar2;
                        flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.b = 1;
                        if (gVar.collect(tVar2, flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    } catch (AbortFlowException e4) {
                        tVar = tVar2;
                        e2 = e4;
                        if (e2.f87968a == tVar) {
                            throw e2;
                        }
                        kotlinx.coroutines.n.n(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1.getContext());
                    }
                }
                return Unit.f87273a;
            default:
                Object objCollect2 = gVar.collect(new t(hVar, function2), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
        }
    }

    public /* synthetic */ q(g gVar, Function2 function2, int i2) {
        this.f88064a = i2;
        this.b = gVar;
        this.f88065c = function2;
    }
}
