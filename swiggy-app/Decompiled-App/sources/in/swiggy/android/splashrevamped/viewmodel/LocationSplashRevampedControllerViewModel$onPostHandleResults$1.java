package in.swiggy.android.splashrevamped.viewmodel;

import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.discovery.viewmodels.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$onPostHandleResults$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {326}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationSplashRevampedControllerViewModel$onPostHandleResults$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64671a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$onPostHandleResults$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$onPostHandleResults$1$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f64672a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.f64672a = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f64672a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            a aVar = this.f64672a;
            if (((in.swiggy.android.discovery.datamanager.c) aVar.G).q()) {
                i iVar = (i) aVar.e4();
                iVar.getClass();
                iVar.y = "HomeActivity";
                ((i) aVar.e4()).k();
            }
            if (aVar.i4()) {
                aVar.S.W(Unit.f87273a);
            } else {
                aVar.C0.setValue(new Integer(in.swiggy.android.splash_revamped.c.middle));
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSplashRevampedControllerViewModel$onPostHandleResults$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationSplashRevampedControllerViewModel$onPostHandleResults$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationSplashRevampedControllerViewModel$onPostHandleResults$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64671a;
        if (i2 == 0) {
            l.b(obj);
            z zVarW2 = f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, null);
            this.f64671a = 1;
            if (n.D(zVarW2, anonymousClass1, this) == coroutineSingletons) {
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
