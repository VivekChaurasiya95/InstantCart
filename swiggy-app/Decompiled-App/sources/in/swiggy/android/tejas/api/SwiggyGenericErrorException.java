package in.swiggy.android.tejas.api;

/* JADX INFO: loaded from: classes7.dex */
public class SwiggyGenericErrorException extends BaseException {
    public SwiggyGenericErrorException(androidx.core.util.b bVar) {
        super(bVar);
    }

    public final String c() {
        String str = this.errorTitle;
        return str == null ? "UNKNOWN" : str;
    }
}
