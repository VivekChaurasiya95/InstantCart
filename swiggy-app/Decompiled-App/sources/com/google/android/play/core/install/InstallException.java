package com.google.android.play.core.install;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.play.core.install.model.a;
import com.google.gson.internal.c;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class InstallException extends ApiException {
    /* JADX WARN: Code duplicated, block: B:8:0x0034  */
    /* JADX WARN: Illegal instructions before constructor call */
    public InstallException(int i2) {
        String strP;
        Locale locale = Locale.getDefault();
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = a.f22671a;
        Integer numValueOf2 = Integer.valueOf(i2);
        if (map.containsKey(numValueOf2)) {
            HashMap map2 = a.b;
            if (map2.containsKey(numValueOf2)) {
                strP = l.p((String) map.get(numValueOf2), " (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#", (String) map2.get(numValueOf2), ")");
            } else {
                strP = "";
            }
        } else {
            strP = "";
        }
        super(new Status(i2, String.format(locale, "Install Error(%d): %s", numValueOf, strP), null, null));
        if (i2 != 0) {
            return;
        }
        c.t("errorCode should not be 0.");
        throw null;
    }
}
