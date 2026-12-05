package in.swiggy.android.dagger;

import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class k7 implements in.swiggy.android.widget.list.paging.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.b f39841a;
    public final /* synthetic */ in.swiggy.android.compose.screen.host.k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.screen.host.v f39842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.screen.host.i3 f39843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.clusterwidget.usecase.a f39844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f39845f;

    public k7(in.swiggy.android.clusterwidget.usecase.a aVar, in.swiggy.android.compose.screen.host.v vVar, in.swiggy.android.compose.screen.host.k0 k0Var, in.swiggy.android.compose.screen.host.i3 i3Var, od odVar, in.swiggy.koordinates.compass.core.b bVar) {
        this.f39841a = bVar;
        this.b = k0Var;
        this.f39842c = vVar;
        this.f39843d = i3Var;
        this.f39844e = aVar;
        this.f39845f = odVar;
    }

    @Override // in.swiggy.android.widget.list.paging.q
    public final Object a(in.swiggy.android.widget.list.paging.a0 a0Var, kotlin.coroutines.d dVar) {
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f39841a).f85010f.getValue()).f84864a;
        in.swiggy.android.compose.screen.host.j0 j0Var = this.b.f35144e;
        in.swiggy.android.compose.screen.host.u uVar = this.f39842c.f35759d;
        boolean z = a0Var == null;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        in.swiggy.android.compose.screen.host.i3 i3Var = this.f39843d;
        String str = i3Var.B;
        String str2 = i3Var.f35034d;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        String str4 = i3Var.f35035e;
        boolean z2 = i3Var.f35037g;
        boolean z3 = i3Var.f35039i;
        boolean z4 = i3Var.f35040j;
        String str5 = i3Var.y;
        String str6 = i3Var.f35041k;
        String str7 = i3Var.z;
        String str8 = a0Var != null ? a0Var.f74639a : null;
        Map map = a0Var != null ? a0Var.b : null;
        String str9 = i3Var.o;
        FlowContext flowContext = i3Var.F;
        Map map2 = i3Var.A;
        Map map3 = j0Var.f35083a;
        boolean z5 = j0Var.b;
        String str10 = uVar.f35665a;
        Map map4 = uVar.b;
        Map map5 = uVar.f35666c;
        String str11 = uVar.f35667d;
        if (str11 == null) {
            str11 = j0Var.f35084c;
        }
        String str12 = str11;
        boolean z6 = j0Var.f35085d || uVar.f35668e;
        in.swiggy.android.clusterwidget.usecase.a aVar = this.f39844e;
        return this.f39845f.a(d2, d3, str, str3, str4, z2, z3, z4, str5, str6, str8, map, str7, flowContext, map2, map3, z5, str10, map4, map5, str12, z6, aVar.b(z), aVar.c(z), str9, (ContinuationImpl) dVar);
    }
}
