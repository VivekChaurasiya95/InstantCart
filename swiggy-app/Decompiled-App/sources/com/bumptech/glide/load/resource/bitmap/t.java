package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f15431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f15432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final File f15433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile t f15434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile int f15435k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15436a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15439e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f15440f = new AtomicBoolean(false);

    static {
        int i2 = Build.VERSION.SDK_INT;
        f15431g = i2 < 29;
        f15432h = i2 >= 26;
        f15433i = new File("/proc/self/fd");
        f15435k = -1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0066  */
    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
    public t() {
        boolean zContains;
        boolean z;
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT != 27) {
                zContains = false;
            } else {
                zContains = Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
            }
            z = zContains ? false : true;
        } else {
            Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Build.MODEL.startsWith((String) it.next())) {
                    }
                } else {
                    if (Build.VERSION.SDK_INT != 27) {
                        zContains = false;
                    } else {
                        zContains = Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
                    }
                    if (zContains) {
                    }
                }
            }
        }
        this.f15436a = z;
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = 20000;
            this.f15437c = 0;
        } else {
            this.b = 700;
            this.f15437c = 128;
        }
    }

    public static t a() {
        if (f15434j == null) {
            synchronized (t.class) {
                try {
                    if (f15434j == null) {
                        f15434j = new t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15434j;
    }

    public final boolean b(int i2, int i3, boolean z, boolean z2) {
        boolean z3;
        if (z) {
            if (this.f15436a) {
                if (f15432h) {
                    if (!f15431g || this.f15440f.get()) {
                        if (!z2) {
                            int i4 = this.f15437c;
                            if (i2 < i4) {
                                if (Log.isLoggable("HardwareConfig", 2)) {
                                    LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because width is too small");
                                    return false;
                                }
                            } else if (i3 >= i4) {
                                synchronized (this) {
                                    try {
                                        int i5 = this.f15438d + 1;
                                        this.f15438d = i5;
                                        if (i5 >= 50) {
                                            this.f15438d = 0;
                                            int length = f15433i.list().length;
                                            long j2 = f15435k != -1 ? f15435k : this.b;
                                            boolean z4 = ((long) length) < j2;
                                            this.f15439e = z4;
                                            if (!z4 && Log.isLoggable("Downsampler", 5)) {
                                                LogInstrumentation.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + j2);
                                            }
                                        }
                                        z3 = this.f15439e;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (z3) {
                                    return true;
                                }
                                if (Log.isLoggable("HardwareConfig", 2)) {
                                    LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                                }
                            } else if (Log.isLoggable("HardwareConfig", 2)) {
                                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because height is too small");
                                return false;
                            }
                        } else if (Log.isLoggable("HardwareConfig", 2)) {
                            LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                            return false;
                        }
                    } else if (Log.isLoggable("HardwareConfig", 2)) {
                        LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by app state");
                        return false;
                    }
                } else if (Log.isLoggable("HardwareConfig", 2)) {
                    LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by sdk");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by device model");
                return false;
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by caller");
            return false;
        }
        return false;
    }
}
