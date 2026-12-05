package app.rive;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.t1;
import androidx.compose.runtime.u1;
import androidx.work.impl.model.p;
import app.rive.core.CommandQueue;
import com.payu.threeDS2.constants.PayU3DS2Constants;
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
import kotlin.reflect.f;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\b\u001a1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\f\u001a)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\b\u001a1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0013\u0010\f\u001a\u007f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u000e\b\u0000\u0010\u0015*\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00162\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u000322\u0010\u001a\u001a.\b\u0001\u0012\b\u0012\u00060\u0000j\u0002`\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00172\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e\"\u0014\u0010 \u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lapp/rive/core/CommandQueue;", "Lapp/rive/core/RiveWorker;", "riveWorker", "", "bytes", "Lapp/rive/Result;", "Lapp/rive/ImageAsset;", "rememberImage", "(Lapp/rive/core/CommandQueue;[BLandroidx/compose/runtime/m;I)Lapp/rive/Result;", "", PayU3DS2Constants.KEY, "rememberRegisteredImage", "(Lapp/rive/core/CommandQueue;Ljava/lang/String;[BLandroidx/compose/runtime/m;I)Lapp/rive/Result;", "Lapp/rive/AudioAsset;", "rememberAudio", "rememberRegisteredAudio", "Lapp/rive/FontAsset;", "rememberFont", "name", "rememberRegisteredFont", "Lapp/rive/Asset;", "T", "H", "Lkotlin/Function3;", "Lkotlin/coroutines/d;", "", "constructFn", "rememberAsset", "(Lapp/rive/core/CommandQueue;[BLkotlin/jvm/functions/c;Ljava/lang/String;Landroidx/compose/runtime/m;II)Lapp/rive/Result;", "IMAGE_TAG", "Ljava/lang/String;", "AUDIO_TAG", "FONT_TAG", "kotlin_release"}, k = 2, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AssetsKt {

    @NotNull
    private static final String AUDIO_TAG = "Rive/Audio";

    @NotNull
    private static final String FONT_TAG = "Rive/Font";

    @NotNull
    private static final String IMAGE_TAG = "Rive/Image";

    /* JADX INFO: renamed from: app.rive.AssetsKt$rememberAsset$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0004\b\u0001\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lapp/rive/Asset;", "T", "H", "Landroidx/compose/runtime/t1;", "Lapp/rive/Result;", "", "<anonymous>", "(Landroidx/compose/runtime/t1;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "app.rive.AssetsKt$rememberAsset$1", f = "Assets.kt", l = {415, 423}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<t1, d<? super Unit>, Object> {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ kotlin.jvm.functions.c $constructFn;
        final /* synthetic */ String $key;
        final /* synthetic */ CommandQueue $riveWorker;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(kotlin.jvm.functions.c cVar, CommandQueue commandQueue, byte[] bArr, String str, d<? super AnonymousClass1> dVar) {
            super(2, dVar);
            this.$constructFn = cVar;
            this.$riveWorker = commandQueue;
            this.$bytes = bArr;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$constructFn, this.$riveWorker, this.$bytes, this.$key, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull t1 t1Var, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(t1Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        
            if (r1.b(r4, r7) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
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
            kotlin.jvm.functions.c cVar = this.$constructFn;
            CommandQueue commandQueue = this.$riveWorker;
            byte[] bArr = this.$bytes;
            this.L$0 = t1Var;
            this.label = 1;
            obj = cVar.invoke(commandQueue, bArr, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
            final Result result = (Result) obj;
            if (this.$key != null && (result instanceof Result.Success)) {
                ((Asset) ((Result.Success) result).getValue()).register(this.$key);
            }
            u1 u1Var = (u1) t1Var;
            u1Var.setValue(result);
            final String str = this.$key;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: app.rive.AssetsKt.rememberAsset.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m23invoke() {
                    Object obj2 = result;
                    if (obj2 instanceof Result.Success) {
                        if (str != null) {
                            ((Asset) ((Result.Success) obj2).getValue()).unregister(str);
                        }
                        ((Asset) ((Result.Success) result).getValue()).close();
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m23invoke();
                    return Unit.f87273a;
                }
            };
            this.L$0 = null;
            this.label = 2;
        }
    }

    private static final <T extends Asset<H>, H> Result<T> rememberAsset(CommandQueue commandQueue, byte[] bArr, kotlin.jvm.functions.c cVar, String str, m mVar, int i2, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1948076516);
        if ((i3 & 8) != 0) {
            str = null;
        }
        Result<T> result = (Result) t.r(Result.Loading.INSTANCE, commandQueue, bArr, str, new AnonymousClass1(cVar, commandQueue, bArr, str, null), i0Var, (i2 & 7168) | 33350).getValue();
        i0Var.s(false);
        return result;
    }

    @NotNull
    public static final Result<AudioAsset> rememberAudio(@NotNull CommandQueue commandQueue, @NotNull byte[] bArr, m mVar, int i2) {
        commandQueue.getClass();
        bArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(-172942467);
        AudioAsset.Companion companion = AudioAsset.INSTANCE;
        i0Var.j0(627194563);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new AssetsKt$rememberAudio$1$1(companion);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        Result<AudioAsset> resultRememberAsset = rememberAsset(commandQueue, bArr, (kotlin.jvm.functions.c) ((f) objU), null, i0Var, 584, 8);
        i0Var.s(false);
        return resultRememberAsset;
    }

    @NotNull
    public static final Result<FontAsset> rememberFont(@NotNull CommandQueue commandQueue, @NotNull byte[] bArr, m mVar, int i2) {
        commandQueue.getClass();
        bArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1828927668);
        FontAsset.Companion companion = FontAsset.INSTANCE;
        i0Var.j0(574251787);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new AssetsKt$rememberFont$1$1(companion);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        Result<FontAsset> resultRememberAsset = rememberAsset(commandQueue, bArr, (kotlin.jvm.functions.c) ((f) objU), null, i0Var, 584, 8);
        i0Var.s(false);
        return resultRememberAsset;
    }

    @NotNull
    public static final Result<ImageAsset> rememberImage(@NotNull CommandQueue commandQueue, @NotNull byte[] bArr, m mVar, int i2) {
        commandQueue.getClass();
        bArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(230115522);
        ImageAsset.Companion companion = ImageAsset.INSTANCE;
        i0Var.j0(-1094646968);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new AssetsKt$rememberImage$1$1(companion);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        Result<ImageAsset> resultRememberAsset = rememberAsset(commandQueue, bArr, (kotlin.jvm.functions.c) ((f) objU), null, i0Var, 584, 8);
        i0Var.s(false);
        return resultRememberAsset;
    }

    @NotNull
    public static final Result<AudioAsset> rememberRegisteredAudio(@NotNull CommandQueue commandQueue, @NotNull String str, @NotNull byte[] bArr, m mVar, int i2) {
        commandQueue.getClass();
        str.getClass();
        bArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1549342040);
        AudioAsset.Companion companion = AudioAsset.INSTANCE;
        i0Var.j0(-2131450719);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new AssetsKt$rememberRegisteredAudio$1$1(companion);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        Result<AudioAsset> resultRememberAsset = rememberAsset(commandQueue, bArr, (kotlin.jvm.functions.c) ((f) objU), str, i0Var, ((i2 << 6) & 7168) | 584, 0);
        i0Var.s(false);
        return resultRememberAsset;
    }

    @NotNull
    public static final Result<FontAsset> rememberRegisteredFont(@NotNull CommandQueue commandQueue, @NotNull String str, @NotNull byte[] bArr, m mVar, int i2) {
        commandQueue.getClass();
        str.getClass();
        bArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(2020117749);
        FontAsset.Companion companion = FontAsset.INSTANCE;
        i0Var.j0(208201229);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new AssetsKt$rememberRegisteredFont$1$1(companion);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        Result<FontAsset> resultRememberAsset = rememberAsset(commandQueue, bArr, (kotlin.jvm.functions.c) ((f) objU), str, i0Var, ((i2 << 6) & 7168) | 584, 0);
        i0Var.s(false);
        return resultRememberAsset;
    }

    @NotNull
    public static final Result<ImageAsset> rememberRegisteredImage(@NotNull CommandQueue commandQueue, @NotNull String str, @NotNull byte[] bArr, m mVar, int i2) {
        commandQueue.getClass();
        str.getClass();
        bArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(762656195);
        ImageAsset.Companion companion = ImageAsset.INSTANCE;
        i0Var.j0(441675206);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new AssetsKt$rememberRegisteredImage$1$1(companion);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        Result<ImageAsset> resultRememberAsset = rememberAsset(commandQueue, bArr, (kotlin.jvm.functions.c) ((f) objU), str, i0Var, ((i2 << 6) & 7168) | 584, 0);
        i0Var.s(false);
        return resultRememberAsset;
    }
}
