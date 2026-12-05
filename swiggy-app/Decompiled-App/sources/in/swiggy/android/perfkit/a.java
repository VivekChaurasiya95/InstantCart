package in.swiggy.android.perfkit;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.perfkit.startup.b f61831a;
    public final in.swiggy.android.perfkit.startup.internal.data.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f61834e;

    public a(in.swiggy.android.perfkit.startup.b bVar, in.swiggy.android.perfkit.startup.internal.data.a aVar, String str, String str2, Intent intent) {
        this.f61831a = bVar;
        this.b = aVar;
        this.f61832c = str;
        this.f61833d = str2;
        this.f61834e = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61831a.equals(aVar.f61831a) && this.b.equals(aVar.b) && Intrinsics.e(this.f61832c, aVar.f61832c) && Intrinsics.e(this.f61833d, aVar.f61833d) && Intrinsics.e(this.f61834e, aVar.f61834e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f61831a.hashCode() * 31)) * 31;
        String str = this.f61832c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61833d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Intent intent = this.f61834e;
        return iHashCode3 + (intent != null ? intent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColdStartUpData(startUpMetrics=");
        sb.append(this.f61831a);
        sb.append(", appStateInfo=");
        sb.append(this.b);
        sb.append(", firstActivityName=");
        androidx.compose.ui.unit.a.z(sb, this.f61832c, ", firstActivityReferrer=", this.f61833d, ", firstActivityIntent=");
        sb.append(this.f61834e);
        sb.append(")");
        return sb.toString();
    }
}
