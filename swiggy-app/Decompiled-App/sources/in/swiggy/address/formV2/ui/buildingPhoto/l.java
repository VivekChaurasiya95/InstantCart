package in.swiggy.address.formV2.ui.buildingPhoto;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.pager.h0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import com.google.android.gms.ads.y;
import in.swiggy.android.compose.mrocart.s;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.stacked.widget.compose.v;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28171a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28175f;

    public /* synthetic */ l(h1 h1Var, Integer num, in.swiggy.address.formV2.actionHandler.b bVar, y2 y2Var, boolean z) {
        this.f28171a = 0;
        this.f28172c = h1Var;
        this.f28173d = num;
        this.f28174e = bVar;
        this.f28175f = y2Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i2 = this.f28171a;
        int i3 = 1;
        Object obj3 = this.f28175f;
        Object obj4 = this.f28174e;
        Object obj5 = this.f28173d;
        Object obj6 = this.f28172c;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj6;
                Integer num = (Integer) obj5;
                in.swiggy.address.formV2.actionHandler.b bVar = (in.swiggy.address.formV2.actionHandler.b) obj4;
                y2 y2Var = (y2) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = 0;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 12.0f, 12.0f);
                    i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(1352618427);
                    Iterator it = ((List) h1Var.getValue()).iterator();
                    int i5 = 0;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        Object obj7 = androidx.compose.runtime.l.f6605a;
                        if (zHasNext) {
                            Object next = it.next();
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                a0.p();
                                throw null;
                            }
                            in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar = (in.swiggy.address.formV2.statemanagers.buildingPhoto.c) next;
                            i0Var.g0(118559256, cVar.a());
                            int i7 = (((Boolean) y2Var.getValue()).booleanValue() && num != null && num.intValue() == i5) ? i3 : i4;
                            boolean zI = i0Var.i(bVar) | i0Var.e(i5);
                            Object objU = i0Var.U();
                            if (zI || objU == obj7) {
                                objU = new h0(bVar, i5, 6);
                                i0Var.t0(objU);
                            }
                            Function0 function1 = (Function0) objU;
                            boolean zI2 = i0Var.i(bVar) | i0Var.g(cVar);
                            Object objU2 = i0Var.U();
                            if (zI2 || objU2 == obj7) {
                                objU2 = new a(bVar, cVar, i4);
                                i0Var.t0(objU2);
                            }
                            Function0 function2 = (Function0) objU2;
                            boolean zI3 = i0Var.i(bVar) | i0Var.g(cVar);
                            Object objU3 = i0Var.U();
                            if (zI3 || objU3 == obj7) {
                                objU3 = new a(bVar, cVar, 1);
                                i0Var.t0(objU3);
                            }
                            Function0 function3 = (Function0) objU3;
                            boolean zG = i0Var.g(cVar) | i0Var.i(bVar);
                            Object objU4 = i0Var.U();
                            if (zG || objU4 == obj7) {
                                objU4 = new a(cVar, bVar, 2);
                                i0Var.t0(objU4);
                            }
                            Function0 function4 = (Function0) objU4;
                            boolean zG2 = i0Var.g(cVar) | i0Var.i(bVar);
                            Object objU5 = i0Var.U();
                            if (zG2 || objU5 == obj7) {
                                objU5 = new a(cVar, bVar, 3);
                                i0Var.t0(objU5);
                            }
                            com.payu.otpparser.d.m(cVar, i7, function1, function2, function3, function4, (Function0) objU5, i0Var, 0);
                            i0Var.s(false);
                            i4 = 0;
                            i5 = i6;
                            i3 = 1;
                        } else {
                            i0Var.s(i4);
                            int size = 3 - ((List) h1Var.getValue()).size();
                            i0Var.j0(1352675961);
                            for (int i8 = 0; i8 < size; i8++) {
                                boolean zE = i0Var.e(i8);
                                Object objU6 = i0Var.U();
                                if (zE || objU6 == obj7) {
                                    objU6 = t.p(Boolean.FALSE);
                                    i0Var.t0(objU6);
                                }
                                h1 h1Var2 = (h1) objU6;
                                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                int iHashCode2 = Long.hashCode(i0Var.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function5 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function5);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                                boolean zI4 = i0Var.i(bVar) | i0Var.g(h1Var2);
                                Object objU7 = i0Var.U();
                                if (zI4 || objU7 == obj7) {
                                    objU7 = new b(bVar, h1Var2, 0);
                                    i0Var.t0(objU7);
                                }
                                com.payu.otpparser.d.a(56.0f, (Function0) objU7, this.b, i0Var, 6);
                                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                                    i0Var.j0(970597822);
                                    ArrowPosition arrowPosition = ArrowPosition.CENTER;
                                    boolean zG3 = i0Var.g(h1Var2) | i0Var.i(bVar);
                                    Object objU8 = i0Var.U();
                                    if (zG3 || objU8 == obj7) {
                                        objU8 = new c(bVar, h1Var2, 0);
                                        i0Var.t0(objU8);
                                    }
                                    Function1 function6 = (Function1) objU8;
                                    boolean zG4 = i0Var.g(h1Var2);
                                    Object objU9 = i0Var.U();
                                    if (zG4 || objU9 == obj7) {
                                        objU9 = new androidx.compose.foundation.lazy.o(8, h1Var2);
                                        i0Var.t0(objU9);
                                    }
                                    y.a(arrowPosition, function6, (Function0) objU9, i0Var, 6);
                                    z = false;
                                } else {
                                    z = false;
                                    i0Var.j0(958673238);
                                }
                                i0Var.s(z);
                                i0Var.s(true);
                            }
                            i0Var.s(false);
                            i0Var.s(true);
                        }
                    }
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.address.formV2.ui.common.e.d(this.b, (String) obj6, (List) obj5, (Function1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(433));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.address.searchLocation.ui.n.d((androidx.compose.ui.q) obj6, (in.swiggy.address.searchLocation.ui.o) obj5, (in.swiggy.koordinates.core.e) obj4, (in.swiggy.address.searchLocation.actionHandler.a) obj3, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.address.searchLocation.ui.headerButton.h.b((androidx.compose.ui.q) obj6, this.b, (in.swiggy.address.ui.addAddress.b) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                s.d((z) obj6, (androidx.compose.animation.core.b) obj5, (androidx.compose.animation.core.b) obj4, this.b, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(25161));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                k.a.j((androidx.compose.runtime.internal.f) obj6, (androidx.compose.runtime.internal.f) obj5, (Function2) obj4, this.b, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(55));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.c.b((String) obj6, this.b, (androidx.compose.ui.focus.r) obj5, (Function1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.i.a((List) obj6, this.b, (Function0) obj5, (d0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.search.navigation.tabs.compose.o.b((in.swiggy.android.search.navigation.tabs.compose.c) obj6, this.b, (Function0) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.search.query.compose.a.b((in.swiggy.android.search.query.compose.r) obj6, (androidx.compose.ui.focus.r) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.e((in.swiggy.android.track.v4.data.trackactions.j) obj6, (Function1) obj5, (Function0) obj4, this.b, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.compact.item.v2.compose.g.k((String) obj6, this.b, (TextStyleV2) obj5, (TextColor) obj4, (androidx.compose.ui.text.style.k) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3457));
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.c((in.swiggy.android.widget.horizontal.menu.item.compose.kit.h) obj6, (in.swiggy.android.widget.horizontal.menu.item.compose.kit.g) obj5, this.b, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                v.f((List) obj6, (String) obj5, (Function1) obj4, (Function1) obj3, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                coil3.network.g.k((in.swiggy.dls.componentkit.orderitemcard.models.h) obj6, (androidx.compose.ui.q) obj5, this.b, (Function2) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(3121));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i2, int i3) {
        this.f28171a = i3;
        this.f28172c = obj;
        this.f28173d = obj2;
        this.f28174e = obj3;
        this.f28175f = obj4;
        this.b = z;
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, boolean z, Object obj4, int i2, int i3) {
        this.f28171a = i3;
        this.f28172c = obj;
        this.f28173d = obj2;
        this.f28174e = obj3;
        this.b = z;
        this.f28175f = obj4;
    }

    public /* synthetic */ l(Object obj, Object obj2, boolean z, kotlin.f fVar, Object obj3, int i2, int i3) {
        this.f28171a = i3;
        this.f28172c = obj;
        this.f28173d = obj2;
        this.b = z;
        this.f28174e = fVar;
        this.f28175f = obj3;
    }

    public /* synthetic */ l(Object obj, boolean z, Object obj2, Object obj3, Object obj4, int i2, int i3) {
        this.f28171a = i3;
        this.f28172c = obj;
        this.b = z;
        this.f28173d = obj2;
        this.f28174e = obj3;
        this.f28175f = obj4;
    }

    public /* synthetic */ l(boolean z, String str, List list, Function1 function1, Function0 function0, int i2) {
        this.f28171a = 1;
        this.b = z;
        this.f28172c = str;
        this.f28173d = list;
        this.f28174e = function1;
        this.f28175f = function0;
    }
}
