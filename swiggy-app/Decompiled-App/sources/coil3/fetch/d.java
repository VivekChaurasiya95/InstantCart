package coil3.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import coil3.decode.DataSource;
import coil3.decode.p;
import coil3.request.l;
import coil3.size.Precision;
import java.nio.ByteBuffer;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13598a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13599c;

    public /* synthetic */ d(Object obj, l lVar, int i2) {
        this.f13598a = i2;
        this.f13599c = obj;
        this.b = lVar;
    }

    @Override // coil3.fetch.i
    public final Object a(kotlin.coroutines.d dVar) {
        int i2 = this.f13598a;
        Object obj = this.f13599c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                okio.f fVar = new okio.f();
                fVar.m495write((byte[]) obj);
                return new k(new p(fVar, lVar.f13834f, null), null, DataSource.MEMORY);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return new k(new p(new k0(new e(byteBuffer)), lVar.f13834f, new coil3.decode.d(byteBuffer)), null, DataSource.MEMORY);
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = coil3.util.l.f13891a;
                boolean z = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof androidx.vectordrawable.graphics.drawable.p);
                if (z) {
                    bitmapDrawable = new BitmapDrawable(lVar.f13830a.getResources(), in.swiggy.android.swiggylynx.utils.f.i(bitmapDrawable, coil3.request.h.a(lVar), lVar.b, lVar.f13831c, (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.g.b), lVar.f13832d == Precision.INEXACT));
                }
                return new j(in.swiggy.android.listingkit.e.n(bitmapDrawable), z, DataSource.MEMORY);
        }
    }
}
