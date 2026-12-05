package in.swiggy.android.accounts.components.data.footer;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29277a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f29279d;

    public a(int i2, int i3, int i4, ThemeType themeType) {
        themeType.getClass();
        this.f29277a = i2;
        this.b = i3;
        this.f29278c = i4;
        this.f29279d = themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f29277a == aVar.f29277a && this.b == aVar.b && this.f29278c == aVar.f29278c && this.f29279d == aVar.f29279d;
    }

    public final int hashCode() {
        return this.f29279d.hashCode() + l.b(this.f29278c, l.b(this.b, Integer.hashCode(this.f29277a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("AccountLoadingUIState(pastOrderDataSize=", ", activeOrdersDataSize=", this.f29277a, this.b, ", pastOrdersServiceLinesSize=");
        sbU.append(this.f29278c);
        sbU.append(", themeType=");
        sbU.append(this.f29279d);
        sbU.append(")");
        return sbU.toString();
    }
}
