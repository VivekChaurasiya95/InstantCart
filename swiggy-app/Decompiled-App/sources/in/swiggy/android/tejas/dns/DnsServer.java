package in.swiggy.android.tejas.dns;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dns/DnsServer;", "", "ip", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIp", "()Ljava/lang/String;", "SYSTEM", "GOOGLE_DNS_RESOLVER", "CLOUDFLARE_DNS_RESOLVER", "GOOGLE_BACKUP_DNS_RESOLVER", "CLOUDFLARE_BACKUP_DNS_RESOLVER", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DnsServer {
    SYSTEM("0.0.0.0"),
    GOOGLE_DNS_RESOLVER("8.8.8.8"),
    CLOUDFLARE_DNS_RESOLVER("1.1.1.1"),
    GOOGLE_BACKUP_DNS_RESOLVER("8.8.4.4"),
    CLOUDFLARE_BACKUP_DNS_RESOLVER("1.0.0.1");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String ip;

    DnsServer(String str) {
        this.ip = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getIp() {
        return this.ip;
    }
}
