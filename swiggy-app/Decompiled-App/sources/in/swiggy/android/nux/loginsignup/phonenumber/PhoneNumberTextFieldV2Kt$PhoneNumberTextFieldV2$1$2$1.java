package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.compose.runtime.h1;
import androidx.compose.ui.focus.r;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1", f = "PhoneNumberTextFieldV2.kt", l = {69}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60770a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f60771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f60772d;

    /* JADX INFO: renamed from: in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1$1", f = "PhoneNumberTextFieldV2.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f60773a;
        public final /* synthetic */ r b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h1 f60774c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(r rVar, h1 h1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = rVar;
            this.f60774c = h1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f60774c, dVar);
            anonymousClass1.f60773a = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f60773a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (z && ((Lifecycle.State) this.f60774c.getValue()).isAtLeast(Lifecycle.State.RESUMED)) {
                r.a(this.b);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1(k kVar, h1 h1Var, r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f60771c = h1Var;
        this.f60772d = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1(this.b, this.f60771c, this.f60772d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60770a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h1 h1Var = this.f60771c;
            if (((Lifecycle.State) h1Var.getValue()).isAtLeast(Lifecycle.State.RESUMED)) {
                q0 q0Var = this.b.B2;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f60772d, h1Var, null);
                this.f60770a = 1;
                if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
