package androidx.compose.ui.platform;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f8013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ResolvedTextDirection f8014e = ResolvedTextDirection.Rtl;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ResolvedTextDirection f8015f = ResolvedTextDirection.Ltr;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.text.x0 f8016c;

    @Override // androidx.compose.ui.platform.b
    public final int[] a(int i2) {
        int iD;
        if (c().length() > 0 && i2 < c().length()) {
            androidx.compose.ui.text.x0 x0Var = this.f8016c;
            ResolvedTextDirection resolvedTextDirection = f8014e;
            if (i2 < 0) {
                if (x0Var == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                iD = x0Var.b.d(0);
            } else {
                if (x0Var == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD2 = x0Var.b.d(i2);
                iD = f(iD2, resolvedTextDirection) == i2 ? iD2 : iD2 + 1;
            }
            androidx.compose.ui.text.x0 x0Var2 = this.f8016c;
            if (x0Var2 == null) {
                Intrinsics.l("layoutResult");
                throw null;
            }
            if (iD < x0Var2.b.f8697f) {
                return b(f(iD, resolvedTextDirection), f(iD, f8015f) + 1);
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.platform.b
    public final int[] e(int i2) {
        int iD;
        if (c().length() > 0 && i2 > 0) {
            int length = c().length();
            androidx.compose.ui.text.x0 x0Var = this.f8016c;
            ResolvedTextDirection resolvedTextDirection = f8015f;
            if (i2 > length) {
                if (x0Var == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                iD = x0Var.b.d(c().length());
            } else {
                if (x0Var == null) {
                    Intrinsics.l("layoutResult");
                    throw null;
                }
                int iD2 = x0Var.b.d(i2);
                iD = f(iD2, resolvedTextDirection) + 1 == i2 ? iD2 : iD2 - 1;
            }
            if (iD >= 0) {
                return b(f(iD, f8014e), f(iD, resolvedTextDirection) + 1);
            }
        }
        return null;
    }

    public final int f(int i2, ResolvedTextDirection resolvedTextDirection) {
        androidx.compose.ui.text.x0 x0Var = this.f8016c;
        if (x0Var == null) {
            Intrinsics.l("layoutResult");
            throw null;
        }
        int iG = x0Var.g(i2);
        androidx.compose.ui.text.x0 x0Var2 = this.f8016c;
        if (x0Var2 == null) {
            Intrinsics.l("layoutResult");
            throw null;
        }
        ResolvedTextDirection resolvedTextDirectionH = x0Var2.h(iG);
        androidx.compose.ui.text.x0 x0Var3 = this.f8016c;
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

    public final void g(String str, androidx.compose.ui.text.x0 x0Var) {
        this.f8001a = str;
        this.f8016c = x0Var;
    }
}
