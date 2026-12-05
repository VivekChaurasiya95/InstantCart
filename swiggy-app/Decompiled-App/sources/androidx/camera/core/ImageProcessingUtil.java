package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f1291a;

    public enum Result {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(x0 x0Var) {
        if (!g(x0Var)) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int width = x0Var.getWidth();
        int height = x0Var.getHeight();
        int iB = x0Var.j0()[0].B();
        int iB2 = x0Var.j0()[1].B();
        int iB3 = x0Var.j0()[2].B();
        int iA = x0Var.j0()[0].A();
        int iA2 = x0Var.j0()[1].A();
        if ((nativeShiftPixel(x0Var.j0()[0].s(), iB, x0Var.j0()[1].s(), iB2, x0Var.j0()[2].s(), iB3, iA, iA2, width, height, iA, iA2, iA2) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS) == Result.ERROR_CONVERSION) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static x0 b(defpackage.b bVar, byte[] bArr) {
        in.swiggy.android.feature.logout.a.i(bVar.b() == 256);
        bArr.getClass();
        Surface surface = bVar.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        x0 x0VarA = bVar.a();
        if (x0VarA == null) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return x0VarA;
    }

    public static Bitmap c(x0 x0Var) {
        if (x0Var.getFormat() != 35) {
            com.google.gson.internal.c.t("Input image format must be YUV_420_888");
            return null;
        }
        int width = x0Var.getWidth();
        int height = x0Var.getHeight();
        int iB = x0Var.j0()[0].B();
        int iB2 = x0Var.j0()[1].B();
        int iB3 = x0Var.j0()[2].B();
        int iA = x0Var.j0()[0].A();
        int iA2 = x0Var.j0()[1].A();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(x0Var.getWidth(), x0Var.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(x0Var.j0()[0].s(), iB, x0Var.j0()[1].s(), iB2, x0Var.j0()[2].s(), iB3, iA, iA2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        kotlinx.io.a.y("YUV to RGB conversion failed");
        return null;
    }

    public static n0 d(x0 x0Var, androidx.camera.core.impl.r0 r0Var, ByteBuffer byteBuffer, int i2, boolean z) {
        if (!g(x0Var)) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i2 != 0 && i2 != 90 && i2 != 180 && i2 != 270) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = r0Var.getSurface();
        int width = x0Var.getWidth();
        int height = x0Var.getHeight();
        int iB = x0Var.j0()[0].B();
        int iB2 = x0Var.j0()[1].B();
        int iB3 = x0Var.j0()[2].B();
        int iA = x0Var.j0()[0].A();
        int iA2 = x0Var.j0()[1].A();
        if ((nativeConvertAndroid420ToABGR(x0Var.j0()[0].s(), iB, x0Var.j0()[1].s(), iB2, x0Var.j0()[2].s(), iB3, iA, iA2, surface, byteBuffer, width, height, z ? iA : 0, z ? iA2 : 0, z ? iA2 : 0, i2) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS) == Result.ERROR_CONVERSION) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            in.swiggy.android.instamart_widgets.di.b.s("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "], image count: " + f1291a);
            f1291a = f1291a + 1;
        }
        x0 x0VarA = r0Var.a();
        if (x0VarA == null) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        n0 n0Var = new n0(x0VarA);
        n0Var.a(new w0(x0VarA, x0Var, 0));
        return n0Var;
    }

    public static void e(ByteBuffer byteBuffer, int i2, Bitmap bitmap) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i2, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void f(ByteBuffer byteBuffer, int i2, Bitmap bitmap) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i2, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean g(x0 x0Var) {
        return x0Var.getFormat() == 35 && x0Var.j0().length == 3;
    }

    public static n0 h(x0 x0Var, androidx.camera.core.impl.r0 r0Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i2) {
        String str;
        Result result;
        Result result2;
        if (!g(x0Var)) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (i2 != 0 && i2 != 90 && i2 != 180 && i2 != 270) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        Result result3 = Result.ERROR_CONVERSION;
        if (i2 > 0) {
            int width = x0Var.getWidth();
            int height = x0Var.getHeight();
            int iB = x0Var.j0()[0].B();
            int iB2 = x0Var.j0()[1].B();
            int iB3 = x0Var.j0()[2].B();
            int iA = x0Var.j0()[1].A();
            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
            if (imageDequeueInputImage == null) {
                result2 = result3;
                str = "ImageProcessingUtil";
            } else {
                result2 = result3;
                str = "ImageProcessingUtil";
                if (nativeRotateYUV(x0Var.j0()[0].s(), iB, x0Var.j0()[1].s(), iB2, x0Var.j0()[2].s(), iB3, iA, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i2) != 0) {
                    result3 = result2;
                } else {
                    imageWriter.queueInputImage(imageDequeueInputImage);
                    result3 = Result.SUCCESS;
                }
            }
            result = result2;
        } else {
            str = "ImageProcessingUtil";
            result = result3;
            result3 = result;
        }
        if (result3 == result) {
            in.swiggy.android.instamart_widgets.di.b.u(str, "rotate YUV failure");
            return null;
        }
        String str2 = str;
        x0 x0VarA = r0Var.a();
        if (x0VarA == null) {
            in.swiggy.android.instamart_widgets.di.b.u(str2, "YUV rotation acquireLatestImage failure");
            return null;
        }
        n0 n0Var = new n0(x0VarA);
        n0Var.a(new w0(x0VarA, x0Var, 1));
        return n0Var;
    }

    public static void i(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            in.swiggy.android.instamart_widgets.di.b.u("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(@NonNull ByteBuffer byteBuffer, int i2, @NonNull ByteBuffer byteBuffer2, int i3, @NonNull ByteBuffer byteBuffer3, int i4, int i5, int i6, Surface surface, ByteBuffer byteBuffer4, int i7, int i8, int i9, int i10, int i11, int i12);

    private static native int nativeConvertAndroid420ToBitmap(@NonNull ByteBuffer byteBuffer, int i2, @NonNull ByteBuffer byteBuffer2, int i3, @NonNull ByteBuffer byteBuffer3, int i4, int i5, int i6, @NonNull Bitmap bitmap, int i7, int i8, int i9);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5, boolean z);

    private static native int nativeRotateYUV(@NonNull ByteBuffer byteBuffer, int i2, @NonNull ByteBuffer byteBuffer2, int i3, @NonNull ByteBuffer byteBuffer3, int i4, int i5, @NonNull ByteBuffer byteBuffer4, int i6, int i7, @NonNull ByteBuffer byteBuffer5, int i8, int i9, @NonNull ByteBuffer byteBuffer6, int i10, int i11, @NonNull ByteBuffer byteBuffer7, @NonNull ByteBuffer byteBuffer8, @NonNull ByteBuffer byteBuffer9, int i12, int i13, int i14);

    private static native int nativeShiftPixel(@NonNull ByteBuffer byteBuffer, int i2, @NonNull ByteBuffer byteBuffer2, int i3, @NonNull ByteBuffer byteBuffer3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeWriteJpegToSurface(@NonNull byte[] bArr, @NonNull Surface surface);
}
