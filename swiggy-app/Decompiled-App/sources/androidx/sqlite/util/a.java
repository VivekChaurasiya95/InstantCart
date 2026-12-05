package androidx.sqlite.util;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f12017e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12018a;
    public final File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f12019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f12020d;

    public a(File file, String str, boolean z) {
        Lock lock;
        str.getClass();
        this.f12018a = z;
        this.b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f12017e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12019c = lock;
    }

    public final void a(boolean z) {
        this.f12019c.lock();
        if (z) {
            File file = this.b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f12020d = channel;
            } catch (IOException e2) {
                this.f12020d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e2);
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f12020d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f12019c.unlock();
    }
}
