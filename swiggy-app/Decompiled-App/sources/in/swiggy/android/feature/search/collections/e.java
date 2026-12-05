package in.swiggy.android.feature.search.collections;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commonsui.view.fonts.Font;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50203a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Font f50206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f50208g;

    public e(int i2, int i3, int i4, int i5, Font font, int i6, boolean z) {
        font.getClass();
        this.f50203a = i2;
        this.b = i3;
        this.f50204c = i4;
        this.f50205d = i5;
        this.f50206e = font;
        this.f50207f = i6;
        this.f50208g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f50203a == eVar.f50203a && this.b == eVar.b && this.f50204c == eVar.f50204c && this.f50205d == eVar.f50205d && this.f50206e == eVar.f50206e && this.f50207f == eVar.f50207f && this.f50208g == eVar.f50208g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f50208g) + l.b(this.f50207f, (this.f50206e.hashCode() + l.b(this.f50205d, l.b(this.f50204c, l.b(this.b, Integer.hashCode(this.f50203a) * 31, 31), 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("RestaurantCollectionHeaderStyling(backgroundColorRes=", ", paddingTop=", this.f50203a, this.b, ", paddingBottom=");
        l.B(this.f50204c, this.f50205d, ", titleSize=", ", font=", sbU);
        sbU.append(this.f50206e);
        sbU.append(", spacingBetweenImageAndTitle=");
        sbU.append(this.f50207f);
        sbU.append(", subtitleVisibility=");
        return w.q(sbU, this.f50208g, ")");
    }
}
