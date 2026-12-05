package in.swiggy.android.feature.loyalty;

import android.content.Context;
import android.content.SharedPreferences;
import com.moengage.core.internal.lifecycle.k;
import in.swiggy.android.commons.utils.f;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f49567a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f49568c;

    public a(Context context) {
        context.getClass();
        this.f49567a = new ReentrantLock();
        this.f49568c = LazyKt.lazy(new k(context, 4));
    }

    public final void a() {
        this.b = null;
        n.w(f.a(), null, null, new LoyaltyStore$clearLoyaltyContext$1(this, null), 3);
    }

    public final SharedPreferences b() {
        Object f87262a = this.f49568c.getF87262a();
        f87262a.getClass();
        return (SharedPreferences) f87262a;
    }

    public final boolean c(String str) {
        synchronized (this.f49567a) {
            try {
                if (this.b == null) {
                    String string = b().getString("loyalty_context", "");
                    if (string == null) {
                        string = "";
                    }
                    this.b = string;
                }
                String str2 = this.b;
                if (str2 != null && !StringsKt.T(str2) && Intrinsics.e(this.b, str)) {
                    return false;
                }
                this.b = str;
                n.w(f.a(), null, null, new LoyaltyStore$updateLoyaltyContext$1$1(this, str, null), 3);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
