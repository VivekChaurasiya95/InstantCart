package in.swiggy.android.dodigitalmenu.curation;

import java.io.IOException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/dodigitalmenu/curation/OrderHistoryUnavailableException;", "Ljava/io/IOException;", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderHistoryUnavailableException extends IOException {
    public OrderHistoryUnavailableException() {
        super("Order history could not be read");
    }
}
