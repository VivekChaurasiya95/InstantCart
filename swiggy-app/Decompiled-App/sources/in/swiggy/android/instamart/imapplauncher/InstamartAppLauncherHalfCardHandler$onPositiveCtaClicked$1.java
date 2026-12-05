package in.swiggy.android.instamart.imapplauncher;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import defpackage.e;
import in.swiggy.android.utils.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.imapplauncher.InstamartAppLauncherHalfCardHandler$onPositiveCtaClicked$1", f = "InstamartAppLauncherHalfCardHandler.kt", l = {88}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartAppLauncherHalfCardHandler$onPositiveCtaClicked$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53948a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartAppLauncherHalfCardHandler$onPositiveCtaClicked$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartAppLauncherHalfCardHandler$onPositiveCtaClicked$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartAppLauncherHalfCardHandler$onPositiveCtaClicked$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53948a;
        d dVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            MutableLiveData mutableLiveData = dVar.f53962f;
            a aVar = new a(false, "enable_cta");
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(aVar);
                }
            } else if (mutableLiveData != null) {
                mutableLiveData.postValue(aVar);
            }
            s sVar = dVar.f53960d;
            this.f53948a = 1;
            if (sVar.i("IM", true, false, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        com.facebook.appevents.internal.e.P(dVar.f53959c, "user_consented_im_launch", Boolean.TRUE);
        return Unit.f87273a;
    }
}
