package in.swiggy.android.compose.instamart.error;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.error.InstamartComposeErrorAdapter$bind$1", f = "InstamartComposeErrorAdapter.kt", l = {52}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartComposeErrorAdapter$bind$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33134a;
    public final /* synthetic */ in.swiggy.android.viewmodelfactoryutils.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f33135c;

    /* JADX INFO: renamed from: in.swiggy.android.compose.instamart.error.InstamartComposeErrorAdapter$bind$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.error.InstamartComposeErrorAdapter$bind$1$1", f = "InstamartComposeErrorAdapter.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/dlsutils/state/a;", "it", "", "<anonymous>", "(Lin/swiggy/android/dlsutils/state/a;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.dlsutils.state.a, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f33136a;
        public final /* synthetic */ b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.viewmodelfactoryutils.d f33137c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, in.swiggy.android.viewmodelfactoryutils.d dVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.b = bVar;
            this.f33137c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f33137c, dVar);
            anonymousClass1.f33136a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.dlsutils.state.a) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.dlsutils.state.a aVar = (in.swiggy.android.dlsutils.state.a) this.f33136a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.b.c(this.f33137c, aVar);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartComposeErrorAdapter$bind$1(b bVar, in.swiggy.android.viewmodelfactoryutils.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f33135c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartComposeErrorAdapter$bind$1(this.f33135c, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartComposeErrorAdapter$bind$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33134a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.viewmodelfactoryutils.d dVar = this.b;
            c0 c0VarR3 = dVar.R3();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f33135c, dVar, null);
            this.f33134a = 1;
            if (kotlinx.coroutines.flow.i.h(c0VarR3, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
