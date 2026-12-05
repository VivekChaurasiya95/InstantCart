package in.swiggy.android.tejas.network.proto;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements Converter {

    @NotNull
    private final ProtoAdapter<Message<Object, ?>> adapter;

    @NotNull
    private final String responseTypeName;

    public m(ProtoAdapter protoAdapter, String str) {
        protoAdapter.getClass();
        this.adapter = protoAdapter;
        this.responseTypeName = str;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) {
        ResponseBody responseBody = (ResponseBody) obj;
        responseBody.getClass();
        try {
            try {
                Message<Object, ?> messageDecode = this.adapter.decode(responseBody.getSource());
                responseBody.close();
                return messageDecode;
            } catch (Exception e2) {
                in.swiggy.android.tejas.network.utils.j jVar = in.swiggy.android.tejas.network.utils.j.INSTANCE;
                String str = this.responseTypeName;
                jVar.getClass();
                in.swiggy.android.tejas.network.utils.j.b(str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
