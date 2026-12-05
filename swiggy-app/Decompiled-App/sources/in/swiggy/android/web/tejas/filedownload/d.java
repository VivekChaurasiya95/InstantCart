package in.swiggy.android.web.tejas.filedownload;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d implements dagger.internal.e {
    public static Retrofit a(Retrofit.Builder builder) {
        b.f68619a.getClass();
        a aVar = a.f68618a;
        builder.baseUrl((String) a.b.getF87262a());
        Retrofit retrofitBuild = builder.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }
}
