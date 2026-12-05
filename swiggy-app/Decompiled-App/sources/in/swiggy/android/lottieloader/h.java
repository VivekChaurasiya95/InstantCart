package in.swiggy.android.lottieloader;

import defpackage.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f55606f = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(1)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55607a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f55608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f55610e;

    public /* synthetic */ h(int i2, String str, String str2, List list, int i3, boolean z) {
        if ((i2 & 1) == 0) {
            this.f55607a = null;
        } else {
            this.f55607a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f55608c = null;
        } else {
            this.f55608c = list;
        }
        if ((i2 & 8) == 0) {
            this.f55609d = 0;
        } else {
            this.f55609d = i3;
        }
        if ((i2 & 16) == 0) {
            this.f55610e = false;
        } else {
            this.f55610e = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f55607a, hVar.f55607a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f55608c, hVar.f55608c) && this.f55609d == hVar.f55609d && this.f55610e == hVar.f55610e;
    }

    public final int hashCode() {
        String str = this.f55607a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f55608c;
        return Boolean.hashCode(this.f55610e) + androidx.camera.camera2.internal.l.b(this.f55609d, (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        List list = this.f55608c;
        StringBuilder sbW = w.w("LottieConfig(screen=", this.f55607a, ", lottieUrl=", this.b, ", quotes=");
        sbW.append(list);
        sbW.append(", autoRefreshTimer=");
        sbW.append(this.f55609d);
        sbW.append(", isEnabled=");
        return w.q(sbW, this.f55610e, ")");
    }
}
