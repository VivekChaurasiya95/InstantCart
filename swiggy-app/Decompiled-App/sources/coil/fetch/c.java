package coil.fetch;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import androidx.vectordrawable.graphics.drawable.p;
import coil.decode.DataSource;
import coil.decode.o;
import coil.request.n;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13193a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13194c;

    public /* synthetic */ c(Object obj, n nVar, int i2) {
        this.f13193a = i2;
        this.f13194c = obj;
        this.b = nVar;
    }

    @Override // coil.fetch.h
    public final Object a(kotlin.coroutines.d dVar) {
        int i2 = this.f13193a;
        Object obj = this.f13194c;
        n nVar = this.b;
        switch (i2) {
            case 0:
                return new e(new BitmapDrawable(nVar.f13364a.getResources(), (Bitmap) obj), false, DataSource.MEMORY);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    okio.f fVar = new okio.f();
                    fVar.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = nVar.f13364a;
                    Bitmap.Config[] configArr = coil.util.h.f13422a;
                    File cacheDir = context.getCacheDir();
                    cacheDir.mkdirs();
                    return new l(new o(fVar, cacheDir, null), null, DataSource.MEMORY);
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    throw th;
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr2 = coil.util.h.f13422a;
                boolean z = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof p);
                if (z) {
                    bitmapDrawable = new BitmapDrawable(nVar.f13364a.getResources(), coil.util.c.b(bitmapDrawable, nVar.b, nVar.f13365c, nVar.f13366d, nVar.f13367e));
                }
                return new e(bitmapDrawable, z, DataSource.MEMORY);
        }
    }
}
