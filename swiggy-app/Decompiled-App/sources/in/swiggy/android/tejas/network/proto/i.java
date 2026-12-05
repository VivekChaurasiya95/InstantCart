package in.swiggy.android.tejas.network.proto;

import com.google.gson.TypeAdapter;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements Converter {

    @NotNull
    public static final h Companion = new h(0);

    @NotNull
    private static final MediaType MEDIA_TYPE = MediaType.INSTANCE.get("application/json");

    @NotNull
    private final TypeAdapter<Object> adapter;

    public i(TypeAdapter typeAdapter) {
        typeAdapter.getClass();
        this.adapter = typeAdapter;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) {
        String json = this.adapter.toJson(obj);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        MediaType mediaType = MEDIA_TYPE;
        json.getClass();
        return companion.create(mediaType, json);
    }
}
