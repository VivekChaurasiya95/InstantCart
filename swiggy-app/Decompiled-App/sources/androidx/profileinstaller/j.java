package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import androidx.concurrent.futures.o;
import com.newrelic.agent.android.util.Streams;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f11341a = new o();
    public static final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f11342c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? androidx.compose.foundation.text.input.internal.h.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static i b(int i2) {
        i iVar = new i(i2);
        f11342c = iVar;
        f11341a.set(iVar);
        return f11342c;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    public static void c(Context context, boolean z) {
        int i2;
        boolean z2;
        int i3;
        File file;
        boolean z3;
        File file2;
        long length;
        boolean z4;
        File file3;
        h hVarA;
        h hVar;
        int i4;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z || f11342c == null) {
            synchronized (b) {
                if (z) {
                    i2 = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 28) {
                        file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length2 = file.length();
                        if (file.exists()) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        length = file2.length();
                        if (file2.exists()) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        long jA = a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            hVarA = h.a(file3);
                        } else {
                            hVarA = null;
                        }
                        if (hVarA == null) {
                            if (!z2) {
                                i2 = 327680;
                            } else if (z3) {
                                i2 = 1;
                            } else if (z4) {
                                i2 = 2;
                            }
                        } else if (!z2) {
                            i2 = 327680;
                        } else if (z3) {
                            i2 = 1;
                        } else if (z4) {
                            i2 = 2;
                        }
                        if (z) {
                            i2 = 2;
                        }
                        if (hVarA != null) {
                            i2 = 3;
                        }
                        int i5 = i2;
                        hVar = new h(1, i5, jA, length);
                        if (hVarA != null) {
                            hVar.b(file3);
                        } else {
                            hVar.b(file3);
                        }
                        b(i5);
                        return;
                    }
                    b(262144);
                    return;
                }
                if (f11342c != null) {
                    return;
                }
                i2 = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                    z2 = false;
                }
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28 && i3 != 30) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length3 = file.length();
                    if (file.exists() || length3 <= 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists() || length <= 0) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    try {
                        long jA2 = a(context);
                        file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                hVarA = h.a(file3);
                            } catch (IOException unused2) {
                                b(131072);
                                return;
                            }
                        } else {
                            hVarA = null;
                        }
                        if (hVarA == null && hVarA.f11338c == jA2 && (i4 = hVarA.b) != 2) {
                            i2 = i4;
                        } else if (!z2) {
                            i2 = 327680;
                        } else if (z3) {
                            i2 = 1;
                        } else if (z4) {
                            i2 = 2;
                        }
                        if (z && z4 && i2 != 1) {
                            i2 = 2;
                        }
                        if (hVarA != null && hVarA.b == 2 && i2 == 1 && length3 < hVarA.f11339d) {
                            i2 = 3;
                        }
                        int i6 = i2;
                        hVar = new h(1, i6, jA2, length);
                        if (hVarA != null || !hVarA.equals(hVar)) {
                            try {
                                hVar.b(file3);
                            } catch (IOException unused3) {
                                i6 = 196608;
                            }
                        }
                        b(i6);
                        return;
                    } catch (PackageManager.NameNotFoundException unused4) {
                        b(Streams.DEFAULT_BUFFER_SIZE);
                        return;
                    }
                }
                b(262144);
                return;
                throw th;
            }
        }
    }
}
