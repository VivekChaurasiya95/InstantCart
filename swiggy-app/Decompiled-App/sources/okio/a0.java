package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends z {
    public static Long a(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long lValueOf = Long.valueOf(millis);
        if (millis != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // okio.z, okio.o
    public final void atomicMove(e0 e0Var, e0 e0Var2) throws IOException {
        e0Var.getClass();
        e0Var2.getClass();
        try {
            Path path = Paths.get(e0Var.f88826a.u(), new String[0]);
            path.getClass();
            Path path2 = Paths.get(e0Var2.f88826a.u(), new String[0]);
            path2.getClass();
            Files.move(path, path2, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            kotlinx.io.a.B("atomic move not supported");
        } catch (NoSuchFileException e2) {
            throw new FileNotFoundException(e2.getMessage());
        }
    }

    @Override // okio.z, okio.o
    public final l metadataOrNull(e0 e0Var) {
        e0 e0VarF;
        e0Var.getClass();
        Path path = Paths.get(e0Var.f88826a.u(), new String[0]);
        path.getClass();
        try {
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) m.a(), LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            if (symbolicLink != null) {
                String str = e0.b;
                e0VarF = in.swiggy.dls.componentkit.view.recycler.c.f(symbolicLink.toString(), false);
            } else {
                e0VarF = null;
            }
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lA = fileTimeCreationTime != null ? a(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lA2 = fileTimeLastModifiedTime != null ? a(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new l(zIsRegularFile, zIsDirectory, e0VarF, lValueOf, lA, lA2, fileTimeLastAccessTime != null ? a(fileTimeLastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // okio.z
    public final String toString() {
        return "NioSystemFileSystem";
    }
}
