package in.swiggy.address.searchLocation.ui.headerButton;

import android.view.View;
import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.q;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.widget.cart.crouton.compose.kit.l;
import in.swiggy.android.widget.menu.reorder.compose.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28797a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f28803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f28804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f28805j;

    public /* synthetic */ c(q qVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, boolean z, Function0 function1, Function0 function2, in.swiggy.address.searchLocation.sources.data.c cVar, y2 y2Var, y2 y2Var2) {
        this.f28798c = qVar;
        this.f28799d = bVar;
        this.f28800e = function0;
        this.b = z;
        this.f28801f = function1;
        this.f28802g = function2;
        this.f28803h = cVar;
        this.f28804i = y2Var;
        this.f28805j = y2Var2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        i0 i0Var;
        int i2 = this.f28797a;
        Object obj3 = this.f28805j;
        Object obj4 = this.f28804i;
        Object obj5 = this.f28803h;
        Object obj6 = this.f28799d;
        Object obj7 = this.f28802g;
        Object obj8 = this.f28801f;
        Object obj9 = this.f28800e;
        Object obj10 = this.f28798c;
        switch (i2) {
            case 0:
                q qVar = (q) obj10;
                in.swiggy.address.ui.addAddress.b bVar = (in.swiggy.address.ui.addAddress.b) obj6;
                Function0 function0 = (Function0) obj9;
                Function0 function1 = (Function0) obj8;
                Function0 function2 = (Function0) obj7;
                in.swiggy.address.searchLocation.sources.data.c cVar = (in.swiggy.address.searchLocation.sources.data.c) obj5;
                y2 y2Var = (y2) obj4;
                y2 y2Var2 = (y2) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar;
                if (!i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var2.c0();
                } else if (((Boolean) y2Var.getValue()).booleanValue()) {
                    i0Var2.j0(-1940961563);
                    h.a(qVar, bVar, function0, i0Var2, 0);
                    i0Var2.s(false);
                } else if (((Boolean) y2Var2.getValue()).booleanValue()) {
                    i0Var2.j0(-1940657732);
                    if (this.b) {
                        i0Var2.j0(-1940635381);
                        i0Var = i0Var2;
                        h.e(qVar, bVar, function0, function1, function2, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        i0Var = i0Var2;
                        i0Var.j0(-1940222833);
                        h.d(qVar, bVar, function0, function1, function2, i0Var, 0);
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                } else {
                    i0Var2.j0(-1939784896);
                    h.b(qVar, cVar.b, bVar, function0, function1, i0Var2, 0);
                    i0Var2.s(false);
                }
                break;
            case 1:
                TrackOrderType trackOrderType = (TrackOrderType) obj10;
                ComposeView composeView = (ComposeView) obj6;
                View view = (View) obj9;
                String str = (String) obj8;
                String str2 = (String) obj7;
                String str3 = (String) obj5;
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj4;
                in.swiggy.android.payment.utility.placeorder.e eVar = (in.swiggy.android.payment.utility.placeorder.e) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(i.S(trackOrderType), androidx.compose.runtime.internal.g.d(183451486, new in.swiggy.android.atlas.d(composeView, view, str, this.b, str2, str3, aVar, eVar), i0Var3), i0Var3, 48);
                } else {
                    i0Var3.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.cart.crouton.compose.g.b((l) obj6, (Function0) obj9, (Function1) obj5, (Function1) obj4, (Function1) obj3, (Function0) obj8, (Function0) obj7, (q) obj10, this.b, (m) obj, j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                y.c((in.swiggy.android.widget.menu.reorder.compose.j) obj10, this.b, (Function0) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(TrackOrderType trackOrderType, ComposeView composeView, View view, String str, boolean z, String str2, String str3, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.payment.utility.placeorder.e eVar) {
        this.f28798c = trackOrderType;
        this.f28799d = composeView;
        this.f28800e = view;
        this.f28801f = str;
        this.b = z;
        this.f28802g = str2;
        this.f28803h = str3;
        this.f28804i = aVar;
        this.f28805j = eVar;
    }

    public /* synthetic */ c(l lVar, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function0 function4, Function0 function5, q qVar, boolean z, int i2) {
        this.f28799d = lVar;
        this.f28800e = function0;
        this.f28803h = function1;
        this.f28804i = function2;
        this.f28805j = function3;
        this.f28801f = function4;
        this.f28802g = function5;
        this.f28798c = qVar;
        this.b = z;
    }

    public /* synthetic */ c(in.swiggy.android.widget.menu.reorder.compose.j jVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, int i2) {
        this.f28798c = jVar;
        this.b = z;
        this.f28800e = function0;
        this.f28801f = function1;
        this.f28802g = function2;
        this.f28799d = function3;
        this.f28803h = function4;
        this.f28804i = function5;
        this.f28805j = function6;
    }
}
