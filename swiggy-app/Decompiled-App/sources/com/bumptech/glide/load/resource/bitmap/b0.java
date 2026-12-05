package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.a1;
import com.bumptech.glide.load.engine.c0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements com.bumptech.glide.load.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15399d = new com.bumptech.glide.load.f("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new androidx.appcompat.app.v(20));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15400e = new com.bumptech.glide.load.f("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new androidx.appcompat.app.w(22));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.moengage.pushbase.a f15401f = new com.moengage.pushbase.a(13);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f15402g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f15403a;
    public final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.pushbase.a f15404c = f15401f;

    public b0(com.bumptech.glide.load.engine.bitmap_recycle.b bVar, a0 a0Var) {
        this.b = bVar;
        this.f15403a = a0Var;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, com.bumptech.glide.load.g gVar) {
        return true;
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) throws Exception {
        long jLongValue = ((Long) gVar.c(f15399d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(jLongValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
            return null;
        }
        Integer num = (Integer) gVar.c(f15400e);
        if (num == null) {
            num = 2;
        }
        l lVar = (l) gVar.c(l.f15416g);
        if (lVar == null) {
            lVar = l.f15415f;
        }
        l lVar2 = lVar;
        this.f15404c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f15403a.j(mediaMetadataRetriever, obj);
            return d.e(c(obj, mediaMetadataRetriever, jLongValue, num.intValue(), i2, i3, lVar2), this.b);
        } finally {
            if (Build.VERSION.SDK_INT >= 29) {
                a1.v(mediaMetadataRetriever);
            }
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:67:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0141  */
    /* JADX WARN: Code duplicated, block: B:84:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0187  */
    public final Bitmap c(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j2, int i2, int i3, int i4, l lVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        MediaExtractor mediaExtractor;
        String str = Build.DEVICE;
        Bitmap bitmapCreateBitmap = null;
        if (str != null && str.matches(".+_cheets|cheets_.+")) {
            try {
                if ("video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    mediaExtractor = new MediaExtractor();
                    try {
                        this.f15403a.d(mediaExtractor, obj);
                        int trackCount = mediaExtractor.getTrackCount();
                        for (int i10 = 0; i10 < trackCount; i10++) {
                            if ("video/x-vnd.on2.vp8".equals(mediaExtractor.getTrackFormat(i10).getString("mime"))) {
                                mediaExtractor.release();
                                defpackage.e.f("Cannot decode VP8 video on CrOS.");
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            if (Log.isLoggable("VideoDecoder", 3)) {
                                LogInstrumentation.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                            }
                            if (mediaExtractor != null) {
                            }
                            if (Build.VERSION.SDK_INT >= 27) {
                                try {
                                    i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                                    i8 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                                    i9 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                                    if (i9 != 90) {
                                        i8 = i7;
                                        i7 = i8;
                                    } else {
                                        i8 = i7;
                                        i7 = i8;
                                    }
                                    float fB = lVar.b(i7, i8, i3, i4);
                                    bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j2, i2, Math.round(i7 * fB), Math.round(fB * i8));
                                } catch (Throwable th2) {
                                    if (Log.isLoggable("VideoDecoder", 3)) {
                                        LogInstrumentation.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
                                    }
                                }
                            }
                            if (bitmapCreateBitmap == null) {
                                bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j2, i2);
                            }
                            if (Build.MODEL.startsWith("Pixel")) {
                                i5 = Build.VERSION.SDK_INT;
                                if (i5 >= 30) {
                                    try {
                                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
                                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
                                        i6 = Integer.parseInt(strExtractMetadata);
                                        int i11 = Integer.parseInt(strExtractMetadata2);
                                        if (i6 != 7) {
                                            if (Log.isLoggable("VideoDecoder", 3)) {
                                                LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                            }
                                            Matrix matrix = new Matrix();
                                            matrix.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                                        } else {
                                            if (Log.isLoggable("VideoDecoder", 3)) {
                                                LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                            }
                                            Matrix matrix2 = new Matrix();
                                            matrix2.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
                                        }
                                    } catch (NumberFormatException unused) {
                                        if (Log.isLoggable("VideoDecoder", 3)) {
                                            LogInstrumentation.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                                        }
                                    }
                                }
                            } else {
                                i5 = Build.VERSION.SDK_INT;
                                if (i5 >= 30) {
                                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(36);
                                    String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(35);
                                    i6 = Integer.parseInt(strExtractMetadata3);
                                    int i12 = Integer.parseInt(strExtractMetadata4);
                                    if (i6 != 7) {
                                        if (Log.isLoggable("VideoDecoder", 3)) {
                                            LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                        }
                                        Matrix matrix3 = new Matrix();
                                        matrix3.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix3, true);
                                    } else {
                                        if (Log.isLoggable("VideoDecoder", 3)) {
                                            LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                                        }
                                        Matrix matrix4 = new Matrix();
                                        matrix4.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix4, true);
                                    }
                                }
                            }
                            if (bitmapCreateBitmap != null) {
                                return bitmapCreateBitmap;
                            }
                            throw new RuntimeException() { // from class: com.bumptech.glide.load.resource.bitmap.VideoDecoder$VideoDecoderException
                                private static final long serialVersionUID = -2556382523004027815L;
                            };
                        } catch (Throwable th3) {
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                            }
                            throw th3;
                        }
                    }
                    mediaExtractor.release();
                }
            } catch (Throwable th4) {
                th = th4;
                mediaExtractor = null;
            }
        }
        if (Build.VERSION.SDK_INT >= 27 && i3 != Integer.MIN_VALUE && i4 != Integer.MIN_VALUE && lVar != l.f15414e) {
            i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            i8 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            i9 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i9 != 90 || i9 == 270) {
                i8 = i7;
                i7 = i8;
            }
            float fB2 = lVar.b(i7, i8, i3, i4);
            bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j2, i2, Math.round(i7 * fB2), Math.round(fB2 * i8));
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j2, i2);
        }
        if (Build.MODEL.startsWith("Pixel") || Build.VERSION.SDK_INT != 33) {
            i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30 && i5 < 33) {
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(36);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(35);
                i6 = Integer.parseInt(strExtractMetadata5);
                int i13 = Integer.parseInt(strExtractMetadata6);
                if ((i6 != 7 || i6 == 6) && i13 == 6 && Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix5 = new Matrix();
                    matrix5.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix5, true);
                }
            }
        } else {
            Iterator it = f15402g.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!Build.ID.startsWith((String) it.next()));
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(36);
            String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(35);
            i6 = Integer.parseInt(strExtractMetadata7);
            int i14 = Integer.parseInt(strExtractMetadata8);
            if (i6 != 7) {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                }
                Matrix matrix6 = new Matrix();
                matrix6.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix6, true);
            } else {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    LogInstrumentation.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                }
                Matrix matrix7 = new Matrix();
                matrix7.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix7, true);
            }
        }
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        throw new RuntimeException() { // from class: com.bumptech.glide.load.resource.bitmap.VideoDecoder$VideoDecoderException
            private static final long serialVersionUID = -2556382523004027815L;
        };
    }
}
