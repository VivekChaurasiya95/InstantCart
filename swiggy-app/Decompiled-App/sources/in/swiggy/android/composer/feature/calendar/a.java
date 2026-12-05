package in.swiggy.android.composer.feature.calendar;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.instamart_widgets.featuredproducts.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37824a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f37826d;

    public /* synthetic */ a(int i2, List list, Function2 function2) {
        this.f37825c = list;
        this.b = i2;
        this.f37826d = function2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2 = this.f37824a;
        f fVar = this.f37826d;
        Object obj5 = this.f37825c;
        switch (i2) {
            case 0:
                List list = (List) obj5;
                Function2 function2 = (Function2) fVar;
                int iIntValue = ((Integer) obj2).intValue();
                m mVar = (m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((com.google.accompanist.pager.d) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
                    androidx.compose.foundation.layout.d dVar = k.f3587c;
                    a0 a0VarA = z.a(dVar, eVar, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    n nVar = n.b;
                    q qVarD = j.d(i0Var, nVar);
                    g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function3 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
                    Function2 function4 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function4);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function5 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function1);
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                    in.swiggy.android.composer.feature.calendar.data.b bVar = (in.swiggy.android.composer.feature.calendar.data.b) list.get(iIntValue);
                    String upperCase = bVar.f37842c.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    x.f(upperCase, TextStyle.ALL_CAPS1, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 3504, 976);
                    q qVarO = k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var, 48);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                    t.a(n2.i(this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), bVar, function2, i0Var, 0);
                    i0Var.s(true);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                l lVar = (l) obj5;
                in.swiggy.address.v5.ui.common.b bVar2 = (in.swiggy.address.v5.ui.common.b) fVar;
                String str = (String) obj;
                String str2 = (String) obj2;
                HashMap map = (HashMap) obj3;
                ArrayList arrayList = (ArrayList) obj4;
                str.getClass();
                in.swiggy.android.listingkit.handlers.c cVar = lVar.s;
                if (cVar != null) {
                    in.swiggy.android.instamart_widgets_kit.pdp.a.G3(lVar, lVar.J, str, map, true, this.b, lVar.z, cVar, lVar.E, false, 256);
                }
                bVar2.invoke(str, str2, map, arrayList);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(l lVar, in.swiggy.address.v5.ui.common.b bVar, int i2) {
        this.f37825c = lVar;
        this.f37826d = bVar;
        this.b = i2;
    }
}
