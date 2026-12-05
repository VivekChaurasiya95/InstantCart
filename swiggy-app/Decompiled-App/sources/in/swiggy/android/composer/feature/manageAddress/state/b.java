package in.swiggy.android.composer.feature.manageAddress.state;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y2 f37970a;
    public final y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f37971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y2 f37972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y2 f37973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f37974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f37975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f37976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y2 f37977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y2 f37978j;

    public b(h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, h1 h1Var5, Function0 function0, Function0 function1, Function0 function2, h1 h1Var6, h1 h1Var7) {
        h1Var.getClass();
        h1Var2.getClass();
        h1Var3.getClass();
        h1Var4.getClass();
        h1Var5.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        h1Var6.getClass();
        h1Var7.getClass();
        this.f37970a = h1Var;
        this.b = h1Var2;
        this.f37971c = h1Var3;
        this.f37972d = h1Var4;
        this.f37973e = h1Var5;
        this.f37974f = function0;
        this.f37975g = function1;
        this.f37976h = function2;
        this.f37977i = h1Var6;
        this.f37978j = h1Var7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f37970a, bVar.f37970a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f37971c, bVar.f37971c) && Intrinsics.e(this.f37972d, bVar.f37972d) && Intrinsics.e(this.f37973e, bVar.f37973e) && Intrinsics.e(this.f37974f, bVar.f37974f) && Intrinsics.e(this.f37975g, bVar.f37975g) && Intrinsics.e(this.f37976h, bVar.f37976h) && Intrinsics.e(this.f37977i, bVar.f37977i) && Intrinsics.e(this.f37978j, bVar.f37978j);
    }

    public final int hashCode() {
        return this.f37978j.hashCode() + ((this.f37977i.hashCode() + androidx.activity.a.e(this.f37976h, androidx.activity.a.e(this.f37975g, androidx.activity.a.e(this.f37974f, (this.f37973e.hashCode() + ((this.f37972d.hashCode() + ((this.f37971c.hashCode() + ((this.b.hashCode() + (this.f37970a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddressListItemUiState(addressIcon=");
        sb.append(this.f37970a);
        sb.append(", addressTitle=");
        sb.append(this.b);
        sb.append(", addressDetail=");
        sb.append(this.f37971c);
        sb.append(", addressContact=");
        sb.append(this.f37972d);
        sb.append(", showInAccurateAddressWarning=");
        sb.append(this.f37973e);
        sb.append(", editAddressAction=");
        sb.append(this.f37974f);
        sb.append(", deleteAddressAction=");
        x0.C(sb, this.f37975g, ", shareAddressAction=", this.f37976h, ", showShareOption=");
        sb.append(this.f37977i);
        sb.append(", showDivider=");
        sb.append(this.f37978j);
        sb.append(")");
        return sb.toString();
    }
}
