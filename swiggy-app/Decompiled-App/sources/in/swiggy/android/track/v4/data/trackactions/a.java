package in.swiggy.android.track.v4.data.trackactions;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66694a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f66696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f66697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f66699g;

    public a(String str, String str2, String str3, i iVar, i iVar2, String str4, Function0 function0) {
        str2.getClass();
        str3.getClass();
        function0.getClass();
        this.f66694a = str;
        this.b = str2;
        this.f66695c = str3;
        this.f66696d = iVar;
        this.f66697e = iVar2;
        this.f66698f = str4;
        this.f66699g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66694a, aVar.f66694a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66695c, aVar.f66695c) && Intrinsics.e(this.f66696d, aVar.f66696d) && Intrinsics.e(this.f66697e, aVar.f66697e) && Intrinsics.e(this.f66698f, aVar.f66698f) && Intrinsics.e(this.f66699g, aVar.f66699g);
    }

    public final int hashCode() {
        String str = this.f66694a;
        int iB = w.b(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f66695c);
        i iVar = this.f66696d;
        int iHashCode = (iB + (iVar == null ? 0 : iVar.hashCode())) * 31;
        i iVar2 = this.f66697e;
        int iHashCode2 = (iHashCode + (iVar2 == null ? 0 : iVar2.hashCode())) * 31;
        String str2 = this.f66698f;
        return this.f66699g.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ActionableInfoItemUIState(imageId=", this.f66694a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f66695c);
        sbW.append(", stylizedTitle=");
        sbW.append(this.f66696d);
        sbW.append(", stylizedSubtitle=");
        sbW.append(this.f66697e);
        sbW.append(", actionText=");
        sbW.append(this.f66698f);
        sbW.append(", onActionClick=");
        return x0.o(sbW, this.f66699g, ")");
    }
}
