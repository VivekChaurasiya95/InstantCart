package in.swiggy.android.commonsui.exoplayer.datasource;

import in.swiggy.android.commons.utils.p;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final com.google.android.exoplayer2.ext.okhttp.a a() {
        return new com.google.android.exoplayer2.ext.okhttp.a(((OkHttpClient) p.f32020a.getF87262a()).newBuilder().addInterceptor(new in.swiggy.android.commonsui.exoplayer.b()).build());
    }
}
