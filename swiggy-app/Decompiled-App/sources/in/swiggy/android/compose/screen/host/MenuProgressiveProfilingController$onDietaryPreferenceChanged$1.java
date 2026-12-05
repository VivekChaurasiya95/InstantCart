package in.swiggy.android.compose.screen.host;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuProgressiveProfilingController$onDietaryPreferenceChanged$1", f = "MenuProgressiveProfiling.kt", l = {99, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuProgressiveProfilingController$onDietaryPreferenceChanged$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34491a;
    public final /* synthetic */ ef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Relevance f34492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuToggleIdentifier f34493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuProgressiveProfilingController$onDietaryPreferenceChanged$1(ef efVar, Relevance relevance, MenuToggleIdentifier menuToggleIdentifier, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = efVar;
        this.f34492c = relevance;
        this.f34493d = menuToggleIdentifier;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuProgressiveProfilingController$onDietaryPreferenceChanged$1(this.b, this.f34492c, this.f34493d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuProgressiveProfilingController$onDietaryPreferenceChanged$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r8.emit(r1, r7) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34491a;
        df dfVar = null;
        MenuToggleIdentifier menuToggleIdentifier = this.f34493d;
        ef efVar = this.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            in.swiggy.android.dagger.d9 d9Var = efVar.f34882e;
            Relevance relevance = this.f34492c;
            this.f34491a = 1;
            obj = d9Var.a(relevance, menuToggleIdentifier, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            dfVar = (df) obj;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("MenuProgressiveProfiling", e3);
        }
        if (dfVar == null) {
            return Unit.f87273a;
        }
        kotlinx.coroutines.flow.j0 j0Var = efVar.f34883f;
        ff ffVar = new ff(dfVar, menuToggleIdentifier);
        this.f34491a = 2;
    }
}
