package in.swiggy.android.tejas.feature.voiceDirections.useCase;

import in.swiggy.android.tejas.feature.voiceDirections.model.d;
import in.swiggy.android.tejas.feature.voiceDirections.repository.b;
import kotlinx.coroutines.flow.f0;
import okhttp3.MultipartBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final in.swiggy.android.tejas.feature.voiceDirections.repository.a voiceDirectionsRepository;

    public a(b bVar) {
        this.voiceDirectionsRepository = bVar;
    }

    public final f0 b(String str, in.swiggy.android.tejas.feature.voiceDirections.model.b bVar) {
        return new f0(new VoiceDirectionsUseCase$getS3UrlForDownload$2(this, str, bVar, null));
    }

    public final f0 c(String str) {
        return new f0(new VoiceDirectionsUseCase$getS3UrlForUpload$2(this, str, null));
    }

    public final f0 d(d dVar, MultipartBody.Part part) {
        return new f0(new VoiceDirectionsUseCase$uploadFileToS3$2(this, dVar, part, null));
    }
}
