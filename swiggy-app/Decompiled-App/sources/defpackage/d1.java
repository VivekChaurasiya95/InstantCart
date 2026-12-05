package defpackage;

import com.bureau.devicefingerprint.models.EncryptedDeviceData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J;\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Ld1;", "", "Lcom/bureau/devicefingerprint/models/EncryptedDeviceData;", "deviceData", "", "", "headers", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "a", "(Lcom/bureau/devicefingerprint/models/EncryptedDeviceData;Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0})
public interface d1 {
    @POST("v1/deviceService/deviceData/android")
    Object a(@Body EncryptedDeviceData encryptedDeviceData, @HeaderMap @NotNull Map<String, String> map, @NotNull d<? super Response<ResponseBody>> dVar);
}
