package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.fragments.quickoverlay.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayActivityService$listenPDPEventsEvents$1", f = "QuickOverlayActivityService.kt", l = {553}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayActivityService$listenPDPEventsEvents$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29889a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayActivityService$listenPDPEventsEvents$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activityservices.impl.quickOverlayAnimation.QuickOverlayActivityService$listenPDPEventsEvents$1$1", f = "QuickOverlayActivityService.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/commons/utils/l;", "Lin/swiggy/android/fragments/quickoverlay/i;", "it", "", "<anonymous>", "(Lin/swiggy/android/commons/utils/l;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.commons.utils.l, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f29890a;
        public final /* synthetic */ g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(g gVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f29890a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.commons.utils.l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            g gVar = this.b;
            v vVar = gVar.b;
            in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) this.f29890a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (!lVar.b) {
                in.swiggy.android.fragments.quickoverlay.i iVar = (in.swiggy.android.fragments.quickoverlay.i) lVar.a();
                if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.a.f51476a)) {
                    vVar.m2.f(false);
                    vVar.n2.f(true);
                    vVar.l2.f(true);
                    vVar.g3.f(false);
                    vVar.f3.f(false);
                    gVar.i();
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.b.f51477a)) {
                    vVar.m2.f(false);
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.h.f51483a)) {
                    gVar.j();
                    v.D5(vVar, 1);
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.g.f51482a)) {
                    gVar.j();
                    v.D5(vVar, 2);
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.d.f51479a)) {
                    gVar.f29903a.finishAfterTransition();
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.e.f51480a)) {
                    if (!vVar.A0) {
                        gVar.b();
                    }
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.f.f51481a)) {
                    gVar.b();
                } else if (Intrinsics.e(iVar, in.swiggy.android.fragments.quickoverlay.c.f51478a)) {
                    in.swiggy.android.commonapp_kit.feature.header.location.a.a(gVar.f29906e, false, BusinessLine.Instamart, 4);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayActivityService$listenPDPEventsEvents$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayActivityService$listenPDPEventsEvents$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayActivityService$listenPDPEventsEvents$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29889a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            g gVar = this.b;
            j0 j0Var = gVar.b.V3;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(gVar, null);
            j0Var.getClass();
            this.f29889a = 1;
            if (kotlinx.coroutines.flow.i.h(j0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        defpackage.e.f("SharedFlow never completes, this call should never return.");
        return null;
    }
}
