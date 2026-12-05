package in.swiggy.android.accounts.fragmentservices.impl;

import android.app.Activity;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.fragmentservices.impl.AccountFragmentService$checkForUpdate$1", f = "AccountFragmentService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/apputils/appUpdate/d;", "it", "", "<anonymous>", "(Lin/swiggy/android/apputils/appUpdate/d;)V"}, k = 3, mv = {2, 2, 0})
final class AccountFragmentService$checkForUpdate$1 extends SuspendLambda implements Function2<in.swiggy.android.apputils.appUpdate.d, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f29586a;
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountFragmentService$checkForUpdate$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AccountFragmentService$checkForUpdate$1 accountFragmentService$checkForUpdate$1 = new AccountFragmentService$checkForUpdate$1(this.b, dVar);
        accountFragmentService$checkForUpdate$1.f29586a = obj;
        return accountFragmentService$checkForUpdate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccountFragmentService$checkForUpdate$1) create((in.swiggy.android.apputils.appUpdate.d) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.apputils.appUpdate.d dVar = (in.swiggy.android.apputils.appUpdate.d) this.f29586a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (dVar instanceof in.swiggy.android.apputils.appUpdate.c) {
            com.google.android.play.core.appupdate.a aVar = ((in.swiggy.android.apputils.appUpdate.c) dVar).f30280a;
            f fVar = this.b;
            m mVar = fVar.f29601l;
            in.swiggy.android.apputils.appUpdate.e eVar = fVar.x;
            int i2 = aVar.b;
            int i3 = aVar.f22615c;
            if (i2 == 2 && aVar.a(0)) {
                in.swiggy.android.constants.f.f39054a = true;
                if (fVar.L) {
                    Activity activity = mVar.getActivity();
                    activity.getClass();
                    eVar.d(activity, 1001);
                }
            }
            if (i3 == 1) {
                in.swiggy.android.constants.f.f39055c = true;
                if (fVar.L) {
                    Activity activity2 = mVar.getActivity();
                    activity2.getClass();
                    eVar.d(activity2, 1001);
                }
            }
            if (i3 == 2) {
                in.swiggy.android.constants.f.f39055c = true;
            }
            if (i3 == 11) {
                in.swiggy.android.constants.f.b = true;
                if (fVar.L) {
                    dagger.a aVar2 = fVar.D;
                    if (aVar2 == null) {
                        Intrinsics.l("analyticsSDK");
                        throw null;
                    }
                    com.google.android.material.internal.l lVarA = ((in.swiggy.android.analytics_sdk.a) aVar2.get()).a();
                    if (fVar.y == null) {
                        Intrinsics.l("buildConfigDataProvider");
                        throw null;
                    }
                    String strValueOf = String.valueOf(1895);
                    strValueOf.getClass();
                    ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new com.moengage.richnotification.internal.builder.a(strValueOf, 10));
                    eVar.c();
                }
            }
            fVar.L = false;
        } else if (dVar instanceof in.swiggy.android.apputils.appUpdate.a) {
            w.e("f", "checkForUpdate: InstallStateChanged - handled in Fragment");
        } else {
            if (!(dVar instanceof in.swiggy.android.apputils.appUpdate.b)) {
                p.j();
                return null;
            }
            w.e("f", "getAppUpdateInfo() failed!: " + ((in.swiggy.android.apputils.appUpdate.b) dVar).f30279a);
        }
        return Unit.f87273a;
    }
}
