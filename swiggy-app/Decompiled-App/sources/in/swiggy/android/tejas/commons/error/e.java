package in.swiggy.android.tejas.commons.error;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends s {
    private final String message;
    private final String title;

    public e(String str, String str2) {
        super(str, str2);
        this.title = null;
        this.message = null;
    }

    public final String a() {
        return this.message;
    }

    public final String b() {
        return this.title;
    }
}
