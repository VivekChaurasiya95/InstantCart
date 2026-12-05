package in.swiggy.android.mvvm.home.services;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$askRating$1", f = "HomeActivityUIComponentService.kt", l = {1093}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityUIComponentService$askRating$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57630a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$askRating$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$askRating$1$1", f = "HomeActivityUIComponentService.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.play.core.review.b f57631a;
        public final /* synthetic */ o b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.google.android.play.core.review.b bVar, o oVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f57631a = bVar;
            this.b = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f57631a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            o oVar = this.b;
            AppCompatActivity appCompatActivity = oVar.f57674a;
            in.swiggy.android.analytics.interfaces.a aVarO = oVar.o();
            SharedPreferences sharedPreferencesS = oVar.s();
            in.swiggy.android.differentialapps.b bVarK = oVar.k();
            in.swiggy.android.analytics.newrelic.b bVar = oVar.U;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            Object obj2 = oVar.q().get();
            obj2.getClass();
            in.swiggy.android.overlay.handler.b bVar2 = (in.swiggy.android.overlay.handler.b) obj2;
            in.swiggy.android.commons.utils.a aVar = oVar.y;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            in.swiggy.android.discovery.utils.b.c(this.f57631a, appCompatActivity, aVarO, sharedPreferencesS, bVarK, bVar, bVar2, false, ((in.swiggy.android.dependencyconfig.d) aVar).a());
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityUIComponentService$askRating$1(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityUIComponentService$askRating$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityUIComponentService$askRating$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57630a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o oVar = this.b;
            com.google.android.play.core.review.b bVarD = com.payu.otpparser.d.D(oVar.f57674a);
            z zVarW2 = in.swiggy.android.commons.utils.f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(bVarD, oVar, null);
            this.f57630a = 1;
            if (kotlinx.coroutines.n.D(zVarW2, anonymousClass1, this) == coroutineSingletons) {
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
