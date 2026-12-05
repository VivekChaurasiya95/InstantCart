package in.swiggy.android.accounts.components.ui.header;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Toast;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.t1;
import androidx.navigation.p0;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.accounts.components.data.header.v;
import in.swiggy.android.accounts.components.data.header.w;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.compose.mrocart.x;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.compose.screen.host.h4;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.dls.componentkit.basecrouton.models.e0;
import in.swiggy.dls.componentkit.basecrouton.models.g0;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.s0;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29474a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29475c;

    public /* synthetic */ s(Drawable drawable, in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        this.f29474a = 22;
        this.f29475c = drawable;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29474a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 1;
        Object obj3 = this.b;
        Object obj4 = this.f29475c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                t.m((in.swiggy.android.accounts.components.data.header.t) obj4, (Haptic) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                g.m((v) obj4, (Haptic) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                t.n((w) obj4, (Haptic) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.screen.v.d((Function0) obj4, (IconColor) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            case 4:
                ((in.swiggy.android.accounts.servicelines.i) obj4).q.invoke((Order) obj3, (EdmRatingType) obj, (Integer) obj2);
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.menupage.fragment.g.a((LatLng) obj4, (CameraPosition) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.atlas.g.c((com.google.maps.android.compose.c) obj4, (in.swiggy.android.atlas.map.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.atlas.g.b((LatLng) obj4, (LatLng) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 8:
                in.swiggy.android.swiggylynx.plugin.dash.a aVar = (in.swiggy.android.swiggylynx.plugin.dash.a) obj4;
                in.swiggy.android.swiggylynx.plugin.dash.a aVar2 = (in.swiggy.android.swiggylynx.plugin.dash.a) obj3;
                Bundle bundle = (Bundle) obj2;
                ((String) obj).getClass();
                bundle.getClass();
                if (Intrinsics.e(bundle.getString("download_result"), "successs")) {
                    aVar.invoke();
                } else {
                    aVar2.invoke();
                }
                break;
            case 9:
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                Function2 function2 = (Function2) obj;
                Function0 function0 = (Function0) obj2;
                function2.getClass();
                function0.getClass();
                if (((Boolean) function0.invoke()).booleanValue()) {
                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) CollectionsKt.U(arrayList);
                    kVar.getClass();
                    function2.invoke(androidx.camera.core.imagecapture.k.L(dVar), Boolean.TRUE);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.commonapp.search.compose.suggestion.o.a((in.swiggy.android.widget.label.compose.f) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.c((g0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.b((e0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.h((in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) obj4, (in.swiggy.android.compose.instamart.giftcard.customization.ui.p) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 14:
                in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h hVar = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h) obj4;
                in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = i0Var.i(eVar);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.android.compose.instamart.giftcard.orders.a(eVar, 0);
                        i0Var.t0(objU);
                    }
                    Function0 function1 = (Function0) objU;
                    boolean zI2 = i0Var.i(hVar) | i0Var.i(eVar);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new p0(21, hVar, eVar);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.compose.instamart.giftcard.orders.ui.k.a(hVar, function1, (Function1) objU2, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.instamart.giftcard.orders.b) obj4).a((GiftCardOrdersRoute) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 16:
                g2 g2Var = (g2) obj4;
                GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ((in.swiggy.android.compose.instamart.giftcard.orders.b) g2Var.f34949a).a(giftCardOrdersRoute, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 17:
                Context context = (Context) obj4;
                h1 h1Var = (h1) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                if (!StringsKt.T(str2)) {
                    Object systemService = context.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText(StringsKt.T(str) ? "gift_card" : str, str2));
                    }
                }
                h1Var.setValue(str);
                String string = !StringsKt.T(str) ? context.getString(in.swiggy.android.compose.instamart.giftcard.orders.d.gift_card_orders_copied_with_key, str) : context.getString(in.swiggy.android.compose.instamart.giftcard.orders.d.gift_card_orders_copied);
                string.getClass();
                Toast.makeText(context, string, 0).show();
                break;
            case 18:
                y yVar = (y) obj4;
                in.swiggy.android.compose.instamart.print.b bVar = (in.swiggy.android.compose.instamart.print.b) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    List list = bVar.f33491a.f33961c;
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    in.swiggy.android.compose.instamart.print.composable.t.b(yVar, list, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = (in.swiggy.android.compose.instamart.print.viewmodel.k) obj4;
                y yVar2 = (y) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.compose.instamart.print.composable.q.h(kVar2, yVar2, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.d((in.swiggy.android.compose.instamart.print.composable.common.h) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.common.l.d((in.swiggy.android.compose.instamart.print.viewmodel.p) obj4, (y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 22:
                Drawable drawable = (Drawable) obj4;
                in.swiggy.dls.componentkit.basecrouton.models.i iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) obj3;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
                    boolean zI3 = i0Var5.i(drawable);
                    Object objU3 = i0Var5.U();
                    Object obj5 = objU3;
                    if (zI3 || objU3 == w0Var) {
                        androidx.compose.foundation.text.contextmenu.internal.v vVar = new androidx.compose.foundation.text.contextmenu.internal.v(drawable, i3);
                        i0Var5.t0(vVar);
                        obj5 = vVar;
                    }
                    androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarE, (Function1) obj5);
                    i0Var5.j0(1043118094);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var5, false, (d0) i0Var5.k(z2Var), 1043118094, z2Var);
                    i0Var5.s(false);
                    d0Var.getClass();
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var5.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function3);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var5, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var5, qVarD, androidx.compose.ui.node.f.f7794d);
                    s0 s0Var = iVar.f80036a;
                    r0 r0Var = s0Var instanceof r0 ? (r0) s0Var : null;
                    String str3 = r0Var != null ? r0Var.f80139a.f80107a : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    in.swiggy.android.compose.cartcrouton.c.j(iVar, str3, null, i0Var5, 0, 4);
                    i0Var5.s(true);
                } else {
                    i0Var5.c0();
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.mrocart.c.a((x) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            case 24:
                z zVar = (z) obj4;
                h1 h1Var2 = (h1) obj3;
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    i0Var6.j0(1043118094);
                    d0 d0Var2 = (d0) i0Var6.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var6.s(false);
                    d0Var2.getClass();
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), 36.0f), androidx.compose.foundation.shape.g.f4514a), androidx.compose.ui.graphics.i0.c(2567046668L), androidx.compose.ui.graphics.i0.b);
                    boolean zI4 = i0Var6.i(zVar);
                    Object objU4 = i0Var6.U();
                    if (zI4 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.compose.mrocart.o(zVar, h1Var2, 0);
                        i0Var6.t0(objU4);
                    }
                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.j.a(qVarD2, t1.a(), new androidx.compose.foundation.e0(3, (Function0) objU4));
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode2 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var6.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var6, qVarA2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function4 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function4);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var6, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var6, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var6, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var6, qVarD3, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.accounts.utils.b.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                        in.swiggy.android.accounts.utils.b.b = bVar2;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, null, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, false, i0Var6, 3120, 20);
                    i0Var6.s(true);
                } else {
                    i0Var6.c0();
                }
                break;
            case 25:
                ((Integer) obj2).getClass();
                k.a.e((in.swiggy.android.viewmodelfactoryutils.f) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.i((h4) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                _COROUTINE.a.a((in.swiggy.android.compose.screen.host.composable.model.a) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.o((in.swiggy.android.compose.screen.host.model.b) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj4;
                SearchRoute searchRoute = (SearchRoute) obj3;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var7 = (i0) mVar7;
                if (i0Var7.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    fVar.invoke(searchRoute, i0Var7, 8);
                } else {
                    i0Var7.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ s(int i2, Object obj, Object obj2) {
        this.f29474a = i2;
        this.f29475c = obj;
        this.b = obj2;
    }

    public /* synthetic */ s(Object obj, Object obj2, int i2, int i3) {
        this.f29474a = i3;
        this.f29475c = obj;
        this.b = obj2;
    }
}
