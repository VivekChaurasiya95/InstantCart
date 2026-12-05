package in.swiggy.android.widget.menu.combo.item.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75026a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f75029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f75030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f75031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f75032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f75033i;

    public m(boolean z, String str, String str2, String str3, TextColor textColor, int i2, int i3, int i4, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        textColor.getClass();
        this.f75026a = z;
        this.b = str;
        this.f75027c = str2;
        this.f75028d = str3;
        this.f75029e = textColor;
        this.f75030f = i2;
        this.f75031g = i3;
        this.f75032h = i4;
        this.f75033i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f75026a == mVar.f75026a && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f75027c, mVar.f75027c) && Intrinsics.e(this.f75028d, mVar.f75028d) && this.f75029e == mVar.f75029e && this.f75030f == mVar.f75030f && this.f75031g == mVar.f75031g && this.f75032h == mVar.f75032h && this.f75033i == mVar.f75033i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75033i) + androidx.camera.camera2.internal.l.b(this.f75032h, androidx.camera.camera2.internal.l.b(this.f75031g, androidx.camera.camera2.internal.l.b(this.f75030f, x0.c(this.f75029e, w.b(w.b(w.b(Boolean.hashCode(this.f75026a) * 31, 31, this.b), 31, this.f75027c), 31, this.f75028d), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("MenuComboValueSaverUi(isUnlocked=", ", offerAmount=", this.b, this.f75026a, ", lockedMessage=");
        androidx.compose.ui.unit.a.z(sbH, this.f75027c, ", unlockedMessage=", this.f75028d, ", textColor=");
        sbH.append(this.f75029e);
        sbH.append(", lockIconTint=");
        sbH.append(this.f75030f);
        sbH.append(", gradientStartColor=");
        androidx.camera.camera2.internal.l.B(this.f75031g, this.f75032h, ", gradientEndColor=", ", isBlackUser=", sbH);
        return w.q(sbH, this.f75033i, ")");
    }
}
