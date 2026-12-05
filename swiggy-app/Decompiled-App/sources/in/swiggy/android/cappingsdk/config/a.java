package in.swiggy.android.cappingsdk.config;

import defpackage.w;
import in.swiggy.android.accounts.components.ui.header.c;
import in.swiggy.android.cappingsdk.ILogger$Level;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ILogger$Level f30841a;
    public final Retrofit b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f30845f = LazyKt.lazy(new c(this, 9));

    public a(ILogger$Level iLogger$Level, Retrofit retrofit, String str, boolean z, boolean z2) {
        this.f30841a = iLogger$Level;
        this.b = retrofit;
        this.f30842c = str;
        this.f30843d = z;
        this.f30844e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30841a == aVar.f30841a && Intrinsics.e(this.b, aVar.b) && this.f30842c.equals(aVar.f30842c) && this.f30843d == aVar.f30843d && this.f30844e == aVar.f30844e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30844e) + w.c(w.b((this.b.hashCode() + (this.f30841a.hashCode() * 31)) * 31, 31, this.f30842c), 31, this.f30843d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CappingSDKConfiguration(logLevel=");
        sb.append(this.f30841a);
        sb.append(", retrofit=");
        sb.append(this.b);
        sb.append(", configPayload=");
        androidx.compose.ui.unit.a.A(sb, this.f30842c, ", isProtoEnabled=", this.f30843d, ", isCappingEnabled=");
        return w.q(sb, this.f30844e, ")");
    }
}
