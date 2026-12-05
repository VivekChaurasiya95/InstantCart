package in.swiggy.android.tejas.network.kotlinxSerialization;

import java.io.IOException;
import kotlinx.serialization.h;
import kotlinx.serialization.k;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends e {

    @NotNull
    private final k format;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        kVar.getClass();
        this.format = kVar;
    }

    @Override // in.swiggy.android.tejas.network.kotlinxSerialization.e
    public final Object a(kotlinx.serialization.b bVar, ResponseBody responseBody) throws IOException {
        bVar.getClass();
        responseBody.getClass();
        return ((kotlinx.serialization.json.b) this.format).b(responseBody.string(), bVar);
    }

    @Override // in.swiggy.android.tejas.network.kotlinxSerialization.e
    public final k b() {
        return this.format;
    }

    @Override // in.swiggy.android.tejas.network.kotlinxSerialization.e
    public final RequestBody d(MediaType mediaType, h hVar, Object obj) {
        mediaType.getClass();
        hVar.getClass();
        return RequestBody.INSTANCE.create(mediaType, ((kotlinx.serialization.json.b) this.format).d(hVar, obj));
    }
}
