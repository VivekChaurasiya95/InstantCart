package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import androidx.databinding.ObservableBoolean;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81262a;
    public final ObservableBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81264d;

    public a(String str, ObservableBoolean observableBoolean, boolean z, boolean z2) {
        observableBoolean.getClass();
        this.f81262a = str;
        this.b = observableBoolean;
        this.f81263c = z;
        this.f81264d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81262a, aVar.f81262a) && Intrinsics.e(this.b, aVar.b) && this.f81263c == aVar.f81263c && this.f81264d == aVar.f81264d;
    }

    public final int hashCode() {
        String str = this.f81262a;
        return Boolean.hashCode(this.f81264d) + w.c((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.f81263c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationConfig(expressLottieAnimationUrl=");
        sb.append(this.f81262a);
        sb.append(", shouldPlayExpressAnimation=");
        sb.append(this.b);
        sb.append(", isOtgStampPresent=");
        return com.appsflyer.internal.k.k(sb, this.f81263c, ", shouldPlaySecondaryCTAExpandAnimation=", this.f81264d, ")");
    }
}
