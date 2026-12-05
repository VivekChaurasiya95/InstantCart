package in.swiggy.android.accounts.components.data.header;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29405a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f29408e;

    public w(String str, String str2, String str3, String str4, Function0 function0) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        function0.getClass();
        this.f29405a = str;
        this.b = str2;
        this.f29406c = str3;
        this.f29407d = str4;
        this.f29408e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f29405a, wVar.f29405a) && Intrinsics.e(this.b, wVar.b) && Intrinsics.e(this.f29406c, wVar.f29406c) && Intrinsics.e(this.f29407d, wVar.f29407d) && Intrinsics.e(this.f29408e, wVar.f29408e);
    }

    public final int hashCode() {
        return this.f29408e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f29405a.hashCode() * 31, 31, this.b), 31, this.f29406c), 31, this.f29407d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("UnboxingBannerRowUIState(title=", this.f29405a, ", description=", this.b, ", walletMessage=");
        androidx.compose.ui.unit.a.z(sbW, this.f29406c, ", iconUrl=", this.f29407d, ", clickAction=");
        return x0.o(sbW, this.f29408e, ")");
    }
}
