package in.swiggy.android.tejas.apiServices;

import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    @GET("")
    io.reactivex.d<Response<ResponseBody>> a(@Url String str);
}
