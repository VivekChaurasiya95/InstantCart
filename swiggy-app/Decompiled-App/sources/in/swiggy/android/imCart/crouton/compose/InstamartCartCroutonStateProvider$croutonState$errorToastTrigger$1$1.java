package in.swiggy.android.imCart.crouton.compose;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.imCart.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1", f = "InstamartCartCroutonStateProvider.kt", l = {127, 133, 134}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/imCart/crouton/compose/f;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52076a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f52077c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1(m mVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52077c = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1 instamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1 = new InstamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1(this.f52077c, dVar);
        instamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1.b = obj;
        return instamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonStateProvider$croutonState$errorToastTrigger$1$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r0.emit(r4, r13) == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52076a;
        if (i2 == 0) {
            l.b(obj);
            f fVar = new f(null, null, null, new in.swiggy.android.widget.cart.crouton.compose.kit.e(this.f52077c.f52390a), null, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
            this.b = hVar;
            this.f52076a = 1;
            if (hVar.emit(fVar, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            f fVar2 = new f(null, null, null, null, null, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
            this.b = null;
            this.f52076a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        this.b = hVar;
        this.f52076a = 2;
        if (n.l(3000L, this) != coroutineSingletons) {
            f fVar3 = new f(null, null, null, null, null, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
            this.b = null;
            this.f52076a = 3;
        }
        return coroutineSingletons;
    }
}
