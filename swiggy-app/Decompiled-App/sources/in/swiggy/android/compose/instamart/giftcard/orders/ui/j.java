package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.s;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33451a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33454e;

    public /* synthetic */ j(List list, Object obj, Object obj2, Object obj3, int i2) {
        this.f33451a = i2;
        this.b = list;
        this.f33452c = obj;
        this.f33453d = obj2;
        this.f33454e = obj3;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        int i4;
        int i5 = this.f33451a;
        Object obj5 = this.f33454e;
        Object obj6 = this.f33453d;
        Object obj7 = this.f33452c;
        List list = this.b;
        switch (i5) {
            case 0:
                androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                m mVar = (m) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (((i0) mVar).g(dVar) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
                    in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar = (in.swiggy.android.compose.instamart.giftcard.orders.data.c) ((ArrayList) list).get(iIntValue);
                    i0Var.j0(-1256445624);
                    d.c(cVar, (Function1) obj7, (Function1) obj6, null, (t) obj5, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.foundation.lazy.d dVar2 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                m mVar2 = (m) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                Function0 function0 = (Function0) obj5;
                in.swiggy.android.track.v4.data.trackactions.j jVar = (in.swiggy.android.track.v4.data.trackactions.j) obj6;
                s sVar = (s) obj7;
                if ((iIntValue4 & 6) == 0) {
                    i3 = iIntValue4 | (((i0) mVar2).g(dVar2) ? 4 : 2);
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ((i0) mVar2).e(iIntValue3) ? 32 : 16;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
                    in.swiggy.android.track.v4.data.trackactions.e eVar = (in.swiggy.android.track.v4.data.trackactions.e) list.get(iIntValue3);
                    i0Var2.j0(535744708);
                    Boolean bool = (Boolean) sVar.get(eVar.f66715a);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : eVar.f66718e;
                    boolean zG = i0Var2.g(sVar) | i0Var2.i(eVar) | i0Var2.i(jVar) | i0Var2.g(function0);
                    Object objU = i0Var2.U();
                    if (zG || objU == l.f6605a) {
                        objU = new in.swiggy.android.track.v4.ui.orderinfo.widgets.g(sVar, eVar, jVar, function0);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.h.c(eVar, zBooleanValue, (Function0) objU, i0Var2, 0);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.d dVar3 = (androidx.compose.foundation.lazy.d) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                m mVar3 = (m) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i4 = iIntValue6 | (((i0) mVar3).g(dVar3) ? 4 : 2);
                } else {
                    i4 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i4 |= ((i0) mVar3).e(iIntValue5) ? 32 : 16;
                }
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
                    h0 h0Var = (h0) list.get(iIntValue5);
                    i0Var3.j0(1617055481);
                    in.swiggy.android.widget.slot.list.compose.b.b(h0Var, (in.swiggy.android.widget.compose.factory.a) obj7, (k0) obj6, null, (v) obj5, i0Var3, 384, 8);
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
