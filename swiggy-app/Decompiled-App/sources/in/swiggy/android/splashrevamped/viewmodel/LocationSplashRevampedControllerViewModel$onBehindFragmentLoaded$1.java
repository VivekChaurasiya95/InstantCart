package in.swiggy.android.splashrevamped.viewmodel;

import com.facebook.appevents.j;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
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
@c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {362, 364, 365}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64669a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f64670a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.f64670a = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f64670a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f64670a.C0.setValue(new Integer(in.swiggy.android.splash_revamped.c.end));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r1, r9) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64669a;
        a aVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.c4().get())).a()) || aVar.O || j.C(Boolean.valueOf(aVar.g4().b())) || j.C(Boolean.valueOf(aVar.g4().a()))) {
                this.f64669a = 1;
                if (n.l(300L, this) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            z zVarW2 = f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
            this.f64669a = 3;
        } else {
            if (i2 != 3) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        this.f64669a = 2;
        if (a.Y3(aVar, this) != coroutineSingletons) {
            z zVarW3 = f.b().w2();
            AnonymousClass1 anonymousClass2 = new AnonymousClass1(aVar, null);
            this.f64669a = 3;
        }
        return coroutineSingletons;
    }
}
