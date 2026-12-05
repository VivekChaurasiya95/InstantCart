package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.toolbarwidget.model.d f66879a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66880c;

    public k(in.swiggy.android.track.v4.data.toolbarwidget.model.d dVar, in.swiggy.android.track.v4.viewmodels.l lVar, String str) {
        dVar.getClass();
        lVar.getClass();
        this.f66879a = dVar;
        this.b = lVar;
        this.f66880c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f66879a, kVar.f66879a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f66880c, kVar.f66880c);
    }

    public final int hashCode() {
        int iB = androidx.activity.a.b(this.f66879a.hashCode() * 31, 31, this.b);
        String str = this.f66880c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleTabForOrderIds(toolbarData=");
        sb.append(this.f66879a);
        sb.append(", onOrderIdTabSwitched=");
        sb.append(this.b);
        sb.append(", requestId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f66880c, ")");
    }
}
