package in.swiggy.android.widget.lottie.compose;

import app.rive.runtime.kotlin.core.File;
import in.swiggy.android.rive.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.lottie.compose.LottieGridComposeViewModel$downloadRiveBytes$1", f = "LottieGridComposeViewModel.kt", l = {184, 186}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LottieGridComposeViewModel$downloadRiveBytes$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74737a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f74738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f74739d;

    /* JADX INFO: renamed from: in.swiggy.android.widget.lottie.compose.LottieGridComposeViewModel$downloadRiveBytes$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.lottie.compose.LottieGridComposeViewModel$downloadRiveBytes$1$1", f = "LottieGridComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m f74740a;
        public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.data.c f74741c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(m mVar, in.swiggy.android.tejas.feature.home.grid.service.a aVar, in.swiggy.android.tejas.feature.home.grid.service.data.c cVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f74740a = mVar;
            this.b = aVar;
            this.f74741c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f74740a, this.b, this.f74741c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File file;
            q qVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            m mVar = this.f74740a;
            q0 q0Var = mVar.F;
            boolean z = mVar.v;
            in.swiggy.android.tejas.feature.home.grid.service.data.c cVar = this.f74741c;
            if (z) {
                q qVar2 = new q(this.b, (d0) mVar.H.getF87262a());
                mVar.I = qVar2;
                file = new File(cVar.a(), null, qVar2, 2, null);
                qVar = qVar2;
            } else {
                file = null;
                qVar = null;
            }
            Object value = q0Var.getValue();
            a aVar = value instanceof a ? (a) value : null;
            if (aVar == null) {
                return Unit.f87273a;
            }
            byte[] bArrA = cVar.a();
            String str = aVar.f74742c;
            String str2 = aVar.f74743d;
            String str3 = aVar.f74747h;
            String str4 = aVar.f74748i;
            String str5 = aVar.f74749j;
            boolean z2 = aVar.f74750k;
            String str6 = aVar.f74751l;
            String str7 = aVar.f74752m;
            String str8 = aVar.n;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = aVar.o;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = aVar.p;
            str.getClass();
            str2.getClass();
            str8.getClass();
            aVar2.getClass();
            aVar3.getClass();
            a aVar4 = new a(str, str2, bArrA, file, qVar, str3, str4, str5, z2, str6, str7, str8, aVar2, aVar3);
            q0Var.getClass();
            q0Var.l(null, aVar4);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieGridComposeViewModel$downloadRiveBytes$1(in.swiggy.android.tejas.feature.home.grid.service.a aVar, a aVar2, m mVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f74738c = aVar2;
        this.f74739d = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LottieGridComposeViewModel$downloadRiveBytes$1(this.b, this.f74738c, this.f74739d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LottieGridComposeViewModel$downloadRiveBytes$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r5, r7) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74737a;
        in.swiggy.android.tejas.feature.home.grid.service.a aVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = this.f74738c.f74743d;
            this.f74737a = 1;
            obj = aVar.a(str, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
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
        in.swiggy.android.tejas.feature.home.grid.service.data.a aVar2 = (in.swiggy.android.tejas.feature.home.grid.service.data.a) obj;
        if (aVar2 instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f74739d, aVar, (in.swiggy.android.tejas.feature.home.grid.service.data.c) aVar2, null);
            this.f74737a = 2;
        }
        return Unit.f87273a;
    }
}
