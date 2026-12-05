package com.getkeepsafe.relinker;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Arrays;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public class MissingLibraryException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public MissingLibraryException(String str, String[] strArr, String[] strArr2) {
        StringBuilder sbV = w.v("Could not find '", str, "'. Looked for: ");
        sbV.append(Arrays.toString(strArr));
        sbV.append(", but only found: ");
        super(l.v(sbV, Arrays.toString(strArr2), CLConstants.DOT_SALT_DELIMETER));
    }
}
