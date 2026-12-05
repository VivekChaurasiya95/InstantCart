package in.swiggy.android.tejas.dns;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends f {
    private final boolean isCausedByTimeout;

    @NotNull
    private final String message;
    private final int stage;

    public d(String str, int i2, boolean z) {
        super(0);
        this.message = str;
        this.stage = i2;
        this.isCausedByTimeout = z;
    }

    public final String a() {
        return this.message;
    }

    public final int b() {
        return this.stage;
    }

    public final boolean c() {
        return this.isCausedByTimeout;
    }
}
