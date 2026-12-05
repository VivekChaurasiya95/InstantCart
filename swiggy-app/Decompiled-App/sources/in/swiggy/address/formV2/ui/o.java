package in.swiggy.address.formV2.ui;

import android.view.View;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28285a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28286c;

    public /* synthetic */ o(int i2, View view, Object obj) {
        this.f28285a = i2;
        this.b = view;
        this.f28286c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Icon iconG;
        int i2 = this.f28285a;
        Object obj = this.f28286c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                ((Function0) obj).invoke();
                return Unit.f87273a;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                ((Function0) obj).invoke();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                ((Function0) obj).invoke();
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                in.swiggy.address.formV2.statemanagers.o oVar = ((in.swiggy.address.formV2.actionHandler.b) obj).f27832a.f27865f;
                in.swiggy.address.formV2.analytics.b bVar = oVar.p;
                in.swiggy.address.formV2.statemanagers.p pVar = oVar.f28058c;
                in.swiggy.android.swiggylocation.base.a aVar = oVar.f28060e;
                int i3 = in.swiggy.address.formV2.statemanagers.n.f28056a[((AddressTag) oVar.b.f28015f.f87960a.getValue()).ordinal()];
                if (i3 == 1) {
                    iconG = ((in.swiggy.address.utils.c) aVar).g(AddressIconSize.size16, false);
                } else if (i3 == 2) {
                    iconG = ((in.swiggy.address.utils.c) aVar).j(AddressIconSize.size16, false);
                } else {
                    if (i3 != 3) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    iconG = ((in.swiggy.address.utils.c) aVar).h(AddressIconSize.size16, false);
                }
                in.swiggy.address.formV2.statemanagers.l lVar = new in.swiggy.address.formV2.statemanagers.l(iconG, ((in.swiggy.address.formV2.statemanagers.common.a) pVar.f28069a.f87960a.getValue()).f27961a, oVar.P3(), oVar.Q3(), kotlinx.coroutines.flow.i.d(oVar.v));
                String str = ((in.swiggy.address.formV2.statemanagers.common.a) pVar.f28069a.f87960a.getValue()).f27961a;
                String strP3 = oVar.P3();
                String strQ3 = oVar.Q3();
                boolean zIsEditMode = ((AddressFormConfig) oVar.f28061f.getValue()).isEditMode();
                bVar.getClass();
                str.getClass();
                List listSplit$default = StringsKt__StringsKt.split$default(strQ3, new String[]{","}, false, 0, 6, null);
                String str2 = (String) (listSplit$default.size() > 0 ? listSplit$default.get(0) : "-");
                Object obj2 = 1 < listSplit$default.size() ? listSplit$default.get(1) : "-";
                com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
                in.swiggy.android.feature.logout.a.S(fVar, EntityTileTextContainer.TITLE, str);
                in.swiggy.android.feature.logout.a.S(fVar, "add_line", strP3);
                in.swiggy.android.feature.logout.a.S(fVar, "receiver_name", str2);
                in.swiggy.android.feature.logout.a.S(fVar, "receiver_ph", (String) obj2);
                String string = fVar.b().toString();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                in.swiggy.address.formV2.analytics.b.j(bVar, "impression-confirm-address-dialog", string, new kotlinx.serialization.json.z(linkedHashMap).toString(), 8);
                in.swiggy.address.formV2.statemanagers.i iVar = oVar.f28057a;
                in.swiggy.address.formV2.statemanagers.c cVar = oVar.f28059d;
                iVar.getClass();
                cVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-save-address", null, null, 14);
                q0 q0Var = oVar.w;
                q0Var.getClass();
                q0Var.l(null, lVar);
                return Unit.f87273a;
        }
    }
}
