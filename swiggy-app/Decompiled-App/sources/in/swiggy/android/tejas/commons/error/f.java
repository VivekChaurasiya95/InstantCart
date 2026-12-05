package in.swiggy.android.tejas.commons.error;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends s {
    private final int code;
    private final String message;

    public f(String str, int i2) {
        super(null, null);
        this.message = str;
        this.code = i2;
    }

    public final int a() {
        return this.code;
    }

    public final String b() {
        return this.message;
    }
}
