package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.buildingPhoto.BuildingPhotoStateManager$launchUploadFromFile$1", f = "BuildingPhotoStateManager.kt", l = {239, 265, 278}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class BuildingPhotoStateManager$launchUploadFromFile$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.voiceDirections.model.d f27918a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f27919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f27920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f27921e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildingPhotoStateManager$launchUploadFromFile$1(g gVar, File file, Uri uri, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f27919c = gVar;
        this.f27920d = file;
        this.f27921e = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BuildingPhotoStateManager$launchUploadFromFile$1(this.f27919c, this.f27920d, this.f27921e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildingPhotoStateManager$launchUploadFromFile$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b2, code lost:
    
        if (r0 == r6) goto L71;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        in.swiggy.android.tejas.feature.voiceDirections.model.d dVar;
        Object objA2;
        int iCode;
        File file = this.f27920d;
        g gVar = this.f27919c;
        Lazy lazy = gVar.f27951k;
        in.swiggy.address.formV2.repository.addressImages.b bVar = gVar.f27943c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Uri uri = this.f27921e;
        try {
            if (i2 == 0) {
                l.b(obj);
                String strK = ((in.swiggy.android.repositories.saveablecontexts.f) gVar.f27944d).K();
                strK.getClass();
                this.b = 1;
                objA = ((in.swiggy.address.formV2.repository.addressImages.c) bVar).f27873a.a("customer-app", "image/jpeg", strK, this);
                if (objA == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
                objA = obj;
            } else if (i2 == 2) {
                in.swiggy.android.tejas.feature.voiceDirections.model.d dVar2 = this.f27918a;
                l.b(obj);
                dVar = dVar2;
                objA2 = obj;
                Response response = (Response) objA2;
                iCode = response.code();
                if (200 <= iCode || iCode >= 205) {
                    throw new Exception("S3 upload failed: HTTP " + response.code());
                }
                in.swiggy.android.tejas.feature.voiceDirections.model.a fields = dVar.getFields();
                String bucket = fields != null ? fields.getBucket() : null;
                in.swiggy.android.tejas.feature.voiceDirections.model.a fields2 = dVar.getFields();
                gVar.N3(uri, UploadState.SUCCESS, w.n("s3://", bucket, RemoteSettings.FORWARD_SLASH_STRING, fields2 != null ? fields2.getKey() : null));
            } else {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
            dVar = (in.swiggy.android.tejas.feature.voiceDirections.model.d) objA;
            in.swiggy.android.tejas.feature.voiceDirections.model.a fields3 = dVar.getFields();
            String bucket2 = fields3 != null ? fields3.getBucket() : null;
            if (bucket2 == null || bucket2.length() == 0) {
                if (((Boolean) lazy.getF87262a()).booleanValue()) {
                    HashMap map = new HashMap();
                    map.put("type", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
                    map.put("missing_field", "bucket");
                    com.facebook.appevents.j.H("address_s3_invalid_upload_response", map);
                }
                throw new Exception("Bucket cannot be empty");
            }
            in.swiggy.android.tejas.feature.voiceDirections.model.a fields4 = dVar.getFields();
            String key = fields4 != null ? fields4.getKey() : null;
            if (key == null || key.length() == 0) {
                if (((Boolean) lazy.getF87262a()).booleanValue()) {
                    HashMap map2 = new HashMap();
                    map2.put("type", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
                    map2.put("missing_field", PayU3DS2Constants.KEY);
                    com.facebook.appevents.j.H("address_s3_invalid_upload_response", map2);
                }
                throw new Exception("Key cannot be empty");
            }
            MultipartBody.Part partCreateFormData = MultipartBody.Part.INSTANCE.createFormData("file", file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse("image/jpeg")));
            this.f27918a = dVar;
            this.b = 2;
            objA2 = ((in.swiggy.address.formV2.repository.addressImages.c) bVar).a(dVar, partCreateFormData, this);
            if (objA2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            Response response2 = (Response) objA2;
            iCode = response2.code();
            if (200 <= iCode) {
            }
            throw new Exception("S3 upload failed: HTTP " + response2.code());
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            LogInstrumentation.e("BuildingPhotoStateManager", "Upload failed for uri=" + uri, e3);
            gVar.N3(uri, UploadState.FAILED, null);
            gVar.f27949i.g("upload");
            this.f27918a = null;
            this.b = 3;
            k kVar = gVar.f27946f;
            Drawable drawableF = kVar.f(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp);
            drawableF.mutate().setTint(kVar.a(in.swiggy.android.dls.g.errorRed1));
            Object objEmit = gVar.o.emit(new in.swiggy.address.formV2.data.b(new in.swiggy.dls.componentkit.snackbar.datamodels.g("Photo couldn't be uploaded, please retry", (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableF, new com.swiggy.sand.badges.v1.a(12)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 4000L, false, (in.swiggy.android.dls.a) null, 84), AddressFromAnalyticsActions.BUILDING_PHOTO_UPLOAD_ERROR_SNEAK), this);
            if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objEmit = Unit.f87273a;
            }
        }
    }
}
