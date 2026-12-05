package in.swiggy.android.dls.compose.addbutton;

import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.addbutton.g f44187a;
    public final /* synthetic */ in.swiggy.android.dls.addbutton.w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f44189d;

    public y(in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.dls.addbutton.w wVar, int i2, boolean z) {
        this.f44187a = gVar;
        this.b = wVar;
        this.f44188c = i2;
        this.f44189d = z;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        ((Number) obj3).intValue();
        ((androidx.compose.animation.p) obj).getClass();
        in.swiggy.android.dls.addbutton.g gVar = this.f44187a;
        AddItemButtonV2Variant addItemButtonV2Variant = gVar.f43961j;
        int i3 = addItemButtonV2Variant == null ? -1 : b0.b[addItemButtonV2Variant.ordinal()];
        if (i3 == 1 || i3 == 2) {
            i2 = in.swiggy.android.dls.i.ic_sub_icon_white;
        } else if (i3 == 3) {
            i2 = in.swiggy.android.dls.i.ic_sub_icon_green;
        } else if (i3 == 4) {
            i2 = in.swiggy.android.dls.i.ic_sub_icon_green_medium;
        } else if (i3 != 6) {
            in.swiggy.android.dls.addbutton.w wVar = this.b;
            i2 = ((wVar instanceof in.swiggy.android.dls.addbutton.s) || (wVar instanceof in.swiggy.android.dls.addbutton.q)) ? in.swiggy.android.dls.i.ic_sub_icon_large : in.swiggy.android.dls.i.ic_sub_icon_small;
        } else {
            i2 = in.swiggy.android.dls.i.ic_sub_icon_white_10dp;
        }
        n.h(null, i2, n.n(gVar, this.f44188c, false, mVar), this.f44189d ? 1.0f : 0.5f, mVar, 0);
        return Unit.f87273a;
    }
}
