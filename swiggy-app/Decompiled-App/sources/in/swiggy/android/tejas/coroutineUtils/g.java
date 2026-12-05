package in.swiggy.android.tejas.coroutineUtils;

import in.swiggy.android.tejas.commons.error.r;
import java.io.Serializable;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    @NotNull
    private final z coroutineDispatcher;

    public g(int i2) {
        z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
        zVarR0.getClass();
        this.coroutineDispatcher = zVarR0;
    }

    public abstract Serializable a(Object obj, kotlin.coroutines.d dVar);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(in.swiggy.android.compose.instamart.giftcard.orders.data.a aVar, ContinuationImpl continuationImpl) throws Throwable {
        UseCase$invoke$1 useCase$invoke$1;
        if (continuationImpl instanceof UseCase$invoke$1) {
            useCase$invoke$1 = (UseCase$invoke$1) continuationImpl;
            int i2 = useCase$invoke$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                useCase$invoke$1.label = i2 - Integer.MIN_VALUE;
            } else {
                useCase$invoke$1 = new UseCase$invoke$1(this, continuationImpl);
            }
        } else {
            useCase$invoke$1 = new UseCase$invoke$1(this, continuationImpl);
        }
        Object objD = useCase$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = useCase$invoke$1.label;
        try {
            if (i3 == 0) {
                l.b(objD);
                z zVar = this.coroutineDispatcher;
                UseCase$invoke$2 useCase$invoke$2 = new UseCase$invoke$2(this, aVar, null);
                useCase$invoke$1.L$0 = null;
                useCase$invoke$1.label = 1;
                objD = n.D(zVar, useCase$invoke$2, useCase$invoke$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
            return (in.swiggy.android.tejas.f) objD;
        } catch (Exception e2) {
            return new in.swiggy.android.tejas.g(new r(e2.getMessage(), e2), null, null, 30);
        }
    }

    public g() {
        this(0);
    }
}
