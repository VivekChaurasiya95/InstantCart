package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int i2) {
        int i3 = d.f20695a;
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(length + PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE + String.valueOf(i2).length() + 194);
        androidx.compose.ui.unit.a.r(i3, i2, "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", sb);
        sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
        super(sb.toString());
    }
}
