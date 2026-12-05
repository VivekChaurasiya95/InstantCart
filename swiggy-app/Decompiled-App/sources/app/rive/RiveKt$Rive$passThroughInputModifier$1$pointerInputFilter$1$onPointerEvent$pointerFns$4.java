package app.rive;

import app.rive.core.CommandQueue;
import app.rive.core.StateMachineHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.g;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class RiveKt$Rive$passThroughInputModifier$1$pointerInputFilter$1$onPointerEvent$pointerFns$4 extends FunctionReferenceImpl implements g {
    public RiveKt$Rive$passThroughInputModifier$1$pointerInputFilter$1$onPointerEvent$pointerFns$4(Object obj) {
        super(7, obj, CommandQueue.class, "pointerDown", "pointerDown-iHGrxBs(JLapp/rive/Fit;FFIFF)V", 0);
    }

    @Override // kotlin.jvm.functions.g
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        m52invokeiHGrxBs(((StateMachineHandle) obj).m223unboximpl(), (Fit) obj2, ((Number) obj3).floatValue(), ((Number) obj4).floatValue(), ((Number) obj5).intValue(), ((Number) obj6).floatValue(), ((Number) obj7).floatValue());
        return Unit.f87273a;
    }

    /* JADX INFO: renamed from: invoke-iHGrxBs, reason: not valid java name */
    public final void m52invokeiHGrxBs(long j2, @NotNull Fit fit, float f2, float f3, int i2, float f4, float f5) {
        fit.getClass();
        ((CommandQueue) this.receiver).m160pointerDowniHGrxBs(j2, fit, f2, f3, i2, f4, f5);
    }
}
