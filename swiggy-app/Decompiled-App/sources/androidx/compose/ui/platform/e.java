package androidx.compose.ui.platform;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e f8028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ResolvedTextDirection f8029f = ResolvedTextDirection.Rtl;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ResolvedTextDirection f8030g = ResolvedTextDirection.Ltr;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.text.x0 f8031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.semantics.t f8032d;

    @Override // androidx.compose.ui.platform.b
    public final int[] a(int i2) {
        int iE;
        if (c().length() > 0 && i2 < c().length()) {
            try {
                androidx.compose.ui.semantics.t tVar = this.f8032d;
                if (tVar == null) {
                    Intrinsics.l("node");
                    throw null;
                }
                androidx.compose.ui.geometry.c cVarG = tVar.g();
                int iRound = Math.round(cVarG.f6995d - cVarG.b);
                if (i2 <= 0) {
                    i2 = 0;
                }
                androidx.compose.ui.text.x0 x0Var = this.f8031c;
                if (x0Var == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD = x0Var.b.d(i2);
                androidx.compose.ui.text.x0 x0Var2 = this.f8031c;
                if (x0Var2 == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                float f2 = x0Var2.b.f(iD) + iRound;
                androidx.compose.ui.text.x0 x0Var3 = this.f8031c;
                if (x0Var3 == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                androidx.compose.ui.text.x xVar = x0Var3.b;
                float f3 = xVar.f(xVar.f8697f - 1);
                androidx.compose.ui.text.x0 x0Var4 = this.f8031c;
                if (f2 < f3) {
                    if (x0Var4 == null) {
                        Intrinsics.l("layoutResult");
                        throw null;
                    }
                    iE = x0Var4.b.e(f2);
                } else {
                    if (x0Var4 == null) {
                        Intrinsics.l("layoutResult");
                        throw null;
                    }
                    iE = x0Var4.b.f8697f;
                }
                return b(i2, f(iE - 1, f8030g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.platform.b
    public final int[] e(int i2) {
        int iE;
        if (c().length() > 0 && i2 > 0) {
            try {
                androidx.compose.ui.semantics.t tVar = this.f8032d;
                if (tVar == null) {
                    Intrinsics.l("node");
                    throw null;
                }
                androidx.compose.ui.geometry.c cVarG = tVar.g();
                int iRound = Math.round(cVarG.f6995d - cVarG.b);
                int length = c().length();
                if (length <= i2) {
                    i2 = length;
                }
                androidx.compose.ui.text.x0 x0Var = this.f8031c;
                if (x0Var == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD = x0Var.b.d(i2);
                androidx.compose.ui.text.x0 x0Var2 = this.f8031c;
                if (x0Var2 == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                float f2 = x0Var2.b.f(iD) - iRound;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    androidx.compose.ui.text.x0 x0Var3 = this.f8031c;
                    if (x0Var3 == null) {
                        Intrinsics.l("layoutResult");
                        throw null;
                    }
                    iE = x0Var3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i2 == c().length() && iE < iD) {
                    iE++;
                }
                return b(f(iE, f8029f), i2);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int f(int i2, ResolvedTextDirection resolvedTextDirection) {
        androidx.compose.ui.text.x0 x0Var = this.f8031c;
        if (x0Var == null) {
            Intrinsics.l("layoutResult");
            throw null;
        }
        int iG = x0Var.g(i2);
        androidx.compose.ui.text.x0 x0Var2 = this.f8031c;
        if (x0Var2 == null) {
            Intrinsics.l("layoutResult");
            throw null;
        }
        ResolvedTextDirection resolvedTextDirectionH = x0Var2.h(iG);
        androidx.compose.ui.text.x0 x0Var3 = this.f8031c;
        if (resolvedTextDirection != resolvedTextDirectionH) {
            if (x0Var3 != null) {
                return x0Var3.g(i2);
            }
            Intrinsics.l("layoutResult");
            throw null;
        }
        if (x0Var3 != null) {
            return x0Var3.b.c(i2, false) - 1;
        }
        Intrinsics.l("layoutResult");
        throw null;
    }

    public final void g(String str, androidx.compose.ui.text.x0 x0Var, androidx.compose.ui.semantics.t tVar) {
        this.f8001a = str;
        this.f8031c = x0Var;
        this.f8032d = tVar;
    }
}
