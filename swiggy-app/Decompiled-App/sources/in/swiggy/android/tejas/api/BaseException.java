package in.swiggy.android.tejas.api;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseException extends Exception {
    public int errorCode;
    private final String errorMessage;
    protected final String errorTitle;

    public BaseException(androidx.core.util.b bVar) {
        String str = bVar == null ? null : (String) bVar.f9858a;
        String str2 = bVar != null ? (String) bVar.b : null;
        this.errorTitle = str;
        this.errorMessage = str2;
    }

    public final String a() {
        return this.errorMessage;
    }

    public final void b(int i2) {
        this.errorCode = i2;
    }
}
