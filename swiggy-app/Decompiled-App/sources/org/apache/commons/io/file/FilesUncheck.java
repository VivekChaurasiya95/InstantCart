package org.apache.commons.io.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.stream.Stream;
import okio.m;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes8.dex */
public final class FilesUncheck {
    private FilesUncheck() {
    }

    public static long copy(InputStream inputStream, Path path, CopyOption... copyOptionArr) {
        return ((Long) Uncheck.apply(new a(2), inputStream, path, copyOptionArr)).longValue();
    }

    public static Path createDirectories(Path path, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(3), path, fileAttributeArr));
    }

    public static Path createDirectory(Path path, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(24), path, fileAttributeArr));
    }

    public static Path createFile(Path path, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(16), path, fileAttributeArr));
    }

    public static Path createLink(Path path, Path path2) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(4), path, path2));
    }

    public static Path createSymbolicLink(Path path, Path path2, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new a(23), path, path2, fileAttributeArr));
    }

    public static Path createTempDirectory(String str, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(19), str, fileAttributeArr));
    }

    public static Path createTempFile(Path path, String str, String str2, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new a(19), path, str, str2, fileAttributeArr));
    }

    public static void delete(Path path) {
        Uncheck.accept(new b(), path);
    }

    public static boolean deleteIfExists(Path path) {
        return ((Boolean) Uncheck.apply(new a(24), path)).booleanValue();
    }

    public static Stream<Path> find(Path path, int i2, BiPredicate<Path, BasicFileAttributes> biPredicate, FileVisitOption... fileVisitOptionArr) {
        return (Stream) Uncheck.apply(new a(13), path, Integer.valueOf(i2), biPredicate, fileVisitOptionArr);
    }

    public static Object getAttribute(Path path, String str, LinkOption... linkOptionArr) {
        return Uncheck.apply(new a(7), path, str, linkOptionArr);
    }

    public static FileStore getFileStore(Path path) {
        return (FileStore) Uncheck.apply(new c(), path);
    }

    public static FileTime getLastModifiedTime(Path path, LinkOption... linkOptionArr) {
        return m.t(Uncheck.apply(new org.apache.commons.io.i(21), path, linkOptionArr));
    }

    public static UserPrincipal getOwner(Path path, LinkOption... linkOptionArr) {
        return (UserPrincipal) Uncheck.apply(new org.apache.commons.io.i(11), path, linkOptionArr);
    }

    public static Set<PosixFilePermission> getPosixFilePermissions(Path path, LinkOption... linkOptionArr) {
        return (Set) Uncheck.apply(new org.apache.commons.io.i(8), path, linkOptionArr);
    }

    public static boolean isHidden(Path path) {
        return ((Boolean) Uncheck.apply(new a(22), path)).booleanValue();
    }

    public static boolean isSameFile(Path path, Path path2) {
        return ((Boolean) Uncheck.apply(new org.apache.commons.io.i(20), path, path2)).booleanValue();
    }

    public static Stream<String> lines(Path path) {
        return (Stream) Uncheck.apply(new a(26), path);
    }

    public static Stream<Path> list(Path path) {
        return (Stream) Uncheck.apply(new a(4), path);
    }

    public static Path move(Path path, Path path2, CopyOption... copyOptionArr) {
        return m.n(Uncheck.apply(new a(8), path, path2, copyOptionArr));
    }

    public static BufferedReader newBufferedReader(Path path) {
        return (BufferedReader) Uncheck.apply(new a(14), path);
    }

    public static BufferedWriter newBufferedWriter(Path path, Charset charset, OpenOption... openOptionArr) {
        return (BufferedWriter) Uncheck.apply(new a(12), path, charset, openOptionArr);
    }

    public static SeekableByteChannel newByteChannel(Path path, OpenOption... openOptionArr) {
        return (SeekableByteChannel) Uncheck.apply(new org.apache.commons.io.i(14), path, openOptionArr);
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path) {
        return m.d(Uncheck.apply(new a(27), path));
    }

    public static InputStream newInputStream(Path path, OpenOption... openOptionArr) {
        return (InputStream) Uncheck.apply(new org.apache.commons.io.i(17), path, openOptionArr);
    }

    public static OutputStream newOutputStream(Path path, OpenOption... openOptionArr) {
        return (OutputStream) Uncheck.apply(new org.apache.commons.io.i(1), path, openOptionArr);
    }

    public static String probeContentType(Path path) {
        return (String) Uncheck.apply(new a(18), path);
    }

    public static byte[] readAllBytes(Path path) {
        return (byte[]) Uncheck.apply(new a(6), path);
    }

    public static List<String> readAllLines(Path path) {
        return (List) Uncheck.apply(new a(28), path);
    }

    public static <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> cls, LinkOption... linkOptionArr) {
        return (A) Uncheck.apply(new a(9), path, cls, linkOptionArr);
    }

    public static Path readSymbolicLink(Path path) {
        return m.n(Uncheck.apply(new a(16), path));
    }

    public static Path setAttribute(Path path, String str, Object obj, LinkOption... linkOptionArr) {
        return m.n(Uncheck.apply(new a(15), path, str, obj, linkOptionArr));
    }

    public static Path setLastModifiedTime(Path path, FileTime fileTime) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(10), path, fileTime));
    }

    public static Path setOwner(Path path, UserPrincipal userPrincipal) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(22), path, userPrincipal));
    }

    public static Path setPosixFilePermissions(Path path, Set<PosixFilePermission> set) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(15), path, set));
    }

    public static long size(Path path) {
        return ((Long) Uncheck.apply(new a(10), path)).longValue();
    }

    public static Stream<Path> walk(Path path, int i2, FileVisitOption... fileVisitOptionArr) {
        return (Stream) Uncheck.apply(new a(5), path, Integer.valueOf(i2), fileVisitOptionArr);
    }

    public static Path walkFileTree(Path path, Set<FileVisitOption> set, int i2, FileVisitor<? super Path> fileVisitor) {
        return m.n(Uncheck.apply(new a(25), path, set, Integer.valueOf(i2), fileVisitor));
    }

    public static Path write(Path path, Iterable<? extends CharSequence> iterable, Charset charset, OpenOption... openOptionArr) {
        return m.n(Uncheck.apply(new a(17), path, iterable, charset, openOptionArr));
    }

    public static Stream<String> lines(Path path, Charset charset) {
        return (Stream) Uncheck.apply(new org.apache.commons.io.i(13), path, charset);
    }

    public static BufferedReader newBufferedReader(Path path, Charset charset) {
        return (BufferedReader) Uncheck.apply(new org.apache.commons.io.i(6), path, charset);
    }

    public static BufferedWriter newBufferedWriter(Path path, OpenOption... openOptionArr) {
        return (BufferedWriter) Uncheck.apply(new org.apache.commons.io.i(23), path, openOptionArr);
    }

    public static SeekableByteChannel newByteChannel(Path path, Set<? extends OpenOption> set, FileAttribute<?>... fileAttributeArr) {
        return (SeekableByteChannel) Uncheck.apply(new a(21), path, set, fileAttributeArr);
    }

    public static List<String> readAllLines(Path path, Charset charset) {
        return (List) Uncheck.apply(new org.apache.commons.io.i(12), path, charset);
    }

    public static Map<String, Object> readAttributes(Path path, String str, LinkOption... linkOptionArr) {
        return (Map) Uncheck.apply(new a(0), path, str, linkOptionArr);
    }

    public static Path createTempDirectory(Path path, String str, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new a(1), path, str, fileAttributeArr));
    }

    public static Path createTempFile(String str, String str2, FileAttribute<?>... fileAttributeArr) {
        return m.n(Uncheck.apply(new a(11), str, str2, fileAttributeArr));
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path, DirectoryStream.Filter<? super Path> filter) {
        return m.d(Uncheck.apply(new org.apache.commons.io.i(7), path, filter));
    }

    public static Path write(Path path, byte[] bArr, OpenOption... openOptionArr) {
        return m.n(Uncheck.apply(new a(3), path, bArr, openOptionArr));
    }

    public static long copy(Path path, OutputStream outputStream) {
        return ((Long) Uncheck.apply(new org.apache.commons.io.i(5), path, outputStream)).longValue();
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path, String str) {
        return m.d(Uncheck.apply(new org.apache.commons.io.i(9), path, str));
    }

    public static Stream<Path> walk(Path path, FileVisitOption... fileVisitOptionArr) {
        return (Stream) Uncheck.apply(new org.apache.commons.io.i(18), path, fileVisitOptionArr);
    }

    public static Path write(Path path, Iterable<? extends CharSequence> iterable, OpenOption... openOptionArr) {
        return m.n(Uncheck.apply(new a(20), path, iterable, openOptionArr));
    }

    public static Path copy(Path path, Path path2, CopyOption... copyOptionArr) {
        return m.n(Uncheck.apply(new c(), path, path2, copyOptionArr));
    }

    public static Path walkFileTree(Path path, FileVisitor<? super Path> fileVisitor) {
        return m.n(Uncheck.apply(new org.apache.commons.io.i(2), path, fileVisitor));
    }
}
