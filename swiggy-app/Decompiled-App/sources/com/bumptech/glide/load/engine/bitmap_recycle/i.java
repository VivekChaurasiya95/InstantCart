package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.util.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Bitmap.Config f15162j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f15163a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.shape.e f15164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15170i;

    public i(long j2) {
        m mVar = new m();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        if (Build.VERSION.SDK_INT >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f15165d = j2;
        this.f15163a = mVar;
        this.b = setUnmodifiableSet;
        this.f15164c = new com.google.android.material.shape.e(12);
    }

    public final void a() {
        LogInstrumentation.v("LruBitmapPool", "Hits=" + this.f15167f + ", misses=" + this.f15168g + ", puts=" + this.f15169h + ", evictions=" + this.f15170i + ", currentSize=" + this.f15166e + ", maxSize=" + this.f15165d + "\nStrategy=" + this.f15163a);
    }

    public final synchronized Bitmap b(int i2, int i3, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.f15163a.b(i2, i3, config != null ? config : f15162j);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f15163a.getClass();
                    LogInstrumentation.d("LruBitmapPool", "Missing bitmap=".concat(m.c(n.d(config) * i2 * i3, config)));
                }
                this.f15168g++;
            } else {
                this.f15167f++;
                long j2 = this.f15166e;
                this.f15163a.getClass();
                this.f15166e = j2 - ((long) n.c(bitmapB));
                this.f15164c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f15163a.getClass();
                LogInstrumentation.v("LruBitmapPool", "Get bitmap=".concat(m.c(n.d(config) * i2 * i3, config)));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final void c(int i2) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            LogInstrumentation.d("LruBitmapPool", "trimMemory, level=" + i2);
        }
        if (i2 >= 40 || i2 >= 20) {
            s();
        } else if (i2 >= 20 || i2 == 15) {
            e(this.f15165d / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final Bitmap d(int i2, int i3, Bitmap.Config config) {
        Bitmap bitmapB = b(i2, i3, config);
        if (bitmapB != null) {
            return bitmapB;
        }
        if (config == null) {
            config = f15162j;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }

    public final synchronized void e(long j2) {
        while (this.f15166e > j2) {
            try {
                m mVar = this.f15163a;
                Bitmap bitmap = (Bitmap) mVar.b.e();
                if (bitmap != null) {
                    mVar.a(bitmap, Integer.valueOf(n.c(bitmap)));
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        LogInstrumentation.w("LruBitmapPool", "Size mismatch, resetting");
                        a();
                    }
                    this.f15166e = 0L;
                    return;
                }
                this.f15164c.getClass();
                long j3 = this.f15166e;
                this.f15163a.getClass();
                this.f15166e = j3 - ((long) n.c(bitmap));
                this.f15170i++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    this.f15163a.getClass();
                    sb.append(m.c(n.c(bitmap), bitmap.getConfig()));
                    LogInstrumentation.d("LruBitmapPool", sb.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    a();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized void g(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f15163a.getClass();
                if (n.c(bitmap) <= this.f15165d && this.b.contains(bitmap.getConfig())) {
                    this.f15163a.getClass();
                    int iC = n.c(bitmap);
                    this.f15163a.e(bitmap);
                    this.f15164c.getClass();
                    this.f15169h++;
                    this.f15166e += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f15163a.getClass();
                        LogInstrumentation.v("LruBitmapPool", "Put bitmap in pool=".concat(m.c(n.c(bitmap), bitmap.getConfig())));
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        a();
                    }
                    e(this.f15165d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.f15163a.getClass();
                sb.append(m.c(n.c(bitmap), bitmap.getConfig()));
                sb.append(", is mutable: ");
                sb.append(bitmap.isMutable());
                sb.append(", is allowed config: ");
                sb.append(this.b.contains(bitmap.getConfig()));
                LogInstrumentation.v("LruBitmapPool", sb.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final void s() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            LogInstrumentation.d("LruBitmapPool", "clearMemory");
        }
        e(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final Bitmap u(int i2, int i3, Bitmap.Config config) {
        Bitmap bitmapB = b(i2, i3, config);
        if (bitmapB != null) {
            bitmapB.eraseColor(0);
            return bitmapB;
        }
        if (config == null) {
            config = f15162j;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }
}
