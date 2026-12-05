package in.swiggy.android.tejas.dns;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.SimpleResolver;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String hostname;
    private final boolean isCausedByTimeout;

    @NotNull
    private final Function1<f, Unit> log;

    @NotNull
    private final DnsServer server;
    private final int stage;

    public c(String str, DnsServer dnsServer, int i2, boolean z, Function1 function1) {
        str.getClass();
        dnsServer.getClass();
        this.hostname = str;
        this.server = dnsServer;
        this.stage = i2;
        this.isCausedByTimeout = z;
        this.log = function1;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static List a(c cVar) {
        c cVar2;
        try {
            if (b.$EnumSwitchMapping$0[cVar.server.ordinal()] == 1) {
                return Dns.SYSTEM.lookup(cVar.hostname);
            }
            cVar2 = cVar;
            try {
                try {
                    Lookup.setDefaultResolver(new q(new SimpleResolver[]{new SimpleResolver(cVar.server.getIp())}, new FutureResolver$resolveUsingServer$swiggyResolver$1(3, cVar2, c.class, "onDnsResolved", "onDnsResolved(ILjava/lang/String;I)V", 0)));
                    try {
                        List listAsList = Arrays.asList(g.a(cVar2.hostname));
                        listAsList.getClass();
                        return listAsList;
                    } catch (Exception e2) {
                        e = e2;
                        String message = e.getMessage();
                        if (message == null) {
                            return null;
                        }
                        cVar2.log.invoke(new d(message, cVar2.stage, cVar2.isCausedByTimeout));
                        return null;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
            cVar2 = cVar;
        }
    }

    public static final void b(c cVar, int i2, String str, int i3) {
        cVar.log.invoke(new e(i2, i3, cVar.stage, cVar.hostname, str, cVar.isCausedByTimeout));
    }

    public final CompletableFuture c() {
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new a(this, 0));
        completableFutureSupplyAsync.getClass();
        return completableFutureSupplyAsync;
    }
}
