package in.swiggy.android.tejas.network.kotlinxSerialization;

import in.swiggy.android.tejas.network.utils.j;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements Converter {

    @NotNull
    private final kotlinx.serialization.b loader;

    @NotNull
    private final String responseTypeName;

    @NotNull
    private final e serializer;

    public c(kotlinx.serialization.b bVar, d dVar, String str) {
        this.loader = bVar;
        this.serializer = dVar;
        this.responseTypeName = str;
    }

    @Override // retrofit2.Converter
    public final Object convert(Object obj) throws Exception {
        ResponseBody responseBody = (ResponseBody) obj;
        responseBody.getClass();
        try {
            return this.serializer.a(this.loader, responseBody);
        } catch (Exception e2) {
            j jVar = j.INSTANCE;
            String str = this.responseTypeName;
            jVar.getClass();
            j.b(str, e2);
            throw e2;
        }
    }
}
