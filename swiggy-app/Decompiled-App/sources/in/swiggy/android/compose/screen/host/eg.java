package in.swiggy.android.compose.screen.host;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class eg implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34885a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eg(Object obj, int i2) {
        this.f34885a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f34885a;
        int i3 = 3;
        String str = "";
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ig igVar = (ig) obj2;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                if (igVar.f35073e.a(toolTipTargetData, new MenuTooltipCoordinator$showIfAnchorIsCurrentlyVisible$1$1(0, igVar, ig.class, "onTooltipDismissed", "onTooltipDismissed()V", 0))) {
                    igVar.f35081m = true;
                }
                return Unit.f87273a;
            case 1:
                s2 s2Var = (s2) obj2;
                obj.getClass();
                r2.g(obj, s2Var.f35551d, s2Var.f35552e);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar.getClass();
                ((in.swiggy.android.widget.compose.kit.h0) obj2).t.invoke(bVar);
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, ((f5) obj2).f34898d);
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                return Unit.f87273a;
            case 4:
                x5 x5Var = (x5) obj2;
                x5 x5Var2 = (x5) obj;
                x5Var2.getClass();
                return Boolean.valueOf(x5Var2 == x5Var);
            case 5:
                z5 z5Var = (z5) obj2;
                if (((Boolean) obj).booleanValue()) {
                    kotlinx.coroutines.flow.q0 q0Var = z5Var.f35964d;
                    q0Var.l(null, in.swiggy.matchhours.ui.compose.i.a((in.swiggy.matchhours.ui.compose.i) q0Var.getValue(), true, false, 61));
                } else {
                    z5Var.b();
                }
                return Unit.f87273a;
            case 6:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) ((com.google.android.gms.maps.l) obj2).f21195d;
                iFeatureFlags.getClass();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value = iFeatureFlags.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        if (value != null) {
                            str = value;
                        }
                        aVar.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar.b(str, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                    break;
                }
                in.swiggy.matchhours.utils.f fVar = in.swiggy.android.discovery.viewmodels.l.b;
                return Boolean.valueOf(fVar != null ? fVar.f85314g : false);
            case 7:
                ((Boolean) obj).getClass();
                z5 z5Var2 = (z5) ((Ref$ObjectRef) obj2).f87429a;
                if (z5Var2 != null) {
                    z5Var2.b();
                }
                return Unit.f87273a;
            case 8:
                l6 l6Var = (l6) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                l6Var.f35199j.f34619a.a(new x1(l6Var.f35191a.E));
                return new j(1);
            case 9:
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar2.getClass();
                ((z7) obj2).i(aVar2, true);
                return Unit.f87273a;
            case 10:
                n nVar = (n) obj2;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar3 = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar3.getClass();
                aVar3.L(nVar.f35296f);
                aVar3.V(nVar.f35297g);
                return Unit.f87273a;
            case 11:
                return Boolean.valueOf(b8.i((in.swiggy.android.repositories.cart.interfaces.cart.a) obj2) > ((Double) obj).doubleValue());
            case 12:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.y.o(b0Var2, ((q9) obj2).f35465c + "%");
                androidx.compose.ui.semantics.y.k(b0Var2, 0);
                return Unit.f87273a;
            case 13:
                final androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj2;
                Context context = (Context) obj;
                context.getClass();
                final FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.post(new Runnable() { // from class: in.swiggy.android.compose.screen.host.a9
                    @Override // java.lang.Runnable
                    public final void run() {
                        int iS = dVar.S(48.0f);
                        FrameLayout frameLayout2 = frameLayout;
                        int width = frameLayout2.getWidth() / 2;
                        int height = frameLayout2.getHeight() - iS;
                        if (height < 0) {
                            height = 0;
                        }
                        com.google.android.exoplayer2.text.pgs.c.n(frameLayout2, width, height).y();
                    }
                });
                return frameLayout;
            case 14:
                pb pbVar = (pb) obj2;
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) obj;
                in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) h0Var.f69889a.getValue();
                boolean z = c2Var instanceof in.swiggy.android.widget.dish.compose.kit.b0;
                kotlinx.coroutines.flow.n0 n0Var = kotlinx.coroutines.flow.l0.f88055a;
                if (z) {
                    LinkedHashMap linkedHashMap = pbVar.V1;
                    Object objL = linkedHashMap.get(h0Var);
                    if (objL == null) {
                        objL = s0.L(h0Var, ViewModelKt.getViewModelScope(pbVar), n0Var);
                        linkedHashMap.put(h0Var, objL);
                    }
                    return (in.swiggy.android.widget.compose.kit.h0) objL;
                }
                if (!(c2Var instanceof in.swiggy.android.widget.grid.compose.i1)) {
                    return h0Var;
                }
                LinkedHashMap linkedHashMap2 = pbVar.W1;
                Object obj3 = linkedHashMap2.get(h0Var);
                if (obj3 == null) {
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(pbVar);
                    viewModelScope.getClass();
                    kotlinx.coroutines.flow.p0 p0Var = h0Var.f69889a;
                    in.swiggy.android.widget.compose.kit.h0 h0Var2 = new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.u(new h1(p0Var, i3), viewModelScope, n0Var, s0.N((in.swiggy.android.widget.compose.kit.c2) p0Var.getValue())), h0Var.t, h0Var.u, null, h0Var.f69890c, h0Var.f69891d, h0Var.f69892e, h0Var.f69893f, null, h0Var.f69895h, h0Var.f69896i, h0Var.f69897j, h0Var.v, null, null, null, 57608);
                    linkedHashMap2.put(h0Var, h0Var2);
                    obj3 = h0Var2;
                }
                return (in.swiggy.android.widget.compose.kit.h0) obj3;
            case 15:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new i6((Function0) obj2, 3);
            case 16:
                androidx.compose.ui.node.h0 h0Var3 = (androidx.compose.ui.node.h0) obj;
                h0Var3.getClass();
                h0Var3.a();
                androidx.compose.ui.graphics.drawscope.d.A(h0Var3, (androidx.compose.ui.graphics.m0) obj2, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                return Unit.f87273a;
            case 17:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) ((ud) obj2).f35725e;
                iFeatureFlags2.getClass();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value2 = iFeatureFlags2.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar4 = kotlinx.serialization.json.b.f88604d;
                        if (value2 != null) {
                            str = value2;
                        }
                        aVar4.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar4.b(str, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused2) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                    break;
                }
                in.swiggy.matchhours.utils.f fVar2 = in.swiggy.android.discovery.viewmodels.l.b;
                return Boolean.valueOf(fVar2 != null ? fVar2.b : false);
            case 18:
                ((Boolean) obj).getClass();
                ((aa) obj2).b();
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.compose.kit.h0 h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj;
                h0Var4.getClass();
                return s0.L(h0Var4, (kotlinx.coroutines.d0) obj2, new kotlinx.coroutines.flow.o0(0L, Long.MAX_VALUE));
        }
    }
}
