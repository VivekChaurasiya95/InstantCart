package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f4923h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutDirection f4924a;
    public final b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.unit.e f4925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f4926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b1 f4927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4928f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4929g = Float.NaN;

    public b(LayoutDirection layoutDirection, b1 b1Var, androidx.compose.ui.unit.e eVar, androidx.compose.ui.text.font.h hVar) {
        this.f4924a = layoutDirection;
        this.b = b1Var;
        this.f4925c = eVar;
        this.f4926d = hVar;
        this.f4927e = com.facebook.appevents.c.S(b1Var, layoutDirection);
    }

    public final long a(int i2, long j2) {
        int iJ;
        float f2 = this.f4929g;
        float f3 = this.f4928f;
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            String str = c.f4930a;
            long jB = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
            b1 b1Var = this.f4927e;
            androidx.compose.ui.unit.e eVar = this.f4925c;
            float fB = in.swiggy.android.feature.logout.a.a(str, b1Var, jB, eVar, this.f4926d, null, 1, 96).b();
            float fB2 = in.swiggy.android.feature.logout.a.a(c.b, this.f4927e, androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15), eVar, this.f4926d, null, 2, 96).b() - fB;
            this.f4929g = fB;
            this.f4928f = fB2;
            f3 = fB2;
            f2 = fB;
        }
        if (i2 != 1) {
            int iRound = Math.round((f3 * (i2 - 1)) + f2);
            iJ = iRound >= 0 ? iRound : 0;
            int iH = androidx.compose.ui.unit.b.h(j2);
            if (iJ > iH) {
                iJ = iH;
            }
        } else {
            iJ = androidx.compose.ui.unit.b.j(j2);
        }
        return androidx.compose.ui.unit.c.a(androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2), iJ, androidx.compose.ui.unit.b.h(j2));
    }
}
