package in.swiggy.android.tejas.network.gson;

import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import in.swiggy.android.tejas.network.utils.j;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Converter {

    @NotNull
    private final TypeAdapter<Object> adapter;

    @NotNull
    private final in.swiggy.android.commons.utils.gson.c gson;

    @NotNull
    private final String responseTypeName;

    public d(in.swiggy.android.commons.utils.gson.c cVar, TypeAdapter typeAdapter, String str) {
        cVar.getClass();
        this.gson = cVar;
        this.adapter = typeAdapter;
        this.responseTypeName = str;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) throws IOException {
        ResponseBody responseBody = (ResponseBody) obj;
        responseBody.getClass();
        JsonReader jsonReaderNewJsonReader = this.gson.f31976a.newJsonReader(responseBody.charStream());
        try {
            try {
                try {
                    Object obj2 = this.adapter.read2(jsonReaderNewJsonReader);
                    if (jsonReaderNewJsonReader.peek() != JsonToken.END_DOCUMENT) {
                        throw new JsonIOException("JSON document was not fully consumed.");
                    }
                    responseBody.close();
                    return obj2;
                } catch (Exception e2) {
                    j jVar = j.INSTANCE;
                    String str = this.responseTypeName;
                    jVar.getClass();
                    j.b(str, e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
            throw th;
        } catch (Throwable th2) {
            com.facebook.appevents.c.j(responseBody, th);
            throw th2;
        }
    }
}
