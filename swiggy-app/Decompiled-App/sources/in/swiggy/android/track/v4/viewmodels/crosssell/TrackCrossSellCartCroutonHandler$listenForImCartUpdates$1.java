package in.swiggy.android.track.v4.viewmodels.crosssell;

import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import in.swiggy.android.imCart.j;
import in.swiggy.android.imCart.k;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.n;
import in.swiggy.android.track.v4.navigation.s;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1", f = "TrackCrossSellCartCroutonHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67473a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f67474c;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$1", f = "TrackCrossSellCartCroutonHandler.kt", l = {PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67475a;
        public final /* synthetic */ a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f67476c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, List list, d dVar) {
            super(2, dVar);
            this.b = aVar;
            this.f67476c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, this.f67476c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f67475a;
            if (i2 == 0) {
                l.b(obj);
                a aVar = this.b;
                j0 j0VarX = aVar.b.f67492a.x();
                com.bureau.base.extensions.a aVar2 = new com.bureau.base.extensions.a(25, aVar, this.f67476c);
                this.f67475a = 1;
                j0VarX.getClass();
                if (j0.l(j0VarX, aVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            p.e();
            return null;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$2", f = "TrackCrossSellCartCroutonHandler.kt", l = {112}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67477a;
        public final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(a aVar, d dVar) {
            super(2, dVar);
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass2(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f67477a;
            if (i2 == 0) {
                l.b(obj);
                a aVar = this.b;
                q0 q0VarD = aVar.b.f67492a.D();
                in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(aVar, 23);
                this.f67477a = 1;
                if (q0VarD.collect(dVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            p.e();
            return null;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$3", f = "TrackCrossSellCartCroutonHandler.kt", l = {246}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67478a;
        public final /* synthetic */ a b;

        /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$3$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1$3$1", f = "TrackCrossSellCartCroutonHandler.kt", l = {115}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<n, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f67479a;
            public /* synthetic */ Object b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ a f67480c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(a aVar, d dVar) {
                super(2, dVar);
                this.f67480c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f67480c, dVar);
                anonymousClass1.b = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((n) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objK;
                n nVar = (n) this.b;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f67479a;
                if (i2 == 0) {
                    l.b(obj);
                    this.b = null;
                    this.f67479a = 1;
                    a aVar = this.f67480c;
                    MutableLiveData mutableLiveData = aVar.f67483d;
                    if (Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a)) {
                        objK = Unit.f87273a;
                    } else {
                        if (Intrinsics.e(nVar, j.f52371a)) {
                            if (aVar.f67485f) {
                                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new s(true)));
                            } else {
                                aVar.f67487h.f67491c = true;
                            }
                        } else if (nVar instanceof m) {
                            objK = kotlinx.coroutines.n.k(new TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2(aVar, nVar, null), this);
                            if (objK != obj2) {
                                objK = Unit.f87273a;
                            }
                        } else {
                            if (!Intrinsics.e(nVar, k.f52372a)) {
                                p.j();
                                return null;
                            }
                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new s(false)));
                        }
                        objK = Unit.f87273a;
                    }
                    if (objK == obj2) {
                        return obj2;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(a aVar, d dVar) {
            super(2, dVar);
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass3(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f67478a;
            if (i2 == 0) {
                l.b(obj);
                a aVar = this.b;
                j0 j0VarQ = aVar.b.f67492a.q();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
                j0VarQ.getClass();
                this.f67478a = 1;
                if (i.h(j0VarQ, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            e.f("SharedFlow never completes, this call should never return.");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1(a aVar, List list, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f67474c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1 trackCrossSellCartCroutonHandler$listenForImCartUpdates$1 = new TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1(this.b, this.f67474c, dVar);
        trackCrossSellCartCroutonHandler$listenForImCartUpdates$1.f67473a = obj;
        return trackCrossSellCartCroutonHandler$listenForImCartUpdates$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackCrossSellCartCroutonHandler$listenForImCartUpdates$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f67473a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        List list = this.f67474c;
        a aVar = this.b;
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(aVar, list, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(aVar, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass3(aVar, null), 3);
        return Unit.f87273a;
    }
}
