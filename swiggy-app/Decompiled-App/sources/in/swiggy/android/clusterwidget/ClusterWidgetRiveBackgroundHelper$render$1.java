package in.swiggy.android.clusterwidget;

import android.content.Context;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import app.rive.runtime.kotlin.core.errors.RiveException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.ClusterWidgetRiveBackgroundHelper$render$1", f = "ClusterWidgetRiveBackgroundHelper.kt", l = {190, 54, 61}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ClusterWidgetRiveBackgroundHelper$render$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31097a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.rive.k f31098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.rive.j f31099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RiveAnimationView f31100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f31101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f31102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.clusterwidget.datamodel.d f31103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d0 f31104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f31105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f31106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f31107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f31108m;
    public final /* synthetic */ Function1 n;

    /* JADX INFO: renamed from: in.swiggy.android.clusterwidget.ClusterWidgetRiveBackgroundHelper$render$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.ClusterWidgetRiveBackgroundHelper$render$1$1", f = "ClusterWidgetRiveBackgroundHelper.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.rive.j f31109a;
        public final /* synthetic */ RiveAnimationView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f31110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function1 f31111d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(in.swiggy.android.rive.j jVar, RiveAnimationView riveAnimationView, d dVar, Function1 function1, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f31109a = jVar;
            this.b = riveAnimationView;
            this.f31110c = dVar;
            this.f31111d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f31109a, this.b, this.f31110c, this.f31111d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.rive.j jVar = this.f31109a;
            if (jVar != null) {
                jVar.b();
            }
            in.swiggy.android.rive.o.g(this.b);
            this.f31110c.invoke(null);
            Function1 function1 = this.f31111d;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.clusterwidget.ClusterWidgetRiveBackgroundHelper$render$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.ClusterWidgetRiveBackgroundHelper$render$1$2", f = "ClusterWidgetRiveBackgroundHelper.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RiveAnimationView f31112a;
        public final /* synthetic */ in.swiggy.android.clusterwidget.datamodel.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.a f31113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d0 f31114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.data.c f31115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f31116f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f31117g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.rive.j f31118h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.rive.k f31119i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f31120j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f31121k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ Function1 f31122l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ Function1 f31123m;
        public final /* synthetic */ d n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RiveAnimationView riveAnimationView, in.swiggy.android.clusterwidget.datamodel.d dVar, in.swiggy.android.tejas.feature.home.grid.service.a aVar, d0 d0Var, in.swiggy.android.tejas.feature.home.grid.service.data.c cVar, boolean z, boolean z2, in.swiggy.android.rive.j jVar, in.swiggy.android.rive.k kVar, boolean z3, Ref$ObjectRef ref$ObjectRef, Function1 function1, Function1 function2, d dVar2, kotlin.coroutines.d dVar3) {
            super(2, dVar3);
            this.f31112a = riveAnimationView;
            this.b = dVar;
            this.f31113c = aVar;
            this.f31114d = d0Var;
            this.f31115e = cVar;
            this.f31116f = z;
            this.f31117g = z2;
            this.f31118h = jVar;
            this.f31119i = kVar;
            this.f31120j = z3;
            this.f31121k = ref$ObjectRef;
            this.f31122l = function1;
            this.f31123m = function2;
            this.n = dVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f31112a, this.b, this.f31113c, this.f31114d, this.f31115e, this.f31116f, this.f31117g, this.f31118h, this.f31119i, this.f31120j, this.f31121k, this.f31122l, this.f31123m, this.n, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00e4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RiveException, IOException {
            in.swiggy.android.rive.j jVar;
            in.swiggy.android.rive.q qVar;
            AnonymousClass2 anonymousClass2;
            in.swiggy.android.rive.n nVarJ;
            Function1 function1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.rive.k kVar = this.f31119i;
            String str = kVar.f62928d;
            g1 g1Var = (g1) this.f31121k.f87429a;
            if (g1Var == null) {
                return Unit.f87273a;
            }
            RiveAnimationView riveAnimationView = this.f31112a;
            in.swiggy.android.rive.o.g(riveAnimationView);
            in.swiggy.android.tejas.feature.home.grid.service.data.c cVar = this.f31115e;
            boolean z = this.f31116f;
            in.swiggy.android.rive.j jVar2 = this.f31118h;
            if (this.f31120j) {
                in.swiggy.android.tejas.feature.home.grid.service.a aVar = this.f31113c;
                d0 d0Var = this.f31114d;
                in.swiggy.android.rive.q qVar2 = new in.swiggy.android.rive.q(aVar, d0Var);
                File file = new File(cVar.a(), null, qVar2, 2, null);
                boolean z2 = this.f31117g;
                ViewModelInstance viewModelInstanceCreateDefaultInstance = (!z2 || file.getViewModelCount() <= 0) ? null : file.getViewModelByIndex(0).createDefaultInstance();
                jVar = jVar2;
                RiveAnimationView.setRiveFile$default(riveAnimationView, file, kVar.b, kVar.f62926a, kVar.f62927c, true, z, null, null, in.swiggy.android.widget.rxcards.viewmodels.rdg.h.K(str), 192, null);
                if (z2) {
                    in.swiggy.android.rive.o.a(riveAnimationView, viewModelInstanceCreateDefaultInstance, jVar, d0Var);
                }
                qVar = qVar2;
            } else {
                jVar = jVar2;
                RiveAnimationView.setRiveBytes$default(riveAnimationView, cVar.a(), kVar.b, kVar.f62926a, kVar.f62927c, true, z, null, null, in.swiggy.android.widget.rxcards.viewmodels.rdg.h.K(str), 192, null);
                qVar = null;
            }
            if (jVar != null) {
                riveAnimationView.addEventListener(jVar.f62925e);
            }
            String str2 = kVar.f62927c;
            if (!z ? false : in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str2)) {
                Context context = riveAnimationView.getContext();
                context.getClass();
                anonymousClass2 = this;
                nVarJ = in.swiggy.android.swiggylynx.utils.f.j(context, riveAnimationView, str2, anonymousClass2.f31122l);
                if (nVarJ != null) {
                    nVarJ.b();
                }
                function1 = anonymousClass2.f31123m;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str2)));
                }
                anonymousClass2.n.invoke(new f(g1Var, jVar, qVar, nVarJ));
                return Unit.f87273a;
            }
            anonymousClass2 = this;
            nVarJ = null;
            function1 = anonymousClass2.f31123m;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str2)));
            }
            anonymousClass2.n.invoke(new f(g1Var, jVar, qVar, nVarJ));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterWidgetRiveBackgroundHelper$render$1(in.swiggy.android.tejas.feature.home.grid.service.a aVar, in.swiggy.android.rive.k kVar, in.swiggy.android.rive.j jVar, RiveAnimationView riveAnimationView, d dVar, Function1 function1, in.swiggy.android.clusterwidget.datamodel.d dVar2, d0 d0Var, boolean z, boolean z2, boolean z3, Ref$ObjectRef ref$ObjectRef, Function1 function2, kotlin.coroutines.d dVar3) {
        super(2, dVar3);
        this.b = aVar;
        this.f31098c = kVar;
        this.f31099d = jVar;
        this.f31100e = riveAnimationView;
        this.f31101f = dVar;
        this.f31102g = function1;
        this.f31103h = dVar2;
        this.f31104i = d0Var;
        this.f31105j = z;
        this.f31106k = z2;
        this.f31107l = z3;
        this.f31108m = ref$ObjectRef;
        this.n = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ClusterWidgetRiveBackgroundHelper$render$1(this.b, this.f31098c, this.f31099d, this.f31100e, this.f31101f, this.f31102g, this.f31103h, this.f31104i, this.f31105j, this.f31106k, this.f31107l, this.f31108m, this.n, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClusterWidgetRiveBackgroundHelper$render$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (kotlinx.coroutines.n.D(r2, r13, r20) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a8, code lost:
    
        if (kotlinx.coroutines.n.D(r4, r3, r20) == r1) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31097a;
        in.swiggy.android.rive.k kVar = this.f31098c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            ClusterWidgetRiveBackgroundHelper$render$1$invokeSuspend$$inlined$ioWith$1 clusterWidgetRiveBackgroundHelper$render$1$invokeSuspend$$inlined$ioWith$1 = new ClusterWidgetRiveBackgroundHelper$render$1$invokeSuspend$$inlined$ioWith$1(null, this.b, kVar);
            this.f31097a = 1;
            objD = kotlinx.coroutines.n.D(coroutineContextI, clusterWidgetRiveBackgroundHelper$render$1$invokeSuspend$$inlined$ioWith$1, this);
            if (objD != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            objD = obj;
        } else {
            if (i2 != 2 && i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.tejas.feature.home.grid.service.data.a aVar = (in.swiggy.android.tejas.feature.home.grid.service.data.a) objD;
        boolean z = aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.b;
        d dVar = this.f31101f;
        RiveAnimationView riveAnimationView = this.f31100e;
        if (z) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f31099d, riveAnimationView, dVar, this.f31102g, null);
            this.f31097a = 2;
        } else {
            if (!(aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar3 = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(riveAnimationView, this.f31103h, this.b, this.f31104i, (in.swiggy.android.tejas.feature.home.grid.service.data.c) aVar, this.f31105j, this.f31106k, this.f31099d, kVar, this.f31107l, this.f31108m, this.n, this.f31102g, dVar, null);
            this.f31097a = 3;
            coroutineSingletons = coroutineSingletons;
        }
    }
}
