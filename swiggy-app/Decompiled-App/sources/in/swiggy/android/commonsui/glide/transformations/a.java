package in.swiggy.android.commonsui.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.j;
import com.bumptech.glide.load.resource.bitmap.d;
import com.bumptech.glide.util.n;
import defpackage.w;
import java.security.MessageDigest;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements j {
    @Override // com.bumptech.glide.load.j
    public final c0 a(Context context, c0 c0Var, int i2, int i3) {
        context.getClass();
        if (!n.j(i2, i3)) {
            kotlinx.io.a.q(w.l("Cannot apply transformation on width: ", " or height: ", i2, i3, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
            return null;
        }
        b bVar = c.a(context).f14980a;
        bVar.getClass();
        Object obj = c0Var.get();
        obj.getClass();
        Bitmap bitmap = (Bitmap) obj;
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getWidth();
        }
        if (i3 == Integer.MIN_VALUE) {
            i3 = bitmap.getHeight();
        }
        context.getApplicationContext().getClass();
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(i2 / width, i3 / height);
        int i4 = (int) (width * fMax);
        int i5 = (int) (height * fMax);
        Matrix matrix = new Matrix();
        matrix.setScale(fMax, fMax);
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, config);
        bitmapCreateBitmap.getClass();
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, new Paint(2));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, (i4 - i2) / 2, 0, i2, i3);
        bitmapCreateBitmap2.getClass();
        if (bitmap.equals(bitmapCreateBitmap2)) {
            return c0Var;
        }
        d dVarE = d.e(bitmapCreateBitmap2, bVar);
        dVarE.getClass();
        return dVarE;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.getClass();
        byte[] bytes = "in.swiggy.android.commonsui.glide.transformations.BottomCropTransformation".getBytes(Charsets.UTF_8);
        bytes.getClass();
        messageDigest.update(bytes);
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        return obj instanceof a;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        return 1106293939;
    }
}
