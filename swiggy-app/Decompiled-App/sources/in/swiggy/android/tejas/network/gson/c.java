package in.swiggy.android.tejas.network.gson;

import androidx.datastore.core.y;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.f;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Converter {

    @NotNull
    private final TypeAdapter<Object> adapter;

    @NotNull
    private final in.swiggy.android.commons.utils.gson.c gson;

    public c(in.swiggy.android.commons.utils.gson.c cVar, TypeAdapter typeAdapter) {
        cVar.getClass();
        this.gson = cVar;
        this.adapter = typeAdapter;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) throws IOException {
        f fVar = new f();
        JsonWriter jsonWriterNewJsonWriter = this.gson.f31976a.newJsonWriter(new OutputStreamWriter(new y(fVar), Charsets.UTF_8));
        this.adapter.write(jsonWriterNewJsonWriter, obj);
        jsonWriterNewJsonWriter.close();
        return RequestBody.INSTANCE.create(fVar.m0(fVar.b), MediaType.INSTANCE.get("application/json; charset=utf-8"));
    }
}
