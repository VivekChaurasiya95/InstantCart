package retrofit2;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b {
    public static /* synthetic */ void a() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void b(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void c(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void d(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }
}
