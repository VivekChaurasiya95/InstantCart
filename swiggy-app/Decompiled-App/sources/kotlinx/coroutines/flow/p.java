package kotlinx.coroutines.flow;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88062a;
    public final /* synthetic */ Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f88063c;

    public /* synthetic */ p(Serializable serializable, h hVar, int i2) {
        this.f88062a = i2;
        this.b = serializable;
        this.f88063c = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(int i2, kotlin.coroutines.d dVar) {
        StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
        if (dVar instanceof StartedLazily$command$1$1$emit$1) {
            startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) dVar;
            int i3 = startedLazily$command$1$1$emit$1.f87932c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                startedLazily$command$1$1$emit$1.f87932c = i3 - Integer.MIN_VALUE;
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, dVar);
            }
        } else {
            startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, dVar);
        }
        Object obj = startedLazily$command$1$1$emit$1.f87931a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = startedLazily$command$1$1$emit$1.f87932c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            if (i2 > 0) {
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.b;
                if (!ref$BooleanRef.f87424a) {
                    ref$BooleanRef.f87424a = true;
                    SharingCommand sharingCommand = SharingCommand.START;
                    startedLazily$command$1$1$emit$1.f87932c = 1;
                    if (this.f88063c.emit(sharingCommand, startedLazily$command$1$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        FlowKt__EmittersKt$onEmpty$1$1$emit$1 flowKt__EmittersKt$onEmpty$1$1$emit$1;
        FlowKt__LimitKt$drop$2$1$emit$1 flowKt__LimitKt$drop$2$1$emit$1;
        int i2 = this.f88062a;
        h hVar = this.f88063c;
        Serializable serializable = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof FlowKt__EmittersKt$onEmpty$1$1$emit$1) {
                    flowKt__EmittersKt$onEmpty$1$1$emit$1 = (FlowKt__EmittersKt$onEmpty$1$1$emit$1) dVar;
                    int i3 = flowKt__EmittersKt$onEmpty$1$1$emit$1.f87828c;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        flowKt__EmittersKt$onEmpty$1$1$emit$1.f87828c = i3 - Integer.MIN_VALUE;
                    } else {
                        flowKt__EmittersKt$onEmpty$1$1$emit$1 = new FlowKt__EmittersKt$onEmpty$1$1$emit$1(this, dVar);
                    }
                } else {
                    flowKt__EmittersKt$onEmpty$1$1$emit$1 = new FlowKt__EmittersKt$onEmpty$1$1$emit$1(this, dVar);
                }
                Object obj2 = flowKt__EmittersKt$onEmpty$1$1$emit$1.f87827a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = flowKt__EmittersKt$onEmpty$1$1$emit$1.f87828c;
                if (i4 == 0) {
                    kotlin.l.b(obj2);
                    ((Ref$BooleanRef) serializable).f87424a = false;
                    flowKt__EmittersKt$onEmpty$1$1$emit$1.f87828c = 1;
                    if (hVar.emit(obj, flowKt__EmittersKt$onEmpty$1$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj2);
                }
                return Unit.f87273a;
            case 1:
                return b(((Number) obj).intValue(), dVar);
            default:
                if (dVar instanceof FlowKt__LimitKt$drop$2$1$emit$1) {
                    flowKt__LimitKt$drop$2$1$emit$1 = (FlowKt__LimitKt$drop$2$1$emit$1) dVar;
                    int i5 = flowKt__LimitKt$drop$2$1$emit$1.f87854c;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$drop$2$1$emit$1.f87854c = i5 - Integer.MIN_VALUE;
                    } else {
                        flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, dVar);
                    }
                } else {
                    flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, dVar);
                }
                Object obj3 = flowKt__LimitKt$drop$2$1$emit$1.f87853a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = flowKt__LimitKt$drop$2$1$emit$1.f87854c;
                if (i6 == 0) {
                    kotlin.l.b(obj3);
                    Ref$IntRef ref$IntRef = (Ref$IntRef) serializable;
                    int i7 = ref$IntRef.f87427a;
                    if (i7 >= 1) {
                        flowKt__LimitKt$drop$2$1$emit$1.f87854c = 1;
                        if (hVar.emit(obj, flowKt__LimitKt$drop$2$1$emit$1) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    } else {
                        ref$IntRef.f87427a = i7 + 1;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj3);
                }
                return Unit.f87273a;
        }
    }
}
