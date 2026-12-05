package in.swiggy.android.commonsui.glide.transformations.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RSRuntimeException;
import androidx.camera.camera2.internal.l;
import com.bumptech.glide.load.d;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.e;
import in.swiggy.android.swiggylynx.utils.f;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f32270e = "BlurTransformation.1".getBytes(d.f15107a);
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f32272d;

    public a(Context context, int i2, int i3) {
        this.f32272d = context;
        this.b = i2;
        this.f32271c = i3;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f32270e);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    public final Bitmap c(b bVar, Bitmap bitmap, int i2, int i3) {
        int i4 = this.b;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i5 = this.f32271c;
        Bitmap bitmapU = bVar.u(width / i5, height / i5, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapU);
        float f2 = 1.0f / i5;
        canvas.scale(f2, f2);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
        try {
            f.e(this.f32272d, bitmapU, i4);
            return bitmapU;
        } catch (RSRuntimeException unused) {
            return in.swiggy.android.feature.fingerprint.e.A(bitmapU, i4);
        } finally {
            this.f32272d = null;
        }
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        return obj instanceof a;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return 589067571;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlurTransformation(radius=");
        sb.append(this.b);
        sb.append(", sampling=");
        return l.r(sb, this.f32271c, ")");
    }
}
