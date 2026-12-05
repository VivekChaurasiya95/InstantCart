package in.swiggy.android.track.v4.viewmodels.openboxdelivery;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.orderitemscallout.DlsCkOrderItemsCalloutView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67576a;
    public final /* synthetic */ ThemeColorMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f67577c;

    public /* synthetic */ a(ThemeColorMode themeColorMode, y yVar, int i2) {
        this.f67576a = i2;
        this.b = themeColorMode;
        this.f67577c = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f67576a;
        y yVar = this.f67577c;
        ThemeColorMode themeColorMode = this.b;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(themeColorMode, g.d(-1197532374, new in.swiggy.android.track.v4.utils.a(yVar, 2), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int i3 = DlsCkOrderItemsCalloutView.f81422c;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(themeColorMode, g.d(957201293, new in.swiggy.android.track.v4.utils.a(yVar, 8), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
