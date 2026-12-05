package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.compose.ui.unit.a;
import com.appsflyer.internal.k;
import com.google.android.gms.common.internal.c0;
import com.google.gson.internal.c;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class ImageConvertUtils {
    private static final ImageConvertUtils zza = new ImageConvertUtils();

    private ImageConvertUtils() {
    }

    @NonNull
    public static ByteBuffer bufferWithBackingArray(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @NonNull
    public static ImageConvertUtils getInstance() {
        return zza;
    }

    @NonNull
    public static Bitmap yv12ToBitmap(@NonNull ByteBuffer byteBuffer, int i2, int i3, int i4) throws MlKitException {
        byte[] bArrZzb = zzb(yv12ToNv21Buffer(byteBuffer, true).array(), i2, i3);
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrZzb, 0, bArrZzb.length);
        return zza(bitmapDecodeByteArray, i4, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    @NonNull
    public static ByteBuffer yv12ToNv21Buffer(@NonNull ByteBuffer byteBuffer, boolean z) {
        int i2;
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit / 6;
        ByteBuffer byteBufferAllocate = z ? ByteBuffer.allocate(iLimit) : ByteBuffer.allocateDirect(iLimit);
        int i4 = 0;
        while (true) {
            i2 = i3 * 4;
            if (i4 >= i2) {
                break;
            }
            byteBufferAllocate.put(i4, byteBuffer.get(i4));
            i4++;
        }
        for (int i5 = 0; i5 < i3 + i3; i5++) {
            byteBufferAllocate.put(i2 + i5, byteBuffer.get((i5 / 2) + ((i5 % 2) * i3) + i2));
        }
        return byteBufferAllocate;
    }

    @NonNull
    public static Bitmap zza(@NonNull Bitmap bitmap, int i2, int i3, int i4) {
        if (i2 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i3, i4);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i2);
        return Bitmap.createBitmap(bitmap, 0, 0, i3, i4, matrix, true);
    }

    private static byte[] zzb(@NonNull byte[] bArr, int i2, int i3) throws MlKitException {
        YuvImage yuvImage = new YuvImage(bArr, 17, i2, i3, null);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, i2, i3), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    } catch (Exception unused) {
                        throw th;
                    }
                }
            }
        } catch (IOException e2) {
            LogInstrumentation.w("ImageConvertUtils", "Error closing ByteArrayOutputStream");
            throw new MlKitException("Image conversion error from NV21 format", 13, e2);
        }
    }

    private static final void zzc(Image.Plane plane, int i2, int i3, byte[] bArr, int i4, int i5) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int rowStride = ((plane.getRowStride() + buffer.limit()) - 1) / plane.getRowStride();
        if (rowStride == 0) {
            return;
        }
        int i6 = i2 / (i3 / rowStride);
        int rowStride2 = 0;
        for (int i7 = 0; i7 < rowStride; i7++) {
            int pixelStride = rowStride2;
            for (int i8 = 0; i8 < i6; i8++) {
                bArr[i4] = buffer.get(pixelStride);
                i4 += i5;
                pixelStride += plane.getPixelStride();
            }
            rowStride2 += plane.getRowStride();
        }
    }

    @NonNull
    public byte[] byteBufferToByteArray(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return byteBuffer.array();
        }
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return bArr;
    }

    @NonNull
    public ByteBuffer cloneByteBuffer(@NonNull ByteBuffer byteBuffer) {
        c0.i(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        ByteBuffer byteBufferAllocateDirect = byteBuffer.isDirect() ? ByteBuffer.allocateDirect(iCapacity) : ByteBuffer.allocate(iCapacity);
        byteBufferAllocateDirect.limit(byteBuffer.limit());
        byteBufferAllocateDirect.put((ByteBuffer) byteBuffer.rewind());
        byteBufferAllocateDirect.position(iPosition);
        byteBuffer.position(iPosition);
        return byteBufferAllocateDirect;
    }

    @NonNull
    public Bitmap convertJpegToUpRightBitmap(@NonNull Image image, int i2) {
        c0.b(image.getFormat() == 256, "Only JPEG is supported now");
        Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length != 1) {
            c.t("Unexpected image format, JPEG should have exactly 1 image plane");
            return null;
        }
        ByteBuffer buffer = planes[0].getBuffer();
        buffer.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[iRemaining];
        buffer.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, iRemaining);
        return zza(bitmapDecodeByteArray, i2, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    @NonNull
    public ByteBuffer convertToNv21Buffer(@NonNull InputImage inputImage, boolean z) throws MlKitException {
        int format = inputImage.getFormat();
        if (format != -1) {
            if (format == 17) {
                if (z) {
                    ByteBuffer byteBuffer = inputImage.getByteBuffer();
                    c0.i(byteBuffer);
                    return bufferWithBackingArray(byteBuffer);
                }
                ByteBuffer byteBuffer2 = inputImage.getByteBuffer();
                c0.i(byteBuffer2);
                return byteBuffer2;
            }
            if (format == 35) {
                Image.Plane[] planes = inputImage.getPlanes();
                c0.i(planes);
                return yuv420ThreePlanesToNV21(planes, inputImage.getWidth(), inputImage.getHeight());
            }
            if (format != 842094169) {
                throw new MlKitException("Unsupported image format", 13);
            }
            ByteBuffer byteBuffer3 = inputImage.getByteBuffer();
            c0.i(byteBuffer3);
            return yv12ToNv21Buffer(byteBuffer3, z);
        }
        Bitmap bitmapInternal = inputImage.getBitmapInternal();
        c0.i(bitmapInternal);
        if (Build.VERSION.SDK_INT >= 26 && bitmapInternal.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapInternal = bitmapInternal.copy(Bitmap.Config.ARGB_8888, bitmapInternal.isMutable());
        }
        Bitmap bitmap = bitmapInternal;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        int iCeil2 = ((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i2;
        ByteBuffer byteBufferAllocate = z ? ByteBuffer.allocate(iCeil2) : ByteBuffer.allocateDirect(iCeil2);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < height; i5++) {
            int i6 = 0;
            while (i6 < width) {
                int i7 = iArr[i4];
                int i8 = i7 >> 16;
                int i9 = i7 >> 8;
                int i10 = i7 & 255;
                int i11 = i3 + 1;
                int i12 = i8 & 255;
                int i13 = i9 & 255;
                byteBufferAllocate.put(i3, (byte) Math.min(255, (a.a(i10, 25, (i13 * 129) + (i12 * 66), 128) >> 8) + 16));
                if (i5 % 2 == 0 && i4 % 2 == 0) {
                    int i14 = ((((i12 * 112) - (i13 * 94)) - (i10 * 18)) + 128) >> 8;
                    int i15 = (((((i12 * (-38)) - (i13 * 74)) + (i10 * 112)) + 128) >> 8) + 128;
                    int i16 = i2 + 1;
                    byteBufferAllocate.put(i2, (byte) Math.min(255, i14 + 128));
                    i2 += 2;
                    byteBufferAllocate.put(i16, (byte) Math.min(255, i15));
                }
                i4++;
                i6++;
                i3 = i11;
            }
        }
        return byteBufferAllocate;
    }

    @NonNull
    public Bitmap convertToUpRightBitmap(@NonNull InputImage inputImage) throws MlKitException {
        int format = inputImage.getFormat();
        if (format == -1) {
            Bitmap bitmapInternal = inputImage.getBitmapInternal();
            c0.i(bitmapInternal);
            return zza(bitmapInternal, inputImage.getRotationDegrees(), inputImage.getWidth(), inputImage.getHeight());
        }
        if (format == 17) {
            ByteBuffer byteBuffer = inputImage.getByteBuffer();
            c0.i(byteBuffer);
            return nv21ToBitmap(byteBuffer, inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees());
        }
        if (format == 35) {
            Image.Plane[] planes = inputImage.getPlanes();
            c0.i(planes);
            return nv21ToBitmap(yuv420ThreePlanesToNV21(planes, inputImage.getWidth(), inputImage.getHeight()), inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees());
        }
        if (format != 842094169) {
            throw new MlKitException("Unsupported image format", 13);
        }
        ByteBuffer byteBuffer2 = inputImage.getByteBuffer();
        c0.i(byteBuffer2);
        return yv12ToBitmap(byteBuffer2, inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees());
    }

    @NonNull
    public Bitmap getUpRightBitmap(@NonNull InputImage inputImage) throws MlKitException {
        Bitmap bitmapInternal = inputImage.getBitmapInternal();
        return bitmapInternal != null ? zza(bitmapInternal, inputImage.getRotationDegrees(), inputImage.getWidth(), inputImage.getHeight()) : convertToUpRightBitmap(inputImage);
    }

    @NonNull
    public Bitmap nv21ToBitmap(@NonNull ByteBuffer byteBuffer, int i2, int i3, int i4) throws MlKitException {
        byte[] bArrZzb = zzb(byteBufferToByteArray(byteBuffer), i2, i3);
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrZzb, 0, bArrZzb.length);
        return zza(bitmapDecodeByteArray, i4, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    @NonNull
    public ByteBuffer yuv420ThreePlanesToNV21(@NonNull Image.Plane[] planeArr, int i2, int i3) {
        int i4 = i2 * i3;
        byte[] bArr = new byte[k.a(i4, 4, i4)];
        ByteBuffer buffer = planeArr[1].getBuffer();
        ByteBuffer buffer2 = planeArr[2].getBuffer();
        int iPosition = buffer2.position();
        int iLimit = buffer.limit();
        buffer2.position(iPosition + 1);
        buffer.limit(iLimit - 1);
        int i5 = (i4 + i4) / 4;
        boolean z = buffer2.remaining() == i5 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(iPosition);
        buffer.limit(iLimit);
        if (z) {
            planeArr[0].getBuffer().get(bArr, 0, i4);
            ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i4, 1);
            buffer3.get(bArr, i4 + 1, i5 - 1);
        } else {
            zzc(planeArr[0], i2, i3, bArr, 0, 1);
            zzc(planeArr[1], i2, i3, bArr, i4 + 1, 2);
            zzc(planeArr[2], i2, i3, bArr, i4, 2);
        }
        return ByteBuffer.wrap(bArr);
    }
}
