package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.impl.utils.j;
import androidx.camera.core.impl.utils.k;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.impl.utils.n;
import androidx.camera.core.x0;
import androidx.compose.runtime.f;
import com.google.gson.internal.c;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static Rect a(Rational rational, Size size) {
        int i2;
        if (rational == null || rational.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || rational.isNaN()) {
            in.swiggy.android.instamart_widgets.di.b.h0("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f2 = width;
        float f3 = height;
        float f4 = f2 / f3;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i3 = 0;
        if (rational.floatValue() > f4) {
            int iRound = Math.round((f2 / numerator) * denominator);
            int i4 = (height - iRound) / 2;
            height = iRound;
            i2 = i4;
        } else {
            int iRound2 = Math.round((f3 / denominator) * numerator);
            int i5 = (width - iRound2) / 2;
            width = iRound2;
            i2 = 0;
            i3 = i5;
        }
        return new Rect(i3, i2, width + i3, height + i2);
    }

    public static Bitmap b(x0 x0Var) {
        int format = x0Var.getFormat();
        if (format == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(x0Var.getWidth(), x0Var.getHeight(), Bitmap.Config.ARGB_8888);
            x0Var.j0()[0].s().rewind();
            ImageProcessingUtil.f(x0Var.j0()[0].s(), x0Var.j0()[0].B(), bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }
        if (format == 35) {
            return ImageProcessingUtil.c(x0Var);
        }
        if (format != 256 && format != 4101) {
            f.i("Incorrect image format of the input image proxy: ", x0Var.getFormat(), ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
            return null;
        }
        if (!c(x0Var.getFormat())) {
            c.h(x0Var.getFormat(), "Incorrect image format of the input image proxy: ");
            return null;
        }
        ByteBuffer byteBufferS = x0Var.j0()[0].s();
        int iCapacity = byteBufferS.capacity();
        byte[] bArr = new byte[iCapacity];
        byteBufferS.rewind();
        byteBufferS.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iCapacity, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        kotlinx.io.a.y("Decode jpeg byte array failed");
        return null;
    }

    public static boolean c(int i2) {
        return i2 == 256 || i2 == 4101;
    }

    public static byte[] d(x0 x0Var, Rect rect, int i2, int i3) {
        if (x0Var.getFormat() != 35) {
            c.h(x0Var.getFormat(), "Incorrect image format of the input image proxy: ");
            return null;
        }
        f.b bVar = x0Var.j0()[0];
        f.b bVar2 = x0Var.j0()[1];
        int i4 = 2;
        f.b bVar3 = x0Var.j0()[2];
        ByteBuffer byteBufferS = bVar.s();
        ByteBuffer byteBufferS2 = bVar2.s();
        ByteBuffer byteBufferS3 = bVar3.s();
        byteBufferS.rewind();
        byteBufferS2.rewind();
        byteBufferS3.rewind();
        int iRemaining = byteBufferS.remaining();
        byte[] bArr = new byte[((x0Var.getHeight() * x0Var.getWidth()) / 2) + iRemaining];
        int width = 0;
        for (int i5 = 0; i5 < x0Var.getHeight(); i5++) {
            byteBufferS.get(bArr, width, x0Var.getWidth());
            width += x0Var.getWidth();
            byteBufferS.position(Math.min(iRemaining, bVar.B() + (byteBufferS.position() - x0Var.getWidth())));
        }
        int height = x0Var.getHeight() / 2;
        int width2 = x0Var.getWidth() / 2;
        int iB = bVar3.B();
        int iB2 = bVar2.B();
        int iA = bVar3.A();
        int iA2 = bVar2.A();
        byte[] bArr2 = new byte[iB];
        byte[] bArr3 = new byte[iB2];
        int i6 = 0;
        while (i6 < height) {
            int i7 = i4;
            byteBufferS3.get(bArr2, 0, Math.min(iB, byteBufferS3.remaining()));
            byteBufferS2.get(bArr3, 0, Math.min(iB2, byteBufferS2.remaining()));
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < width2; i10++) {
                int i11 = width + 1;
                bArr[width] = bArr2[i8];
                width += 2;
                bArr[i11] = bArr3[i9];
                i8 += iA;
                i9 += iA2;
            }
            i6++;
            i4 = i7;
        }
        int i12 = i4;
        YuvImage yuvImage = new YuvImage(bArr, 17, x0Var.getWidth(), x0Var.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        n[] nVarArr = l.f1613c;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        k kVar = new k();
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = kVar.f1612a;
        kVar.c("Orientation", strValueOf, arrayList);
        kVar.c("XResolution", "72/1", arrayList);
        kVar.c("YResolution", "72/1", arrayList);
        kVar.c("ResolutionUnit", String.valueOf(i12), arrayList);
        kVar.c("YCbCrPositioning", String.valueOf(1), arrayList);
        kVar.c("Make", Build.MANUFACTURER, arrayList);
        kVar.c("Model", Build.MODEL, arrayList);
        if (x0Var.T0() != null) {
            x0Var.T0().a(kVar);
        }
        kVar.d(i3);
        kVar.c("ImageWidth", String.valueOf(x0Var.getWidth()), arrayList);
        kVar.c("ImageLength", String.valueOf(x0Var.getHeight()), arrayList);
        ArrayList list = Collections.list(new j(kVar));
        if (!((Map) list.get(1)).isEmpty()) {
            kVar.b("ExposureProgram", String.valueOf(0), list);
            kVar.b("ExifVersion", "0230", list);
            kVar.b("ComponentsConfiguration", "1,2,3,0", list);
            kVar.b("MeteringMode", String.valueOf(0), list);
            kVar.b("LightSource", String.valueOf(0), list);
            kVar.b("FlashpixVersion", "0100", list);
            kVar.b("FocalPlaneResolutionUnit", String.valueOf(i12), list);
            kVar.b("FileSource", String.valueOf(3), list);
            kVar.b("SceneType", String.valueOf(1), list);
            kVar.b("CustomRendered", String.valueOf(0), list);
            kVar.b("SceneCaptureType", String.valueOf(0), list);
            kVar.b("Contrast", String.valueOf(0), list);
            kVar.b("Saturation", String.valueOf(0), list);
            kVar.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(i12)).isEmpty()) {
            kVar.b("GPSVersionID", "2300", list);
            kVar.b("GPSSpeedRef", "K", list);
            kVar.b("GPSTrackRef", "T", list);
            kVar.b("GPSImgDirectionRef", "T", list);
            kVar.b("GPSDestBearingRef", "T", list);
            kVar.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect == null ? new Rect(0, 0, x0Var.getWidth(), x0Var.getHeight()) : rect, i2, new m(byteArrayOutputStream, new l(kVar.b, list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        ImageUtil$CodecFailedException.FailureType failureType = ImageUtil$CodecFailedException.FailureType.ENCODE_FAILED;
        throw new ImageUtil$CodecFailedException("YuvImage failed to encode jpeg.");
    }
}
