package in.swiggy.android.dls.titleBar.state;

import android.text.TextUtils;
import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45311a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f45312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextUtils.TruncateAt f45314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f45315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f45316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f45317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextAlignment f45318i;

    public r(String str, s sVar, TextColor textColor, int i2, TextUtils.TruncateAt truncateAt, boolean z, float f2, j jVar, TextAlignment textAlignment) {
        str.getClass();
        sVar.getClass();
        textColor.getClass();
        truncateAt.getClass();
        textAlignment.getClass();
        this.f45311a = str;
        this.b = sVar;
        this.f45312c = textColor;
        this.f45313d = i2;
        this.f45314e = truncateAt;
        this.f45315f = z;
        this.f45316g = f2;
        this.f45317h = jVar;
        this.f45318i = textAlignment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f45311a, rVar.f45311a) && Intrinsics.e(this.b, rVar.b) && this.f45312c == rVar.f45312c && this.f45313d == rVar.f45313d && this.f45314e == rVar.f45314e && this.f45315f == rVar.f45315f && Float.compare(this.f45316g, rVar.f45316g) == 0 && Intrinsics.e(this.f45317h, rVar.f45317h) && this.f45318i == rVar.f45318i;
    }

    public final int hashCode() {
        int iC = a1.c(this.f45316g, w.c((this.f45314e.hashCode() + androidx.camera.camera2.internal.l.b(this.f45313d, x0.c(this.f45312c, (this.b.hashCode() + (this.f45311a.hashCode() * 31)) * 31, 31), 31)) * 31, 31, this.f45315f), 31);
        j jVar = this.f45317h;
        return this.f45318i.hashCode() + ((iC + (jVar == null ? 0 : jVar.hashCode())) * 31);
    }

    public final String toString() {
        return "TextState(text=" + this.f45311a + ", textStyle=" + this.b + ", color=" + this.f45312c + ", maxLines=" + this.f45313d + ", ellipsize=" + this.f45314e + ", enabled=" + this.f45315f + ", alpha=" + this.f45316g + ", startIcon=" + this.f45317h + ", alignment=" + this.f45318i + ")";
    }

    public /* synthetic */ r(String str, s sVar, TextColor textColor, int i2) {
        this(str, sVar, textColor, 1, TextUtils.TruncateAt.END, true, 1.0f, null, TextAlignment.START);
    }
}
