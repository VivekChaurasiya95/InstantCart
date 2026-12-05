package kotlinx.io;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a {
    public static /* synthetic */ void A(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void B(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void C(String str) {
        throw new ArithmeticException(str);
    }

    public static /* synthetic */ void a() {
        throw new AssertionError();
    }

    public static /* synthetic */ void b(int i2, String str) {
        throw new IllegalStateException((str + i2).toString());
    }

    public static /* synthetic */ void c(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void d(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void e(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void f(Object obj, Object obj2, Object obj3) {
        throw new AssertionError("Thread " + obj + obj2 + obj3);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void h(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void i(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(String str, int i2, Object obj) {
        throw new IllegalArgumentException((str + obj + ((char) i2)).toString());
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void l(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void m(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void n(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void o() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void p(int i2, String str) {
        throw new IllegalStateException((str + i2).toString());
    }

    public static /* synthetic */ void q(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void r(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void s(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void t(String str, Throwable th) {
        throw new IllegalArgumentException(str, th);
    }

    public static /* synthetic */ void u(String str, Object[] objArr) {
        throw new ArrayIndexOutOfBoundsException(String.format(str, objArr));
    }

    public static /* synthetic */ void v(Throwable th) {
        throw new IllegalStateException(th);
    }

    public static /* synthetic */ void w() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void x(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void y(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void z() {
        throw new IllegalStateException();
    }
}
