package in.swiggy.android.tejas.network.proto;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements Converter {

    @NotNull
    public static final k Companion = new k(0);

    @NotNull
    public static final MediaType MEDIA_TYPE = MediaType.INSTANCE.get("application/x-protobuf");

    @NotNull
    private final ProtoAdapter<Message<Object, ?>> adapter;
    private final boolean streaming;

    public l(ProtoAdapter protoAdapter, boolean z) {
        protoAdapter.getClass();
        this.adapter = protoAdapter;
        this.streaming = z;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) throws IOException {
        Message<Object, ?> message = (Message) obj;
        message.getClass();
        if (this.streaming) {
            return new n(this.adapter, message);
        }
        okio.f fVar = new okio.f();
        this.adapter.encode(fVar, message);
        return RequestBody.INSTANCE.create(MEDIA_TYPE, fVar.P());
    }
}
