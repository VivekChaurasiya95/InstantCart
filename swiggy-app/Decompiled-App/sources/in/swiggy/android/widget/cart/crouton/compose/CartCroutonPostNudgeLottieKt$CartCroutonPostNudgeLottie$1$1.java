package in.swiggy.android.widget.cart.crouton.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1", f = "CartCroutonPostNudgeLottie.kt", l = {59, 61, SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69070a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f69071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f69072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f69073e;

    /* JADX INFO: renamed from: in.swiggy.android.widget.cart.crouton.compose.CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1$2", f = "CartCroutonPostNudgeLottie.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Float, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ float f69074a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f69074a = ((Number) obj).floatValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Float.valueOf(((Number) obj).floatValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f2 = this.f69074a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(f2 >= 1.0f);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.cart.crouton.compose.CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1$4", f = "CartCroutonPostNudgeLottie.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass4 extends SuspendLambda implements Function2<Float, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ float f69075a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(2, dVar);
            anonymousClass4.f69075a = ((Number) obj).floatValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create(Float.valueOf(((Number) obj).floatValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f2 = this.f69075a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(f2 >= 1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1(boolean z, Function1 function1, com.airbnb.lottie.compose.f fVar, com.airbnb.lottie.compose.f fVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f69071c = function1;
        this.f69072d = fVar;
        this.f69073e = fVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1(this.b, this.f69071c, this.f69072d, this.f69073e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r8 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r8 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r7.f69071c.invoke(r7) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69070a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                ((Number) obj).floatValue();
            } else if (i2 == 2) {
                kotlin.l.b(obj);
                ((Number) obj).floatValue();
            } else {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (this.b) {
            f0 f0VarY = androidx.compose.runtime.t.y(new in.swiggy.address.ui.editaddressV2.a(this.f69072d, 11));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.f69070a = 1;
            obj = kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this);
        } else {
            f0 f0VarY2 = androidx.compose.runtime.t.y(new in.swiggy.address.ui.editaddressV2.a(this.f69073e, 12));
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(2, null);
            this.f69070a = 2;
            obj = kotlinx.coroutines.flow.i.l(f0VarY2, anonymousClass4, this);
        }
        return coroutineSingletons;
        this.f69070a = 3;
    }
}
