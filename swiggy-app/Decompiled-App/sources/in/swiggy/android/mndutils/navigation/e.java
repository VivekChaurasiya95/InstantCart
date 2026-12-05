package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.h f57252a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57253c;

    public e(in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar, BusinessLine businessLine, String str) {
        businessLine.getClass();
        str.getClass();
        this.f57252a = hVar;
        this.b = businessLine;
        this.f57253c = str;
    }

    public final BusinessLine a() {
        return this.b;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.h b() {
        return this.f57252a;
    }

    public final String c() {
        return this.f57253c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f57252a, eVar.f57252a) && this.b == eVar.b && Intrinsics.e(this.f57253c, eVar.f57253c);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = this.f57252a;
        int iHashCode = hVar == null ? 0 : hVar.hashCode();
        return this.f57253c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddVideoFragment(homeVideoPopup=");
        sb.append(this.f57252a);
        sb.append(", businessLine=");
        sb.append(this.b);
        sb.append(", screenName=");
        return androidx.camera.camera2.internal.l.v(sb, this.f57253c, ")");
    }
}
