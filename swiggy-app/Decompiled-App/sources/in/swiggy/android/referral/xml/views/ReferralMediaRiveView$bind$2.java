package in.swiggy.android.referral.xml.views;

import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.Artboard;
import app.rive.runtime.kotlin.core.File;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.composer.feature.referral.data.k0;
import in.swiggy.android.composer.feature.referral.data.l0;
import in.swiggy.android.composer.feature.referral.data.m0;
import in.swiggy.android.referral.databinding.g;
import in.swiggy.android.referral.i0;
import in.swiggy.android.referral.j0;
import in.swiggy.android.rive.o;
import in.swiggy.android.rive.p;
import in.swiggy.android.rive.r;
import in.swiggy.android.rive.s;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.referral.xml.views.ReferralMediaRiveView$bind$2", f = "ReferralMediaRiveView.kt", l = {86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralMediaRiveView$bind$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62706a;
    public final /* synthetic */ h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ReferralMediaRiveView f62707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f62708d;

    /* JADX INFO: renamed from: in.swiggy.android.referral.xml.views.ReferralMediaRiveView$bind$2$1, reason: invalid class name */
    @c(c = "in.swiggy.android.referral.xml.views.ReferralMediaRiveView$bind$2$1", f = "ReferralMediaRiveView.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/composer/feature/referral/data/m0;", "uiState", "", "<anonymous>", "(Lin/swiggy/android/composer/feature/referral/data/m0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<m0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f62709a;
        public final /* synthetic */ ReferralMediaRiveView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h0 f62710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function1 f62711d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h0 h0Var, ReferralMediaRiveView referralMediaRiveView, d dVar, Function1 function1) {
            super(2, dVar);
            this.b = referralMediaRiveView;
            this.f62710c = h0Var;
            this.f62711d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f62710c, this.b, dVar, this.f62711d);
            anonymousClass1.f62709a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((m0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r26v1 */
        /* JADX WARN: Type inference failed for: r26v2, types: [in.swiggy.android.referral.i0] */
        /* JADX WARN: Type inference failed for: r26v3 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? r26;
            m0 m0Var = (m0) this.f62709a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            h0 h0Var = this.f62710c;
            j0 j0Var = h0Var.f38230f;
            j0 j0Var2 = h0Var.f38228d;
            i0 i0Var = h0Var.f38235k;
            Function1 function1 = this.f62711d;
            ReferralMediaRiveView referralMediaRiveView = this.b;
            g gVar = referralMediaRiveView.f62705f;
            if (Intrinsics.e(m0Var, k0.f38245a)) {
                gVar.y.setVisibility(0);
                gVar.x.setVisibility(4);
                RiveAnimationView riveAnimationView = referralMediaRiveView.b;
                if (riveAnimationView != null) {
                    riveAnimationView.setVisibility(8);
                }
            } else if (m0Var instanceof l0) {
                gVar.y.setVisibility(8);
                gVar.x.setVisibility(4);
                p pVar = ((l0) m0Var).f38250a;
                in.swiggy.android.analytics.newrelic.b bVar = pVar.f62952k;
                String str = pVar.f62953l;
                RiveAnimationView riveAnimationView2 = referralMediaRiveView.b;
                if (riveAnimationView2 == null) {
                    i0Var.invoke();
                } else {
                    try {
                        o.g(riveAnimationView2);
                        a aVar = new a(riveAnimationView2, h0Var, function1);
                        referralMediaRiveView.f62702c = aVar;
                        riveAnimationView2.addEventListener(aVar);
                        coil3.svg.internal.a aVar2 = pVar.f62943a;
                        try {
                            if (aVar2 instanceof r) {
                                riveAnimationView2.setAssetLoader(null);
                                riveAnimationView2.setRiveBytes(((r) aVar2).b, pVar.b, pVar.f62944c, pVar.f62945d, pVar.f62946e, pVar.f62947f, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                            } else {
                                if (!(aVar2 instanceof s)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                s sVar = (s) aVar2;
                                File file = sVar.b;
                                String str2 = pVar.b;
                                String str3 = pVar.f62944c;
                                riveAnimationView2.setRiveFile(file, str2, str3, pVar.f62945d, pVar.f62946e, pVar.f62947f, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                                Artboard activeArtboard = riveAnimationView2.getController().getActiveArtboard();
                                activeArtboard.getClass();
                                activeArtboard.setViewModelInstance(sVar.f62956c);
                            }
                            for (Pair pair : pVar.f62951j) {
                                riveAnimationView2.setTextRunValue((String) pair.f87263a, (String) pair.b);
                            }
                            riveAnimationView2.setVisibility(0);
                            HashMap map = new HashMap();
                            map.put("isSuccess", "true");
                            map.put("asset", str);
                            bVar.a("rive_render", map);
                            j0Var2.invoke("create-ticket");
                            j0Var.invoke(Boolean.TRUE);
                        } catch (Throwable th) {
                            th = th;
                            r26 = obj;
                            w.k(new RuntimeException(th));
                            RiveAnimationView riveAnimationView3 = referralMediaRiveView.b;
                            if (riveAnimationView3 != null) {
                                o.g(riveAnimationView3);
                            }
                            bVar.a("rive_render", com.airbnb.lottie.compose.a.s("isSuccess", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, "asset", str));
                            r26.invoke();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r26 = i0Var;
                    }
                }
            } else {
                in.swiggy.android.composer.feature.referral.data.j0 j0Var3 = in.swiggy.android.composer.feature.referral.data.j0.f38240a;
                if (!Intrinsics.e(m0Var, j0Var3)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                gVar.y.setVisibility(8);
                gVar.x.setVisibility(0);
                RiveAnimationView riveAnimationView4 = referralMediaRiveView.b;
                if (riveAnimationView4 != null) {
                    riveAnimationView4.setVisibility(8);
                }
                if (!Intrinsics.e(referralMediaRiveView.f62703d, j0Var3)) {
                    j0Var2.invoke("share-ticket");
                    j0Var.invoke(Boolean.FALSE);
                }
            }
            referralMediaRiveView.f62703d = m0Var;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralMediaRiveView$bind$2(h0 h0Var, ReferralMediaRiveView referralMediaRiveView, d dVar, Function1 function1) {
        super(2, dVar);
        this.b = h0Var;
        this.f62707c = referralMediaRiveView;
        this.f62708d = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ReferralMediaRiveView$bind$2(this.b, this.f62707c, dVar, this.f62708d);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralMediaRiveView$bind$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62706a;
        if (i2 == 0) {
            l.b(obj);
            h0 h0Var = this.b;
            e0 e0Var = h0Var.f38226a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(h0Var, this.f62707c, null, this.f62708d);
            this.f62706a = 1;
            if (i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
