package com.google.android.exoplayer2.ext.okhttp;

import com.google.android.exoplayer2.upstream.a0;
import com.google.android.exoplayer2.upstream.q;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f17203a = new j((byte) 0, 8);
    public final Call.Factory b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f17205d;

    public a(OkHttpClient okHttpClient) {
        this.b = okHttpClient;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public final com.google.android.exoplayer2.upstream.j createDataSource() {
        b bVar = new b(this.b, this.f17204c, this.f17203a);
        q qVar = this.f17205d;
        if (qVar != null) {
            bVar.C(qVar);
        }
        return bVar;
    }
}
