package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements IOFunction, IOSupplier {
    public static /* synthetic */ void C(String str, Object obj, Object obj2, Object obj3) throws IOException {
        throw new IOException(str + obj + obj2 + obj3);
    }

    public static /* bridge */ /* synthetic */ Class a() {
        return BasicFileAttributes.class;
    }

    public static /* bridge */ /* synthetic */ DirectoryStream d(Object obj) {
        return (DirectoryStream) obj;
    }

    public static /* bridge */ /* synthetic */ Path n(Object obj) {
        return (Path) obj;
    }

    public static /* bridge */ /* synthetic */ BasicFileAttributeView r(Object obj) {
        return (BasicFileAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ FileTime t(Object obj) {
        return (FileTime) obj;
    }

    public static /* synthetic */ void v(Object obj, Object obj2) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IOException(sb.toString());
    }

    public static /* synthetic */ void w(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void x(Object obj, String str, Object obj2) throws IOException {
        throw new IOException(str + obj + obj2);
    }

    public static /* synthetic */ void y(String str, Object obj, Object obj2, Object obj3) throws IOException {
        throw new IOException(str + obj + obj2 + obj3);
    }

    public static /* bridge */ /* synthetic */ Class z() {
        return BasicFileAttributeView.class;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return Long.valueOf(FileUtils.lastModified((File) obj));
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        return IOUtils.lambda$toString$2();
    }
}
