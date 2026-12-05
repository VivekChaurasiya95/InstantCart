package app.rive;

import androidx.compose.runtime.c0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import app.rive.core.AudioEngine;
import app.rive.core.CommandQueue;
import app.rive.core.FrameTicker;
import app.rive.core.FrameTickerKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import defpackage.w;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "autoPoll", "Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "rememberRiveWorker", "(ZLandroidx/compose/runtime/m;II)Lapp/rive/core/CommandQueue;", "Landroidx/compose/runtime/h1;", "", "errorState", "rememberRiveWorkerOrNull", "(Landroidx/compose/runtime/h1;ZLandroidx/compose/runtime/m;II)Lapp/rive/core/CommandQueue;", "", "RIVE_WORKER_TAG", "Ljava/lang/String;", "kotlin_release"}, k = 2, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RememberRiveWorkerKt {

    @NotNull
    public static final String RIVE_WORKER_TAG = "Rive/Worker";

    /* JADX INFO: renamed from: app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$1", f = "rememberRiveWorker.kt", l = {90}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
        final /* synthetic */ boolean $autoPoll;
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        final /* synthetic */ CommandQueue $worker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CommandQueue commandQueue, boolean z, LifecycleOwner lifecycleOwner, d<? super AnonymousClass1> dVar) {
            super(2, dVar);
            this.$worker = commandQueue;
            this.$autoPoll = z;
            this.$lifecycleOwner = lifecycleOwner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new AnonymousClass1(this.$worker, this.$autoPoll, this.$lifecycleOwner, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                l.b(obj);
                CommandQueue commandQueue = this.$worker;
                if (commandQueue == null || !this.$autoPoll) {
                    return Unit.f87273a;
                }
                Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
                FrameTicker composeFrameTicker = FrameTickerKt.getComposeFrameTicker();
                this.label = 1;
                if (commandQueue.beginPolling(lifecycle, composeFrameTicker, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$2", f = "rememberRiveWorker.kt", l = {100}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        final /* synthetic */ CommandQueue $worker;
        int label;

        /* JADX INFO: renamed from: app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 9, 0})
        @c(c = "app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$2$1", f = "rememberRiveWorker.kt", l = {PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
            int label;

            public AnonymousClass1(d<? super AnonymousClass1> dVar) {
                super(2, dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new AnonymousClass1(dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
                return ((AnonymousClass1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                try {
                    if (i2 == 0) {
                        l.b(obj);
                        AudioEngine.INSTANCE.acquire();
                        this.label = 1;
                        if (n.f(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l.b(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th) {
                    AudioEngine.INSTANCE.release();
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CommandQueue commandQueue, LifecycleOwner lifecycleOwner, d<? super AnonymousClass2> dVar) {
            super(2, dVar);
            this.$worker = commandQueue;
            this.$lifecycleOwner = lifecycleOwner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new AnonymousClass2(this.$worker, this.$lifecycleOwner, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull d0 d0Var, d<? super Unit> dVar) {
            return ((AnonymousClass2) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                l.b(obj);
                if (this.$worker == null) {
                    return Unit.f87273a;
                }
                Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    @NotNull
    public static final CommandQueue rememberRiveWorker(boolean z, m mVar, int i2, int i3) throws RiveInitializationException {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1398400399);
        if ((i3 & 1) != 0) {
            z = true;
        }
        i0Var.j0(1768082617);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = t.p(null);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        i0Var.s(false);
        CommandQueue commandQueueRememberRiveWorkerOrNull = rememberRiveWorkerOrNull(h1Var, z, i0Var, ((i2 << 3) & 112) | 6, 0);
        if (commandQueueRememberRiveWorkerOrNull == null) {
            throw new RiveInitializationException("Failed to create Rive worker", (Throwable) h1Var.getValue());
        }
        i0Var.s(false);
        return commandQueueRememberRiveWorkerOrNull;
    }

    public static final CommandQueue rememberRiveWorkerOrNull(h1 h1Var, boolean z, m mVar, int i2, int i3) {
        Object failure;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1101975242);
        if ((i3 & 1) != 0) {
            h1Var = t.p(null);
        }
        if ((i3 & 2) != 0) {
            z = true;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        i0Var.j0(-1426146137);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            try {
                k kVar = kotlin.Result.b;
                failure = new CommandQueue(null, null, 3, null);
            } catch (Throwable th) {
                k kVar2 = kotlin.Result.b;
                failure = new kotlin.Result.Failure(th);
            }
            final Throwable thA = kotlin.Result.a(failure);
            if (thA != null) {
                if (h1Var.getValue() == null) {
                    h1Var.setValue(thA);
                }
                RiveLog.INSTANCE.getLogger().e(RIVE_WORKER_TAG, null, new Function0<String>() { // from class: app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$worker$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return w.k("Failed to create Rive worker: ", thA.getMessage());
                    }
                });
            }
            if (failure instanceof kotlin.Result.Failure) {
                failure = null;
            }
            objU = (CommandQueue) failure;
            i0Var.t0(objU);
        }
        final CommandQueue commandQueue = (CommandQueue) objU;
        i0Var.s(false);
        j.h(lifecycleOwner, commandQueue, Boolean.valueOf(z), new AnonymousClass1(commandQueue, z, lifecycleOwner, null), i0Var);
        j.i(commandQueue, lifecycleOwner, new AnonymousClass2(commandQueue, lifecycleOwner, null), i0Var);
        j.e(commandQueue, new Function1<androidx.compose.runtime.d0, c0>() { // from class: app.rive.RememberRiveWorkerKt.rememberRiveWorkerOrNull.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final c0 invoke(@NotNull androidx.compose.runtime.d0 d0Var) {
                d0Var.getClass();
                final CommandQueue commandQueue2 = commandQueue;
                return commandQueue2 == null ? new c0() { // from class: app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$3$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.c0
                    public void dispose() {
                    }
                } : new c0() { // from class: app.rive.RememberRiveWorkerKt$rememberRiveWorkerOrNull$3$invoke$$inlined$onDispose$2
                    @Override // androidx.compose.runtime.c0
                    public void dispose() {
                        commandQueue2.release(RememberRiveWorkerKt.RIVE_WORKER_TAG, "Compose dispose");
                    }
                };
            }
        }, i0Var);
        i0Var.s(false);
        return commandQueue;
    }
}
