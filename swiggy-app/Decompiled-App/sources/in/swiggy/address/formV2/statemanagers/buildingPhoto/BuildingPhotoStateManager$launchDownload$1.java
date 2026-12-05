package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.buildingPhoto.BuildingPhotoStateManager$launchDownload$1", f = "BuildingPhotoStateManager.kt", l = {291}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class BuildingPhotoStateManager$launchDownload$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27916a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27917c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildingPhotoStateManager$launchDownload$1(g gVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f27917c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BuildingPhotoStateManager$launchDownload$1(this.b, this.f27917c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildingPhotoStateManager$launchDownload$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f27916a;
        g gVar = this.b;
        String str = this.f27917c;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.address.formV2.repository.addressImages.b bVar = gVar.f27943c;
                String strK = ((in.swiggy.android.repositories.saveablecontexts.f) gVar.f27944d).K();
                strK.getClass();
                this.f27916a = 1;
                obj = ((in.swiggy.address.formV2.repository.addressImages.c) bVar).f27873a.b("customer-app", "application/json; charset=utf-8", strK, new in.swiggy.android.tejas.feature.voiceDirections.model.b("address-images", str), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            String url = ((in.swiggy.android.tejas.feature.voiceDirections.model.c) obj).getUrl();
            if (url != null) {
                gVar.O3(str, LoadState.LOADED, url);
            } else {
                gVar.O3(str, LoadState.FAILED, null);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            LogInstrumentation.e("BuildingPhotoStateManager", "Download signed URL failed for uri=" + str, e3);
            gVar.O3(str, LoadState.FAILED, null);
            gVar.f27949i.g("download");
        }
        return Unit.f87273a;
    }
}
