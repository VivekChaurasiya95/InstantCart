package in.swiggy.android.tejas.commons.error;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends s {
    private final Integer code;
    private final String statusMessage;
    private final String statusTitle;

    public /* synthetic */ g(int i2, Integer num, String str, String str2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num);
    }

    public final Integer a() {
        return this.code;
    }

    public final String b() {
        return this.statusMessage;
    }

    public g(String str, String str2, Integer num) {
        super(null, null);
        this.statusTitle = str;
        this.statusMessage = str2;
        this.code = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(7, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }
}
