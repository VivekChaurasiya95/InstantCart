package in.swiggy.android.feature.moengage;

import android.app.Application;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.feature.moengage.MoEngageUtil$sendAppInstallClickstreamEvent$1", f = "MoEngageUtil.kt", l = {227}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MoEngageUtil$sendAppInstallClickstreamEvent$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49621a;
    public final /* synthetic */ Application b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f49622c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoEngageUtil$sendAppInstallClickstreamEvent$1(Application application, in.swiggy.android.analytics.interfaces.a aVar, d dVar) {
        super(2, dVar);
        this.b = application;
        this.f49622c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new MoEngageUtil$sendAppInstallClickstreamEvent$1(this.b, this.f49622c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MoEngageUtil$sendAppInstallClickstreamEvent$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49621a;
        try {
            if (i2 == 0) {
                l.b(obj);
                dagger.a aVar = b.f49623a;
                Application application = this.b;
                this.f49621a = 1;
                obj = b.a(application, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            this.f49622c.a(this.f49622c.f(9999, "swiggy_application", "app-install", "-", (String) obj));
        } catch (Exception e2) {
            w.l("MoEngageUtil", e2);
        }
        return Unit.f87273a;
    }
}
