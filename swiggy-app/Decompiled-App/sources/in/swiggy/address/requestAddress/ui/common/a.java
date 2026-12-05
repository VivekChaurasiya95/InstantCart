package in.swiggy.address.requestAddress.ui.common;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.l1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.accounts.components.data.header.g;
import in.swiggy.android.accounts.components.data.header.r;
import in.swiggy.android.accounts.components.ui.header.t;
import in.swiggy.android.composer.feature.referral.data.d1;
import in.swiggy.android.composer.feature.referral.data.w;
import in.swiggy.android.composer.feature.referral.ui.c;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget.presearchquery.compose.b0;
import in.swiggy.android.widget.primary.filters.compose.kit.e;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28416a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28418d;

    public /* synthetic */ a(e eVar, Function0 function0, float f2, int i2) {
        this.f28416a = 10;
        this.f28418d = eVar;
        this.f28417c = function0;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f2;
        int i2 = this.f28416a;
        float f3 = this.b;
        Object obj3 = this.f28417c;
        Object obj4 = this.f28418d;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj3;
                y2 y2Var = (y2) obj4;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dodineoutwidgets.di.a.c(k.m(16.0f, b.DEFAULT_ASPECT_RATIO, 2, k.o(n2.e(n.b, 1.0f), b.DEFAULT_ASPECT_RATIO, f3 + 26.0f, b.DEFAULT_ASPECT_RATIO, 16.0f, 5)), ((Number) y2Var.getValue()).floatValue(), function0, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodineoutwidgets.di.a.c((q) obj4, f3, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                t.f((g) obj3, f3, (Haptic) obj4, (m) obj, j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                t.l((r) obj3, f3, (Haptic) obj4, (m) obj, j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                c.b((d1) obj4, f3, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 5:
                w wVar = (w) obj4;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zI = i0Var2.i(wVar);
                    Object objU = i0Var2.U();
                    if (zI || objU == l.f6605a) {
                        objU = new l1(wVar, 3);
                        i0Var2.t0(objU);
                    }
                    z0 z0Var = (z0) objU;
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    n nVar = n.b;
                    q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = f.f7797g;
                    j.r(i0Var2, z0Var, function2);
                    Function2 function3 = f.f7796f;
                    j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = f.f7800j;
                    j.r(i0Var2, numValueOf, function4);
                    Function1 function5 = f.f7801k;
                    j.q(i0Var2, function5);
                    Function2 function6 = f.f7794d;
                    j.r(i0Var2, qVarD, function6);
                    q qVarE = n2.e(nVar, 1.0f);
                    i2 i2VarA = g2.a(k.f3591g, androidx.compose.ui.b.f6888k, i0Var2, 54);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    j.r(i0Var2, i2VarA, function2);
                    j.r(i0Var2, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                    j.r(i0Var2, qVarD2, function6);
                    String str = wVar.f38303a;
                    ArrayList arrayList = wVar.b;
                    h.t(i0Var2, i0Var2, i0Var2);
                    x.f(str, TextStyle.HEADER5, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(k.o(nVar, 16.0f, 24.0f, 16.0f, b.DEFAULT_ASPECT_RATIO, 8), "faq_heading"), 0, null, 0, false, null, false, i0Var2, 432, 1008);
                    i0Var2.j0(905223093);
                    i0Var2.s(false);
                    i0Var2.s(true);
                    int size = arrayList.size();
                    i0Var2.j0(-647845146);
                    int i3 = 0;
                    for (Object obj5 : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.composer.feature.referral.data.m mVar3 = (in.swiggy.android.composer.feature.referral.data.m) obj5;
                        q qVarE2 = n2.e(nVar, 1.0f);
                        i0Var2.j0(1043118094);
                        z2 z2Var = e0.f44707a;
                        d0 d0Var = (d0) i0Var2.k(z2Var);
                        i0Var2.s(false);
                        d0Var.getClass();
                        int i5 = size - 1;
                        if (i3 == i5) {
                            i0Var2.j0(-1759938358);
                            i0Var2.j0(1043118094);
                            h.u(i0Var2, false, (d0) i0Var2.k(z2Var), false);
                            f2 = 24.0f;
                        } else {
                            i0Var2.j0(-1759937945);
                            i0Var2.s(false);
                            f2 = b.DEFAULT_ASPECT_RATIO;
                        }
                        in.swiggy.android.composer.feature.referral.ui.e.e(k.o(qVarE2, 16.0f, b.DEFAULT_ASPECT_RATIO, this.b, f2, 2), mVar3, i3 != i5, i0Var2, 0);
                        i3 = i4;
                    }
                    i0Var2.s(false);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.b.e((Function0) obj3, f3, (Haptic) obj4, (m) obj, j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.b((String) obj3, (String) obj4, f3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dinersone.restaurant.compose.a.b((RatingAssetBracket) obj3, (q) obj4, f3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                b0.b((in.swiggy.android.widget.presearchquery.compose.m) obj3, f3, (q) obj4, (m) obj, j.t(49));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.primary.filters.compose.l.g((e) obj4, (Function0) obj3, f3, (m) obj, j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(w wVar, Function0 function0, float f2) {
        this.f28416a = 5;
        this.f28418d = wVar;
        this.f28417c = function0;
        this.b = f2;
    }

    public /* synthetic */ a(float f2, Function0 function0, y2 y2Var) {
        this.f28416a = 0;
        this.b = f2;
        this.f28417c = function0;
        this.f28418d = y2Var;
    }

    public /* synthetic */ a(Object obj, float f2, Object obj2, int i2, int i3) {
        this.f28416a = i3;
        this.f28417c = obj;
        this.b = f2;
        this.f28418d = obj2;
    }

    public /* synthetic */ a(Object obj, float f2, Function0 function0, int i2, int i3) {
        this.f28416a = i3;
        this.f28418d = obj;
        this.b = f2;
        this.f28417c = function0;
    }

    public /* synthetic */ a(Object obj, Object obj2, float f2, int i2, int i3) {
        this.f28416a = i3;
        this.f28417c = obj;
        this.f28418d = obj2;
        this.b = f2;
    }
}
