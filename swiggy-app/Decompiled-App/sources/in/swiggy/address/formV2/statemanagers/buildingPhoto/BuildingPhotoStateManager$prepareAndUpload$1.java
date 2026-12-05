package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import android.net.Uri;
import androidx.compose.ui.graphics.layer.m;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.buildingPhoto.BuildingPhotoStateManager$prepareAndUpload$1", f = "BuildingPhotoStateManager.kt", l = {215}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class BuildingPhotoStateManager$prepareAndUpload$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f27922a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f27923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f27924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildingPhotoStateManager$prepareAndUpload$1(g gVar, Uri uri, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f27923c = gVar;
        this.f27924d = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BuildingPhotoStateManager$prepareAndUpload$1(this.f27923c, this.f27924d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildingPhotoStateManager$prepareAndUpload$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File file;
        g gVar = this.f27923c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Uri uri = this.f27924d;
        try {
            if (i2 == 0) {
                l.b(obj);
                File fileN = m.n(gVar.f27945e, uri);
                if (fileN.length() <= 10485760) {
                    Uri uriFromFile = Uri.fromFile(fileN);
                    q0 q0Var = gVar.f27952l;
                    Collection collection = (Collection) q0Var.getValue();
                    uriFromFile.getClass();
                    q0Var.l(null, CollectionsKt.k0(new a(uriFromFile, UploadState.UPLOADING, null), collection));
                    gVar.L3(uriFromFile, fileN);
                    return Unit.f87273a;
                }
                this.f27922a = fileN;
                this.b = 1;
                if (g.J3(gVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                file = fileN;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file = this.f27922a;
                l.b(obj);
            }
            file.deleteOnExit();
            return Unit.f87273a;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            LogInstrumentation.e("BuildingPhotoStateManager", "Failed to prepare image for " + uri, e3);
        }
    }
}
