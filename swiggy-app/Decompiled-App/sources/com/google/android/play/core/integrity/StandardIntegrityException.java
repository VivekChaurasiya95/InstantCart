package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public class StandardIntegrityException extends ApiException {
    public final Throwable b;

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    /* JADX WARN: Illegal instructions before constructor call */
    public StandardIntegrityException(int i2, Exception exc) {
        String strP;
        Locale locale = Locale.ROOT;
        HashMap map = com.google.android.play.core.integrity.model.b.f22696a;
        Integer numValueOf = Integer.valueOf(i2);
        if (map.containsKey(numValueOf)) {
            HashMap map2 = com.google.android.play.core.integrity.model.b.b;
            if (map2.containsKey(numValueOf)) {
                strP = androidx.camera.camera2.internal.l.p((String) map.get(numValueOf), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#", (String) map2.get(numValueOf), ")");
            } else {
                strP = "";
            }
        } else {
            strP = "";
        }
        super(new Status(i2, com.airbnb.lottie.compose.a.k(i2, "Standard Integrity API error (", "): ", strP, CLConstants.DOT_SALT_DELIMETER), null, null));
        if (i2 != 0) {
            this.b = exc;
        } else {
            com.google.gson.internal.c.t("ErrorCode should not be 0.");
            throw null;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.b;
    }
}
