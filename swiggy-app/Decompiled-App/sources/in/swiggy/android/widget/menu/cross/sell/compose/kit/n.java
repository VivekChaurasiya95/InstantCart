package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuCrossSellHeaderVersion f75120a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f75121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f75123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f75125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MenuCrossSellPointerSide f75126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f75127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f75128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f75129k;

    public n(MenuCrossSellHeaderVersion menuCrossSellHeaderVersion, q qVar, q qVar2, String str, int i2, String str2, l lVar, MenuCrossSellPointerSide menuCrossSellPointerSide, Float f2, boolean z, boolean z2) {
        menuCrossSellHeaderVersion.getClass();
        menuCrossSellPointerSide.getClass();
        this.f75120a = menuCrossSellHeaderVersion;
        this.b = qVar;
        this.f75121c = qVar2;
        this.f75122d = str;
        this.f75123e = i2;
        this.f75124f = str2;
        this.f75125g = lVar;
        this.f75126h = menuCrossSellPointerSide;
        this.f75127i = f2;
        this.f75128j = z;
        this.f75129k = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f75120a == nVar.f75120a && this.b.equals(nVar.b) && Intrinsics.e(this.f75121c, nVar.f75121c) && this.f75122d.equals(nVar.f75122d) && this.f75123e == nVar.f75123e && Intrinsics.e(this.f75124f, nVar.f75124f) && this.f75125g.equals(nVar.f75125g) && this.f75126h == nVar.f75126h && Intrinsics.e(this.f75127i, nVar.f75127i) && this.f75128j == nVar.f75128j && this.f75129k == nVar.f75129k;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f75120a.hashCode() * 31)) * 31;
        q qVar = this.f75121c;
        int iB = androidx.camera.camera2.internal.l.b(this.f75123e, w.b((iHashCode + (qVar == null ? 0 : qVar.hashCode())) * 31, 31, this.f75122d), 31);
        String str = this.f75124f;
        int iHashCode2 = (this.f75126h.hashCode() + ((this.f75125g.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        Float f2 = this.f75127i;
        return Boolean.hashCode(this.f75129k) + w.c((iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 31, 31, this.f75128j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuCrossSellHeaderUiData(version=");
        sb.append(this.f75120a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", description=");
        sb.append(this.f75121c);
        sb.append(", subtitle=");
        sb.append(this.f75122d);
        sb.append(", additionalItemCount=");
        androidx.compose.ui.unit.a.x(sb, this.f75123e, ", expandedImageId=", this.f75124f, ", collapsedArtwork=");
        sb.append(this.f75125g);
        sb.append(", pointerSide=");
        sb.append(this.f75126h);
        sb.append(", pointerHorizontalAlignment=");
        sb.append(this.f75127i);
        sb.append(", showBottomDivider=");
        sb.append(this.f75128j);
        sb.append(", isReorderWidget=");
        return w.q(sb, this.f75129k, ")");
    }
}
