package in.swiggy.android.food.pmm;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51066a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f51067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f51069e;

    public m(String str, String str2, List list, long j2, long j3) {
        list.getClass();
        this.f51066a = str;
        this.b = str2;
        this.f51067c = list;
        this.f51068d = j2;
        this.f51069e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f51066a.equals(mVar.f51066a) && this.b.equals(mVar.b) && Intrinsics.e(this.f51067c, mVar.f51067c) && this.f51068d == mVar.f51068d && this.f51069e == mVar.f51069e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f51069e) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(w.b(this.f51066a.hashCode() * 31, 31, this.b), 31, this.f51067c), 31, this.f51068d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AiSearchPmmViewData(title=", this.f51066a, ", ctaText=", this.b, ", queries=");
        sbW.append(this.f51067c);
        sbW.append(", autoDismissDurationMs=");
        sbW.append(this.f51068d);
        return androidx.compose.ui.unit.a.k(this.f51069e, ", flipIntervalMs=", ")", sbW);
    }
}
