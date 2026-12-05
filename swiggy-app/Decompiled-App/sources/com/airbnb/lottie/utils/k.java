package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.provider.Settings;
import com.airbnb.lottie.AsyncUpdates;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Matrix f14569a = new Matrix();
    public static final androidx.camera.core.impl.utils.e b = new androidx.camera.core.impl.utils.e(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.camera.core.impl.utils.e f14570c = new androidx.camera.core.impl.utils.e(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.camera.core.impl.utils.e f14571d = new androidx.camera.core.impl.utils.e(6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.camera.core.impl.utils.e f14572e = new androidx.camera.core.impl.utils.e(7);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f14573f = (float) (Math.sqrt(2.0d) / 2.0d);

    public static void a(Path path, float f2, float f3, float f4) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        PathMeasure pathMeasure = (PathMeasure) b.get();
        Path path2 = (Path) f14570c.get();
        Path path3 = (Path) f14571d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (!(f2 == 1.0f && f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && length >= 1.0f && Math.abs((f3 - f2) - 1.0f) >= 0.01d) {
            float f5 = f2 * length;
            float f6 = f3 * length;
            float f7 = f4 * length;
            float fMin = Math.min(f5, f6) + f7;
            float fMax = Math.max(f5, f6) + f7;
            if (fMin >= length && fMax >= length) {
                fMin = h.d(fMin, length);
                fMax = h.d(fMax, length);
            }
            if (fMin < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fMin = h.d(fMin, length);
            }
            if (fMax < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fMax = h.d(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                path3.reset();
                pathMeasure.getSegment(fMin + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
        }
    }

    public static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static float c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float d(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap e(Bitmap bitmap, int i2, int i3) {
        if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void f(Canvas canvas, RectF rectF, Paint paint) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        canvas.saveLayer(rectF, paint);
    }
}
