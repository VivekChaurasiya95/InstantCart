package in.swiggy.android.deeplinkactivity;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f41417e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f41418f = s.a(new in.swiggy.android.dagger.generated.c(18));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41419a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f41421d;

    public /* synthetic */ c(int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i2 & 1) == 0) {
            this.f41419a = false;
        } else {
            this.f41419a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f41420c = false;
        } else {
            this.f41420c = z3;
        }
        if ((i2 & 8) == 0) {
            this.f41421d = false;
        } else {
            this.f41421d = z4;
        }
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.f41419a;
    }

    public final boolean c() {
        return this.f41421d;
    }

    public final boolean d() {
        return this.f41420c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f41419a == cVar.f41419a && this.b == cVar.b && this.f41420c == cVar.f41420c && this.f41421d == cVar.f41421d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f41421d) + w.c(w.c(Boolean.hashCode(this.f41419a) * 31, 31, this.b), 31, this.f41420c);
    }

    public final String toString() {
        return k.k(x0.q("CollectionComposeKillSwitchConfig(all=", ", aip=", ", preorder=", this.f41419a, this.b), this.f41420c, ", landing=", this.f41421d, ")");
    }

    public c() {
        this.f41419a = false;
        this.b = false;
        this.f41420c = false;
        this.f41421d = false;
    }
}
