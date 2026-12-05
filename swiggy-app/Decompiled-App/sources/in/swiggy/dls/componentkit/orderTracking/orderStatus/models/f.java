package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81313a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f81314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f81315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81316e;

    public f(in.swiggy.android.dls.span.e eVar, String str, in.swiggy.android.dls.imageloading.a aVar, Function0 function0, String str2) {
        aVar.getClass();
        this.f81313a = eVar;
        this.b = str;
        this.f81314c = aVar;
        this.f81315d = function0;
        this.f81316e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f81313a == fVar.f81313a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f81314c, fVar.f81314c) && this.f81315d.equals(fVar.f81315d) && Intrinsics.e(this.f81316e, fVar.f81316e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f81313a.hashCode() * 31;
        String str = this.b;
        int iE = androidx.activity.a.e(this.f81315d, x0.b(this.f81314c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f81316e;
        return iE + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageInfo(text=");
        sb.append(this.f81313a);
        sb.append(", assetID=");
        sb.append(this.b);
        sb.append(", drawableImageBuilder=");
        sb.append(this.f81314c);
        sb.append(", onClick=");
        sb.append(this.f81315d);
        sb.append(", startIconAssetID=");
        return androidx.camera.camera2.internal.l.v(sb, this.f81316e, ")");
    }
}
