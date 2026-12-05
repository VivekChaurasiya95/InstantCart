package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", f = "TextFieldSelectionManager.kt", l = {241, 243}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TextFieldSelectionManager$contextMenuAreaModifier$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5098a;
    public final /* synthetic */ p0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$contextMenuAreaModifier$2(p0 p0Var, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.b = p0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new TextFieldSelectionManager$contextMenuAreaModifier$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((TextFieldSelectionManager$contextMenuAreaModifier$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r12 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5098a;
        p0 p0Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f5098a = 1;
            if (p0Var.t(this) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        p0Var.A = true;
        return Unit.f87273a;
        Pair pairA = p0.a(p0Var);
        if (pairA != null) {
            String str = (String) pairA.f87263a;
            long j2 = ((androidx.compose.ui.text.a1) pairA.b).f8309a;
            m mVar = p0Var.f5200i;
            if (mVar != null) {
                this.f5098a = 2;
                p pVar = (p) mVar;
                if (str.length() == 0 || androidx.compose.ui.text.a1.c(j2)) {
                    objD = Unit.f87273a;
                } else {
                    objD = kotlinx.coroutines.n.D(pVar.f5186a, new PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2(pVar, new PlatformSelectionBehaviorsImpl$onShowContextMenuOrSelectionToolbar$2(j2, pVar, str, null), null), this);
                }
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
            }
        }
        p0Var.A = true;
        return Unit.f87273a;
    }
}
