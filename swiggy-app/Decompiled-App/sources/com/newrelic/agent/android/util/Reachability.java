package com.newrelic.agent.android.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Reachability {
    private static final int REACHABILITY_TIMEOUT = 500;
    private static final AtomicBoolean hasReachableNetwork = new AtomicBoolean(true);
    private static final AtomicBoolean callbackRegistered = new AtomicBoolean(false);

    @SuppressLint({"NewApi"})
    public static boolean hasReachableNetworkConnection(Context context, String str) {
        boolean z = hasReachableNetwork.get();
        if (!z || str == null) {
            return z;
        }
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, 443), 500);
                socket.close();
                return z;
            } catch (Throwable th) {
                try {
                    socket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean hasRelevantTransport(NetworkCapabilities networkCapabilities) {
        return networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4));
    }

    public static void init(Context context) {
        if (context == null || !callbackRegistered.compareAndSet(false, true)) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: com.newrelic.agent.android.util.Reachability.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                    Reachability.hasReachableNetwork.set(Reachability.hasRelevantTransport(networkCapabilities));
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    Reachability.hasReachableNetwork.set(false);
                }
            });
            Network activeNetwork = connectivityManager.getActiveNetwork();
            hasReachableNetwork.set(hasRelevantTransport(activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null));
        } catch (Exception unused) {
            callbackRegistered.set(false);
        } catch (NoSuchMethodError unused2) {
            callbackRegistered.set(false);
        }
    }
}
