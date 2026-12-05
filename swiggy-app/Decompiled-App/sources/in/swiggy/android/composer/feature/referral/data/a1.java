package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends in.swiggy.android.nux.fragments.b {
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f38137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f38138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f38139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f38140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f38141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f38142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f38143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f38144j;

    public a1(ArrayList arrayList, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, String str, String str2, int i2) {
        function0 = (i2 & 2) != 0 ? new in.swiggy.android.compose.search.screen.m(21) : function0;
        function1 = (i2 & 4) != 0 ? new in.swiggy.android.compose.search.screen.m(22) : function1;
        function2 = (i2 & 8) != 0 ? new in.swiggy.android.compose.search.screen.m(23) : function2;
        function3 = (i2 & 16) != 0 ? new in.swiggy.android.compose.search.screen.m(24) : function3;
        function4 = (i2 & 32) != 0 ? new in.swiggy.android.compose.search.screen.m(25) : function4;
        function5 = (i2 & 64) != 0 ? new in.swiggy.android.compose.search.screen.m(26) : function5;
        this.b = arrayList;
        this.f38137c = function0;
        this.f38138d = function1;
        this.f38139e = function2;
        this.f38140f = function3;
        this.f38141g = function4;
        this.f38142h = function5;
        this.f38143i = str;
        this.f38144j = str2;
    }

    @Override // in.swiggy.android.nux.fragments.b
    public final String I() {
        return this.f38144j;
    }

    @Override // in.swiggy.android.nux.fragments.b
    public final String O() {
        return this.f38143i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.b.equals(a1Var.b) && this.f38137c.equals(a1Var.f38137c) && this.f38138d.equals(a1Var.f38138d) && this.f38139e.equals(a1Var.f38139e) && this.f38140f.equals(a1Var.f38140f) && this.f38141g.equals(a1Var.f38141g) && this.f38142h.equals(a1Var.f38142h) && Intrinsics.e(this.f38143i, a1Var.f38143i) && Intrinsics.e(this.f38144j, a1Var.f38144j);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f38142h, androidx.activity.a.e(this.f38141g, androidx.activity.a.e(this.f38140f, androidx.activity.a.e(this.f38139e, androidx.activity.a.e(this.f38138d, androidx.activity.a.e(this.f38137c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        String str = this.f38143i;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38144j;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SecondaryCTAModel(title=");
        sb.append(this.b);
        sb.append(", logShareLinkImpressionEvent=");
        sb.append(this.f38137c);
        sb.append(", logShareLinkGroupClick=");
        com.swiggy.assure.v1.x0.C(sb, this.f38138d, ", logContactListCtaImpression=", this.f38139e, ", logContactListCtaClick=");
        com.swiggy.assure.v1.x0.C(sb, this.f38140f, ", logShareLinkCtaImpression=", this.f38141g, ", logShareLinkCtaClick=");
        sb.append(this.f38142h);
        sb.append(", type=");
        sb.append(this.f38143i);
        sb.append(", link=");
        return androidx.camera.camera2.internal.l.v(sb, this.f38144j, ")");
    }
}
