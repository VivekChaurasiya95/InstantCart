package in.swiggy.android.tejas.commons.error;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends s {
    private final Integer code;

    @NotNull
    private final String message;
    private final Throwable throwable;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, Integer num, String str2, String str3, Throwable th, int i2) {
        num = (i2 & 2) != 0 ? null : num;
        str2 = (i2 & 4) != 0 ? null : str2;
        str3 = (i2 & 8) != 0 ? null : str3;
        th = (i2 & 16) != 0 ? null : th;
        str.getClass();
        super(str2, str3);
        this.message = str;
        this.code = num;
        this.throwable = th;
    }

    public final String a() {
        return this.message;
    }

    public final Throwable b() {
        return this.throwable;
    }
}
