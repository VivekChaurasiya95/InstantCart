package in.swiggy.android.compose.search.screen;

import android.content.res.Resources;
import androidx.compose.foundation.layout.n1;
import androidx.compose.runtime.i0;
import in.swiggy.android.compose.screen.host.sf;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37283a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37285d;

    public /* synthetic */ a0(boolean z, Resources resources, int i2) {
        this.f37283a = 1;
        this.b = z;
        this.f37285d = resources;
        this.f37284c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        int i2 = this.f37283a;
        int i3 = this.f37284c;
        boolean z = this.b;
        Object obj3 = this.f37285d;
        switch (i2) {
            case 0:
                ((Integer) obj2).intValue();
                a.h((e1) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            case 1:
                Resources resources = (Resources) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.shopping_list_loader, i0Var, 0), "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
                    i0Var.j0(1043118094);
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar, 24.0f));
                    if (z) {
                        i0Var.j0(-1473473264);
                        String string = resources.getString(in.swiggy.android.composer.d.shopping_list_image_read_loader_text);
                        string.getClass();
                        com.facebook.internal.x.f(string, TextStyle.BODY2_MEDIUM, TextColor.COLOR_PRIMARY, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 984);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1473148508);
                        com.facebook.internal.x.c(null, coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(-769604725, new sf(i3, 1), i0Var), i0Var), null, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, null, false, i0Var, 0, 2013);
                        i0Var.s(false);
                    }
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.c.a((in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.label.di.a.h((in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            case 4:
                in.swiggy.android.menu.componentviewmodel.pop.b bVar = (in.swiggy.android.menu.componentviewmodel.pop.b) obj3;
                MenuOfferNudge menuOfferNudge = (MenuOfferNudge) obj;
                MenuOfferNudge menuOfferNudge2 = (MenuOfferNudge) obj2;
                menuOfferNudge.getClass();
                menuOfferNudge2.getClass();
                if (menuOfferNudge == menuOfferNudge2 || i3 >= menuOfferNudge2.getMaxItemCount() || i3 < menuOfferNudge.getMaxItemCount() || menuOfferNudge.getLottieShown()) {
                    bVar.G4(menuOfferNudge2, z);
                } else {
                    bVar.G4(menuOfferNudge, z);
                    bVar.D = null;
                }
                break;
            case 5:
                ((Integer) obj2).intValue();
                coil3.network.g.d((in.swiggy.grouporder.states.b) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            case 6:
                ((Integer) obj2).intValue();
                coil3.svg.internal.a.b((in.swiggy.grouporder.states.d) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            case 7:
                ((Integer) obj2).intValue();
                in.swiggy.android.widgetlist.menufooter.di.a.c((in.swiggy.grouporder.states.g) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            case 8:
                ((Integer) obj2).intValue();
                org.slf4j.helpers.g.e((in.swiggy.grouporder.states.f) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
            default:
                ((Integer) obj2).intValue();
                com.facebook.appevents.codeless.i.c((in.swiggy.grouporder.states.o) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1 | i3));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a0(int i2, boolean z, Object obj, int i3) {
        this.f37283a = i3;
        this.f37285d = obj;
        this.b = z;
        this.f37284c = i2;
    }
}
