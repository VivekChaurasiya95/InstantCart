package in.swiggy.android.tejas.dns;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends f {
    private final int code;

    @NotNull
    private final String hostname;
    private final boolean isCausedByTimeout;
    private final int noOfRetries;

    @NotNull
    private final String server;
    private final int stage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i2, int i3, int i4, String str, String str2, boolean z) {
        super(0);
        str.getClass();
        str2.getClass();
        this.hostname = str;
        this.code = i2;
        this.server = str2;
        this.noOfRetries = i3;
        this.stage = i4;
        this.isCausedByTimeout = z;
    }

    public final int a() {
        return this.code;
    }

    public final String b() {
        return this.hostname;
    }

    public final int c() {
        return this.noOfRetries;
    }

    public final String d() {
        return this.server;
    }

    public final int e() {
        return this.stage;
    }

    public final boolean f() {
        return this.isCausedByTimeout;
    }
}
