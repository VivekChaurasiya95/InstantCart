package androidx.compose.foundation.gestures;

import android.graphics.Color;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.i3;
import androidx.compose.material.j4;
import androidx.compose.material.q3;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.compose.RememberLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecorator;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.MessageTypeAdapter;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3472a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(Object obj, int i2) {
        this.f3472a = i2;
        this.b = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        Function2 function2;
        androidx.compose.foundation.layout.d dVar;
        Function1 function1;
        Function0 function0;
        in.swiggy.android.composer.feature.referral.data.v0 v0Var = (in.swiggy.android.composer.feature.referral.data.v0) this.b;
        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        yVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.i0) mVar).g(yVar) ? 4 : 2;
        }
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).n0(androidx.compose.ui.unit.b.i(yVar.b));
            String str = v0Var.f38299j;
            String str2 = v0Var.f38294e;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            float f2 = in.swiggy.android.composer.feature.referral.ui.pop.h.f38518c;
            WeakHashMap weakHashMap = y2.v;
            androidx.compose.ui.q qVarG = n2.g(qVarE, z2.h(com.moengage.core.internal.utils.a.q(i0Var).f3696e, i0Var).a() + 338.0f);
            BusinessLine businessLine = BusinessLine.Food;
            in.swiggy.android.composer.feature.referral.ui.pop.m.l(str, qVarG, fN0, 338.0f, null, businessLine, i0Var, 1575936, 48);
            in.swiggy.android.composer.feature.referral.ui.pop.m.f(v0Var.f38300k, i0Var, 0);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 20.0f));
            in.swiggy.android.composer.feature.referral.ui.pop.m.a(v0Var.b, v0Var.f38302m, i0Var, 0);
            String str3 = v0Var.f38292c;
            if (str3 == null) {
                i0Var.j0(-309134808);
                i0Var.s(false);
                dVar = dVar2;
                function1 = function7;
                function2 = function6;
                function0 = function3;
            } else {
                i0Var.j0(-309134807);
                function2 = function6;
                dVar = dVar2;
                function1 = function7;
                function0 = function3;
                com.facebook.internal.x.g(str3, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, n2.e(nVar, 1.0f), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
                i0Var = i0Var;
                i0Var.s(false);
            }
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, in.swiggy.android.composer.feature.referral.ui.pop.h.f38521f));
            in.swiggy.android.composer.feature.referral.ui.pop.m.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0L, i0Var);
            androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n1.e(androidx.compose.foundation.layout.k.m(in.swiggy.android.composer.feature.referral.ui.pop.h.f38523h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), IntrinsicSize.Min);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3590f, androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, r5);
            Function2 function9 = function2;
            Function1 function10 = function1;
            androidx.activity.a.u(iHashCode2, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
            float f3 = in.swiggy.android.composer.feature.referral.ui.pop.h.f38518c;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            float f4 = in.swiggy.android.composer.feature.referral.ui.pop.h.f38520e;
            float f5 = in.swiggy.android.composer.feature.referral.ui.pop.h.f38519d;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, 5);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar3 = dVar;
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar3, eVar2, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, r5);
            androidx.activity.a.u(iHashCode3, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            Pair pair = (str2 == null || str2.length() == 0) ? new Pair(String.valueOf(v0Var.f38295f), v0Var.f38296g) : new Pair(String.valueOf(v0Var.f38293d), str2);
            String str4 = (String) pair.f87263a;
            String str5 = (String) pair.b;
            in.swiggy.android.composer.feature.referral.ui.pop.f fVar = in.swiggy.android.composer.feature.referral.ui.pop.f.f38514d;
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            in.swiggy.android.composer.feature.referral.ui.pop.m.i(null, str4, fVar, false, i0Var2, 3456, 1);
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            if (str5 == null) {
                i0Var3.j0(1124140533);
            } else {
                i0Var3.j0(1124140534);
                com.facebook.internal.x.g(str5, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, n2.e(nVar, 1.0f), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8064);
                i0Var3 = i0Var3;
            }
            i0Var3.s(false);
            i0Var3.s(true);
            androidx.compose.ui.q qVarC = n2.c(nVar, 1.0f);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarC);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA2, function4);
            androidx.compose.runtime.j.r(i0Var3, kVarM4, r5);
            androidx.activity.a.u(iHashCode4, i0Var3, function9, i0Var3, function10);
            androidx.compose.runtime.j.r(i0Var3, qVarD4, function8);
            in.swiggy.android.composer.feature.referral.ui.pop.m.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 0L, i0Var3, n2.c(nVar, 1.0f));
            i0Var3.s(true);
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.o(j2.a(nVar, 1.0f), f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, 5);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar3, eVar2, i0Var3, 48);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarO3);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA3, function4);
            androidx.compose.runtime.j.r(i0Var3, kVarM5, r5);
            androidx.activity.a.u(iHashCode5, i0Var3, function9, i0Var3, function10);
            androidx.compose.runtime.j.r(i0Var3, qVarD5, function8);
            androidx.compose.runtime.i0 i0Var4 = i0Var3;
            in.swiggy.android.composer.feature.referral.ui.pop.m.i(null, String.valueOf(v0Var.f38297h), fVar, false, i0Var4, 3456, 1);
            androidx.compose.runtime.i0 i0Var5 = i0Var4;
            String str6 = v0Var.f38298i;
            if (str6 == null) {
                i0Var5.j0(263998752);
            } else {
                i0Var5.j0(263998753);
                com.facebook.internal.x.g(str6, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, null, 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8072);
                i0Var5 = i0Var5;
            }
            i0Var5.s(false);
            i0Var5.s(true);
            i0Var5.s(true);
            in.swiggy.android.composer.feature.referral.ui.pop.m.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0L, i0Var5);
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, in.swiggy.android.composer.feature.referral.ui.pop.h.f38522g, i0Var5, nVar, 1.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode6 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var5.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var5, qVarL);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, z0VarD, function4);
            androidx.compose.runtime.j.r(i0Var5, kVarM6, function5);
            androidx.activity.a.u(iHashCode6, i0Var5, function9, i0Var5, function10);
            androidx.compose.runtime.j.r(i0Var5, qVarD6, function8);
            in.swiggy.android.composer.feature.referral.ui.pop.m.l(v0Var.f38301l, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e), 113.0f, 40.0f, null, businessLine, i0Var5, 1576320, 48);
            i0Var5.s(true);
            i0Var5.s(true);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar = (in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a) this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        ((Integer) obj3).getClass();
        ((androidx.compose.animation.p) obj).getClass();
        if (aVar == null) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(-1098405888);
            i0Var.s(false);
        } else {
            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
            i0Var2.j0(-1098405887);
            in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.e.b(aVar, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 82.0f, 20.0f, 3), null, 0L, 0L, null, false, null, i0Var2, 56, 252);
            i0Var2.s(false);
        }
        return Unit.f87273a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.i0) mVar).h(zBooleanValue) ? 4 : 2;
        }
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jD0 = wVar.d0();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.b(aVar, null, jD0, wVar2.I(), zBooleanValue, i0Var, (iIntValue << 12) & 57344);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        Map<String, EventsCartItem> linkedHashMap;
        in.swiggy.android.dodineoutwidgets.viewmodels.events.c cVar = (in.swiggy.android.dodineoutwidgets.viewmodels.events.c) this.b;
        String str = (String) obj;
        Integer num = (Integer) obj2;
        int iIntValue = num.intValue();
        float fFloatValue = ((Float) obj3).floatValue();
        EventsTicketCartData eventsTicketCartData = cVar.f46750l;
        if (eventsTicketCartData == null || (linkedHashMap = eventsTicketCartData.getSelectedTicketInfo()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Map<String, EventsCartItem> map = linkedHashMap;
        EventsCartItem eventsCartItem = map.get(str);
        if (eventsCartItem == null) {
            return Unit.f87273a;
        }
        Integer quantity = eventsCartItem.getQuantity();
        Integer numValueOf = quantity != null ? Integer.valueOf(quantity.intValue() - iIntValue) : null;
        if (iIntValue == 0) {
            map.remove(str);
        } else {
            map.put(str, EventsCartItem.copy$default(eventsCartItem, num, null, null, false, null, null, 62, null));
        }
        EventsTicketCartData eventsTicketCartData2 = cVar.f46750l;
        cVar.f46750l = eventsTicketCartData2 != null ? eventsTicketCartData2.copy((32639 & 1) != 0 ? eventsTicketCartData2.restaurantId : null, (32639 & 2) != 0 ? eventsTicketCartData2.metaType : null, (32639 & 4) != 0 ? eventsTicketCartData2.dealCategory : null, (32639 & 8) != 0 ? eventsTicketCartData2.serviceLine : null, (32639 & 16) != 0 ? eventsTicketCartData2.ticketCtx : null, (32639 & 32) != 0 ? eventsTicketCartData2.eventId : null, (32639 & 64) != 0 ? eventsTicketCartData2.requestType : null, (32639 & 128) != 0 ? eventsTicketCartData2.selectedTicketInfo : map, (32639 & 256) != 0 ? eventsTicketCartData2.lastSaveTimestamp : 0L, (32639 & 512) != 0 ? eventsTicketCartData2.requestTimeStamp : null, (32639 & 1024) != 0 ? eventsTicketCartData2.tableId : null, (32639 & Barcode.FORMAT_PDF417) != 0 ? eventsTicketCartData2.couponCode : null, (32639 & 4096) != 0 ? eventsTicketCartData2.totalBillAmount : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (32639 & 8192) != 0 ? eventsTicketCartData2.distanceFromRx : null, (32639 & 16384) != 0 ? eventsTicketCartData2.isNativeScreen : false) : null;
        cVar.R0(cVar.f46751m - (numValueOf != null ? numValueOf.intValue() : 0));
        cVar.T0(cVar.n - ((numValueOf != null ? numValueOf.intValue() : 0) * fFloatValue));
        in.swiggy.android.dodineoutwidgets.viewmodels.events.c.K0(cVar, str, iIntValue, fFloatValue);
        return Unit.f87273a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i iVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i) this.b;
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = (DineoutRestaurantSmallTileData) obj;
        Integer num = (Integer) obj3;
        num.getClass();
        dineoutRestaurantSmallTileData.getClass();
        return (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t) iVar.f46928h.invoke(new DineoutRestaurantSmallTileEntity(dineoutRestaurantSmallTileData, (AnalyticsData) obj2), num, iVar.f46923c);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Lifecycle.State state;
        long jB;
        long jB2;
        boolean z;
        androidx.compose.runtime.i0 i0Var;
        int i2 = this.f3472a;
        androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.k.f3586a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 16;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.foundation.text.m1) obj4).b.d(((androidx.compose.ui.input.pointer.q) obj2).f7555c, androidx.compose.foundation.text.selection.v.f5222a);
                return Unit.f87273a;
            case 1:
                Function2 function2 = (Function2) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    j4.d(function2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.runtime.z0 z0Var = (androidx.compose.runtime.z0) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar2).g(obj) : ((androidx.compose.runtime.i0) mVar2).i(obj) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    i0Var3.K(z0Var, i0Var3.m(), obj, false);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                return ViewModelStoreNavEntryDecorator._init_$lambda$1((ViewModelStore) obj4, (androidx.navigation3.runtime.g) obj, (androidx.compose.runtime.m) obj2, ((Integer) obj3).intValue());
            case 4:
                androidx.compose.runtime.saveable.c cVar = (androidx.compose.runtime.saveable.c) obj4;
                androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).g(gVar) ? 4 : 2;
                }
                int i4 = 1;
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    cVar.e(gVar.b, androidx.compose.runtime.internal.g.d(121262920, new androidx.lifecycle.viewmodel.navigation3.a(gVar, i4), i0Var4), i0Var4, 48);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 5:
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                androidx.navigation3.runtime.g gVar2 = (androidx.navigation3.runtime.g) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((androidx.compose.runtime.i0) mVar4).g(gVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    List list = (List) h1Var.getValue();
                    boolean z2 = (iIntValue4 & 14) == 4;
                    Object objU = i0Var5.U();
                    if (z2 || objU == w0Var) {
                        objU = new androidx.compose.foundation.o1(gVar2, 27);
                        i0Var5.t0(objU);
                    }
                    Function1 function1 = (Function1) objU;
                    if (list instanceof RandomAccess) {
                        int size = list.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size) {
                                state = Lifecycle.State.CREATED;
                            } else if (((Boolean) function1.invoke(list.get(i5))).booleanValue()) {
                                state = Lifecycle.State.RESUMED;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                                        state = Lifecycle.State.RESUMED;
                                    }
                                }
                            }
                        }
                        state = Lifecycle.State.CREATED;
                    }
                    androidx.compose.runtime.j.a(LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, null, i0Var5, 0, 2)), androidx.compose.runtime.internal.g.d(-1713684244, new androidx.lifecycle.viewmodel.navigation3.a(gVar2, 2), i0Var5), i0Var5, 56);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 6:
                androidx.compose.runtime.snapshots.s sVar = (androidx.compose.runtime.snapshots.s) obj4;
                androidx.navigation3.runtime.g gVar3 = (androidx.navigation3.runtime.g) obj;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((androidx.compose.runtime.i0) mVar5).g(gVar3) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    Object obj5 = gVar3.b;
                    if (((Set) i0Var6.k(androidx.navigation3.scene.e.f11142a)).contains(obj5)) {
                        i0Var6.j0(1576267665);
                        i0Var6.s(false);
                    } else {
                        i0Var6.j0(1574916499);
                        i0Var6.g0(1159182959, obj5);
                        Object objU2 = i0Var6.U();
                        if (objU2 == w0Var) {
                            Object fVar2 = sVar.get(obj5);
                            if (fVar2 == null) {
                                fVar2 = new androidx.compose.runtime.internal.f(new v(new androidx.compose.runtime.z0(), 2), true, 1032736913);
                                sVar.put(obj5, fVar2);
                            }
                            objU2 = (kotlin.jvm.functions.c) fVar2;
                            i0Var6.t0(objU2);
                        }
                        ((kotlin.jvm.functions.c) objU2).invoke(androidx.compose.runtime.internal.g.d(-804085656, new androidx.lifecycle.viewmodel.navigation3.a(gVar3, 3), i0Var6), i0Var6, 54);
                        i0Var6.s(false);
                        i0Var6.s(false);
                    }
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 7:
                return MessageTypeAdapter.write$lambda$1((JsonWriter) obj4, (String) obj, obj2, (TypeAdapter) obj3);
            case 8:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                String str = (String) ((androidx.compose.runtime.y2) obj4).getValue();
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar6;
                i0Var7.j0(1043118094);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var7, false, (in.swiggy.android.dls.compose.theme.d0) i0Var7.k(z2Var), 1043118094, z2Var);
                i0Var7.s(false);
                d0Var.getClass();
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5), 1, null, 0, false, null, false, null, null, null, mVar6, 25008, 0, 8160);
                return Unit.f87273a;
            case 9:
                androidx.compose.foundation.shape.f fVar3 = (androidx.compose.foundation.shape.f) obj4;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                qVar.getClass();
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var8.j0(1382094892);
                Object objU3 = i0Var8.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0L));
                    i0Var8.t0(objU3);
                }
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU3;
                float fV0 = ((androidx.compose.ui.unit.d) i0Var8.k(androidx.compose.ui.platform.i1.f8066h)).v0(60.0f);
                androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h("ShimmerInfinite", i0Var8, 0), -fV0, (int) (((androidx.compose.ui.unit.m) h1Var2.getValue()).f8737a >> 32), androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(3000, 0, null, 6), RepeatMode.Restart), "shimmerOffset", i0Var8, 28680, 0);
                androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(nVar, new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue() + fV0)) << 32) | (((long) Float.floatToRawIntBits((int) (((androidx.compose.ui.unit.m) h1Var2.getValue()).f8737a & 4294967295L))) & 4294967295L), null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.b0(i0Var8).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.6f, com.google.android.gms.dynamite.f.b0(i0Var8).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f, com.google.android.gms.dynamite.f.b0(i0Var8).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.6f, com.google.android.gms.dynamite.f.b0(i0Var8).Q1(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.b0(i0Var8).Q1(), 14)))), fVar3, 4);
                Object objU4 = i0Var8.U();
                if (objU4 == w0Var) {
                    objU4 = new androidx.compose.foundation.text.n(6, h1Var2);
                    i0Var8.t0(objU4);
                }
                androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.ui.layout.j1.b(qVarC, (Function1) objU4));
                i0Var8.s(false);
                return qVarThen;
            case 10:
                androidx.compose.ui.graphics.z0 z0Var2 = (androidx.compose.ui.graphics.z0) obj4;
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                qVar2.getClass();
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var9.j0(1378426984);
                boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var9.k(in.swiggy.android.composer.common.s.f37745a));
                if (zF) {
                    i0Var9.j0(536073092);
                    i0Var9.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var9.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var9.s(false);
                    jB = wVar.r0();
                    i0Var9.s(false);
                } else {
                    i0Var9.j0(536132333);
                    i0Var9.s(false);
                    jB = androidx.compose.ui.graphics.i0.b(Color.parseColor("#F5F5F8"));
                }
                if (zF) {
                    i0Var9.j0(536223845);
                    i0Var9.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var9.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var9.s(false);
                    jB2 = wVar2.l1();
                    i0Var9.s(false);
                } else {
                    i0Var9.j0(536282125);
                    i0Var9.s(false);
                    jB2 = androidx.compose.ui.graphics.i0.b(Color.parseColor("#FAFAFA"));
                }
                Object objU5 = i0Var9.U();
                if (objU5 == w0Var) {
                    objU5 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0L));
                    i0Var9.t0(objU5);
                }
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) objU5;
                androidx.compose.animation.core.h0 h0VarB2 = u1.b(u1.h("ShimmerInfinite", i0Var9, 0), (-2.0f) * ((int) (((androidx.compose.ui.unit.m) h1Var3.getValue()).f8737a >> 32)), 2.0f * ((int) (((androidx.compose.ui.unit.m) h1Var3.getValue()).f8737a >> 32)), androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(2000, 0, null, 6), RepeatMode.Restart), "shimmerOffset", i0Var9, 28680, 0);
                androidx.compose.ui.q qVarC2 = androidx.compose.foundation.p.c(nVar, new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(((Number) h0VarB2.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB2.getValue()).floatValue() + ((int) (((androidx.compose.ui.unit.m) h1Var3.getValue()).f8737a >> 32)))) << 32) | (((long) Float.floatToRawIntBits((int) (((androidx.compose.ui.unit.m) h1Var3.getValue()).f8737a & 4294967295L))) & 4294967295L), null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jB), new androidx.compose.ui.graphics.a0(jB2), new androidx.compose.ui.graphics.a0(jB))), z0Var2, 4);
                Object objU6 = i0Var9.U();
                if (objU6 == w0Var) {
                    objU6 = new androidx.compose.foundation.text.n(7, h1Var3);
                    i0Var9.t0(objU6);
                }
                androidx.compose.ui.q qVarThen2 = qVar2.then(androidx.compose.ui.layout.j1.b(qVarC2, (Function1) objU6));
                i0Var9.s(false);
                return qVarThen2;
            case 11:
                in.swiggy.android.dagger.generated.d dVar = (in.swiggy.android.dagger.generated.d) obj4;
                GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) obj;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                giftCardOrdersRoute.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar7).g(giftCardOrdersRoute) : ((androidx.compose.runtime.i0) mVar7).i(giftCardOrdersRoute) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var10.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    boolean zG = i0Var10.g(giftCardOrdersRoute.f33929c);
                    Object objU7 = i0Var10.U();
                    if (zG || objU7 == w0Var) {
                        objU7 = dVar.a(giftCardOrdersRoute);
                        i0Var10.t0(objU7);
                    }
                    in.swiggy.android.compose.screen.host.g2 g2Var = (in.swiggy.android.compose.screen.host.g2) objU7;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var.b), androidx.compose.runtime.internal.g.d(1839532338, new in.swiggy.android.accounts.components.ui.header.s(i3, g2Var, giftCardOrdersRoute), i0Var10), i0Var10, 56);
                } else {
                    i0Var10.c0();
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.dagger.generated.d dVar2 = (in.swiggy.android.dagger.generated.d) obj4;
                InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) obj;
                androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                instamartPrintUploadRoute.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= (iIntValue7 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar8).g(instamartPrintUploadRoute) : ((androidx.compose.runtime.i0) mVar8).i(instamartPrintUploadRoute) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var11.Z(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    boolean zG2 = i0Var11.g(instamartPrintUploadRoute.f33965g);
                    Object objU8 = i0Var11.U();
                    if (zG2 || objU8 == w0Var) {
                        objU8 = dVar2.a(instamartPrintUploadRoute);
                        i0Var11.t0(objU8);
                    }
                    in.swiggy.android.compose.screen.host.g2 g2Var2 = (in.swiggy.android.compose.screen.host.g2) objU8;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var2.b), androidx.compose.runtime.internal.g.d(195246562, new in.swiggy.android.compose.instamart.print.a(g2Var2, 0), i0Var11), i0Var11, 56);
                } else {
                    i0Var11.c0();
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.dagger.generated.d dVar3 = (in.swiggy.android.dagger.generated.d) obj4;
                InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) obj;
                androidx.compose.runtime.m mVar9 = (androidx.compose.runtime.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                instamartPrintPreviewRoute.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar9).g(instamartPrintPreviewRoute) : ((androidx.compose.runtime.i0) mVar9).i(instamartPrintPreviewRoute) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) mVar9;
                if (i0Var12.Z(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    boolean zG3 = i0Var12.g(instamartPrintPreviewRoute.f33958f);
                    Object objU9 = i0Var12.U();
                    if (zG3 || objU9 == w0Var) {
                        objU9 = dVar3.a(instamartPrintPreviewRoute);
                        i0Var12.t0(objU9);
                    }
                    in.swiggy.android.compose.screen.host.g2 g2Var3 = (in.swiggy.android.compose.screen.host.g2) objU9;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var3.b), androidx.compose.runtime.internal.g.d(1444687677, new in.swiggy.android.compose.instamart.print.a(g2Var3, 1), i0Var12), i0Var12, 56);
                } else {
                    i0Var12.c0();
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.compose.navigation.d dVar4 = (in.swiggy.android.compose.navigation.d) obj4;
                androidx.navigation3.runtime.g gVar4 = (androidx.navigation3.runtime.g) obj;
                androidx.compose.runtime.m mVar10 = (androidx.compose.runtime.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                gVar4.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((androidx.compose.runtime.i0) mVar10).g(gVar4) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) mVar10;
                if (i0Var13.Z(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    Map map = gVar4.f11134c;
                    Object obj6 = gVar4.b;
                    Object obj7 = map.get("navigation_request_id");
                    String str2 = obj7 instanceof String ? (String) obj7 : null;
                    boolean zG4 = i0Var13.g(dVar4) | i0Var13.g(obj6) | i0Var13.g(str2);
                    Object objU10 = i0Var13.U();
                    Object obj8 = objU10;
                    if (zG4 || objU10 == w0Var) {
                        dVar4.getClass();
                        obj6.getClass();
                        LinkedHashMap linkedHashMap = dVar4.f33838d;
                        Object obj9 = linkedHashMap.get(obj6);
                        if (obj9 == null) {
                            in.swiggy.android.compose.navigation.e eVar = new in.swiggy.android.compose.navigation.e(obj6, str2, dVar4.f33836a.a().f33844a, dVar4.b, dVar4.f33837c);
                            linkedHashMap.put(obj6, eVar);
                            obj9 = eVar;
                        }
                        in.swiggy.android.compose.navigation.e eVar2 = (in.swiggy.android.compose.navigation.e) obj9;
                        i0Var13.t0(eVar2);
                        obj8 = eVar2;
                    }
                    androidx.compose.runtime.j.a(in.swiggy.android.compose.navigation.f.f33843a.a((in.swiggy.android.compose.navigation.e) obj8), androidx.compose.runtime.internal.g.d(785014425, new androidx.lifecycle.viewmodel.navigation3.a(gVar4, 4), i0Var13), i0Var13, 56);
                } else {
                    i0Var13.c0();
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.compose.mrocart.x xVar = (in.swiggy.android.compose.mrocart.x) obj4;
                androidx.compose.runtime.m mVar11 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                if (xVar == null) {
                    i0Var = (androidx.compose.runtime.i0) mVar11;
                    i0Var.j0(394252514);
                    z = false;
                } else {
                    z = false;
                    i0Var = (androidx.compose.runtime.i0) mVar11;
                    i0Var.j0(394252515);
                    in.swiggy.android.compose.mrocart.c.a(xVar, null, i0Var, 8);
                }
                i0Var.s(z);
                return Unit.f87273a;
            case 16:
                in.swiggy.android.composer.feature.deliveryInstructions.data.a aVar = (in.swiggy.android.composer.feature.deliveryInstructions.data.a) obj4;
                androidx.compose.runtime.m mVar12 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                androidx.compose.runtime.z2 z2Var2 = androidx.compose.material.d0.f5512a;
                androidx.compose.runtime.i0 i0Var14 = (androidx.compose.runtime.i0) mVar12;
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(qVarE2, ((androidx.compose.material.c0) i0Var14.k(z2Var2)).d(), androidx.compose.ui.graphics.i0.b), 9.0f);
                i2 i2VarA = g2.a(fVar, androidx.compose.ui.b.f6887j, mVar12, 0);
                int iHashCode = Long.hashCode(i0Var14.T);
                androidx.compose.runtime.internal.k kVarM = i0Var14.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar12, qVarK);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                androidx.compose.runtime.i0 i0Var15 = (androidx.compose.runtime.i0) mVar12;
                i0Var15.n0();
                if (i0Var15.S) {
                    i0Var15.l(function0);
                } else {
                    i0Var15.w0();
                }
                androidx.compose.runtime.j.r(mVar12, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar12, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar12, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar12, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar12, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_snackbar_error, mVar12, 0), "", androidx.compose.foundation.layout.k.o(nVar2, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, mVar12, 440, 120);
                String str3 = aVar.f37857a;
                long jE = ((androidx.compose.material.c0) i0Var15.k(z2Var2)).e();
                androidx.compose.runtime.z2 z2Var3 = s5.b;
                in.swiggy.android.commons.utils.c.p(str3, new androidx.compose.foundation.layout.r1(1.0f, true), jE, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var15.k(z2Var3)).f5935l, false, mVar12, 0, 0, 196600);
                in.swiggy.android.commons.utils.c.p(aVar.b, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(nVar2, false, null, null, null, aVar.f37858c, 15), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), ((androidx.compose.material.c0) i0Var15.k(z2Var2)).b(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var15.k(z2Var3)).f5935l, false, mVar12, 0, 0, 196600);
                i0Var15.s(true);
                return Unit.f87273a;
            case 17:
                i3 i3Var = (i3) obj4;
                androidx.compose.runtime.m mVar13 = (androidx.compose.runtime.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((q3) obj).getClass();
                androidx.compose.runtime.i0 i0Var16 = (androidx.compose.runtime.i0) mVar13;
                if (i0Var16.Z(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    i3Var.getClass();
                } else {
                    i0Var16.c0();
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.composer.feature.manageAddress.state.e eVar3 = (in.swiggy.android.composer.feature.manageAddress.state.e) obj4;
                androidx.compose.runtime.m mVar14 = (androidx.compose.runtime.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var17 = (androidx.compose.runtime.i0) mVar14;
                if (i0Var17.Z(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    in.swiggy.android.instamart_widgets.di.b.f(eVar3, i0Var17, 0);
                } else {
                    i0Var17.c0();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.composer.feature.manageAddress.state.a aVar2 = (in.swiggy.android.composer.feature.manageAddress.state.a) obj4;
                androidx.compose.runtime.m mVar15 = (androidx.compose.runtime.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var18 = (androidx.compose.runtime.i0) mVar15;
                if (i0Var18.Z(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    in.swiggy.android.dish.dishviewmodels.s.b(aVar2, i0Var18, 0);
                } else {
                    i0Var18.c0();
                }
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.graphics.m0 m0Var = (androidx.compose.ui.graphics.m0) obj4;
                androidx.compose.runtime.m mVar16 = (androidx.compose.runtime.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                androidx.compose.runtime.i0 i0Var19 = (androidx.compose.runtime.i0) mVar16;
                if (i0Var19.Z(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.k.k(n2.w(n2.e(nVar, 1.0f), null, 3), 20.0f);
                    androidx.compose.ui.e eVar4 = androidx.compose.ui.b.f6890m;
                    androidx.compose.foundation.layout.d dVar5 = androidx.compose.foundation.layout.k.f3587c;
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar5, eVar4, i0Var19, 48);
                    int iHashCode2 = Long.hashCode(i0Var19.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var19.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var19, qVarK2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var19.n0();
                    if (i0Var19.S) {
                        i0Var19.l(function3);
                    } else {
                        i0Var19.w0();
                    }
                    Function2 function4 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var19, a0VarA, function4);
                    Function2 function5 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var19, kVarM2, function5);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function6 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var19, numValueOf, function6);
                    Function1 function7 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var19, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var19, qVarD2, function8);
                    androidx.compose.foundation.layout.n1.a(i0Var19, n2.g(nVar, 10.0f));
                    androidx.compose.ui.q qVarG = n2.g(n2.s(androidx.compose.foundation.p.c(nVar, m0Var, null, 6), 270.0f), 12.0f);
                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar5, eVar4, i0Var19, 48);
                    int iHashCode3 = Long.hashCode(i0Var19.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var19.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var19, qVarG);
                    i0Var19.n0();
                    if (i0Var19.S) {
                        i0Var19.l(function3);
                    } else {
                        i0Var19.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var19, a0VarA2, function4);
                    androidx.compose.runtime.j.r(i0Var19, kVarM3, function5);
                    androidx.activity.a.u(iHashCode3, i0Var19, function6, i0Var19, function7);
                    androidx.compose.runtime.j.r(i0Var19, qVarD3, function8);
                    com.swiggy.assure.v1.x0.u(i0Var19, true, nVar, 25.0f, i0Var19);
                    androidx.compose.ui.q qVarG2 = n2.g(n2.s(androidx.compose.foundation.p.c(nVar, m0Var, null, 6), 270.0f), 11.0f);
                    androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar5, eVar4, i0Var19, 0);
                    int iHashCode4 = Long.hashCode(i0Var19.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var19.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var19, qVarG2);
                    i0Var19.n0();
                    if (i0Var19.S) {
                        i0Var19.l(function3);
                    } else {
                        i0Var19.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var19, a0VarA3, function4);
                    androidx.compose.runtime.j.r(i0Var19, kVarM4, function5);
                    androidx.activity.a.u(iHashCode4, i0Var19, function6, i0Var19, function7);
                    androidx.compose.runtime.j.r(i0Var19, qVarD4, function8);
                    com.swiggy.assure.v1.x0.u(i0Var19, true, nVar, 12.0f, i0Var19);
                    androidx.compose.ui.q qVarG3 = n2.g(n2.s(androidx.compose.foundation.p.c(nVar, m0Var, null, 6), 270.0f), 11.0f);
                    androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar5, eVar4, i0Var19, 0);
                    int iHashCode5 = Long.hashCode(i0Var19.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var19.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var19, qVarG3);
                    i0Var19.n0();
                    if (i0Var19.S) {
                        i0Var19.l(function3);
                    } else {
                        i0Var19.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var19, a0VarA4, function4);
                    androidx.compose.runtime.j.r(i0Var19, kVarM5, function5);
                    androidx.activity.a.u(iHashCode5, i0Var19, function6, i0Var19, function7);
                    androidx.compose.runtime.j.r(i0Var19, qVarD5, function8);
                    com.swiggy.assure.v1.x0.u(i0Var19, true, nVar, 10.0f, i0Var19);
                    androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.ui.draw.n.c(n2.w(n2.e(nVar, 1.0f), null, 3), com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.bg_top_pointed_call_out, i0Var19, 0), null, androidx.compose.ui.layout.o.f7681d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54), 16.0f, 7.0f, 16.0f, 7.0f);
                    i2 i2VarA2 = g2.a(fVar, androidx.compose.ui.b.f6887j, i0Var19, 0);
                    int iHashCode6 = Long.hashCode(i0Var19.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var19.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var19, qVarN);
                    i0Var19.n0();
                    if (i0Var19.S) {
                        i0Var19.l(function3);
                    } else {
                        i0Var19.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var19, i2VarA2, function4);
                    androidx.compose.runtime.j.r(i0Var19, kVarM6, function5);
                    androidx.activity.a.u(iHashCode6, i0Var19, function6, i0Var19, function7);
                    androidx.compose.runtime.j.r(i0Var19, qVarD6, function8);
                    i0Var19.s(true);
                    i0Var19.s(true);
                } else {
                    i0Var19.c0();
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.composer.feature.referral.data.w wVar3 = (in.swiggy.android.composer.feature.referral.data.w) obj4;
                androidx.compose.runtime.m mVar17 = (androidx.compose.runtime.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var20 = (androidx.compose.runtime.i0) mVar17;
                if (i0Var20.Z(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    if (wVar3 == null) {
                        i0Var20.j0(1130691546);
                    } else {
                        i0Var20.j0(1130691547);
                        i0Var20.j0(1043118094);
                        androidx.compose.runtime.z2 z2Var4 = in.swiggy.android.dls.compose.theme.e0.f44707a;
                        in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var20, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var20, false, (in.swiggy.android.dls.compose.theme.d0) i0Var20.k(z2Var4), 1043118094, z2Var4), 1043118094, z2Var4);
                        i0Var20.s(false);
                        d0Var2.getClass();
                        in.swiggy.android.composer.feature.referral.ui.e.f(wVar3, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), i0Var20, 0);
                    }
                    i0Var20.s(false);
                } else {
                    i0Var20.c0();
                }
                return Unit.f87273a;
            case 22:
                return a(obj, obj2, obj3);
            case 23:
                in.swiggy.android.dash.alternativeselection.f fVar4 = (in.swiggy.android.dash.alternativeselection.f) obj4;
                Function0 function9 = (Function0) obj;
                String str4 = (String) obj2;
                String str5 = (String) obj3;
                function9.getClass();
                str4.getClass();
                str5.getClass();
                fVar4.z.f(false);
                fVar4.B.f(false);
                fVar4.y.f(function9);
                fVar4.x.f(str4);
                fVar4.w.f(str5);
                fVar4.F.f(new in.swiggy.android.dash.alternativeselection.a(fVar4, 9));
                return com.bumptech.glide.f.n(200L, new in.swiggy.android.dash.alternativeselection.a(fVar4, false ? 1 : 0));
            case 24:
                in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b bVar = (in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b) obj4;
                androidx.compose.runtime.m mVar18 = (androidx.compose.runtime.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                androidx.compose.runtime.i0 i0Var21 = (androidx.compose.runtime.i0) mVar18;
                if (i0Var21.Z(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    String str6 = bVar.f46113d;
                    if (str6 == null) {
                        str6 = "";
                    }
                    com.facebook.internal.x.g(str6, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_BUTTON_PRIMARY, null, 0, null, 0, false, null, false, null, null, null, i0Var21, 432, 0, 8184);
                } else {
                    i0Var21.c0();
                }
                return Unit.f87273a;
            case 25:
                return c(obj, obj2, obj3);
            case 26:
                return b(obj, obj2, obj3);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return e(obj, obj2, obj3);
            case 28:
                return f(obj, obj2, obj3);
            default:
                int iIntValue16 = ((Integer) obj).intValue();
                List list3 = (List) obj2;
                int i6 = DineoutGalleryFragment.c1;
                list3.getClass();
                in.swiggy.android.dogallery.viewmodel.c cVar2 = (in.swiggy.android.dogallery.viewmodel.c) ((DineoutGalleryFragment) obj4).u1();
                cVar2.getClass();
                BusinessLine businessLineR3 = cVar2.R3();
                in.swiggy.android.discovery.services.d dVar6 = cVar2.f47152j;
                if (dVar6 == null) {
                    Intrinsics.l("dineoutRestaurantNavigationService");
                    throw null;
                }
                BusinessLine businessLineR4 = cVar2.R3();
                in.swiggy.android.apputils.d0 d0Var3 = cVar2.f47150h;
                if (d0Var3 != null) {
                    in.swiggy.android.discovery.services.d.b(dVar6, businessLineR3, d0Var3.e(businessLineR4, null, "DO-Gallery"), list3, iIntValue16, false, 48);
                    return Unit.f87273a;
                }
                Intrinsics.l("themeManager");
                throw null;
        }
    }
}
