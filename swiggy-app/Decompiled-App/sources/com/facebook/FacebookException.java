package com.facebook;

import com.facebook.internal.FeatureManager$Feature;
import java.util.Random;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/FacebookException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class FacebookException extends RuntimeException {
    public static final long serialVersionUID = 1;

    public FacebookException(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !k.f16357l.get() || random.nextInt(100) <= 50) {
            return;
        }
        com.facebook.internal.l.a(new i(str, 0), FeatureManager$Feature.ErrorReport);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }
}
