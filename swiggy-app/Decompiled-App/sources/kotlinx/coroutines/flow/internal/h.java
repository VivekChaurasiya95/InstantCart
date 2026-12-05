package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f88028a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f88029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h f88030d;

    public h(Ref$ObjectRef ref$ObjectRef, d0 d0Var, i iVar, kotlinx.coroutines.flow.h hVar) {
        this.f88028a = ref$ObjectRef;
        this.b = d0Var;
        this.f88029c = iVar;
        this.f88030d = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
        if (dVar instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) dVar;
            int i2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.f87990d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1.f87990d = i2 - Integer.MIN_VALUE;
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, dVar);
            }
        } else {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, dVar);
        }
        Object obj2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = channelFlowTransformLatest$flowCollect$3$1$emit$1.f87990d;
        Ref$ObjectRef ref$ObjectRef = this.f88028a;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            g1 g1Var = (g1) ref$ObjectRef.f87429a;
            if (g1Var != null) {
                g1Var.e(new ChildCancelledException("Child of the scoped flow was cancelled"));
                channelFlowTransformLatest$flowCollect$3$1$emit$1.f87988a = obj;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.f87990d = 1;
                if (g1Var.M(channelFlowTransformLatest$flowCollect$3$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.f87988a;
            kotlin.l.b(obj2);
        }
        ref$ObjectRef.f87429a = kotlinx.coroutines.n.w(this.b, null, CoroutineStart.UNDISPATCHED, new ChannelFlowTransformLatest$flowCollect$3$1$2(this.f88029c, this.f88030d, obj, null), 1);
        return Unit.f87273a;
    }
}
