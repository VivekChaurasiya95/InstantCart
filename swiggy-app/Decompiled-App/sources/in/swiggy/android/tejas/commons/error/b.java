package in.swiggy.android.tejas.commons.error;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends s {
    private final String message;
    private final String title;

    public b(String str, String str2, String str3, String str4) {
        super(str3, str4);
        this.title = str;
        this.message = str2;
    }

    public final String a() {
        return this.message;
    }

    public final String b() {
        return this.title;
    }
}
