package in.swiggy.android.tejas.dns;

import in.swiggy.android.commons.utils.w;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.SimpleResolver;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Dns {

    @NotNull
    public static final a Companion = new a(0);
    private static final String TAG = n.class.getName();

    public abstract ArrayList a();

    public abstract void b(String str, DnsServer dnsServer, boolean z, long j2);

    public abstract void c(int i2, int i3, String str);

    public abstract void d(DnsServer dnsServer);

    public abstract void e(DnsServer dnsServer, long j2);

    @Override // okhttp3.Dns
    public final List lookup(String str) throws UnknownHostException {
        List<InetAddress> listAsList;
        str.getClass();
        for (DnsServer dnsServer : a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<InetAddress> list = null;
            try {
                if (o.$EnumSwitchMapping$0[dnsServer.ordinal()] == 1) {
                    listAsList = Dns.SYSTEM.lookup(str);
                } else {
                    Lookup.setDefaultResolver(new q(new SimpleResolver[]{new SimpleResolver(dnsServer.getIp())}, new SwiggyBaseDnsPrioritised$resolveUsingServer$swiggyResolver$1(this)));
                    listAsList = Arrays.asList(g.a(str));
                    listAsList.getClass();
                }
            } catch (Exception e2) {
                w.l(TAG, e2);
                listAsList = null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            n nVar = this;
            String str2 = str;
            nVar.b(str2, dnsServer, listAsList != null, jCurrentTimeMillis2);
            if (listAsList == null) {
                nVar.d(dnsServer);
            } else {
                nVar.e(dnsServer, jCurrentTimeMillis2);
                list = listAsList;
            }
            if (list != null) {
                return list;
            }
            this = nVar;
            str = str2;
        }
        throw new UnknownHostException(str);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
