package com.bumptech.glide.integration.okhttp3;

import com.bumptech.glide.load.model.b0;
import com.bumptech.glide.load.model.v;
import com.bumptech.glide.load.model.w;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public class b implements w {
    public static volatile OkHttpClient b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Call.Factory f15093a;

    public b() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new OkHttpClient();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f15093a = b;
    }

    @Override // com.bumptech.glide.load.model.w
    public v a(b0 b0Var) {
        return new c(this.f15093a);
    }
}
