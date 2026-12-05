package in.swiggy.android.tejas.dns;

import java.net.UnknownHostException;
import java.util.List;
import kotlin.collections.CollectionsKt;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements Dns {

    @NotNull
    private final Dns dns;

    public k(Dns dns) {
        dns.getClass();
        this.dns = dns;
    }

    @Override // okhttp3.Dns
    public final List lookup(String str) throws UnknownHostException {
        str.getClass();
        return CollectionsKt.s0(new j(), this.dns.lookup(str));
    }
}
