package androidx.compose.ui.viewinterop;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.t;
import androidx.core.view.j1;
import androidx.core.view.k2;
import androidx.core.view.s1;
import com.facebook.internal.x;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f8774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i2, ViewGroup viewGroup) {
        super(1, 0);
        this.f8773c = i2;
        this.f8774d = viewGroup;
    }

    @Override // androidx.core.view.j1
    public final k2 g(k2 k2Var, List list) {
        int i2 = this.f8773c;
        ViewGroup viewGroup = this.f8774d;
        switch (i2) {
            case 0:
                return ((c) viewGroup).m(k2Var);
            default:
                androidx.compose.ui.window.l lVar = (androidx.compose.ui.window.l) viewGroup;
                if (lVar.f8841m) {
                    return k2Var;
                }
                View childAt = lVar.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, lVar.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, lVar.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? k2Var : k2Var.f9964a.n(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // androidx.core.view.j1
    public final androidx.compose.foundation.text.input.internal.n i(s1 s1Var, androidx.compose.foundation.text.input.internal.n nVar) {
        int i2 = this.f8773c;
        ViewGroup viewGroup = this.f8774d;
        switch (i2) {
            case 0:
                t tVar = (t) ((c) viewGroup).z.G.f7780d;
                if (!tVar.X.n) {
                    return nVar;
                }
                long jT = com.facebook.appevents.c.T(tVar.e0(0L));
                int i3 = (int) (jT >> 32);
                if (i3 < 0) {
                    i3 = 0;
                }
                int i4 = (int) (jT & 4294967295L);
                if (i4 < 0) {
                    i4 = 0;
                }
                long jG = x.O(tVar).g();
                int i5 = (int) (jG >> 32);
                int i6 = (int) (jG & 4294967295L);
                long j2 = tVar.f7712c;
                long jT2 = com.facebook.appevents.c.T(tVar.e0((((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L)));
                int i7 = i5 - ((int) (jT2 >> 32));
                if (i7 < 0) {
                    i7 = 0;
                }
                int i8 = i6 - ((int) (jT2 & 4294967295L));
                int i9 = i8 >= 0 ? i8 : 0;
                return (i3 == 0 && i4 == 0 && i7 == 0 && i9 == 0) ? nVar : new androidx.compose.foundation.text.input.internal.n(c.l((androidx.core.graphics.c) nVar.b, i3, i4, i7, i9), c.l((androidx.core.graphics.c) nVar.f4810c, i3, i4, i7, i9));
            default:
                androidx.compose.ui.window.l lVar = (androidx.compose.ui.window.l) viewGroup;
                if (lVar.f8841m) {
                    return nVar;
                }
                View childAt = lVar.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, lVar.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, lVar.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return nVar;
                }
                androidx.core.graphics.c cVarC = androidx.core.graphics.c.c(iMax, iMax2, iMax3, iMax4);
                int i10 = cVarC.f9751a;
                androidx.core.graphics.c cVar = (androidx.core.graphics.c) nVar.b;
                int i11 = cVarC.b;
                int i12 = cVarC.f9752c;
                int i13 = cVarC.f9753d;
                return new androidx.compose.foundation.text.input.internal.n(k2.e(cVar, i10, i11, i12, i13), k2.e((androidx.core.graphics.c) nVar.f4810c, i10, i11, i12, i13));
        }
    }
}
