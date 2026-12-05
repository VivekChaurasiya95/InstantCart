package in.swiggy.android.commonsui.alternatecachekeys;

import com.bumptech.glide.load.model.b0;
import com.bumptech.glide.load.model.v;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.bumptech.glide.integration.okhttp3.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OkHttpClient f32087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f32088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.apps.swiggy.a f32089e;

    public a(OkHttpClient okHttpClient, List list, in.swiggy.android.apps.swiggy.a aVar) {
        okHttpClient.getClass();
        list.getClass();
        this.f32087c = okHttpClient;
        this.f32088d = list;
        this.f32089e = aVar;
    }

    @Override // com.bumptech.glide.integration.okhttp3.b, com.bumptech.glide.load.model.w
    public final v a(b0 b0Var) {
        return new b(this.f32087c, this.f32088d, this.f32089e);
    }
}
