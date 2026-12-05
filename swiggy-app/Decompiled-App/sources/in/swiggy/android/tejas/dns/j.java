package in.swiggy.android.tejas.dns;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Boolean.valueOf(!(((InetAddress) obj) instanceof Inet4Address)).compareTo(Boolean.valueOf(!(((InetAddress) obj2) instanceof Inet4Address)));
    }
}
