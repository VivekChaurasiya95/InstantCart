package in.swiggy.android.floatingcta;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50742a;
    public final /* synthetic */ g b;

    public /* synthetic */ h(g gVar, int i2) {
        this.f50742a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f50742a;
        g gVar = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(836903259, new h(gVar, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.floatingcta.ui.d.a(gVar, null, i0Var2, 0, 2);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
