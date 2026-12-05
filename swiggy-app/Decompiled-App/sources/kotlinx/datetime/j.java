package kotlinx.datetime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.b.class)
public abstract class j {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f88409a;

    static {
        new i(1L).b(1000).b(1000).b(1000).b(60).b(60);
        f88409a = new e(1);
        new e(Math.multiplyExact(1, 7));
        new g(1);
        new g(Math.multiplyExact(1, 3));
        int iMultiplyExact = Math.multiplyExact(1, 12);
        new g(iMultiplyExact);
        new g(Math.multiplyExact(iMultiplyExact, 100));
    }

    public static String a(int i2, String str) {
        if (i2 == 1) {
            return str;
        }
        return i2 + '-' + str;
    }
}
