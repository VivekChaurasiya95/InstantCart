package in.swiggy.android.track.v4.utils;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.dls.componentkit.nba.NBAItem;
import in.swiggy.dls.componentkit.orderitemscallout.DlsCkOrderItemsCalloutView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67347a;
    public final /* synthetic */ y b;

    public /* synthetic */ a(y yVar, int i2) {
        this.f67347a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f67347a;
        y yVar = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, g.d(-179942604, new a(yVar, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i(this.b, n.b, null, null, null, null, i0Var2, 48, 60);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                int iIntValue3 = num.intValue();
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i(this.b, null, null, null, null, null, i0Var3, 0, 62);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                num.getClass();
                in.swiggy.android.utils.toolargetool.d.a(yVar, mVar, j.t(1));
                break;
            case 4:
                num.getClass();
                in.swiggy.android.utils.toolargetool.d.a(yVar, mVar, j.t(1));
                break;
            case 5:
                int iIntValue4 = num.intValue();
                int i4 = CriticalCommsWidgetView.f67863k;
                i0 i0Var4 = (i0) mVar;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.utils.toolargetool.d.a(yVar, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            case 6:
                int iIntValue5 = num.intValue();
                int i5 = NBAItem.f81185d;
                i0 i0Var5 = (i0) mVar;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i(this.b, n.b, null, null, null, null, i0Var5, 48, 60);
                } else {
                    i0Var5.c0();
                }
                break;
            case 7:
                int iIntValue6 = num.intValue();
                int i6 = NBAItem.f81185d;
                i0 i0Var6 = (i0) mVar;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i(this.b, n.b, null, null, null, null, i0Var6, 48, 60);
                } else {
                    i0Var6.c0();
                }
                break;
            default:
                int iIntValue7 = num.intValue();
                int i7 = DlsCkOrderItemsCalloutView.f81422c;
                i0 i0Var7 = (i0) mVar;
                if (i0Var7.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i(this.b, null, null, null, null, null, i0Var7, 0, 62);
                } else {
                    i0Var7.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(y yVar, int i2, int i3) {
        this.f67347a = i3;
        this.b = yVar;
    }
}
