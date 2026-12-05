package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0087\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/CoroutineStart;", "", "<init>", "(Ljava/lang/String;I)V", "R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", in.swiggy.android.tejas.oldapi.models.order.t.TYPE_BLOCK, "receiver", "completion", "", "invoke", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/d;)V", "", "isLazy", "()Z", "isLazy$annotations", "()V", "DEFAULT", "LAZY", "ATOMIC", "UNDISPATCHED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <R, T> void invoke(@NotNull Function2<? super R, ? super kotlin.coroutines.d<? super T>, ? extends Object> block, R receiver, @NotNull kotlin.coroutines.d<? super T> completion) {
        Object objInvoke;
        int i2 = e0.f87772a[ordinal()];
        if (i2 == 1) {
            com.bumptech.glide.e.U(block, receiver, completion);
            return;
        }
        if (i2 == 2) {
            block.getClass();
            completion.getClass();
            kotlin.coroutines.d dVarC = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.b(block, receiver, completion));
            Unit unit = Unit.f87273a;
            kotlin.k kVar = Result.b;
            dVarC.resumeWith(unit);
            return;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return;
            }
            androidx.work.impl.model.p.j();
            return;
        }
        completion.getClass();
        try {
            CoroutineContext context = completion.getContext();
            Object objC = kotlinx.coroutines.internal.u.c(context, null);
            try {
                if (block instanceof BaseContinuationImpl) {
                    kotlin.jvm.internal.u.m(2, block);
                    objInvoke = block.invoke(receiver, completion);
                } else {
                    objInvoke = kotlin.coroutines.intrinsics.a.d(block, receiver, completion);
                }
                kotlinx.coroutines.internal.u.a(context, objC);
                if (objInvoke != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    kotlin.k kVar2 = Result.b;
                    completion.resumeWith(objInvoke);
                }
            } catch (Throwable th) {
                kotlinx.coroutines.internal.u.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).f87695a;
            }
            kotlin.k kVar3 = Result.b;
            completion.resumeWith(kotlin.l.a(th));
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }
}
