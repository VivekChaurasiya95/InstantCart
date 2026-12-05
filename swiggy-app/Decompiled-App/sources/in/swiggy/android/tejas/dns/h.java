package in.swiggy.android.tejas.dns;

import in.swiggy.android.commons.utils.w;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.a0;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.SimpleResolver;

/* JADX INFO: loaded from: classes.dex */
public class h implements Dns {

    @NotNull
    private static final String CLOUDFLARE_DNS_RESOLVER = "1.1.1.1";

    @NotNull
    private static final String GOOGLE_BACKUP_DNS_RESOLVER = "8.8.4.4";

    @NotNull
    private static final String GOOGLE_DNS_RESOLVER = "8.8.8.8";
    private boolean initialized;

    @NotNull
    public static final a Companion = new a(0);
    private static final String TAG = h.class.getName();

    public final void a() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        Lookup.setDefaultResolver(new q(new SimpleResolver[]{new SimpleResolver(GOOGLE_DNS_RESOLVER), new SimpleResolver(CLOUDFLARE_DNS_RESOLVER), new SimpleResolver(GOOGLE_BACKUP_DNS_RESOLVER)}, new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 10)));
    }

    public void b(String str) {
        str.getClass();
    }

    public void c(String str, UnknownHostException unknownHostException) {
        str.getClass();
    }

    public void d(int i2, int i3, String str) {
        str.getClass();
    }

    @Override // okhttp3.Dns
    public List lookup(String str) throws UnknownHostException {
        str.getClass();
        try {
            a();
            ArrayList arrayListL = a0.l(g.c(str));
            b(str);
            return arrayListL;
        } catch (UnknownHostException e2) {
            try {
                kotlin.k kVar = Result.b;
                c(str, e2);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
            throw e2;
        } catch (Throwable th2) {
            w.l(TAG, th2);
            throw new UnknownHostException(str);
        }
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
