package app.rive;

import app.rive.core.CommandQueue;
import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@c(c = "app.rive.Artboard$stateMachineNamesCache$1", f = "Artboard.kt", l = {64}, m = "invokeSuspend")
public final class Artboard$stateMachineNamesCache$1 extends SuspendLambda implements Function1<d<? super List<? extends String>>, Object> {
    int label;
    final /* synthetic */ Artboard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Artboard$stateMachineNamesCache$1(Artboard artboard, d<? super Artboard$stateMachineNamesCache$1> dVar) {
        super(1, dVar);
        this.this$0 = artboard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final d<Unit> create(@NotNull d<?> dVar) {
        return new Artboard$stateMachineNamesCache$1(this.this$0, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(d<? super List<String>> dVar) {
        return ((Artboard$stateMachineNamesCache$1) create(dVar)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        CommandQueue riveWorker$kotlin_release = this.this$0.getRiveWorker();
        long jM19getArtboardHandlenSTdbJo = this.this$0.getArtboardHandle();
        this.label = 1;
        Object objM153getStateMachineNamesb88yb0A = riveWorker$kotlin_release.m153getStateMachineNamesb88yb0A(jM19getArtboardHandlenSTdbJo, this);
        return objM153getStateMachineNamesb88yb0A == coroutineSingletons ? coroutineSingletons : objM153getStateMachineNamesb88yb0A;
    }
}
