package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f60713a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f60714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f60715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f60716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f60717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f60718g;

    public /* synthetic */ j(int i2, s sVar, m mVar, h0 h0Var, f fVar, c cVar, c cVar2, c cVar3) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, h.f60706a.getDescriptor());
            throw null;
        }
        this.f60713a = sVar;
        this.b = mVar;
        this.f60714c = h0Var;
        this.f60715d = fVar;
        this.f60716e = cVar;
        this.f60717f = cVar2;
        this.f60718g = cVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f60713a, jVar.f60713a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f60714c, jVar.f60714c) && Intrinsics.e(this.f60715d, jVar.f60715d) && Intrinsics.e(this.f60716e, jVar.f60716e) && Intrinsics.e(this.f60717f, jVar.f60717f) && Intrinsics.e(this.f60718g, jVar.f60718g);
    }

    public final int hashCode() {
        return this.f60718g.hashCode() + ((this.f60717f.hashCode() + ((this.f60716e.hashCode() + ((this.f60715d.hashCode() + ((this.f60714c.hashCode() + ((this.b.hashCode() + (this.f60713a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LoginSignupScreenConfiguration(phoneNumberScreen=" + this.f60713a + ", otpScreen=" + this.b + ", userNameScreen=" + this.f60714c + ", locationRationaleBottomSheet=" + this.f60715d + ", genericErrorDialog=" + this.f60716e + ", sessionExpiredDialog=" + this.f60717f + ", noNetworkDialog=" + this.f60718g + ")";
    }
}
