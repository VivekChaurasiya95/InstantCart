package app.rive;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.t1;
import androidx.compose.runtime.u1;
import androidx.work.impl.model.p;
import app.rive.core.CommandQueue;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lapp/rive/RiveFileSource;", "source", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "Lapp/rive/Result;", "Lapp/rive/RiveFile;", "rememberRiveFile", "(Lapp/rive/RiveFileSource;Lapp/rive/core/CommandQueue;Landroidx/compose/runtime/m;I)Lapp/rive/Result;", "", "FILE_TAG", "Ljava/lang/String;", "kotlin_release"}, k = 2, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RiveFileKt {

    @NotNull
    private static final String FILE_TAG = "Rive/File";

    /* JADX INFO: renamed from: app.rive.RiveFileKt$rememberRiveFile$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/t1;", "Lapp/rive/Result;", "Lapp/rive/RiveFile;", "", "<anonymous>", "(Landroidx/compose/runtime/t1;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.RiveFileKt$rememberRiveFile$1", f = "RiveFile.kt", l = {194, 198}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<t1, d<? super Unit>, Object> {
        final /* synthetic */ CommandQueue $riveWorker;
        final /* synthetic */ RiveFileSource $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RiveFileSource riveFileSource, CommandQueue commandQueue, d<? super AnonymousClass1> dVar) {
            super(2, dVar);
            this.$source = riveFileSource;
            this.$riveWorker = commandQueue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$source, this.$riveWorker, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull t1 t1Var, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(t1Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        
            if (r1.b(r4, r7) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            t1 t1Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    t1Var = (t1) this.L$0;
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                p.e();
                return null;
            }
            l.b(obj);
            t1Var = (t1) this.L$0;
            RiveFile.Companion companion = RiveFile.INSTANCE;
            RiveFileSource riveFileSource = this.$source;
            CommandQueue commandQueue = this.$riveWorker;
            this.L$0 = t1Var;
            this.label = 1;
            obj = companion.fromSource(riveFileSource, commandQueue, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
            final Result result = (Result) obj;
            u1 u1Var = (u1) t1Var;
            u1Var.setValue(result);
            if (!(result instanceof Result.Success)) {
                return Unit.f87273a;
            }
            Function0<Unit> function0 = new Function0<Unit>() { // from class: app.rive.RiveFileKt.rememberRiveFile.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m39invoke() {
                    ((RiveFile) ((Result.Success) result).getValue()).close();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m39invoke();
                    return Unit.f87273a;
                }
            };
            this.L$0 = null;
            this.label = 2;
        }
    }

    @NotNull
    public static final Result<RiveFile> rememberRiveFile(@NotNull RiveFileSource riveFileSource, @NotNull CommandQueue commandQueue, m mVar, int i2) {
        riveFileSource.getClass();
        commandQueue.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1107398644);
        Result<RiveFile> result = (Result) t.s(Result.Loading.INSTANCE, riveFileSource, new AnonymousClass1(riveFileSource, commandQueue, null), i0Var, ((i2 << 3) & 112) | 518).getValue();
        i0Var.s(false);
        return result;
    }
}
