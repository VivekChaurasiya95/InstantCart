package in.swiggy.android.swiggylynx.mixpanel;

import android.net.Uri;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f64852d = a0.j("orange-card", "partner_rewards", "student_and_corporate_rewards", "corporate_rewards", "swiggy-one", "swiggy-money", "account-statement", "voucher_management", "voucher_detail", "irctc_pnr_search");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f64853e = x.U(new String[]{"/instamart/payment", "/instamart/cart"});

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f64854f = x0.b("auth.marriott.com");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64855a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f64856c;

    public b(String str, Function0 function0) {
        this.f64855a = str;
        this.b = function0;
    }

    public final void a(String str) {
        View view = this.f64856c;
        if (view != null) {
            String str2 = in.swiggy.android.analytics.mixpanel.b.f30074a;
            in.swiggy.android.analytics.mixpanel.b.a(view, this.f64855a + ":" + a.a(Companion, str));
        }
        this.f64856c = null;
    }

    public final void c(String str) {
        Object failure;
        String host;
        Companion.getClass();
        if (str != null) {
            try {
                k kVar = Result.b;
                failure = Uri.parse(str);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            Uri uri = (Uri) failure;
            if (uri != null && (host = uri.getHost()) != null) {
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                if (!host.equalsIgnoreCase("payments.swiggy.com")) {
                    Set set = f64854f;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (host.equalsIgnoreCase((String) it.next())) {
                                }
                            }
                        }
                    }
                    if ((!host.equalsIgnoreCase("stores.swiggy.com") || !f64853e.contains(path)) && (!kotlin.text.x.p(host, "swiggy.com", true) || !kotlin.text.x.x(path, "/my-account/profile", true))) {
                        if (kotlin.text.x.p(host, "swiggy.com", true)) {
                            String lowerCase = path.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            List list = f64852d;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (it2.hasNext()) {
                                    }
                                } while (!StringsKt.K(lowerCase, (String) it2.next(), false));
                            }
                        }
                    }
                }
                View view = (View) this.b.invoke();
                if (view == null || this.f64856c == view) {
                    return;
                }
                a(str);
                String str2 = in.swiggy.android.analytics.mixpanel.b.f30074a;
                in.swiggy.android.analytics.mixpanel.b.d(view, this.f64855a + ":" + a.a(Companion, str));
                this.f64856c = view;
                return;
            }
        }
        a(str);
    }
}
