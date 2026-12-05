package in.swiggy.android.commonapp.search.compose.result;

import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.io.Serializable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31575a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f31578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f31579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f31580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f31581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f31582i;

    public /* synthetic */ k(Object obj, Object obj2, Serializable serializable, Object obj3, int i2, Object obj4, Object obj5, Object obj6, int i3) {
        this.f31575a = i3;
        this.f31576c = obj;
        this.f31577d = obj2;
        this.f31578e = serializable;
        this.f31579f = obj3;
        this.b = i2;
        this.f31580g = obj4;
        this.f31581h = obj5;
        this.f31582i = obj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dagger.b bVar;
        int i2 = this.f31575a;
        Object obj = this.f31582i;
        Object obj2 = this.f31581h;
        Object obj3 = this.f31580g;
        Object obj4 = this.f31579f;
        Serializable serializable = this.f31578e;
        Object obj5 = this.f31577d;
        Object obj6 = this.f31576c;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj6;
                ICartService iCartService = (ICartService) obj5;
                MenuItem menuItem = (MenuItem) serializable;
                v vVar = (v) obj4;
                in.swiggy.android.widget.dish.compose.kit.n0 n0Var = (in.swiggy.android.widget.dish.compose.kit.n0) obj3;
                o oVar = (o) obj2;
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj;
                if (aVar == null) {
                    return Unit.f87273a;
                }
                int iC0 = iCartService.getCart().c0(menuItem);
                if (((Boolean) vVar.invoke()).booleanValue() && iC0 > this.b) {
                    Function0 function0 = n0Var.f70931d;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    if (((Boolean) vVar.invoke()).booleanValue()) {
                        oVar.Q0(((in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) aVar2.f73384d).h(aVar));
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.instamart_widgets.featuredproducts.h hVar = (in.swiggy.android.instamart_widgets.featuredproducts.h) obj6;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar3 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) obj5;
                String str = (String) serializable;
                String str2 = (String) obj4;
                int i3 = this.b;
                Map map = (Map) obj3;
                Function0 function1 = (Function0) obj2;
                in.swiggy.address.v5.ui.common.b bVar2 = (in.swiggy.address.v5.ui.common.b) obj;
                DynamicCreativeConfig dynamicCreativeConfig = hVar.W;
                if (dynamicCreativeConfig == null || (bVar = hVar.C) == null) {
                    return null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = aVar3.b.b;
                int iQ = com.google.android.play.core.appupdate.b.Q(142.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                int iQ2 = hVar.n() ? 0 : com.google.android.play.core.appupdate.b.Q(4.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                int i4 = hVar.H.b;
                Integer numValueOf = Integer.valueOf(i4);
                if (i4 <= 0) {
                    numValueOf = null;
                }
                int iIntValue = (numValueOf != null ? numValueOf.intValue() : com.google.android.play.core.appupdate.b.Q(250.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a)) - iQ2;
                int i5 = iIntValue < 1 ? 1 : iIntValue;
                in.swiggy.android.analytics.interfaces.a aVar4 = hVar.q;
                if (aVar4 == null) {
                    return null;
                }
                try {
                    in.swiggy.android.dynamicwidget.common.theme.b bVar3 = hVar.V;
                    com.google.android.exoplayer2.util.r rVar = bVar3.f47581a;
                    SystemTheme systemTheme = bVar3.b;
                    if (aVar4 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.mxn.feature.dynamicwidget.e eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig, iQ, i5, str, str2, aVar4, new in.swiggy.address.formV2.ui.buildingPhoto.e(bVar2, 8), "", i3, 0, false, null, null, BusinessLine.Instamart, 1, 1, map, null, function1, null, null, null, null, rVar, systemTheme, 63192064);
                    bVar.injectMembers(eVar);
                    eVar.init();
                    hVar.c0.d(eVar);
                    return eVar;
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.i("FPDwVideo", "DW build failed", th);
                    return null;
                }
        }
    }
}
