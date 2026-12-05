package in.swiggy.android.composer.feature.restaurantclosing;

import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.appevents.internal.e;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.theme.ThemeColorMode;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f38841a = i0.c(4279967268L);
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f38842c;

    static {
        long j2 = a0.f7009e;
        b = a0.c(0.3f, j2, 14);
        f38842c = a0.c(0.92f, j2, 14);
    }

    public static final void a(b bVar, q qVar, m mVar, int i2, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-687302305);
        int i5 = (i0Var.g(bVar) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (i0Var.g(qVar) ? 32 : 16);
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            if (i6 != 0) {
                qVar = n.b;
            }
            e.e(ThemeColorMode.Dark, g.d(-488392684, new j0(21, qVar, bVar), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(bVar, qVar, i2, i3);
        }
    }
}
