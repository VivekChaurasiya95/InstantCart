package in.swiggy.android.accounts.components.ui.activeOrder;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import com.facebook.appevents.codeless.i;
import com.facebook.appevents.internal.e;
import in.swiggy.android.accounts.components.data.activeOrder.b;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.apputils.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.instamart.print.composable.v;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.discovery.facets.compose.q;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.s;
import in.swiggy.dls.componentkit.orderitemcard.models.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29426a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29427c;

    public /* synthetic */ a(boolean z, h hVar) {
        this.f29426a = 8;
        this.b = z;
        this.f29427c = hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29426a;
        int i3 = 1;
        Object obj3 = this.f29427c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.label.di.a.a((b) obj3, z, (m) obj, j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                k.a.m((in.swiggy.android.accounts.components.data.pastOrder.b) obj3, z, (m) obj, j.t(1));
                return Unit.f87273a;
            case 2:
                AddressActivityV5 addressActivityV5 = (AddressActivityV5) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = AddressActivityV5.y;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    BusinessLine businessLine = addressActivityV5.x;
                    in.swiggy.android.commons.utils.a aVar = addressActivityV5.n;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    ThemeType themeTypeJ = c.j(businessLine, ((d) aVar).a(), z);
                    BusinessLine businessLine2 = addressActivityV5.x;
                    in.swiggy.android.commons.utils.a aVar2 = addressActivityV5.n;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    e.e(c.g(businessLine2, ((d) aVar2).a(), themeTypeJ, z), g.d(1685846644, new in.swiggy.android.activities.b(i3, addressActivityV5, themeTypeJ), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rig.h.j((v) obj3, z, (m) obj, j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                kc.e(z, (f) obj3, (m) obj, j.t(49));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.f((in.swiggy.android.dls.compose.filterchip.model.d) obj3, z, (m) obj, j.t(7));
                return Unit.f87273a;
            case 6:
                in.swiggy.android.widget.discovery.facets.compose.kit.e eVar = (in.swiggy.android.widget.discovery.facets.compose.kit.e) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q.d(eVar, z, false, i0Var2, 384);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.i((s) obj3, z, (m) obj, j.t(1));
                return Unit.f87273a;
            default:
                h hVar = (h) obj3;
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    if (z) {
                        i0Var3.j0(-290625911);
                    } else {
                        i0Var3.j0(-289267987);
                        String str = hVar.f81378d;
                        if (str == null) {
                            str = "";
                        }
                        i.e(str, hVar.f81379e, null, hVar.f81380f, i0Var3, 0, 4);
                    }
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(Object obj, boolean z, int i2) {
        this.f29426a = i2;
        this.f29427c = obj;
        this.b = z;
    }

    public /* synthetic */ a(boolean z, f fVar, int i2) {
        this.f29426a = 4;
        this.b = z;
        this.f29427c = fVar;
    }

    public /* synthetic */ a(int i2, boolean z, Object obj, int i3) {
        this.f29426a = i3;
        this.f29427c = obj;
        this.b = z;
    }
}
