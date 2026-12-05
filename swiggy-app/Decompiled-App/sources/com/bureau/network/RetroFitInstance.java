package com.bureau.network;

import defpackage.w;
import io.michaelrocks.paranoid.Deobfuscator$network$Release;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlinx.io.a;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bureau/network/RetroFitInstance;", "", "()V", "retrofitMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/atomic/AtomicReference;", "Lretrofit2/Retrofit;", "getRetrofitInstance", "baseUrl", "network_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RetroFitInstance {

    @NotNull
    public static final RetroFitInstance INSTANCE = new RetroFitInstance();

    @NotNull
    private static final ConcurrentHashMap<String, AtomicReference<Retrofit>> retrofitMap = new ConcurrentHashMap<>();

    private RetroFitInstance() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Retrofit getRetrofitInstance(@NotNull String baseUrl) {
        Deobfuscator$network$Release.getString(-254501976570412L);
        baseUrl.getClass();
        HttpLoggingInterceptor.Logger logger = null;
        Object[] objArr = 0;
        try {
            ConcurrentHashMap<String, AtomicReference<Retrofit>> concurrentHashMap = retrofitMap;
            if (!concurrentHashMap.containsKey(baseUrl)) {
                final int i2 = 1;
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(logger, i2, objArr == true ? 1 : 0);
                httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.NONE);
                final int i3 = 0;
                concurrentHashMap.put(baseUrl, new AtomicReference<>(new Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create()).client(new OkHttpClient.Builder().addInterceptor(httpLoggingInterceptor).addInterceptor(new Interceptor() { // from class: com.bureau.network.interceptors.a
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) throws IOException {
                        Integer intOrNull;
                        Integer intOrNull2;
                        switch (i2) {
                            case 0:
                                chain.getClass();
                                Request request = chain.request();
                                Response responseProceed = chain.proceed(request);
                                String strHeader = request.header("MAX_RETRY_COUNT");
                                int iD = 3;
                                int i4 = 0;
                                if (strHeader != null && (intOrNull = StringsKt.toIntOrNull(strHeader)) != null) {
                                    iD = r.d(intOrNull.intValue(), 0, 3);
                                }
                                while (responseProceed.getCode() >= 500 && i4 < iD) {
                                    i4++;
                                    responseProceed.close();
                                    responseProceed = chain.proceed(request);
                                }
                                return responseProceed;
                            default:
                                chain.getClass();
                                Request request2 = chain.request();
                                String strHeader2 = request2.header("TIMEOUT_MS");
                                int iIntValue = (strHeader2 == null || (intOrNull2 = StringsKt.toIntOrNull(strHeader2)) == null) ? 120000 : intOrNull2.intValue();
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                return chain.withConnectTimeout(iIntValue, timeUnit).withReadTimeout(iIntValue, timeUnit).withWriteTimeout(iIntValue, timeUnit).proceed(request2);
                        }
                    }
                }).addInterceptor(new Interceptor() { // from class: com.bureau.network.interceptors.a
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) throws IOException {
                        Integer intOrNull;
                        Integer intOrNull2;
                        switch (i3) {
                            case 0:
                                chain.getClass();
                                Request request = chain.request();
                                Response responseProceed = chain.proceed(request);
                                String strHeader = request.header("MAX_RETRY_COUNT");
                                int iD = 3;
                                int i4 = 0;
                                if (strHeader != null && (intOrNull = StringsKt.toIntOrNull(strHeader)) != null) {
                                    iD = r.d(intOrNull.intValue(), 0, 3);
                                }
                                while (responseProceed.getCode() >= 500 && i4 < iD) {
                                    i4++;
                                    responseProceed.close();
                                    responseProceed = chain.proceed(request);
                                }
                                return responseProceed;
                            default:
                                chain.getClass();
                                Request request2 = chain.request();
                                String strHeader2 = request2.header("TIMEOUT_MS");
                                int iIntValue = (strHeader2 == null || (intOrNull2 = StringsKt.toIntOrNull(strHeader2)) == null) ? 120000 : intOrNull2.intValue();
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                return chain.withConnectTimeout(iIntValue, timeUnit).withReadTimeout(iIntValue, timeUnit).withWriteTimeout(iIntValue, timeUnit).proceed(request2);
                        }
                    }
                }).build()).build()));
            }
            AtomicReference<Retrofit> atomicReference = concurrentHashMap.get(baseUrl);
            atomicReference.getClass();
            Retrofit retrofit = atomicReference.get();
            Deobfuscator$network$Release.getString(-254536336308780L);
            retrofit.getClass();
            return retrofit;
        } catch (Exception e2) {
            a.t(w.k("Invalid base url hence can't create rest client ", baseUrl), e2);
            return null;
        }
    }
}
