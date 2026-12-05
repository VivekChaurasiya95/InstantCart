package in.swiggy.android.tejas.commons.error;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends s {
    private final String description;
    private final String error_type;
    private final String title;

    public n(String str) {
        super(null, null);
        this.title = "Sorry! File upload failed";
        this.description = "We failed to upload your file because of system error. Please try uploading again";
        this.error_type = str;
    }

    public final String a() {
        return this.description;
    }

    public final String b() {
        return this.error_type;
    }

    public final String c() {
        return this.title;
    }
}
