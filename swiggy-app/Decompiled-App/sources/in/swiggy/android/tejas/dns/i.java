package in.swiggy.android.tejas.dns;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.f0;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements Dns {

    @NotNull
    private final Dns dns;

    public i(Dns dns) {
        dns.getClass();
        this.dns = dns;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // okhttp3.Dns
    public final List lookup(String str) throws UnknownHostException {
        str.getClass();
        List<InetAddress> listLookup = this.dns.lookup(str);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listLookup) {
            if (((InetAddress) obj) instanceof Inet4Address) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        ArrayList<Pair> arrayListM0 = CollectionsKt.M0(arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Pair pair : arrayListM0) {
            f0.u(a0.j(pair.f87263a, pair.b), arrayList3);
        }
        return CollectionsKt.j0(arrayList.size() > arrayList2.size() ? CollectionsKt.P(arrayList, arrayList2.size()) : CollectionsKt.P(arrayList2, arrayList.size()), arrayList3);
    }
}
