package com.bureau.backendconfig.network;

import com.bureau.backendconfig.models.BackendConfigDto;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JC\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/bureau/backendconfig/network/a;", "", "", "", "headers", "platform", "sdkVersion", "Lretrofit2/Response;", "Lcom/bureau/backendconfig/models/BackendConfigDto;", "a", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "backendconfig_release"}, k = 1, mv = {1, 6, 0})
public interface a {
    @Headers({"TIMEOUT_MS: 5000", "MAX_RETRY_COUNT: 0"})
    @GET("v1/deviceService/config")
    Object a(@HeaderMap @NotNull Map<String, String> map, @NotNull @Query("platform") String str, @NotNull @Query("sdkVersion") String str2, @NotNull d<? super Response<BackendConfigDto>> dVar);
}
