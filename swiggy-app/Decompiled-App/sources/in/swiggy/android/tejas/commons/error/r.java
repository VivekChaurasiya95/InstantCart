package in.swiggy.android.tejas.commons.error;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends s {
    private final Throwable error;
    private final String message;

    public /* synthetic */ r(int i2, String str, Throwable th) {
        this((i2 & 2) != 0 ? null : str, (i2 & 1) != 0 ? null : th);
    }

    public final Throwable a() {
        return this.error;
    }

    public final String b() {
        return this.message;
    }

    public final String toString() {
        String message;
        Throwable th = this.error;
        return (th == null || (message = th.getMessage()) == null) ? super.toString() : message;
    }

    public r(String str, Throwable th) {
        super(null, null);
        this.error = th;
        this.message = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r() {
        this(3, null, 0 == true ? 1 : 0);
    }
}
