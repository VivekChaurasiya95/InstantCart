package in.swiggy.android.notificationkit.utils;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f60442a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f60443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f60444d;

    public b(Ref$ObjectRef ref$ObjectRef, String str, int i2, int i3) {
        this.f60442a = ref$ObjectRef;
        this.b = str;
        this.f60443c = i2;
        this.f60444d = i3;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        w.h("ImageUtil", "live_update_image_failed url=" + this.b + " " + (glideException != null ? glideException.getMessage() : null));
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        obj2.getClass();
        dataSource.getClass();
        this.f60442a.f87429a = dataSource;
        w.e("ImageUtil", "live_update_image_loaded url=" + this.b + " dataSource=" + dataSource + " w=" + this.f60443c + " h=" + this.f60444d);
        return false;
    }
}
