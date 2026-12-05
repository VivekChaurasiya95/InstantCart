package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.PreferredColorSpace;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15419f = com.bumptech.glide.load.f.a(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15420g = new com.bumptech.glide.load.f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, com.bumptech.glide.load.f.f15317e);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.moengage.pushbase.a f15423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ArrayDeque f15424k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f15425a;
    public final DisplayMetrics b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f15426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f15427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f15428e = t.a();

    static {
        l lVar = l.b;
        Boolean bool = Boolean.FALSE;
        f15421h = com.bumptech.glide.load.f.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f15422i = com.bumptech.glide.load.f.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f15423j = new com.moengage.pushbase.a(12);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = com.bumptech.glide.util.n.f15618a;
        f15424k = new ArrayDeque(0);
    }

    public n(ArrayList arrayList, DisplayMetrics displayMetrics, com.bumptech.glide.load.engine.bitmap_recycle.b bVar, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.f15427d = arrayList;
        com.bumptech.glide.e.h(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        com.bumptech.glide.e.h(bVar, "Argument must not be null");
        this.f15425a = bVar;
        com.bumptech.glide.e.h(hVar, "Argument must not be null");
        this.f15426c = hVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap c(u uVar, BitmapFactory.Options options, m mVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        if (!options.inJustDecodeBounds) {
            mVar.l();
            uVar.i();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = x.b;
        lock.lock();
        try {
            try {
                Bitmap bitmapH = uVar.h(options);
                lock.unlock();
                return bitmapH;
            } catch (IllegalArgumentException e2) {
                StringBuilder sbU = defpackage.w.u("Exception decoding bitmap, outWidth: ", ", outHeight: ", i2, i3, ", outMimeType: ");
                sbU.append(str);
                sbU.append(", inBitmap: ");
                sbU.append(d(options.inBitmap));
                IOException iOException = new IOException(sbU.toString(), e2);
                if (Log.isLoggable("Downsampler", 3)) {
                    LogInstrumentation.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOException);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOException;
                }
                try {
                    bVar.g(bitmap);
                    options.inBitmap = null;
                    Bitmap bitmapC = c(uVar, options, mVar, bVar);
                    x.b.unlock();
                    return bitmapC;
                } catch (IOException unused) {
                    throw iOException;
                }
            }
        } catch (Throwable th) {
            x.b.unlock();
            throw th;
        }
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final d a(u uVar, int i2, int i3, com.bumptech.glide.load.g gVar, m mVar) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f15426c.c(Streams.DEFAULT_BUFFER_SIZE, byte[].class);
        synchronized (n.class) {
            arrayDeque = f15424k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) gVar.c(f15419f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) gVar.c(f15420g);
        l lVar = (l) gVar.c(l.f15416g);
        boolean zBooleanValue = ((Boolean) gVar.c(f15421h)).booleanValue();
        com.bumptech.glide.load.f fVar = f15422i;
        try {
            d dVarE = d.e(b(uVar, options, lVar, decodeFormat, preferredColorSpace, gVar.c(fVar) != null && ((Boolean) gVar.c(fVar)).booleanValue(), i2, i3, zBooleanValue, mVar), this.f15425a);
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return dVarE;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = f15424k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f15426c.g(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:102:0x023f  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:163:0x0394  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e0  */
    public final Bitmap b(u uVar, BitmapFactory.Options options, l lVar, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, m mVar) {
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        String str;
        String str2;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar;
        int i8;
        boolean zHasAlpha;
        boolean z4;
        int i9;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar2;
        Bitmap bitmapU;
        ColorSpace colorSpace;
        Bitmap.Config config;
        int i10;
        int i11;
        int iFloor;
        int iFloor2;
        int iRound;
        int iRound2;
        double dB;
        double d2;
        int i12;
        int i13;
        double d3;
        int i14;
        int i15 = com.bumptech.glide.util.h.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar3 = this.f15425a;
        c(uVar, options, mVar, bVar3);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i16 = iArr[0];
        int i17 = iArr[1];
        String str3 = options.outMimeType;
        boolean z5 = (i16 == -1 || i17 == -1) ? false : z;
        int iM = uVar.m();
        switch (iM) {
            case 3:
            case 4:
                i4 = 180;
                break;
            case 5:
            case 6:
                i4 = 90;
                break;
            case 7:
            case 8:
                i4 = 270;
                break;
            default:
                i4 = 0;
                break;
        }
        switch (iM) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        if (i2 == Integer.MIN_VALUE) {
            if (i4 != 90) {
                i5 = 270;
                if (i4 != 270) {
                    i6 = i16;
                }
            } else {
                i5 = 270;
            }
            i6 = i17;
        } else {
            i5 = 270;
            i6 = i2;
        }
        if (i3 == Integer.MIN_VALUE) {
            i7 = (i4 == 90 || i4 == i5) ? i16 : i17;
        } else {
            i7 = i3;
        }
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeE = uVar.E();
        boolean z6 = z5;
        if (i16 <= 0 || i17 <= 0) {
            str = ", density: ";
            str2 = ", target density: ";
            bVar = bVar3;
            i8 = i6;
            if (Log.isLoggable("Downsampler", 3)) {
                LogInstrumentation.d("Downsampler", "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeE + " with target [" + i8 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i7 + "]");
            }
        } else {
            if (i4 == 90 || i4 == 270) {
                i10 = i17;
                i11 = i16;
            } else {
                i11 = i17;
                i10 = i16;
            }
            i8 = i6;
            float fB = lVar.b(i10, i11, i8, i7);
            if (fB <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                StringBuilder sb = new StringBuilder("Cannot scale with factor: ");
                sb.append(fB);
                sb.append(" from: ");
                sb.append(lVar);
                sb.append(", source: [");
                androidx.camera.camera2.internal.l.B(i16, i17, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "], target: [", sb);
                com.google.gson.internal.c.t(androidx.compose.ui.unit.a.h(i8, i7, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "]", sb));
                return null;
            }
            DownsampleStrategy$SampleSizeRounding downsampleStrategy$SampleSizeRoundingA = lVar.a(i10, i11, i8, i7);
            if (downsampleStrategy$SampleSizeRoundingA == null) {
                com.google.gson.internal.c.t("Cannot round with null rounding");
                return null;
            }
            int i18 = i4;
            float f2 = i10;
            int i19 = i10;
            float f3 = i11;
            int i20 = i11;
            int i21 = (int) (((double) (fB * f3)) + 0.5d);
            int i22 = i19 / ((int) (((double) (fB * f2)) + 0.5d));
            int i23 = i20 / i21;
            DownsampleStrategy$SampleSizeRounding downsampleStrategy$SampleSizeRounding = DownsampleStrategy$SampleSizeRounding.MEMORY;
            int iMax = Math.max(1, Integer.highestOneBit(downsampleStrategy$SampleSizeRoundingA == downsampleStrategy$SampleSizeRounding ? Math.max(i22, i23) : Math.min(i22, i23)));
            if (downsampleStrategy$SampleSizeRoundingA == downsampleStrategy$SampleSizeRounding && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageHeaderParser$ImageTypeE == ImageHeaderParser$ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                float f4 = f3 / fMin;
                iFloor = (int) Math.ceil(f2 / fMin);
                iFloor2 = (int) Math.ceil(f4);
                int i24 = iMax / 8;
                if (i24 > 0) {
                    iFloor /= i24;
                    iFloor2 /= i24;
                }
            } else {
                if (imageHeaderParser$ImageTypeE == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeE == ImageHeaderParser$ImageType.PNG_A) {
                    float f5 = iMax;
                    float f6 = f3 / f5;
                    iFloor = (int) Math.floor(f2 / f5);
                    iFloor2 = (int) Math.floor(f6);
                } else if (imageHeaderParser$ImageTypeE.isWebp()) {
                    float f7 = iMax;
                    iRound2 = Math.round(f2 / f7);
                    iRound = Math.round(f3 / f7);
                } else if (i19 % iMax == 0 && i20 % iMax == 0) {
                    iRound2 = i19 / iMax;
                    iRound = i20 / iMax;
                } else {
                    options.inJustDecodeBounds = true;
                    c(uVar, options, mVar, bVar3);
                    options.inJustDecodeBounds = false;
                    int[] iArr2 = {options.outWidth, options.outHeight};
                    int i25 = iArr2[0];
                    iRound = iArr2[1];
                    iRound2 = i25;
                }
                bVar = bVar3;
                dB = lVar.b(iRound2, iRound, i8, i7);
                if (dB <= 1.0d) {
                    d2 = dB;
                } else {
                    d2 = 1.0d / dB;
                }
                int iRound3 = (int) Math.round(d2 * 2.147483647E9d);
                int i26 = (int) ((((double) iRound3) * dB) + 0.5d);
                float f8 = i26 / iRound3;
                i12 = iMax;
                i13 = iRound;
                options.inTargetDensity = (int) (((dB / ((double) f8)) * ((double) i26)) + 0.5d);
                if (dB <= 1.0d) {
                    d3 = dB;
                } else {
                    d3 = 1.0d / dB;
                }
                int iRound4 = (int) Math.round(d3 * 2.147483647E9d);
                options.inDensity = iRound4;
                i14 = options.inTargetDensity;
                if (i14 > 0 || iRound4 <= 0 || i14 == iRound4) {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                } else {
                    options.inScaled = true;
                }
                if (Log.isLoggable("Downsampler", 2)) {
                    StringBuilder sbU = defpackage.w.u("Calculate scaling, source: [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, i16, i17, "], degreesToRotate: ");
                    androidx.camera.camera2.internal.l.B(i18, i8, ", target: [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, sbU);
                    androidx.camera.camera2.internal.l.B(i7, iRound2, "], power of two scaled: [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, sbU);
                    sbU.append(i13);
                    sbU.append("], exact scale factor: ");
                    sbU.append(fB);
                    sbU.append(", power of 2 sample size: ");
                    sbU.append(i12);
                    sbU.append(", adjusted scale factor: ");
                    sbU.append(dB);
                    str2 = ", target density: ";
                    sbU.append(str2);
                    sbU.append(options.inTargetDensity);
                    str = ", density: ";
                    sbU.append(str);
                    sbU.append(options.inDensity);
                    LogInstrumentation.v("Downsampler", sbU.toString());
                } else {
                    str = r6;
                    str2 = ", target density: ";
                }
            }
            int i27 = iFloor2;
            iRound2 = iFloor;
            iRound = i27;
            bVar = bVar3;
            dB = lVar.b(iRound2, iRound, i8, i7);
            if (dB <= 1.0d) {
                d2 = dB;
            } else {
                d2 = 1.0d / dB;
            }
            int iRound5 = (int) Math.round(d2 * 2.147483647E9d);
            int i28 = (int) ((((double) iRound5) * dB) + 0.5d);
            float f9 = i28 / iRound5;
            i12 = iMax;
            i13 = iRound;
            options.inTargetDensity = (int) (((dB / ((double) f9)) * ((double) i28)) + 0.5d);
            if (dB <= 1.0d) {
                d3 = dB;
            } else {
                d3 = 1.0d / dB;
            }
            int iRound6 = (int) Math.round(d3 * 2.147483647E9d);
            options.inDensity = iRound6;
            i14 = options.inTargetDensity;
            if (i14 > 0) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            }
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbU2 = defpackage.w.u("Calculate scaling, source: [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, i16, i17, "], degreesToRotate: ");
                androidx.camera.camera2.internal.l.B(i18, i8, ", target: [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, sbU2);
                androidx.camera.camera2.internal.l.B(i7, iRound2, "], power of two scaled: [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, sbU2);
                sbU2.append(i13);
                sbU2.append("], exact scale factor: ");
                sbU2.append(fB);
                sbU2.append(", power of 2 sample size: ");
                sbU2.append(i12);
                sbU2.append(", adjusted scale factor: ");
                sbU2.append(dB);
                str2 = ", target density: ";
                sbU2.append(str2);
                sbU2.append(options.inTargetDensity);
                str = ", density: ";
                sbU2.append(str);
                sbU2.append(options.inDensity);
                LogInstrumentation.v("Downsampler", sbU2.toString());
            } else {
                str = r6;
                str2 = ", target density: ";
            }
        }
        boolean zB = this.f15428e.b(i8, i7, z6, z3);
        if (zB) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        if (zB) {
            z4 = true;
        } else if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
            try {
                zHasAlpha = uVar.E().hasAlpha();
            } catch (IOException e2) {
                if (Log.isLoggable("Downsampler", 3)) {
                    LogInstrumentation.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e2);
                }
                zHasAlpha = false;
            }
            Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            options.inPreferredConfig = config2;
            if (config2 == Bitmap.Config.RGB_565) {
                z4 = true;
                options.inDither = true;
            } else {
                z4 = true;
            }
        } else {
            z4 = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        if (i16 < 0 || i17 < 0 || !z2) {
            int i29 = options.inTargetDensity;
            float f10 = (i29 <= 0 || (i9 = options.inDensity) <= 0 || i29 == i9) ? false : z4 ? i29 / options.inDensity : 1.0f;
            int i30 = options.inSampleSize;
            float f11 = i30;
            int iCeil = (int) Math.ceil(i16 / f11);
            int iCeil2 = (int) Math.ceil(i17 / f11);
            int iRound7 = Math.round(iCeil * f10);
            int iRound8 = Math.round(iCeil2 * f10);
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbU3 = defpackage.w.u("Calculated target [", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, iRound7, iRound8, "] for source [");
                androidx.camera.camera2.internal.l.B(i16, i17, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "], sampleSize: ", sbU3);
                sbU3.append(i30);
                sbU3.append(", targetDensity: ");
                sbU3.append(options.inTargetDensity);
                sbU3.append(str);
                sbU3.append(options.inDensity);
                sbU3.append(", density multiplier: ");
                sbU3.append(f10);
                LogInstrumentation.v("Downsampler", sbU3.toString());
            }
            i8 = iRound7;
            i7 = iRound8;
        }
        if (i8 <= 0 || i7 <= 0) {
            bVar2 = bVar;
        } else {
            if (Build.VERSION.SDK_INT < 26) {
                config = null;
            } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
                bVar2 = bVar;
            } else {
                config = options.outConfig;
            }
            if (config == null) {
                config = options.inPreferredConfig;
            }
            bVar2 = bVar;
            options.inBitmap = bVar2.d(i8, i7, config);
        }
        if (preferredColorSpace != null) {
            int i31 = Build.VERSION.SDK_INT;
            if (i31 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get(preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut() ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i31 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapC = c(uVar, options, mVar, bVar2);
        mVar.a(bitmapC, bVar2);
        if (Log.isLoggable("Downsampler", 2)) {
            StringBuilder sb2 = new StringBuilder("Decoded ");
            sb2.append(d(bitmapC));
            sb2.append(" from [");
            sb2.append(i16);
            sb2.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
            androidx.compose.ui.unit.a.x(sb2, i17, "] ", str3, " with inBitmap ");
            sb2.append(d(options.inBitmap));
            sb2.append(" for [");
            sb2.append(i2);
            sb2.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
            sb2.append(i3);
            sb2.append("], sample size: ");
            sb2.append(options.inSampleSize);
            sb2.append(str);
            sb2.append(options.inDensity);
            sb2.append(str2);
            sb2.append(options.inTargetDensity);
            sb2.append(", thread: ");
            sb2.append(Thread.currentThread().getName());
            sb2.append(", duration: ");
            sb2.append(com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
            LogInstrumentation.v("Downsampler", sb2.toString());
        }
        if (bitmapC == null) {
            return null;
        }
        bitmapC.setDensity(this.b.densityDpi);
        switch (iM) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                Matrix matrix = new Matrix();
                switch (iM) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapC.getWidth(), bitmapC.getHeight());
                matrix.mapRect(rectF);
                bitmapU = bVar2.u(Math.round(rectF.width()), Math.round(rectF.height()), bitmapC.getConfig() != null ? bitmapC.getConfig() : Bitmap.Config.ARGB_8888);
                matrix.postTranslate(-rectF.left, -rectF.top);
                bitmapU.setHasAlpha(bitmapC.hasAlpha());
                x.a(bitmapC, bitmapU, matrix);
                break;
            default:
                bitmapU = bitmapC;
                break;
        }
        if (!bitmapC.equals(bitmapU)) {
            bVar2.g(bitmapC);
        }
        return bitmapU;
    }
}
