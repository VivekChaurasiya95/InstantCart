package in.swiggy.android.tejas.commons.error;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends s {
    private final int code;

    @NotNull
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i2, String str, String str2, String str3) {
        super(str2, str3);
        str.getClass();
        this.code = i2;
        this.message = str;
    }

    public final int a() {
        return this.code;
    }

    public final String b() {
        return this.message;
    }
}
