package org.apache.commons.io;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.UserPrincipal;
import java.util.Set;
import org.apache.commons.io.function.IOBiFunction;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements IOBiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88973a;

    public /* synthetic */ i(int i2) {
        this.f88973a = i2;
    }

    @Override // org.apache.commons.io.function.IOBiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f88973a) {
            case 0:
                return FileUtils.lambda$listAccumulate$8((Path) obj, (IOException) obj2);
            case 1:
                return Files.newOutputStream((Path) obj, (OpenOption[]) obj2);
            case 2:
                return Files.walkFileTree((Path) obj, (FileVisitor) obj2);
            case 3:
                return Files.createDirectories((Path) obj, (FileAttribute[]) obj2);
            case 4:
                return Files.createLink((Path) obj, (Path) obj2);
            case 5:
                return Long.valueOf(Files.copy((Path) obj, (OutputStream) obj2));
            case 6:
                return Files.newBufferedReader((Path) obj, (Charset) obj2);
            case 7:
                return Files.newDirectoryStream((Path) obj, (DirectoryStream.Filter<? super Path>) obj2);
            case 8:
                return Files.getPosixFilePermissions((Path) obj, (LinkOption[]) obj2);
            case 9:
                return Files.newDirectoryStream((Path) obj, (String) obj2);
            case 10:
                return Files.setLastModifiedTime((Path) obj, (FileTime) obj2);
            case 11:
                return Files.getOwner((Path) obj, (LinkOption[]) obj2);
            case 12:
                return Files.readAllLines((Path) obj, (Charset) obj2);
            case 13:
                return Files.lines((Path) obj, (Charset) obj2);
            case 14:
                return Files.newByteChannel((Path) obj, (OpenOption[]) obj2);
            case 15:
                return Files.setPosixFilePermissions((Path) obj, (Set) obj2);
            case 16:
                return Files.createFile((Path) obj, (FileAttribute[]) obj2);
            case 17:
                return Files.newInputStream((Path) obj, (OpenOption[]) obj2);
            case 18:
                return Files.walk((Path) obj, (FileVisitOption[]) obj2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Files.createTempDirectory((String) obj, (FileAttribute[]) obj2);
            case 20:
                return Boolean.valueOf(Files.isSameFile((Path) obj, (Path) obj2));
            case 21:
                return Files.getLastModifiedTime((Path) obj, (LinkOption[]) obj2);
            case 22:
                return Files.setOwner((Path) obj, (UserPrincipal) obj2);
            case 23:
                return Files.newBufferedWriter((Path) obj, (OpenOption[]) obj2);
            default:
                return Files.createDirectory((Path) obj, (FileAttribute[]) obj2);
        }
    }
}
