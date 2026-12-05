package androidx.profileinstaller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11337a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11339d;

    public h(int i2, int i3, long j2, long j3) {
        this.f11337a = i2;
        this.b = i3;
        this.f11338c = j2;
        this.f11339d = j3;
    }

    public static h a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            h hVar = new h(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return hVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f11337a);
            dataOutputStream.writeInt(this.b);
            dataOutputStream.writeLong(this.f11338c);
            dataOutputStream.writeLong(this.f11339d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            h hVar = (h) obj;
            if (this.b == hVar.b && this.f11338c == hVar.f11338c && this.f11337a == hVar.f11337a && this.f11339d == hVar.f11339d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Long.valueOf(this.f11338c), Integer.valueOf(this.f11337a), Long.valueOf(this.f11339d));
    }
}
