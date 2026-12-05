package in.swiggy.android.widget.unserviceable.restaurant.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78956a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78957c;

    public /* synthetic */ d(c cVar, Function0 function0, int i2) {
        this.f78956a = 2;
        this.b = cVar;
        this.f78957c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78956a;
        byte b = 0;
        Function0 function0 = this.f78957c;
        c cVar = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j.a(DlsTextV2RenderingMode.TextViewParity, g.d(228302996, new d(cVar, function0, i3, b), i0Var), i0Var, 54, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.widgetlist.menufooter.di.a.d(cVar, function0, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                num.getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.d(cVar, function0, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(c cVar, Function0 function0, int i2, byte b) {
        this.f78956a = i2;
        this.b = cVar;
        this.f78957c = function0;
    }
}
