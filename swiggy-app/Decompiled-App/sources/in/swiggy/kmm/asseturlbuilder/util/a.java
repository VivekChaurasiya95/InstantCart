package in.swiggy.kmm.asseturlbuilder.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements Comparable {
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f84691c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f84692a = "NOT CACHED";

    static {
        d dVar = e.f84700c;
        new c(null, dVar, f.f84703e, dVar, dVar);
        b = -1;
        char[] charArray = "0123456789ABCDEF".toCharArray();
        charArray.getClass();
        f84691c = charArray;
    }

    public abstract String a();

    public abstract String b();

    public abstract String c();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        return b().compareTo(aVar.b());
    }

    public abstract List d();

    public abstract String e();

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Intrinsics.e(b(), ((a) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
