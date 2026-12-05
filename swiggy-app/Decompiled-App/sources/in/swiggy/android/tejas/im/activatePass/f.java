package in.swiggy.android.tejas.im.activatePass;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements dagger.internal.e {
    public static IPassApi a(Retrofit retrofit) {
        PassApiModule.INSTANCE.getClass();
        retrofit.getClass();
        IPassApi iPassApi = (IPassApi) retrofit.create(IPassApi.class);
        com.facebook.appevents.internal.e.i(iPassApi);
        return iPassApi;
    }
}
