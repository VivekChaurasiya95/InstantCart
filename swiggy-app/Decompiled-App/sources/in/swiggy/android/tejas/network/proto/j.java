package in.swiggy.android.tejas.network.proto;

import com.google.gson.TypeAdapter;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements Converter {

    @NotNull
    private final TypeAdapter<Object> adapter;

    @NotNull
    private final String responseTypeName;

    public j(TypeAdapter typeAdapter, String str) {
        typeAdapter.getClass();
        this.adapter = typeAdapter;
        this.responseTypeName = str;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) throws IOException {
        ResponseBody responseBody = (ResponseBody) obj;
        responseBody.getClass();
        try {
            try {
                String strString = responseBody.string();
                b.INSTANCE.getClass();
                Object objFromJson = this.adapter.fromJson(b.b(strString));
                objFromJson.getClass();
                responseBody.close();
                return objFromJson;
            } catch (Exception e2) {
                in.swiggy.android.tejas.network.utils.j jVar = in.swiggy.android.tejas.network.utils.j.INSTANCE;
                String str = this.responseTypeName;
                jVar.getClass();
                in.swiggy.android.tejas.network.utils.j.b(str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(responseBody, th);
                throw th2;
            }
        }
    }
}
