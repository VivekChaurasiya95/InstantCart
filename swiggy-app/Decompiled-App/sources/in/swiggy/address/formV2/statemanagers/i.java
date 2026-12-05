package in.swiggy.address.formV2.statemanagers;

import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f28031a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f28032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f28033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f28034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f28035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f28036g;

    public i(q0 q0Var, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, z zVar) {
        this.f28031a = q0Var;
        this.b = e0Var;
        this.f28032c = e0Var2;
        this.f28033d = e0Var3;
        this.f28034e = e0Var4;
        this.f28035f = e0Var5;
        this.f28036g = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f28031a == iVar.f28031a && this.b == iVar.b && this.f28032c == iVar.f28032c && this.f28033d == iVar.f28033d && this.f28034e == iVar.f28034e && this.f28035f == iVar.f28035f && this.f28036g == iVar.f28036g;
    }

    public final int hashCode() {
        return this.f28036g.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.f28035f, com.swiggy.gandalf.widgets.v2.h.e(this.f28034e, com.swiggy.gandalf.widgets.v2.h.e(this.f28033d, com.swiggy.gandalf.widgets.v2.h.e(this.f28032c, com.swiggy.gandalf.widgets.v2.h.e(this.b, this.f28031a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ReceiverDetailsComponentState(receiverPreviewDetailsCollapsedState=" + this.f28031a + ", receiverNameState=" + this.b + ", receiverPhoneState=" + this.f28032c + ", isExpandedState=" + this.f28033d + ", isHiddenState=" + this.f28034e + ", isInternationalLoginState=" + this.f28035f + ", isValidState=" + this.f28036g + ")";
    }
}
