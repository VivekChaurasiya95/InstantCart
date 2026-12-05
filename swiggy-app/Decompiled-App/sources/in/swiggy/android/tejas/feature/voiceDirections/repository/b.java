package in.swiggy.android.tejas.feature.voiceDirections.repository;

import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {

    @NotNull
    private final in.swiggy.android.tejas.feature.voiceDirections.api.a voiceDirectionsApi;

    public b(in.swiggy.android.tejas.feature.voiceDirections.api.a aVar) {
        this.voiceDirectionsApi = aVar;
    }

    public final Object a(String str, d dVar) {
        return this.voiceDirectionsApi.a(str, dVar);
    }

    public final Object b(String str, in.swiggy.android.tejas.feature.voiceDirections.model.b bVar, ContinuationImpl continuationImpl) {
        return this.voiceDirectionsApi.b("customer-app", "application/json", str, bVar, continuationImpl);
    }

    public final Object c(String str, ContinuationImpl continuationImpl) {
        return this.voiceDirectionsApi.d("customer-app", "application/json", str, continuationImpl);
    }

    public final Object d(in.swiggy.android.tejas.feature.voiceDirections.model.d dVar, MultipartBody.Part part, ContinuationImpl continuationImpl) {
        String xAmzSignature;
        String xAmzDate;
        String xAmzCredential;
        String xAmzAlgorithm;
        String policy;
        String key;
        String bucket;
        String contentType;
        in.swiggy.android.tejas.feature.voiceDirections.api.a aVar = this.voiceDirectionsApi;
        String url = dVar.getUrl();
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields = dVar.getFields();
        RequestBody requestBodyCreate = null;
        RequestBody requestBodyCreate2 = (fields == null || (contentType = fields.getContentType()) == null) ? null : RequestBody.INSTANCE.create(contentType, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields2 = dVar.getFields();
        RequestBody requestBodyCreate3 = (fields2 == null || (bucket = fields2.getBucket()) == null) ? null : RequestBody.INSTANCE.create(bucket, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields3 = dVar.getFields();
        RequestBody requestBodyCreate4 = (fields3 == null || (key = fields3.getKey()) == null) ? null : RequestBody.INSTANCE.create(key, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields4 = dVar.getFields();
        RequestBody requestBodyCreate5 = (fields4 == null || (policy = fields4.getPolicy()) == null) ? null : RequestBody.INSTANCE.create(policy, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields5 = dVar.getFields();
        RequestBody requestBodyCreate6 = (fields5 == null || (xAmzAlgorithm = fields5.getXAmzAlgorithm()) == null) ? null : RequestBody.INSTANCE.create(xAmzAlgorithm, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields6 = dVar.getFields();
        RequestBody requestBodyCreate7 = (fields6 == null || (xAmzCredential = fields6.getXAmzCredential()) == null) ? null : RequestBody.INSTANCE.create(xAmzCredential, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields7 = dVar.getFields();
        RequestBody requestBodyCreate8 = (fields7 == null || (xAmzDate = fields7.getXAmzDate()) == null) ? null : RequestBody.INSTANCE.create(xAmzDate, MediaType.INSTANCE.get("text/plain"));
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields8 = dVar.getFields();
        if (fields8 != null && (xAmzSignature = fields8.getXAmzSignature()) != null) {
            requestBodyCreate = RequestBody.INSTANCE.create(xAmzSignature, MediaType.INSTANCE.get("text/plain"));
        }
        return aVar.c(url, requestBodyCreate2, requestBodyCreate3, requestBodyCreate4, requestBodyCreate5, requestBodyCreate6, requestBodyCreate7, requestBodyCreate8, requestBodyCreate, part, continuationImpl);
    }
}
