package in.swiggy.android.mvvm.home.services;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$startAssetPrecacheWorker$1$1", f = "HomeActivityUIComponentService.kt", l = {1500, 1503}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityUIComponentService$startAssetPrecacheWorker$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57637a;
    public final /* synthetic */ o b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityUIComponentService$startAssetPrecacheWorker$1$1(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityUIComponentService$startAssetPrecacheWorker$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityUIComponentService$startAssetPrecacheWorker$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (kotlinx.coroutines.n.l(r3, r5) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57637a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
            this.f57637a = 1;
            Object objW = in.swiggy.android.commons.liteListing.g.b.w(this);
            if (objW != coroutineSingletons) {
                objW = Unit.f87273a;
            }
            if (objW != coroutineSingletons) {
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
        o oVar = this.b;
        AppCompatActivity appCompatActivity = oVar.f57674a;
        SharedPreferences sharedPreferencesS = oVar.s();
        in.swiggy.android.differentialapps.b bVarK = oVar.k();
        Object obj2 = oVar.l().get();
        obj2.getClass();
        new in.swiggy.android.mvvm.services.f(appCompatActivity, sharedPreferencesS, bVarK, (IFeatureFlags) obj2).l();
        return Unit.f87273a;
        in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.commons.liteListing.h hVar3 = in.swiggy.android.commons.liteListing.g.f31891a;
        if (hVar3.b && hVar3.f31892a.f31889d.f31900a) {
            long j2 = in.swiggy.android.commons.liteListing.g.f31891a.f31892a.f31889d.b;
            this.f57637a = 2;
        }
        o oVar2 = this.b;
        AppCompatActivity appCompatActivity2 = oVar2.f57674a;
        SharedPreferences sharedPreferencesS2 = oVar2.s();
        in.swiggy.android.differentialapps.b bVarK2 = oVar2.k();
        Object obj3 = oVar2.l().get();
        obj3.getClass();
        new in.swiggy.android.mvvm.services.f(appCompatActivity2, sharedPreferencesS2, bVarK2, (IFeatureFlags) obj3).l();
        return Unit.f87273a;
    }
}
