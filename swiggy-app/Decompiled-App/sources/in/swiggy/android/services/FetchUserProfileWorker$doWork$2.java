package in.swiggy.android.services;

import androidx.work.m;
import androidx.work.p;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.user.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.FetchUserProfileWorker$doWork$2", f = "FetchUserProfileWorker.kt", l = {142}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class FetchUserProfileWorker$doWork$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f64276a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FetchUserProfileWorker f64277c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserProfileWorker$doWork$2(FetchUserProfileWorker fetchUserProfileWorker, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64277c = fetchUserProfileWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FetchUserProfileWorker$doWork$2(this.f64277c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FetchUserProfileWorker$doWork$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        FetchUserProfileWorker fetchUserProfileWorker = this.f64277c;
        in.swiggy.android.repositories.interfaces.a aVar = fetchUserProfileWorker.f64271g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                w.e("FetchUserProfileWorker", "user.isLoggedIn " + ((in.swiggy.android.repositories.saveablecontexts.f) aVar).T() + " user.customerId " + ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t());
                if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
                    w.e("FetchUserProfileWorker", "Skipping fetch, because user is not logged in");
                    return new m(FetchUserProfileWorker.d(fetchUserProfileWorker, "Skipping fetch, because user is not logged in"));
                }
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ref$ObjectRef2.f87429a = p.b();
                androidx.work.g inputData = fetchUserProfileWorker.getInputData();
                inputData.getClass();
                boolean zA = inputData.a("FetchUserProfileWorker.isSilentSession");
                String strB = inputData.b(AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE);
                if (strB == null) {
                    strB = "";
                }
                String strB2 = inputData.b("deviceModelName");
                if (strB2 == null) {
                    strB2 = "";
                }
                kotlinx.coroutines.flow.g gVarB = fetchUserProfileWorker.f64272h.b(new k(strB, strB2, zA));
                e eVar = new e(fetchUserProfileWorker, ref$ObjectRef2);
                this.f64276a = ref$ObjectRef2;
                this.b = 1;
                if (gVarB.collect(eVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = this.f64276a;
                l.b(obj);
            }
            return (p) ref$ObjectRef.f87429a;
        } catch (Throwable th) {
            w.l("FetchUserProfileWorker", th);
            String message = th.getMessage();
            return new m(FetchUserProfileWorker.d(fetchUserProfileWorker, message != null ? message : ""));
        }
    }
}
