package in.swiggy.android.tejas.network.kotlinxSerialization;

import kotlinx.serialization.h;
import okhttp3.MediaType;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements Converter {

    @NotNull
    private final MediaType contentType;

    @NotNull
    private final h saver;

    @NotNull
    private final e serializer;

    public b(MediaType mediaType, h hVar, d dVar) {
        mediaType.getClass();
        this.contentType = mediaType;
        this.saver = hVar;
        this.serializer = dVar;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) {
        return this.serializer.d(this.contentType, this.saver, obj);
    }
}
