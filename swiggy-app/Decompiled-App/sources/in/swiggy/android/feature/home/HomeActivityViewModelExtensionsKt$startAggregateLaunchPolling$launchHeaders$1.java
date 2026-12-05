package in.swiggy.android.feature.home;

import com.google.mlkit.vision.common.InputImage;
import defpackage.e;
import in.swiggy.android.mvvm.home.viewmodel.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1", f = "HomeActivityViewModelExtensions.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/feature/launch/model/network/d;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/feature/launch/model/network/d;"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.android.tejas.feature.launch.model.network.d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48949a;
    public final /* synthetic */ w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1(w wVar, d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$launchHeaders$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48949a;
        try {
            if (i2 == 0) {
                l.b(obj);
                w wVar = this.b;
                this.f48949a = 1;
                obj = wVar.f5();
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
            return (in.swiggy.android.tejas.feature.launch.model.network.d) obj;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
            return null;
        }
    }
}
