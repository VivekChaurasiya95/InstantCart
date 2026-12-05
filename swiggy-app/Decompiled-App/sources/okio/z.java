package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class z extends o {
    @Override // okio.o
    public final n0 appendingSink(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        if (!z || exists(e0Var)) {
            return new d0(new FileOutputStream(e0Var.toFile(), true), new s0());
        }
        m.v(e0Var, " doesn't exist.");
        return null;
    }

    @Override // okio.o
    public void atomicMove(e0 e0Var, e0 e0Var2) throws IOException {
        e0Var.getClass();
        e0Var2.getClass();
        if (e0Var.toFile().renameTo(e0Var2.toFile())) {
            return;
        }
        m.y("failed to move ", e0Var, " to ", e0Var2);
    }

    @Override // okio.o
    public final void createDirectory(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        if (e0Var.toFile().mkdir()) {
            return;
        }
        l lVarMetadataOrNull = metadataOrNull(e0Var);
        if (lVarMetadataOrNull == null || !lVarMetadataOrNull.b) {
            kotlinx.io.a.A(e0Var, "failed to create directory: ");
        } else if (z) {
            m.v(e0Var, " already exists.");
        }
    }

    @Override // okio.o
    public final void delete(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = e0Var.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            kotlinx.io.a.A(e0Var, "failed to delete ");
        } else if (z) {
            m.w(e0Var, "no such file: ");
        }
    }

    @Override // okio.o
    public final List list(e0 e0Var) throws IOException {
        e0Var.getClass();
        File file = e0Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                kotlinx.io.a.A(e0Var, "failed to list ");
                return null;
            }
            m.w(e0Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(e0Var.e(str));
        }
        kotlin.collections.e0.s(arrayList);
        return arrayList;
    }

    @Override // okio.o
    public l metadataOrNull(e0 e0Var) {
        e0Var.getClass();
        File file = e0Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new l(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    @Override // okio.o
    public final k openReadOnly(e0 e0Var) {
        e0Var.getClass();
        return new y(new RandomAccessFile(e0Var.toFile(), "r"), false);
    }

    @Override // okio.o
    public final k openReadWrite(e0 e0Var, boolean z, boolean z2) throws IOException {
        e0Var.getClass();
        if (z && z2) {
            com.google.gson.internal.c.t("Cannot require mustCreate and mustExist at the same time.");
            return null;
        }
        if (z && exists(e0Var)) {
            m.v(e0Var, " already exists.");
            return null;
        }
        if (!z2 || exists(e0Var)) {
            return new y(new RandomAccessFile(e0Var.toFile(), "rw"), true);
        }
        m.v(e0Var, " doesn't exist.");
        return null;
    }

    @Override // okio.o
    public final n0 sink(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        if (!z || !exists(e0Var)) {
            return new d0(new FileOutputStream(e0Var.toFile(), false), new s0());
        }
        m.v(e0Var, " already exists.");
        return null;
    }

    @Override // okio.o
    public final p0 source(e0 e0Var) {
        e0Var.getClass();
        return new x(new FileInputStream(e0Var.toFile()), s0.NONE);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
