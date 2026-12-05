package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MutableLiveData;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.instamart_base.store.StoreType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCarFailures$1", f = "InstamartWrapperUseCase.kt", l = {504}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartWrapperUseCase$listenForCarFailures$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42717a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f42718c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCarFailures$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCarFailures$1$1", f = "InstamartWrapperUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", LoggingConstants.FAILURE, "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.n, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42719a;
        public final /* synthetic */ h1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.d0 f42720c;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCarFailures$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCarFailures$1$1$1", f = "InstamartWrapperUseCase.kt", l = {514}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00701 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42721a;
            public final /* synthetic */ h1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00701(h1 h1Var, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = h1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00701(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00701) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f42721a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    this.f42721a = 1;
                    if (kotlinx.coroutines.n.l(3000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                in.swiggy.android.imCart.crouton.c cVar = this.b.a().s;
                cVar.b.f("");
                cVar.f52048a.f(false);
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h1 h1Var, kotlinx.coroutines.d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = h1Var;
            this.f42720c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f42720c, dVar);
            anonymousClass1.f42719a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            h1 h1Var = this.b;
            MutableLiveData mutableLiveData = h1Var.w;
            in.swiggy.android.imCart.n nVar = (in.swiggy.android.imCart.n) this.f42719a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (!Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a)) {
                if (Intrinsics.e(nVar, in.swiggy.android.imCart.j.f52371a)) {
                    mutableLiveData.setValue(Boolean.TRUE);
                } else if (nVar instanceof in.swiggy.android.imCart.m) {
                    in.swiggy.android.imCart.crouton.f fVarA = h1Var.a();
                    in.swiggy.android.imCart.m mVar = (in.swiggy.android.imCart.m) nVar;
                    String str = mVar.f52390a;
                    fVarA.getClass();
                    str.getClass();
                    in.swiggy.android.imCart.crouton.c cVar = fVarA.s;
                    cVar.getClass();
                    cVar.b.f(str);
                    cVar.f52048a.f(true);
                    in.swiggy.android.instamart.models.h hVar = h1Var.D;
                    String str2 = hVar != null ? hVar.f53999a : null;
                    String str3 = mVar.f52391c;
                    if (str3 == null) {
                        str3 = "-";
                    }
                    Pair pair = new Pair("itemId", str3);
                    Pair pair2 = new Pair("storeId", h1Var.f42836h.f(StoreType.PRIMARY));
                    Pair pair3 = new Pair("message", str);
                    Pair pair4 = new Pair("bl", "IM");
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    in.swiggy.android.feature.search.n nVar2 = h1Var.E;
                    ArrayList arrayList = nVar2 != null ? nVar2.b.w3 : null;
                    aVar.getClass();
                    h1Var.f42835g.a(h1Var.f42835g.v(9999, "Instamart", "impression-limit-exceeded", str2 == null ? "-" : str2, kotlin.collections.p0.i(pair, pair2, pair3, pair4, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)))));
                    kotlinx.coroutines.n.w(this.f42720c, kotlinx.coroutines.q1.f88180a, null, new C00701(h1Var, null), 2);
                } else {
                    if (!Intrinsics.e(nVar, in.swiggy.android.imCart.k.f52372a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    mutableLiveData.setValue(Boolean.FALSE);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartWrapperUseCase$listenForCarFailures$1(h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42718c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartWrapperUseCase$listenForCarFailures$1 instamartWrapperUseCase$listenForCarFailures$1 = new InstamartWrapperUseCase$listenForCarFailures$1(this.f42718c, dVar);
        instamartWrapperUseCase$listenForCarFailures$1.b = obj;
        return instamartWrapperUseCase$listenForCarFailures$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartWrapperUseCase$listenForCarFailures$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42717a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h1 h1Var = this.f42718c;
            kotlinx.coroutines.flow.j0 j0VarQ = h1Var.f42830a.q();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(h1Var, d0Var, null);
            this.b = null;
            this.f42717a = 1;
            if (kotlinx.coroutines.flow.i.h(j0VarQ, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
