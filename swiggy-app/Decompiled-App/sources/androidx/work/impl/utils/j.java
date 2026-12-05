package androidx.work.impl.utils;

import android.net.NetworkRequest;
import android.net.NetworkSpecifier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static NetworkSpecifier a(NetworkRequest networkRequest) {
        return networkRequest.getNetworkSpecifier();
    }
}
