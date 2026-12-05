package in.swiggy.android.feature.chatbubble.v2.manager;

import android.media.SoundPool;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.chatbubble.v2.manager.ChatBubbleSoundManager$destroy$1", f = "ChatBubbleSoundManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBubbleSoundManager$destroy$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47902a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBubbleSoundManager$destroy$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ChatBubbleSoundManager$destroy$1 chatBubbleSoundManager$destroy$1 = new ChatBubbleSoundManager$destroy$1(this.b, dVar);
        chatBubbleSoundManager$destroy$1.f47902a = obj;
        return chatBubbleSoundManager$destroy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBubbleSoundManager$destroy$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        d dVar = this.b;
        try {
            k kVar = Result.b;
            SoundPool soundPool = dVar.f47917c;
            if (soundPool == null) {
                Intrinsics.l("soundPool");
                throw null;
            }
            soundPool.autoPause();
            SoundPool soundPool2 = dVar.f47917c;
            if (soundPool2 == null) {
                Intrinsics.l("soundPool");
                throw null;
            }
            soundPool2.release();
            dVar.b = false;
            failure = Unit.f87273a;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                if (thA instanceof CancellationException) {
                    throw new CancellationException();
                }
                w.l("ChatBubbleSoundManager", thA);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }
}
