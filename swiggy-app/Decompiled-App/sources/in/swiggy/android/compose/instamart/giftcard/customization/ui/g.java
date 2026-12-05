package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import android.content.Context;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import in.swiggy.android.compose.screen.host.ActionButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33274a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f33275c;

    public /* synthetic */ g(y2 y2Var, Function0 function0) {
        this.f33274a = 1;
        this.b = y2Var;
        this.f33275c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        int i2 = this.f33274a;
        Function0 function0 = this.f33275c;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (((in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e) y2Var.getValue()) instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) {
                        i0Var.j0(597039161);
                        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e eVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e) y2Var.getValue();
                        eVar.getClass();
                        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) eVar;
                        p pVarA = o.a(i0Var);
                        ActionButton actionButtonT = in.swiggy.android.widget.multisizemxn.item.n.t(bVar);
                        String strA = null;
                        if (actionButtonT != null && (str = actionButtonT.f33852c) != null && !StringsKt.T(str)) {
                            strA = str;
                        }
                        if (strA == null) {
                            i0Var.j0(1404740301);
                            strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_save);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1404738255);
                            i0Var.s(false);
                        }
                        String str2 = strA;
                        boolean zQ = in.swiggy.android.widget.multisizemxn.item.n.q(bVar);
                        boolean z = bVar.q;
                        pVarA.getClass();
                        n.a(str2, zQ, z, this.f33275c, androidx.compose.ui.graphics.i0.h(androidx.compose.ui.n.b, new a(pVarA, 1)), i0Var, 0);
                    } else {
                        i0Var.j0(555689098);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.composer.feature.deliveryInstructions.ui.a.d(y2Var, function0, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, this.f33275c, false, com.facebook.appevents.c.E((Context) i0Var3.k(AndroidCompositionLocals_androidKt.b)), androidx.compose.runtime.internal.g.d(-1190226156, new in.swiggy.address.formV2.ui.buildingPhoto.e(y2Var, 3), i0Var3), i0Var3, 100690944, 71);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.a(y2Var, function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Function0 function1 = this.f33275c;
                    boolean zG = i0Var4.g(function1);
                    Object objU = i0Var4.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.grouporder.b(function1, 0);
                        i0Var4.t0(objU);
                    }
                    coil3.svg.internal.a.a(false, (Function0) objU, i0Var4, 0, 1);
                    in.swiggy.grouporder.states.m mVar5 = (in.swiggy.grouporder.states.m) y2Var.getValue();
                    if (mVar5 instanceof in.swiggy.grouporder.states.c) {
                        i0Var4.j0(-951353007);
                        in.swiggy.grouporder.states.c cVar = (in.swiggy.grouporder.states.c) mVar5;
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.a(cVar.b, cVar.f84550a, i0Var4, 0);
                        i0Var4.s(false);
                    } else {
                        i0Var4.j0(-951122305);
                        in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, function1, false, com.facebook.appevents.c.E((Context) i0Var4.k(AndroidCompositionLocals_androidKt.b)), androidx.compose.runtime.internal.g.d(-197663110, new in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a(5, mVar5, function1), i0Var4), i0Var4, 100666368, 87);
                        i0Var4.s(false);
                    }
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.b(y2Var, function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(y2 y2Var, Function0 function0, int i2, int i3) {
        this.f33274a = i3;
        this.b = y2Var;
        this.f33275c = function0;
    }

    public /* synthetic */ g(Function0 function0, y2 y2Var) {
        this.f33274a = 0;
        this.f33275c = function0;
        this.b = y2Var;
    }

    public /* synthetic */ g(Function0 function0, y2 y2Var, int i2) {
        this.f33274a = i2;
        this.f33275c = function0;
        this.b = y2Var;
    }
}
