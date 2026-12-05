package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.c0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.bumptech.glide.load.i {
    public static final com.bumptech.glide.load.f b = com.bumptech.glide.load.f.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15405c = new com.bumptech.glide.load.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, com.bumptech.glide.load.f.f15317e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f15406a;

    public c(com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.f15406a = hVar;
    }

    @Override // com.bumptech.glide.load.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean n(c0 c0Var, File file, com.bumptech.glide.load.g gVar) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) c0Var.get();
        com.bumptech.glide.load.f fVar = f15405c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) gVar.c(fVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i2 = com.bumptech.glide.util.h.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) gVar.c(b)).intValue();
        OutputStream bVar = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    com.bumptech.glide.load.engine.bitmap_recycle.h hVar = this.f15406a;
                    if (hVar != null) {
                        try {
                            bVar = new com.bumptech.glide.load.data.b(fileOutputStream, hVar);
                        } catch (IOException e2) {
                            e = e2;
                            bVar = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                LogInstrumentation.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (bVar != null) {
                                try {
                                    bVar.close();
                                } catch (IOException unused) {
                                }
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            bVar = fileOutputStream;
                            if (bVar != null) {
                                try {
                                    bVar.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        bVar = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, bVar);
                    bVar.close();
                    try {
                        bVar.close();
                    } catch (IOException unused3) {
                    }
                    z = true;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e3) {
                e = e3;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                LogInstrumentation.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + com.bumptech.glide.util.n.c(bitmap) + " in " + com.bumptech.glide.util.h.a(jElapsedRealtimeNanos) + ", options format: " + gVar.c(fVar) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.bumptech.glide.load.i
    public final EncodeStrategy o(com.bumptech.glide.load.g gVar) {
        return EncodeStrategy.TRANSFORMED;
    }
}
