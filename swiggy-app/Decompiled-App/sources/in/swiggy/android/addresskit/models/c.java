package in.swiggy.android.addresskit.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29943a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29944c;

    public /* synthetic */ c(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.f29942a.getDescriptor());
            throw null;
        }
        this.f29943a = str;
        this.b = str2;
        this.f29944c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f29943a, cVar.f29943a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f29944c, cVar.f29944c);
    }

    public final int hashCode() {
        return this.f29944c.hashCode() + w.b(this.f29943a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("IacPnAnalytics(triggerName=", this.f29943a, ", targetAddressId=", this.b, ", landingActivity="), this.f29944c, ")");
    }

    public c(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f29943a = str;
        this.b = str2;
        this.f29944c = str3;
    }
}
