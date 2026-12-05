package in.swiggy.android.activities;

import android.os.Bundle;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.ForceUpdateActivity$sendEarlyCrashEvents$1", f = "ForceUpdateActivity.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ForceUpdateActivity$sendEarlyCrashEvents$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ForceUpdateActivity f29769a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForceUpdateActivity$sendEarlyCrashEvents$1(ForceUpdateActivity forceUpdateActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29769a = forceUpdateActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ForceUpdateActivity$sendEarlyCrashEvents$1(this.f29769a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForceUpdateActivity$sendEarlyCrashEvents$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        ForceUpdateActivity forceUpdateActivity = this.f29769a;
        dagger.a aVar = forceUpdateActivity.f29767l;
        if (aVar == null) {
            Intrinsics.l("startUpConfig");
            throw null;
        }
        String value = ((StartupConfig) aVar.get()).getValue("early_crash_stack_trace", "");
        List listSplit$default = value != null ? StringsKt__StringsKt.split$default(value, new String[]{"\n"}, false, 0, 6, null) : null;
        List list = listSplit$default;
        if (list != null && !list.isEmpty()) {
            dagger.a aVar2 = forceUpdateActivity.f29767l;
            if (aVar2 == null) {
                Intrinsics.l("startUpConfig");
                throw null;
            }
            ((StartupConfig) aVar2.get()).setValue("early_crash_stack_trace", "");
            if (listSplit$default != null) {
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("early_crash_stack_trace", (String) it.next());
                    dagger.a aVar3 = forceUpdateActivity.n;
                    if (aVar3 == null) {
                        Intrinsics.l("newRelicPerformanceUtils");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.newrelic.b) aVar3.get()).h("early_crash_error", linkedHashMapT);
                }
            }
        }
        Bundle extras = forceUpdateActivity.getIntent().getExtras();
        String string = extras != null ? extras.getString(ForceUpdateActivity.z) : null;
        if (string != null) {
            LinkedHashMap linkedHashMapT2 = com.airbnb.lottie.compose.a.t("crash_recovery_from", string);
            dagger.a aVar4 = forceUpdateActivity.n;
            if (aVar4 == null) {
                Intrinsics.l("newRelicPerformanceUtils");
                throw null;
            }
            ((in.swiggy.android.analytics.newrelic.b) aVar4.get()).h("early_crash_recovery", linkedHashMapT2);
        }
        return Unit.f87273a;
    }
}
