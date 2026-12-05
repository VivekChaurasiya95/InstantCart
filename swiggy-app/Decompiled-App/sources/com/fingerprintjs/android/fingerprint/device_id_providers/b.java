package com.fingerprintjs.android.fingerprint.device_id_providers;

import com.facebook.appevents.codeless.i;
import kotlin.Result;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final String a() {
        Object objG = i.G(3000L, new MediaDrmIdProvider$getMediaDrmId$1(0));
        if (objG instanceof Result.Failure) {
            objG = null;
        }
        return (String) objG;
    }
}
