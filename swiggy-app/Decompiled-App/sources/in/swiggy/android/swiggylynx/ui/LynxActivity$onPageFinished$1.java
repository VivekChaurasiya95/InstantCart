package in.swiggy.android.swiggylynx.ui;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.swiggylynx.state.IMCartResponseResult;
import in.swiggy.android.swiggylynx.state.IMCartResponseStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.ui.LynxActivity$onPageFinished$1", f = "LynxActivity.kt", l = {1718}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LynxActivity$onPageFinished$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65921a;
    public final /* synthetic */ LynxActivity b;

    /* JADX INFO: renamed from: in.swiggy.android.swiggylynx.ui.LynxActivity$onPageFinished$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.ui.LynxActivity$onPageFinished$1$1", f = "LynxActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", APIConstants.PAYMENT_API_RESULT, "Lin/swiggy/android/swiggylynx/state/IMCartResponseResult;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<IMCartResponseResult, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f65922a;
        public final /* synthetic */ LynxActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LynxActivity lynxActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = lynxActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f65922a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((IMCartResponseResult) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SwiggyLynxWebView swiggyLynxWebView;
            String name;
            IMCartResponseResult iMCartResponseResult = (IMCartResponseResult) this.f65922a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (iMCartResponseResult.f65909a != IMCartResponseStatus.WAITING) {
                LynxActivity lynxActivity = this.b;
                if (!lynxActivity.A1 && (swiggyLynxWebView = lynxActivity.C0) != null) {
                    try {
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        swiggyLynxWebView.evaluateJavascript("javascript: ON_NATIVE_CART_READY(" + aVar.d(z1.f88597a, aVar.d(IMCartResponseResult.INSTANCE.serializer(), iMCartResponseResult)) + ")", null);
                    } catch (Exception e2) {
                        if (w.class.isAnonymousClass()) {
                            name = w.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = w.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, e2);
                    }
                    lynxActivity.A1 = true;
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxActivity$onPageFinished$1(LynxActivity lynxActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lynxActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LynxActivity$onPageFinished$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LynxActivity$onPageFinished$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65921a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            LynxActivity lynxActivity = this.b;
            dagger.a aVar = lynxActivity.V;
            if (aVar == null) {
                Intrinsics.l("imCartImprovementChangesUseCase");
                throw null;
            }
            e0 e0Var = ((in.swiggy.android.swiggylynx.usecase.c) aVar.get()).f66038h;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(lynxActivity, null);
            this.f65921a = 1;
            if (kotlinx.coroutines.flow.i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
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
