package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53801a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f53802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f53803d;

    public /* synthetic */ n(boolean z, String str, androidx.compose.ui.q qVar) {
        this.f53801a = 0;
        this.f53802c = z;
        this.b = str;
        this.f53803d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53801a;
        androidx.compose.ui.q qVar = this.f53803d;
        String str = this.b;
        boolean z = this.f53802c;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.internal.x.g(this.b, z ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_REGULAR, z ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, this.f53803d, 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8064);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                r.b(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, qVar, str, z);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.i(androidx.compose.runtime.j.t(1), (androidx.compose.runtime.m) obj, qVar, str, z);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n(int i2, int i3, androidx.compose.ui.q qVar, String str, boolean z) {
        this.f53801a = i3;
        this.b = str;
        this.f53802c = z;
        this.f53803d = qVar;
    }
}
