package okio.internal;

import java.util.logging.Logger;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f88873a = Logger.getLogger("okio.Okio");

    public static final boolean b(AssertionError assertionError) {
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? StringsKt.K(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }
}
