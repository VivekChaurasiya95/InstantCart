package coil3.fetch;

import android.graphics.Bitmap;
import coil3.decode.DataSource;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f13597a;

    public c(Bitmap bitmap) {
        this.f13597a = bitmap;
    }

    @Override // coil3.fetch.i
    public final Object a(kotlin.coroutines.d dVar) {
        return new j(new coil3.a(this.f13597a), false, DataSource.MEMORY);
    }
}
