package in.swiggy.android.feature.inAppUpi;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49197a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f49198c;

    public /* synthetic */ c(int i2, boolean z, boolean z2, boolean z3) {
        if ((i2 & 1) == 0) {
            this.f49197a = false;
        } else {
            this.f49197a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i2 & 4) == 0) {
            this.f49198c = false;
        } else {
            this.f49198c = z3;
        }
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.f49198c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f49197a == cVar.f49197a && this.b == cVar.b && this.f49198c == cVar.f49198c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f49198c) + w.c(Boolean.hashCode(this.f49197a) * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("InAppUPIAvailability(isEnabledForPop=", ", isEnabledForIM=", ", isEnabledForToing=", this.f49197a, this.b), this.f49198c, ")");
    }

    public c() {
        this.f49197a = false;
        this.b = false;
        this.f49198c = false;
    }
}
