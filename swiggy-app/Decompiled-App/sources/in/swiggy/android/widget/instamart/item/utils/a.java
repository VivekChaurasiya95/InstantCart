package in.swiggy.android.widget.instamart.item.utils;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.i;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74446a;

    public a(String str) {
        this.f74446a = str;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, i iVar, boolean z) {
        b bVar = b.f74447a;
        String str = this.f74446a;
        synchronized (bVar) {
            b.b.remove(str);
        }
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public final /* bridge */ /* synthetic */ boolean k(Object obj, Object obj2, i iVar, DataSource dataSource, boolean z) {
        return false;
    }
}
