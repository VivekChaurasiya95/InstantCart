package in.swiggy.android.widget.instamart.item.kit.interfaces;

import in.swiggy.android.widget.dish.compose.factory.d;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74430a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f74431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f74433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f74435g;

    public final synchronized void a() {
        this.b = true;
        this.f74431c = null;
        this.f74434f = false;
    }

    public final void b() {
        synchronized (this) {
            if (!this.f74430a && !this.b) {
                this.f74430a = true;
                this.f74433e = Long.valueOf(System.nanoTime());
                Function0 function0 = this.f74431c;
                this.f74431c = null;
                if (function0 != null) {
                    this.f74432d = true;
                }
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final synchronized boolean c() {
        return (this.b || this.f74435g || (this.f74430a && !this.f74434f)) ? false : true;
    }

    public final synchronized void d() {
        if (!this.b && !this.f74435g) {
            this.f74434f = true;
        }
    }

    public final b e(Function0 function0) {
        boolean z;
        synchronized (this) {
            try {
                int i2 = 6;
                if (!this.b && !this.f74432d && this.f74431c == null) {
                    if (this.f74430a) {
                        z = true;
                        this.f74432d = true;
                    } else {
                        this.f74431c = function0;
                        z = false;
                    }
                    if (!z) {
                        return new com.phonepe.intent.sdk.api.c(14, this, function0);
                    }
                    function0.invoke();
                    return new d(i2);
                }
                return new d(i2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
