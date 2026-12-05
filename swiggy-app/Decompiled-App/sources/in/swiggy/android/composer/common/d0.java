package in.swiggy.android.composer.common;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.i1;
import in.swiggy.android.widget.rig.compose.y0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37655a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37656c;

    public /* synthetic */ d0(boolean z, String str, int i2) {
        this.f37655a = 3;
        this.b = z;
        this.f37656c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37655a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        String str = this.f37656c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.internal.x.g(this.f37656c, TextStyleV2.BODY3_NEUTRAL_MEDIUM, z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.y(n1.h(-4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), null, 1), 1, new androidx.compose.ui.text.style.j(3), 3, false, null, false, null, null, null, i0Var, 1600560, 0, 8064);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    com.facebook.internal.x.g(this.f37656c, TextStyleV2.BODY3_NEUTRAL_MEDIUM, z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.y(nVar, null, 1), 1, new androidx.compose.ui.text.style.j(3), 3, false, null, false, null, null, null, i0Var2, 1600560, 0, 8064);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.I(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, str, z);
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.h(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, str, z);
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.q.b(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, str, z);
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.c0.e(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, str, z);
                break;
            case 6:
                ((Integer) obj2).getClass();
                y0.g(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, str, z);
                break;
            default:
                ((Integer) obj2).getClass();
                i1.c(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, str, z);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d0(int i2, int i3, String str, boolean z) {
        this.f37655a = i3;
        this.f37656c = str;
        this.b = z;
    }

    public /* synthetic */ d0(boolean z, String str, int i2, byte b) {
        this.f37655a = i2;
        this.b = z;
        this.f37656c = str;
    }
}
