package in.swiggy.android.mvvm.viewmodels.address;

import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.common.MlKitException;
import defpackage.w;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import okhttp3.MultipartBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$uploadFileOnS3Server$1", f = "VoiceDirectionsViewModel.kt", l = {364}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsViewModel$uploadFileOnS3Server$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58023a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.voiceDirections.model.d f58024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultipartBody.Part f58025d;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$uploadFileOnS3Server$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$uploadFileOnS3Server$1$1", f = "VoiceDirectionsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lretrofit2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Response<Unit>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f58026a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f58026a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Response) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.tejas.feature.voiceDirections.model.a fields;
            in.swiggy.android.tejas.feature.voiceDirections.model.a fields2;
            Response response = (Response) this.f58026a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            boolean zEquals = new Integer(response.code()).equals(new Integer(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS));
            String key = null;
            k kVar = this.b;
            if (zEquals) {
                Function2 function2 = kVar.f58060j;
                in.swiggy.android.tejas.feature.voiceDirections.model.d dVar = kVar.H;
                String bucket = (dVar == null || (fields2 = dVar.getFields()) == null) ? null : fields2.getBucket();
                String str = File.separator;
                if (dVar != null && (fields = dVar.getFields()) != null) {
                    key = fields.getKey();
                }
                function2.invoke(w.n("s3://", bucket, str, key), Boolean.FALSE);
            } else {
                LinkedHashMap linkedHashMapI = p0.i(new Pair("voice_directions_error", new Integer(response.code())));
                in.swiggy.android.analytics.newrelic.b bVar = kVar.X;
                if (bVar == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                bVar.h("voice_direction_upload_error", linkedHashMapI);
                in.swiggy.android.commons.utils.w.e("k", response.message());
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$uploadFileOnS3Server$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsViewModel$uploadFileOnS3Server$1$2", f = "VoiceDirectionsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "", "", "it", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f58027a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(k kVar, kotlin.coroutines.d dVar) {
            super(3, dVar);
            this.f58027a = kVar;
        }

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass2(this.f58027a, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f58027a.f58062l.invoke(Boolean.FALSE);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsViewModel$uploadFileOnS3Server$1(k kVar, in.swiggy.android.tejas.feature.voiceDirections.model.d dVar, MultipartBody.Part part, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = kVar;
        this.f58024c = dVar;
        this.f58025d = part;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoiceDirectionsViewModel$uploadFileOnS3Server$1(this.b, this.f58024c, this.f58025d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsViewModel$uploadFileOnS3Server$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58023a;
        k kVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.feature.voiceDirections.useCase.a aVar = kVar.T;
            if (aVar == null) {
                Intrinsics.l("voiceDirectionsUseCase");
                throw null;
            }
            this.f58023a = 1;
            obj = aVar.d(this.f58024c, this.f58025d);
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
        kotlinx.coroutines.flow.i.o(new n(new q((kotlinx.coroutines.flow.g) obj, new AnonymousClass1(kVar, null), 3), new AnonymousClass2(kVar, null), 0), ViewModelKt.getViewModelScope(kVar));
        return Unit.f87273a;
    }
}
