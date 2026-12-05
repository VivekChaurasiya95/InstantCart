package com.bureau.devicefingerprint.datacollectors;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import defpackage.b2;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f15733a;

    public static Pair a(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-48449081693571L);
        context.getClass();
        Pair pair = new Pair(Deobfuscator$devicefingerprint$Release.getString(-48483441431939L), Deobfuscator$devicefingerprint$Release.getString(-48487736399235L));
        try {
            Object systemService = context.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-48492031366531L));
            if (systemService == null) {
                throw new NullPointerException(Deobfuscator$devicefingerprint$Release.getString(-48517801170307L));
            }
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            return new Pair(telephonyManager.getNetworkOperatorName(), telephonyManager.getSimCountryIso());
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return pair;
        }
    }

    public static String c() {
        String string = Deobfuscator$devicefingerprint$Release.getString(-46932958238083L);
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                Deobfuscator$devicefingerprint$Release.getString(-46937253205379L);
                inetAddresses.getClass();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    Deobfuscator$devicefingerprint$Release.getString(-47018857584003L);
                    inetAddressNextElement.getClass();
                    InetAddress inetAddress = inetAddressNextElement;
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        return ((Inet4Address) inetAddress).getHostAddress();
                    }
                }
            }
            return Deobfuscator$devicefingerprint$Release.getString(-47126231766403L);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public static String d() {
        String string = Deobfuscator$devicefingerprint$Release.getString(-46735389742467L);
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                Deobfuscator$devicefingerprint$Release.getString(-46739684709763L);
                inetAddresses.getClass();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    Deobfuscator$devicefingerprint$Release.getString(-46821289088387L);
                    inetAddressNextElement.getClass();
                    InetAddress inetAddress = inetAddressNextElement;
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet6Address)) {
                        return ((Inet6Address) inetAddress).getHostAddress();
                    }
                }
            }
            return Deobfuscator$devicefingerprint$Release.getString(-46928663270787L);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public final List b() {
        Network activeNetwork;
        List<InetAddress> dnsServers;
        EmptyList emptyList = EmptyList.f87280a;
        try {
            Object systemService = this.f15733a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-47323800262019L));
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                Deobfuscator$devicefingerprint$Release.getString(-47379634836867L);
                LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                if (linkProperties != null && (dnsServers = linkProperties.getDnsServers()) != null) {
                    Deobfuscator$devicefingerprint$Release.getString(-47598678168963L);
                    ArrayList arrayList = new ArrayList(b0.q(dnsServers, 10));
                    Iterator<T> it = dnsServers.iterator();
                    while (it.hasNext()) {
                        String hostAddress = ((InetAddress) it.next()).getHostAddress();
                        if (hostAddress == null) {
                            hostAddress = Deobfuscator$devicefingerprint$Release.getString(-47645922809219L);
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-47650217776515L);
                        }
                        arrayList.add(hostAddress);
                    }
                    return arrayList;
                }
            }
            return emptyList;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }

    public final boolean e() {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = this.f15733a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-47822016468355L));
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null || !networkCapabilities.hasTransport(0)) ? false : true;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final boolean f() {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = this.f15733a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-47766181893507L));
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null || !networkCapabilities.hasTransport(1)) ? false : true;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final String g() {
        NetworkInfoProvider$LPT9 networkInfoProvider$LPT9;
        NetworkInfo networkInfo;
        Context context = this.f15733a;
        String string = Deobfuscator$devicefingerprint$Release.getString(-47877851043203L);
        try {
            in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar = b2.z;
            List listC = z.c(Deobfuscator$devicefingerprint$Release.getString(-47882146010499L));
            aVar.getClass();
            if (in.swiggy.dls.componentkit.restaurantlist.usecase.a.f(context, listC)) {
                Object systemService = context.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-48053944702339L));
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null && (networkInfo = connectivityManager.getNetworkInfo(1)) != null && networkInfo.isConnectedOrConnecting()) {
                    return NetworkInfoProvider$LPT9.f15721e.name();
                }
            }
            Deobfuscator$devicefingerprint$Release.getString(-66758527276419L);
            if (!in.swiggy.dls.componentkit.restaurantlist.usecase.a.f(context, z.c(Deobfuscator$devicefingerprint$Release.getString(-66792887014787L)))) {
                return Deobfuscator$devicefingerprint$Release.getString(-48109779277187L);
            }
            Object systemService2 = context.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-48114074244483L));
            if (systemService2 == null) {
                throw new NullPointerException(Deobfuscator$devicefingerprint$Release.getString(-48139844048259L));
            }
            switch (((TelephonyManager) systemService2).getNetworkType()) {
                case 0:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                default:
                    networkInfoProvider$LPT9 = NetworkInfoProvider$LPT9.f15722f;
                    break;
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    networkInfoProvider$LPT9 = NetworkInfoProvider$LPT9.f15718a;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    networkInfoProvider$LPT9 = NetworkInfoProvider$LPT9.b;
                    break;
                case 13:
                case 18:
                    networkInfoProvider$LPT9 = NetworkInfoProvider$LPT9.f15719c;
                    break;
                case 20:
                    networkInfoProvider$LPT9 = NetworkInfoProvider$LPT9.f15720d;
                    break;
            }
            return networkInfoProvider$LPT9.name();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }
}
