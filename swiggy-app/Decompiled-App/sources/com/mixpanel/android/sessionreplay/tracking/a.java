package com.mixpanel.android.sessionreplay.tracking;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.text.selection.y0;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f23796a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f23797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f23798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f23799e;

    public a(Context context) {
        context.getClass();
        this.f23796a = new ConcurrentLinkedQueue();
        this.f23797c = new ReentrantLock();
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        int i2 = 3;
        if (activityManager == null) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "ActivityManager not available, using default pool size");
        } else {
            boolean zIsLowRamDevice = activityManager.isLowRamDevice();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            double d2 = memoryInfo.totalMem / 1.073741824E9d;
            i2 = (zIsLowRamDevice || d2 < 2.0d) ? 2 : 3;
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, String.format("Device RAM: %.2fGB, lowRam=" + zIsLowRamDevice + ", poolSize=" + i2, Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
        }
        this.b = i2;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, l.i(i2, "BitmapPool initialized with max size: "));
    }

    public final Bitmap a(int i2, int i3) {
        Bitmap bitmapCreateBitmap;
        ReentrantLock reentrantLock = this.f23797c;
        reentrantLock.lock();
        try {
            if (this.f23798d == 0 || this.f23799e == 0) {
                this.f23798d = i2;
                this.f23799e = i3;
            }
            Bitmap bitmap = (Bitmap) this.f23796a.poll();
            Bitmap bitmapCreateBitmap2 = null;
            if (bitmap == null || bitmap.isRecycled() || !bitmap.isMutable()) {
                bitmap = null;
            }
            if (bitmap != null && (bitmap.getWidth() != i2 || bitmap.getHeight() != i3)) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Bitmap dimension mismatch (" + bitmap.getWidth() + " x " + bitmap.getHeight() + " vs " + i2 + " x " + i3 + ")");
                bitmap.recycle();
                bitmap = null;
            }
            if (bitmap != null) {
                try {
                    bitmap.eraseColor(0);
                } catch (Exception e2) {
                    ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Failed to clear bitmap: " + e2.getMessage());
                }
                ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Reusing bitmap from pool (size=" + this.f23796a.size() + ")");
                reentrantLock.unlock();
                return bitmap;
            }
            try {
                ArrayList arrayList4 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Creating new bitmap (" + i2 + " x " + i3 + ")");
                bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.RGB_565);
            } catch (OutOfMemoryError e3) {
                ArrayList arrayList5 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "OOM on bitmap alloc, clearing pool and retrying: " + e3.getMessage());
                b();
                try {
                    bitmapCreateBitmap2 = Bitmap.createBitmap(i2, i3, Bitmap.Config.RGB_565);
                } catch (OutOfMemoryError e4) {
                    ArrayList arrayList6 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Failed again after clear: " + e4.getMessage());
                }
                bitmapCreateBitmap = bitmapCreateBitmap2;
            }
            reentrantLock.unlock();
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
        reentrantLock.unlock();
        throw th;
    }

    public final void b() {
        ReentrantLock reentrantLock = this.f23797c;
        reentrantLock.lock();
        try {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Clearing bitmap pool (" + this.f23796a.size() + ")");
            com.google.accompanist.drawablepainter.a aVar = new com.google.accompanist.drawablepainter.a(this, 1);
            Iterator it = new kotlin.sequences.a(new kotlin.sequences.l(aVar, new y0(4, aVar))).iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            this.f23798d = 0;
            this.f23799e = 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(Bitmap bitmap) {
        ReentrantLock reentrantLock = this.f23797c;
        reentrantLock.lock();
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    if (bitmap.getWidth() == this.f23798d && bitmap.getHeight() == this.f23799e) {
                        if (this.f23796a.size() >= this.b) {
                            bitmap.recycle();
                            return;
                        }
                        this.f23796a.offer(bitmap);
                        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Bitmap released to pool (size=" + this.f23796a.size() + ")");
                        return;
                    }
                    bitmap.recycle();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
