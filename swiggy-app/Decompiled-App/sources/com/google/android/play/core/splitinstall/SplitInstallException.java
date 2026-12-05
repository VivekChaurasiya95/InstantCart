package com.google.android.play.core.splitinstall;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class SplitInstallException extends ApiException {
    /* JADX WARN: Code duplicated, block: B:8:0x0030  */
    /* JADX WARN: Illegal instructions before constructor call */
    public SplitInstallException(int i2) {
        String strP;
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = com.google.android.play.core.splitinstall.model.a.f22824a;
        Integer numValueOf2 = Integer.valueOf(i2);
        if (map.containsKey(numValueOf2)) {
            HashMap map2 = com.google.android.play.core.splitinstall.model.a.b;
            if (map2.containsKey(numValueOf2)) {
                strP = androidx.camera.camera2.internal.l.p((String) map.get(numValueOf2), " (https://developer.android.com/reference/com/google/android/play/core/splitinstall/model/SplitInstallErrorCode.html#", (String) map2.get(numValueOf2), ")");
            } else {
                strP = "";
            }
        } else {
            strP = "";
        }
        super(new Status(i2, String.format("Split Install Error(%d): %s", numValueOf, strP), null, null));
        if (i2 != 0) {
            return;
        }
        com.google.gson.internal.c.t("errorCode should not be 0.");
        throw null;
    }
}
