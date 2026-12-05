package in.swiggy.android.tejas.network.proto;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends RequestBody {
    private final ProtoAdapter<Message<Object, ?>> adapter;
    private final Message<Object, ?> value;

    public n(ProtoAdapter protoAdapter, Message message) {
        this.adapter = protoAdapter;
        this.value = message;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType getContentType() {
        return l.MEDIA_TYPE;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(okio.g gVar) throws IOException {
        this.adapter.encode(gVar, this.value);
    }
}
