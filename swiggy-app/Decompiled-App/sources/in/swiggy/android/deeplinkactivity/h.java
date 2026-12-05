package in.swiggy.android.deeplinkactivity;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f41424e = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f41425f = s.a(new in.swiggy.android.dagger.generated.c(19));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41426a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f41428d;

    public /* synthetic */ h(int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i2 & 1) == 0) {
            this.f41426a = false;
        } else {
            this.f41426a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f41427c = false;
        } else {
            this.f41427c = z3;
        }
        if ((i2 & 8) == 0) {
            this.f41428d = false;
        } else {
            this.f41428d = z4;
        }
    }

    public final boolean a() {
        return this.f41426a;
    }

    public final boolean b() {
        return this.f41428d;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean d() {
        return this.f41427c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f41426a == hVar.f41426a && this.b == hVar.b && this.f41427c == hVar.f41427c && this.f41428d == hVar.f41428d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f41428d) + w.c(w.c(Boolean.hashCode(this.f41426a) * 31, 31, this.b), 31, this.f41427c);
    }

    public final String toString() {
        return k.k(x0.q("MenuComposeKillSwitchConfig(all=", ", irctc=", ", preorder=", this.f41426a, this.b), this.f41427c, ", cinepolis=", this.f41428d, ")");
    }

    public h() {
        this.f41426a = false;
        this.b = false;
        this.f41427c = false;
        this.f41428d = false;
    }
}
