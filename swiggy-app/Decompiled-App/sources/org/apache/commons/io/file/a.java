package org.apache.commons.io.file;

import com.google.mlkit.genai.common.GenAiException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Set;
import java.util.function.BiPredicate;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOQuadFunction;
import org.apache.commons.io.function.IOTriFunction;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements IOTriFunction, IOFunction, IOQuadFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88927a;

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        switch (this.f88927a) {
            case 0:
                return Files.readAttributes((Path) obj, (String) obj2, (LinkOption[]) obj3);
            case 1:
                return Files.createTempDirectory((Path) obj, (String) obj2, (FileAttribute[]) obj3);
            case 2:
                return Long.valueOf(Files.copy((InputStream) obj, (Path) obj2, (CopyOption[]) obj3));
            case 3:
                return Files.write((Path) obj, (byte[]) obj2, (OpenOption[]) obj3);
            case 4:
            case 6:
            case 10:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            default:
                return Files.createSymbolicLink((Path) obj, (Path) obj2, (FileAttribute[]) obj3);
            case 5:
                return Files.walk((Path) obj, ((Integer) obj2).intValue(), (FileVisitOption[]) obj3);
            case 7:
                return Files.getAttribute((Path) obj, (String) obj2, (LinkOption[]) obj3);
            case 8:
                return Files.move((Path) obj, (Path) obj2, (CopyOption[]) obj3);
            case 9:
                return Files.readAttributes((Path) obj, (Class) obj2, (LinkOption[]) obj3);
            case 11:
                return Files.createTempFile((String) obj, (String) obj2, (FileAttribute[]) obj3);
            case 12:
                return Files.newBufferedWriter((Path) obj, (Charset) obj2, (OpenOption[]) obj3);
            case 20:
                return Files.write((Path) obj, (Iterable<? extends CharSequence>) obj2, (OpenOption[]) obj3);
            case 21:
                return Files.newByteChannel((Path) obj, (Set) obj2, (FileAttribute[]) obj3);
        }
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        Path path = (Path) obj;
        switch (this.f88927a) {
            case 4:
                return Files.list(path);
            case 6:
                return Files.readAllBytes(path);
            case 10:
                return Long.valueOf(Files.size(path));
            case 14:
                return Files.newBufferedReader(path);
            case 16:
                return Files.readSymbolicLink(path);
            case 18:
                return Files.probeContentType(path);
            case 22:
                return Boolean.valueOf(Files.isHidden(path));
            case 24:
                return Boolean.valueOf(Files.deleteIfExists(path));
            case 26:
                return Files.lines(path);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Files.newDirectoryStream(path);
            default:
                return Files.readAllLines(path);
        }
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        Path path = (Path) obj;
        switch (this.f88927a) {
            case 13:
                return Files.find(path, ((Integer) obj2).intValue(), (BiPredicate) obj3, (FileVisitOption[]) obj4);
            case 14:
            case 16:
            case 18:
            default:
                return Files.walkFileTree(path, (Set) obj2, ((Integer) obj3).intValue(), (FileVisitor) obj4);
            case 15:
                return Files.setAttribute(path, (String) obj2, obj3, (LinkOption[]) obj4);
            case 17:
                return Files.write(path, (Iterable) obj2, (Charset) obj3, (OpenOption[]) obj4);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Files.createTempFile(path, (String) obj2, (String) obj3, (FileAttribute[]) obj4);
        }
    }
}
