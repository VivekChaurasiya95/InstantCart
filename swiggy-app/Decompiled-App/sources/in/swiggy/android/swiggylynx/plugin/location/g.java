package in.swiggy.android.swiggylynx.plugin.location;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.swiggylynx.plugin.location.selectedlocation.SelectedLocationPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class g implements b {

    @NotNull
    public static final f Companion = new f();
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FragmentActivity f65393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f65395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.reverseGeocode.a f65396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f65397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SwiggyLynxWebView f65398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f65399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f65400j;

    public g(in.swiggy.android.repositories.interfaces.a aVar, FragmentActivity fragmentActivity, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.navigation.a aVar2, in.swiggy.android.swiggylocation.reverseGeocode.a aVar3, in.swiggy.android.swiggylocation.base.a aVar4) {
        fragmentActivity.getClass();
        aVar3.getClass();
        this.b = aVar;
        this.f65393c = fragmentActivity;
        this.f65394d = bVar;
        this.f65395e = aVar2;
        this.f65396f = aVar3;
        this.f65397g = aVar4;
    }

    public final void D(com.swiggy.lynx.webinterface.a aVar, String str, in.swiggy.android.swiggylocation.helpers.a aVar2) {
        String str2;
        String str3;
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) this.f65394d).f85010f;
        j jVar = (j) q0Var.getValue();
        in.swiggy.koordinates.core.e eVar = ((j) q0Var.getValue()).f84864a;
        q qVar = jVar.b;
        Object obj = null;
        l lVar = qVar instanceof l ? (l) qVar : null;
        String str4 = lVar != null ? lVar.f84868a : null;
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) this.b).p();
        listP.getClass();
        for (Object obj2 : listP) {
            if (Intrinsics.e(((Address) obj2).getId(), str4)) {
                obj = obj2;
                break;
            }
        }
        Address address = (Address) obj;
        com.swiggy.lynx.webinterface.f.b(aVar, str, null, new SelectedLocationPayload(eVar.f85061a, eVar.b, str4 == null ? "" : str4, (aVar2 == null || (str3 = aVar2.f64732a) == null) ? "" : str3, (aVar2 == null || (str2 = aVar2.f64733c) == null) ? "" : str2, address != null ? address.t() : "Other"), SelectedLocationPayload.INSTANCE.serializer(), 6);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 145) {
            SwiggyLynxWebView swiggyLynxWebView = this.f65398h;
            String str = this.f65399i;
            if (swiggyLynxWebView != null && str != null) {
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) this.b).p();
                listP.getClass();
                D(swiggyLynxWebView, str, in.swiggy.android.utils.toolargetool.d.m(this.f65394d, listP, this.f65397g));
            }
        }
        this.f65399i = null;
        this.f65398h = null;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.location.b
    public void y(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.f65399i = str;
        this.f65398h = swiggyLynxWebView;
        if (this.f65395e != null) {
            FragmentActivity fragmentActivity = this.f65393c;
            fragmentActivity.getClass();
            in.swiggy.android.utils.c.r(fragmentActivity, null, 145, null, 506);
        }
    }
}
