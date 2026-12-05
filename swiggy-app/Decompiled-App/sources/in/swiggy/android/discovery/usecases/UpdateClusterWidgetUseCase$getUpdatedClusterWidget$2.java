package in.swiggy.android.discovery.usecases;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2", f = "UpdateClusterWidgetUseCase.kt", l = {39, 40}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42759a;
    public final /* synthetic */ a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f42760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f42761d;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2$1", f = "UpdateClusterWidgetUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42762a;
        public final /* synthetic */ Function1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.viewmodelfactoryutils.model.c f42763c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, in.swiggy.android.viewmodelfactoryutils.model.c cVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = function1;
            this.f42763c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f42763c, dVar);
            anonymousClass1.f42762a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f42762a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (kotlinx.coroutines.n.u(d0Var)) {
                this.b.invoke(this.f42763c);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2(a2 a2Var, String str, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = a2Var;
        this.f42760c = str;
        this.f42761d = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2(this.b, this.f42760c, this.f42761d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0078, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r4, r9) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42759a;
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
        a2 a2Var = this.b;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) a2Var.b).f85010f.getValue()).f84864a;
        Uri uri = Uri.parse(this.f42760c);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.getClass();
        in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "lat", String.valueOf(eVar.f85061a));
        in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "lng", String.valueOf(eVar.b));
        String string = builderBuildUpon.build().toString();
        string.getClass();
        this.f42759a = 1;
        obj = a2.a(a2Var, string, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f42761d, (in.swiggy.android.viewmodelfactoryutils.model.c) obj, null);
        this.f42759a = 2;
    }
}
