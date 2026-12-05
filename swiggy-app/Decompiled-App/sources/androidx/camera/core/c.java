package androidx.camera.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.c;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.wibmo.threeds2.sdk.cfg.Severity;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListFragment;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryFragment;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.HttpUrl;
import org.jose4j.lang.JoseException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final defpackage.a f1312a = new defpackage.a(2);

    public static com.google.net.cronet.okhttptransport.b A(JSONObject jSONObject) {
        jSONObject.getClass();
        String strOptString = jSONObject.optString("name");
        if (com.facebook.internal.x.n0(strOptString)) {
            return null;
        }
        strOptString.getClass();
        List listSplit$default = StringsKt__StringsKt.split$default(strOptString, new String[]{CLConstants.SALT_DELIMETER}, false, 0, 6, null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        String str = (String) CollectionsKt.U(listSplit$default);
        String str2 = (String) CollectionsKt.c0(listSplit$default);
        if (com.facebook.internal.x.n0(str) || com.facebook.internal.x.n0(str2)) {
            return null;
        }
        String strOptString2 = jSONObject.optString(PaymentConstants.URL);
        if (!com.facebook.internal.x.n0(strOptString2)) {
            Uri.parse(strOptString2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("versions");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = -1;
                int iOptInt = jSONArrayOptJSONArray.optInt(i2, -1);
                if (iOptInt == -1) {
                    String strOptString3 = jSONArrayOptJSONArray.optString(i2);
                    if (!com.facebook.internal.x.n0(strOptString3)) {
                        try {
                            strOptString3.getClass();
                            i3 = Integer.parseInt(strOptString3);
                        } catch (NumberFormatException unused) {
                            com.facebook.k kVar = com.facebook.k.f16347a;
                        }
                        iOptInt = i3;
                    }
                }
                iArr[i2] = iOptInt;
            }
        }
        return new com.google.net.cronet.okhttptransport.b(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    public static PostableMenuRequest B(MenuRoute menuRoute) {
        FlowContext flowContext;
        menuRoute.getClass();
        String str = menuRoute.f34498d;
        boolean z = menuRoute.f34499e;
        String str2 = menuRoute.f34500f;
        String str3 = menuRoute.f34501g;
        String str4 = menuRoute.f34502h;
        String str5 = menuRoute.f34504j;
        String str6 = menuRoute.f34507m;
        String str7 = menuRoute.f34505k;
        String str8 = menuRoute.f34506l;
        String str9 = menuRoute.f34503i;
        String str10 = menuRoute.o;
        String str11 = menuRoute.p;
        String str12 = menuRoute.q;
        String str13 = menuRoute.r;
        List list = menuRoute.x;
        String[] strArr = null;
        if (list.isEmpty()) {
            list = null;
        }
        String str14 = menuRoute.t;
        String str15 = menuRoute.y;
        if (str15 == null) {
            flowContext = null;
        } else {
            String str16 = !StringsKt.T(str15) ? str15 : null;
            if (str16 == null) {
                flowContext = null;
            } else {
                Long l2 = menuRoute.C;
                long jLongValue = l2 != null ? l2.longValue() : 0L;
                Long l3 = menuRoute.D;
                flowContext = new FlowContext(str16, jLongValue, l3 != null ? l3.longValue() : 0L, menuRoute.E);
            }
        }
        Map map = menuRoute.P;
        if (map.isEmpty()) {
            map = null;
        }
        List list2 = menuRoute.I;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 != null) {
            strArr = (String[]) list2.toArray(new String[0]);
        }
        return new PostableMenuRequest(str, z, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, list, str14, flowContext, map, strArr, 22022150);
    }

    public static final int C(float f2, float f3, float f4, boolean z) {
        if (z) {
            f3 = f4;
        }
        return kotlin.math.c.b(f3 * f2);
    }

    public static final int D(Context context, int i2) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static void E(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        str.getClass();
        Set<String> stringSet = sharedPreferences.getStringSet("invited_data", EmptySet.f87282a);
        if (stringSet != null) {
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(stringSet);
            linkedHashSetH0.add(str);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.getClass();
            editorEdit.putStringSet("invited_data", linkedHashSetH0);
            editorEdit.apply();
        }
    }

    public static void F(in.swiggy.android.tejas.oldapi.models.cart.d dVar, in.swiggy.android.repositories.cart.impl.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.utils.w wVar, in.swiggy.android.tejas.feature.irctc.a aVar3) {
        in.swiggy.koordinates.compass.core.dataModels.a aVar4;
        aVar2.getClass();
        bVar.getClass();
        wVar.getClass();
        aVar3.getClass();
        dVar.orderComment = aVar.f62755c;
        String str = aVar.f62756d;
        if (str != null) {
            dVar.cutleryComments = str;
        }
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).p();
        listP.getClass();
        String strL = in.swiggy.android.utils.toolargetool.d.l(bVar, listP);
        if (strL == null) {
            strL = "";
        }
        if (wVar.e(strL) && (aVar4 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue()) != null) {
            in.swiggy.koordinates.core.e eVar = aVar4.f84847a;
            dVar.userLiveLat = Double.valueOf(eVar.f85061a);
            dVar.userLiveLng = Double.valueOf(eVar.b);
        }
        if (com.facebook.appevents.f.b) {
            dVar.irctcPayload = aVar3.b();
            in.swiggy.koordinates.core.e eVarF = aVar3.f();
            String str2 = dVar.mAddressId;
            if ((str2 == null || str2.length() == 0) && aVar3.d() != null) {
                dVar.mAddressId = aVar3.d();
            }
            if (eVarF != null) {
                double d2 = eVarF.b;
                double d3 = eVarF.f85061a;
                if (d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    return;
                }
                in.swiggy.android.tejas.oldapi.models.cart.e eVar2 = new in.swiggy.android.tejas.oldapi.models.cart.e();
                eVar2.a(Double.valueOf(d3));
                eVar2.b(Double.valueOf(d2));
                dVar.cartLatLng = eVar2;
            }
        }
    }

    public static final void G(AppCompatImageView appCompatImageView, TextColor textColor, Integer num, ThemeType themeType) {
        appCompatImageView.getClass();
        if (num != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(num.intValue()));
            return;
        }
        if (themeType != null && textColor != null) {
            Context context = appCompatImageView.getContext();
            context.getClass();
            TypedArray typedArrayObtainStyledAttributes = kotlin.jvm.internal.u.k0(themeType, context).obtainStyledAttributes(new int[]{textColor.getColorAttr()});
            typedArrayObtainStyledAttributes.getClass();
            Integer numValueOf = typedArrayObtainStyledAttributes.hasValue(0) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, 0)) : null;
            typedArrayObtainStyledAttributes.recycle();
            if (numValueOf != null) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(numValueOf.intValue()));
                return;
            }
            return;
        }
        appCompatImageView.getClass();
        if (textColor != null) {
            Resources.Theme theme = appCompatImageView.getContext().getTheme();
            theme.getClass();
            int iO = kotlin.jvm.internal.m.O(theme, textColor.getColorAttr());
            if (iO == 0) {
                return;
            }
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(appCompatImageView.getContext().getColor(iO));
            colorStateListValueOf.getClass();
            appCompatImageView.setImageTintList(colorStateListValueOf);
        }
    }

    public static final in.swiggy.android.commonsui.swipeslider.c H(in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar, boolean z) {
        String strF = bVar.f();
        String strM = bVar.m();
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(bVar.g(), "text_color_high_emphasis");
        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(bVar.n(), "text_color_high_emphasis");
        String strJ = bVar.j();
        in.swiggy.android.tejas.commons.gradient.b bVarE = bVar.e();
        List listA = bVarE != null ? bVarE.a() : null;
        in.swiggy.android.tejas.commons.gradient.b bVarO = bVar.o();
        return new in.swiggy.android.commonsui.swipeslider.c(strF, strM, textColorC, textColorC2, strJ, listA, bVarO != null ? bVarO.a() : null, z, bVar.c(), bVar.b(), bVar.l(), false, false);
    }

    public static final void a(in.swiggy.grouporder.states.a aVar, in.swiggy.grouporder.states.a aVar2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1693183278);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.g(aVar2) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            i0Var.j0(-1072436278);
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, aVar.f84542a, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, aVar.b, 1792), nVar, null, null, null, null, i0Var, 48, 60);
            i0Var.s(false);
            if (aVar2 == null) {
                i0Var.j0(-1071783915);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-1071783914);
                String str = aVar2.f84542a;
                TextStyle textStyle = TextStyle.BUTTON2;
                TextColor textColor = TextColor.COLOR_PRIMARY;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean z2 = (i3 & 112) == 32;
                Object objU = i0Var.U();
                if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget_item_textbanner.c(aVar2, 18);
                    i0Var.t0(objU);
                }
                com.facebook.internal.x.f(str, textStyle, textColor, in.swiggy.android.composer.utils.a.c(qVarO, (Function0) objU), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.text.info.widget.compose.b(aVar, aVar2, qVar2, i2, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.layout.w] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v6, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r12v17, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [androidx.compose.ui.n, androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r18v7, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r21v9, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(in.swiggy.dls.componentkit.overlay.v2.d dVar, in.swiggy.dls.componentkit.overlay.v2.e eVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        ?? r11;
        androidx.compose.ui.graphics.w wVarW;
        androidx.compose.ui.graphics.t0 t0Var;
        androidx.compose.ui.graphics.painter.c cVar;
        androidx.compose.ui.q qVarG;
        androidx.compose.ui.q qVar3;
        boolean z;
        float f2;
        boolean z2;
        androidx.compose.runtime.i0 i0Var;
        float f3;
        androidx.compose.runtime.i0 i0Var2;
        float f4;
        boolean z3;
        ?? r15;
        ?? r12;
        in.swiggy.dls.componentkit.overlay.v2.a aVar;
        Function1 function1;
        ?? r13;
        boolean z4;
        ?? r8;
        List list;
        in.swiggy.dls.componentkit.overlay.j jVar = dVar.f81500e;
        in.swiggy.android.dls.textview.q qVar4 = dVar.f81498c;
        boolean z5 = dVar.f81503h;
        in.swiggy.dls.componentkit.overlay.v2.a aVar2 = dVar.f81499d;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1468851822);
        int i3 = i2 | (i0Var3.i(dVar) ? 4 : 2) | (i0Var3.g(eVar) ? 32 : 16) | (i0Var3.g(qVar) ? 256 : 128);
        int i4 = 1;
        if (i0Var3.Z(i3 & 1, (i3 & 147) != 146)) {
            OverlayGradient overlayGradient = dVar.f81501f;
            switch (overlayGradient == null ? -1 : in.swiggy.android.widget.restaurant.components.compose.b.f77258a[overlayGradient.ordinal()]) {
                case 1:
                    jVar = jVar;
                    i4 = 1;
                    aVar2 = aVar2;
                    i0Var3.j0(1438055353);
                    i0Var3.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.x(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM2 = com.swiggy.gandalf.widgets.v2.h.m(wVar2.K0(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                    i0Var3.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, a0VarM2, new androidx.compose.ui.graphics.a0(wVar3.L0())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var3.s(false);
                    break;
                case 2:
                    jVar = jVar;
                    i4 = 1;
                    aVar2 = aVar2;
                    i0Var3.j0(1438067276);
                    i0Var3.j0(468356887);
                    z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var2);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM3 = com.swiggy.gandalf.widgets.v2.h.m(wVar4.W(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var2);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM4 = com.swiggy.gandalf.widgets.v2.h.m(wVar5.k1(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var2);
                    i0Var3.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM3, a0VarM4, new androidx.compose.ui.graphics.a0(wVar6.I1())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var3.s(false);
                    break;
                case 3:
                    jVar = jVar;
                    i4 = 1;
                    aVar2 = aVar2;
                    i0Var3.j0(1438079639);
                    i0Var3.j0(468356887);
                    z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var3);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM5 = com.swiggy.gandalf.widgets.v2.h.m(wVar7.C(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var3);
                    i0Var3.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM5, new androidx.compose.ui.graphics.a0(wVar8.L0())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i0Var3.s(false);
                    break;
                case 4:
                    i0Var3.j0(1438087324);
                    i0Var3.j0(468356887);
                    z2 z2Var4 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var4);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM6 = com.swiggy.gandalf.widgets.v2.h.m(wVar9.W1(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var4);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM7 = com.swiggy.gandalf.widgets.v2.h.m(wVar10.w(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var4);
                    i0Var3.s(false);
                    t0Var = new androidx.compose.ui.graphics.t0(kotlin.collections.a0.j(a0VarM6, a0VarM7, new androidx.compose.ui.graphics.a0(wVar11.L0())), null, (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.75f)) & 4294967295L), Float.POSITIVE_INFINITY, 0);
                    i0Var3.s(false);
                    wVarW = t0Var;
                    break;
                case 5:
                    i0Var3.j0(1438098236);
                    i0Var3.j0(468356887);
                    z2 z2Var5 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var5);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM8 = com.swiggy.gandalf.widgets.v2.h.m(wVar12.w(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var5);
                    i0Var3.s(false);
                    t0Var = new androidx.compose.ui.graphics.t0(kotlin.collections.a0.j(a0VarM8, new androidx.compose.ui.graphics.a0(wVar13.L0())), null, (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.75f)) & 4294967295L), Float.POSITIVE_INFINITY, 0);
                    i0Var3.s(false);
                    wVarW = t0Var;
                    break;
                case 6:
                    i4 = 1;
                    aVar2 = aVar2;
                    i0Var3.j0(1438107131);
                    i0Var3.j0(468356887);
                    z2 z2Var6 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var6);
                    i0Var3.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM9 = com.swiggy.gandalf.widgets.v2.h.m(wVar14.C0(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var6);
                    i0Var3.s(false);
                    jVar = jVar;
                    androidx.compose.ui.graphics.a0 a0VarM10 = com.swiggy.gandalf.widgets.v2.h.m(wVar15.a(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar16 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var6);
                    i0Var3.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM9, a0VarM10, new androidx.compose.ui.graphics.a0(wVar16.L0())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var3.s(false);
                    break;
                case 7:
                    i0Var3.j0(1438119077);
                    i0Var3.j0(468356887);
                    z2 z2Var7 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar17 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var7);
                    i0Var3.s(false);
                    i4 = 1;
                    aVar2 = aVar2;
                    androidx.compose.ui.graphics.a0 a0VarM11 = com.swiggy.gandalf.widgets.v2.h.m(wVar17.a(), i0Var3, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar18 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var7);
                    i0Var3.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM11, new androidx.compose.ui.graphics.a0(wVar18.a())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var3.s(false);
                    jVar = jVar;
                    break;
                default:
                    i0Var3.j0(1632297800);
                    i0Var3.s(false);
                    jVar = jVar;
                    i4 = 1;
                    aVar2 = aVar2;
                    wVarW = null;
                    break;
            }
            boolean z6 = (qVar4 == null || (list = qVar4.f45221a) == null) ? false : !list.isEmpty();
            int iE = eVar.e();
            Integer numValueOf = Integer.valueOf(iE);
            if (iE == 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                i0Var3.j0(1438174892);
                i0Var3.s(false);
                cVar = null;
            } else {
                i0Var3.j0(1438174893);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(numValueOf.intValue(), i0Var3, 0);
                i0Var3.s(false);
                cVar = cVarA0;
            }
            Resources resources = ((Context) i0Var3.k(AndroidCompositionLocals_androidKt.b)).getResources();
            float fL0 = ((androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h)).l0();
            androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
            if (z5) {
                i0Var3.j0(1438533284);
                i0Var3.s(false);
                qVarG = qVarC;
            } else {
                i0Var3.j0(1438416290);
                qVarG = n2.g(qVarC, kotlin.jvm.internal.m.j(i0Var3, eVar.f(dVar)));
                i0Var3.s(false);
            }
            androidx.compose.ui.q qVarThen = qVar.then(qVarG);
            if (wVarW != null) {
                qVar3 = qVarC;
                qVarC = androidx.compose.foundation.p.c(qVarC, wVarW, null, 6);
            } else if (cVar != null) {
                qVarC = androidx.compose.ui.draw.n.c(qVarC, cVar, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                qVar3 = qVarC;
            } else {
                qVar3 = qVarC;
            }
            androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarC);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarThen2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf2, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function6);
            int iL = eVar.l();
            Integer numValueOf3 = Integer.valueOf(iL);
            if (iL == 0) {
                numValueOf3 = null;
            }
            float fJ = kotlin.jvm.internal.m.j(i0Var3, numValueOf3 != null ? numValueOf3.intValue() : in.swiggy.android.dls.h.dimen_0dp);
            int iM = eVar.m();
            Integer numValueOf4 = iM != 0 ? Integer.valueOf(iM) : null;
            float fJ2 = kotlin.jvm.internal.m.j(i0Var3, numValueOf4 != null ? numValueOf4.intValue() : in.swiggy.android.dls.h.dimen_0dp);
            androidx.compose.ui.q qVarE = n2.e(qVar3, 1.0f);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6884g;
            ?? r0 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(r0.a(qVarE, gVar2), fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var3, 0);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function5);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function6);
            in.swiggy.android.dls.textview.q qVar5 = dVar.f81497a;
            if (qVar5 == null) {
                i0Var3.j0(-2028950385);
                i0Var3.s(false);
                z2 = false;
                i0Var = i0Var3;
            } else {
                i0Var3.j0(-2028950384);
                if (z6 || !z5) {
                    z = false;
                    i0Var3.j0(-165155138);
                    i0Var3.j0(1043118094);
                    com.swiggy.gandalf.widgets.v2.h.u(i0Var3, false, (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                    f2 = 8.0f;
                } else {
                    i0Var3.j0(-165228484);
                    i0Var3.j0(1043118094);
                    z = false;
                    com.swiggy.gandalf.widgets.v2.h.u(i0Var3, false, (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                    f2 = 2.0f;
                }
                androidx.compose.ui.q qVarE2 = n2.e(qVar3, 1.0f);
                i0Var3.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var3.s(z);
                d0Var.getClass();
                z2 = false;
                com.bumptech.glide.f.c(qVar5, androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, i4, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11)), 1, 2, i0Var3, 3464);
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                i0Var4.s(false);
                i0Var = i0Var4;
            }
            resources.getClass();
            float fJ3 = in.swiggy.dls.componentkit.overlay.v2.e.j(resources, z6, z5);
            boolean z7 = z6;
            in.swiggy.dls.componentkit.overlay.j jVar2 = jVar;
            in.swiggy.dls.common_component_kit.model.l lVarH = eVar.h(resources, z7, dVar.f81503h, jVar2, dVar.f81505j, aVar2 != null ? true : z2);
            in.swiggy.android.dls.textview.q qVar6 = dVar.b;
            if (qVar6 == null) {
                i0Var.j0(-2027798053);
                i0Var.s(z2);
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i0Var2 = i0Var;
            } else {
                i0Var.j0(-2027798052);
                androidx.compose.ui.q qVarE3 = n2.e(qVar3, 1.0f);
                float f5 = lVarH.f79673d / fL0;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                androidx.compose.runtime.i0 i0Var5 = i0Var;
                com.bumptech.glide.f.c(qVar6, androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ3 / fL0, 1, androidx.compose.foundation.layout.k.o(qVarE3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVarH.b / fL0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5), 5)), 2, 2, i0Var5, 3464);
                androidx.compose.runtime.i0 i0Var6 = i0Var5;
                i0Var6.s(z2);
                i0Var2 = i0Var6;
            }
            in.swiggy.dls.common_component_kit.model.l lVarG = eVar.g(resources, z7, dVar.f81503h, jVar2, aVar2 != null ? true : z2);
            if (qVar4 == null) {
                i0Var2.j0(-2026910430);
                i0Var2.s(z2);
                r15 = qVar3;
                r12 = i0Var2;
                f4 = 2.0f;
                z3 = z2;
            } else {
                i0Var2.j0(-2026910429);
                f4 = 2.0f;
                androidx.compose.runtime.i0 i0Var7 = i0Var2;
                z3 = z2;
                r15 = qVar3;
                com.bumptech.glide.f.c(qVar4, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n1.h(f3, 2.0f, 1, n2.e(qVar3, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVarG.b / fL0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVarG.f79673d / fL0, 5), eVar.b(), 2, i0Var7, 3080);
                i0Var7.s(z3);
                r12 = i0Var7;
            }
            if (aVar2 == null) {
                r12.j0(-2026310549);
                r12.s(z3);
                aVar = aVar2;
            } else {
                r12.j0(-2026310548);
                aVar = aVar2;
                float dimensionPixelSize = resources.getDimensionPixelSize(aVar.f81494d) / fL0;
                r12.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) r12.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                r12.s(z3);
                d0Var2.getClass();
                com.swiggy.gandalf.widgets.v2.h.D(r15, f4 + dimensionPixelSize, r12, z3);
            }
            r12.s(true);
            androidx.compose.ui.q qVarA = r0.a(r15, androidx.compose.ui.b.f6886i);
            androidx.compose.ui.e eVar3 = androidx.compose.ui.b.o;
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar3, r12, 48);
            ?? r27 = r15;
            int iHashCode3 = Long.hashCode(r12.T);
            androidx.compose.runtime.internal.k kVarM3 = r12.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(r12, qVarA);
            r12.n0();
            in.swiggy.dls.componentkit.overlay.v2.a aVar3 = aVar;
            if (r12.S) {
                r12.l(function0);
            } else {
                r12.w0();
            }
            androidx.compose.runtime.j.r(r12, a0VarA2, function2);
            androidx.compose.runtime.j.r(r12, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, r12, function4, r12, function5);
            androidx.compose.runtime.j.r(r12, qVarD3, function6);
            if (eVar.k(dVar)) {
                r12.j0(75107043);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.b1(eVar3), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, eVar.a(resources) / fL0, 2);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode4 = Long.hashCode(r12.T);
                androidx.compose.runtime.internal.k kVarM4 = r12.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(r12, qVarO2);
                r12.n0();
                if (r12.S) {
                    r12.l(r22);
                } else {
                    r12.w0();
                }
                androidx.compose.runtime.j.r(r12, z0VarD2, function2);
                androidx.compose.runtime.j.r(r12, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, r12, function4, r12, function5);
                androidx.compose.runtime.j.r(r12, qVarD4, function6);
                r8 = 0;
                ?? r14 = r27;
                function1 = function5;
                z4 = true;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(eVar.c(), r12, 0), null, r0.a(r14, androidx.compose.ui.b.f6882e), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r12, 56, 120);
                r12.s(true);
                r13 = r14;
            } else {
                function1 = function5;
                r13 = r27;
                z4 = true;
                r8 = 0;
                r12.j0(65537095);
            }
            r12.s(r8);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, r13);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, r12, r8);
            int iHashCode5 = Long.hashCode(r12.T);
            androidx.compose.runtime.internal.k kVarM5 = r12.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(r12, qVarM);
            r12.n0();
            if (r12.S) {
                r12.l(r22);
            } else {
                r12.w0();
            }
            androidx.compose.runtime.j.r(r12, a0VarA3, function2);
            androidx.compose.runtime.j.r(r12, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, r12, function4, r12, function1);
            androidx.compose.runtime.j.r(r12, qVarD5, function6);
            if (aVar3 == null) {
                r12.j0(861237101);
                r12.s(r8);
                qVar2 = qVar;
            } else {
                r12.j0(861237102);
                long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(r12, aVar3.b);
                androidx.compose.foundation.layout.n1.a(r12, n2.g(r13, 8.0f));
                qVar2 = qVar;
                androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar.f81504i ? 3.0f : 5.0f, 7), 1.0f);
                boolean zF = r12.f(jN);
                Object objU = r12.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jN, 11);
                    r12.t0(objU);
                }
                f2.c(qVarG2, (Function1) objU, r12, r8);
                in.swiggy.android.dls.textview.q qVar7 = aVar3.f81492a;
                r12.j0(-935662538);
                com.bumptech.glide.f.c(qVar7, n2.e(androidx.compose.foundation.layout.k.o(r13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f), 1, 2, r12, 3512);
                r12.s(r8);
                r12.s(r8);
            }
            androidx.appcompat.widget.a1.x(r12, z4, z4, z4);
            r11 = r12;
        } else {
            qVar2 = qVar;
            i0Var3.c0();
            r11 = i0Var3;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.card.compose.q(dVar, eVar, qVar2, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    public static final void c(final in.swiggy.dls.componentkit.overlay.d dVar, final boolean z, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        in.swiggy.dls.componentkit.overlay.d dVar2;
        androidx.compose.ui.q qVar2;
        y1 y1VarW;
        Function2 function2;
        String str;
        OverlayGradient overlayGradient;
        in.swiggy.dls.componentkit.overlay.v2.types.a aVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-323626846);
        int i3 = 2;
        int i4 = (i0Var.g(dVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        int i5 = 0;
        if ((i2 & 384) == 0) {
            i4 |= i0Var.h(false) ? 256 : 128;
        }
        int i6 = i4 | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        int i7 = 1;
        if (i0Var.Z(i6 & 1, (i6 & 1171) != 1170)) {
            if (dVar != null || z) {
                dVar2 = dVar;
                i0Var.j0(1031896992);
                i0Var.s(false);
                Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                in.swiggy.dls.componentkit.overlay.j hVar = (dVar2 != null ? dVar2.f81472a.f81486f : null) instanceof in.swiggy.dls.componentkit.overlay.h ? dVar2.f81472a.f81486f : new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z), null, false);
                in.swiggy.android.dls.textview.q qVarC = in.swiggy.dls.componentkit.overlay.v2.c.c(dVar2 != null ? dVar2.f81472a.f81487a : null, hVar, z, false, dVar2 != null ? dVar2.f81472a.f81489d : null, true);
                in.swiggy.android.dls.textview.q qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(dVar2 != null ? dVar2.f81472a.b : null, hVar);
                if ((dVar2 != null ? dVar2.f81472a : null) != null) {
                    in.swiggy.dls.componentkit.overlay.j jVar = dVar2.f81472a.f81486f;
                    in.swiggy.dls.componentkit.overlay.h hVar2 = jVar instanceof in.swiggy.dls.componentkit.overlay.h ? (in.swiggy.dls.componentkit.overlay.h) jVar : null;
                    if (hVar2 != null) {
                        str = hVar2.b;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                in.swiggy.android.dls.textview.q qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e(str);
                in.swiggy.dls.componentkit.overlay.v2.a aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context, dVar2 != null ? dVar2.f81472a.f81488c : null);
                if (dVar2 == null) {
                    hVar = in.swiggy.dls.componentkit.overlay.a.f81470a;
                }
                in.swiggy.dls.componentkit.overlay.j jVar2 = hVar;
                if (dVar2 == null || (overlayGradient = dVar2.f81472a.f81485e) == null) {
                    overlayGradient = OverlayGradient.Regular;
                }
                in.swiggy.dls.componentkit.overlay.v2.d dVar3 = new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarC, qVarB, aVarA, jVar2, overlayGradient, z, dVar2 != null, false, 768);
                if (jVar2 instanceof in.swiggy.dls.componentkit.overlay.i) {
                    aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(3);
                } else if (jVar2 instanceof in.swiggy.dls.componentkit.overlay.h) {
                    aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(i3);
                } else if (jVar2 instanceof in.swiggy.dls.componentkit.overlay.a) {
                    aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(i5);
                } else {
                    if (!(jVar2 instanceof in.swiggy.dls.componentkit.overlay.b)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    aVar = new in.swiggy.dls.componentkit.overlay.v2.types.a(i7);
                }
                qVar2 = qVar;
                com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(1547604109, new in.swiggy.android.widget.restaurant.card.compose.q(dVar3, aVar, qVar2), i0Var), i0Var, 54);
            } else {
                i0Var.j0(1034441193);
                androidx.compose.foundation.layout.r.a(qVar, i0Var, (i6 >> 9) & 14);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i8 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.restaurant.components.compose.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i9 = i8;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i9) {
                            case 0:
                                c.c(dVar, z, qVar, mVar2, j.t(i2 | 1));
                                break;
                            default:
                                c.c(dVar, z, qVar, mVar2, j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        dVar2 = dVar;
        qVar2 = qVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i9 = 1;
            final androidx.compose.ui.q qVar3 = qVar2;
            final in.swiggy.dls.componentkit.overlay.d dVar4 = dVar2;
            function2 = new Function2() { // from class: in.swiggy.android.widget.restaurant.components.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i10 = i9;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i10) {
                        case 0:
                            c.c(dVar4, z, qVar3, mVar2, j.t(i2 | 1));
                            break;
                        default:
                            c.c(dVar4, z, qVar3, mVar2, j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static String d(String str) throws ClassNotFoundException {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getMethod("get", String.class).invoke(cls, str);
    }

    public static final Locale e(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (Intrinsics.e(localeForLanguageTag.toLanguageTag(), "und")) {
            System.err.println("The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[EDGE_INSN: B:21:0x0078->B:22:0x007b BREAK  A[LOOP:0: B:8:0x002a->B:13:0x003c], PHI: r0
  0x0078: PHI (r0v4 java.lang.Process) = (r0v3 java.lang.Process), (r0v6 java.lang.Process) binds: [B:20:0x0076, B:16:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    public static ArrayList f(Activity activity) {
        Process processExec;
        boolean zContains;
        boolean zEquals;
        ArrayList arrayList = new ArrayList();
        String str = Build.TAGS;
        boolean zEquals2 = false;
        if (str != null && str.contains("test-keys")) {
            arrayList.add(new com.wibmo.threeds2.sdk.cfg.b("SW01", "This Device is rooted.", Severity.HIGH));
            break;
        }
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        int i2 = 0;
        while (true) {
            if (i2 >= 9) {
                try {
                    processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
                    try {
                        if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() == null) {
                            processExec.destroy();
                            break;
                        }
                        processExec.destroy();
                    } catch (Throwable unused) {
                        if (processExec != null) {
                            processExec.destroy();
                            break;
                        }
                    }
                } catch (Throwable unused2) {
                    processExec = null;
                }
            } else if (!new File(strArr[i2]).exists()) {
                i2++;
            }
            arrayList.add(new com.wibmo.threeds2.sdk.cfg.b("SW01", "This Device is rooted.", Severity.HIGH));
            break;
        }
        if ((activity.getApplicationInfo().flags & 2) != 0 && Debug.isDebuggerConnected()) {
            arrayList.add(new com.wibmo.threeds2.sdk.cfg.b("SW04", "The app is debuggable.", Severity.MEDIUM));
        }
        try {
            zContains = d("ro.hardware").contains("goldfish");
            try {
                zEquals = d("ro.product.model").equals("sdk");
                try {
                    zEquals2 = d("ro.product.brand").equals("generic");
                } catch (Exception e2) {
                    e = e2;
                    e.toString();
                }
            } catch (Exception e3) {
                e = e3;
                zEquals = false;
            }
        } catch (Exception e4) {
            e = e4;
            zContains = false;
            zEquals = false;
        }
        if (zContains || zEquals2 || zEquals) {
            arrayList.add(new com.wibmo.threeds2.sdk.cfg.b("SW03", "The app is being launched from a non trusted environment.", Severity.HIGH));
        }
        return arrayList;
    }

    public static in.swiggy.android.tejas.oldapi.models.cart.b0 g(List list, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.utils.w wVar, in.swiggy.android.tejas.feature.irctc.a aVar2, MroParentCartMetadata mroParentCartMetadata, int i2) {
        ArrayList arrayList;
        Set setI0;
        String cartType;
        in.swiggy.koordinates.compass.core.dataModels.a aVar3;
        FlowContext flowContext;
        Map<String, String> map;
        ArrayList arrayList2;
        in.swiggy.android.tejas.oldapi.models.cart.d0 d0Var;
        String str;
        String str2;
        String str3;
        in.swiggy.android.repositories.interfaces.a aVar4 = aVar;
        list.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        wVar.getClass();
        aVar2.getClass();
        List<String> selectedRxIds = mroParentCartMetadata != null ? mroParentCartMetadata.getSelectedRxIds() : null;
        if (selectedRxIds == null) {
            arrayList = null;
        } else {
            List list2 = list;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((MroCartEntry) it.next()).getContext().getRestaurantId());
            }
            Set setI1 = CollectionsKt.I0(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : selectedRxIds) {
                String str4 = (String) obj;
                if (!StringsKt.T(str4) && setI1.contains(str4)) {
                    arrayList4.add(obj);
                }
            }
            arrayList = arrayList4;
        }
        if (arrayList == null || (setI0 = CollectionsKt.I0(arrayList)) == null) {
            setI0 = EmptySet.f87282a;
        }
        Set set = setI0;
        ArrayList arrayList5 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(18), list);
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = listS0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            MroCartEntry mroCartEntry = (MroCartEntry) it2.next();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = mroCartEntry.getCart();
            in.swiggy.android.repositories.cart.impl.a aVar5 = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
            if (aVar5 == null) {
                d0Var = null;
            } else {
                in.swiggy.android.tejas.oldapi.models.cart.d dVarR = r(sharedPreferences, aVar4, aVar5, iFeatureFlags, Integer.valueOf(i2));
                F(dVarR, aVar5, aVar4, bVar, wVar, aVar2);
                Collection collection = dVarR.subscriptionCartItems;
                if (collection == null) {
                    collection = EmptyList.f87280a;
                }
                arrayList5.addAll(collection);
                Collection collection2 = dVarR.removedSubscriptionPlanId;
                if (collection2 == null) {
                    collection2 = EmptyList.f87280a;
                }
                linkedHashSet.addAll(collection2);
                set.getClass();
                boolean zContains = set.contains(mroCartEntry.getContext().getRestaurantId());
                in.swiggy.android.repositories.cart.impl.c cVar = aVar5 instanceof in.swiggy.android.repositories.cart.impl.c ? (in.swiggy.android.repositories.cart.impl.c) aVar5 : null;
                in.swiggy.android.tejas.oldapi.models.cart.v0 v0VarJ0 = cVar != null ? cVar.j0() : null;
                long createdAt = mroCartEntry.getCreatedAt();
                String str5 = zContains ? in.swiggy.android.tejas.oldapi.models.cart.d0.STATE_SELECTED : in.swiggy.android.tejas.oldapi.models.cart.d0.STATE_UNSELECTED;
                String str6 = dVarR.mRestaurantId;
                String str7 = str6 == null ? "" : str6;
                String str8 = dVarR.mRestaurantName;
                String str9 = str8 == null ? "" : str8;
                in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO = mroCartEntry.getCart().o();
                String strB = m0VarO != null ? m0VarO.b() : null;
                String str10 = dVarR.mParentRestaurantId;
                String str11 = dVarR.pSegmentId;
                String str12 = (v0VarJ0 == null || (str3 = v0VarJ0.cartId) == null || StringsKt.T(str3)) ? null : str3;
                String str13 = (v0VarJ0 == null || (str2 = v0VarJ0.cartId) == null || StringsKt.T(str2)) ? null : str2;
                String str14 = (v0VarJ0 == null || (str = v0VarJ0.originalCartId) == null || StringsKt.T(str)) ? null : str;
                boolean zG = aVar5.G();
                List list3 = dVarR.mCartItems;
                if (list3 == null) {
                    list3 = EmptyList.f87280a;
                }
                List list4 = list3;
                String str15 = dVarR.mCouponCode;
                String str16 = dVarR.orderComment;
                String str17 = dVarR.cutleryComments;
                long j2 = dVarR.date;
                in.swiggy.android.repositories.cart.data.a aVar6 = aVar5.f62754a;
                Address address = aVar6.o;
                String str18 = dVarR.slaOption;
                String str19 = dVarR.customerSelectedSlaOption;
                boolean z = dVarR.deliveryTypeOptIn;
                Map<String, String> map2 = dVarR.cartSavedPreferences;
                List<in.swiggy.android.tejas.oldapi.models.cart.i> list5 = dVarR.cartUpdateCouponRequest;
                Map<String, String> map3 = dVarR.cartContinuityState;
                in.swiggy.android.tejas.oldapi.models.cart.a aVar7 = dVarR.adsCartVoucherCrossSellWidget;
                FlowContext flowContext2 = aVar5.f62764l;
                LinkedHashMap<String, Integer> linkedHashMap = aVar6.f62739c;
                if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                    flowContext = flowContext2;
                    map = map3;
                    arrayList2 = new ArrayList();
                } else {
                    arrayList2 = new ArrayList();
                    Iterator<Map.Entry<String, Integer>> it3 = aVar5.f62754a.f62739c.entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry<String, Integer> next = it3.next();
                        if (next.getKey() != null && next.getValue() != null && next.getValue().intValue() > 0) {
                            arrayList2.add(new in.swiggy.android.tejas.oldapi.models.cart.x(next.getKey(), next.getValue().intValue()));
                            it3 = it3;
                            map3 = map3;
                            flowContext2 = flowContext2;
                        }
                    }
                    flowContext = flowContext2;
                    map = map3;
                }
                d0Var = new in.swiggy.android.tejas.oldapi.models.cart.d0(Long.valueOf(createdAt), str5, str7, str9, str10, str11, str12, str13, str14, zG ? 1 : 0, list4, str15, str16, str17, j2, address, str18, str19, z, map2, list5, map, aVar7, strB, (!in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags) || arrayList2.isEmpty()) ? null : arrayList2, flowContext, -117440512);
            }
            if (d0Var != null) {
                arrayList6.add(d0Var);
            }
            aVar4 = aVar;
            set = set;
        }
        in.swiggy.android.tejas.oldapi.models.cart.e eVar = new in.swiggy.android.tejas.oldapi.models.cart.e();
        if (com.facebook.appevents.f.b) {
            in.swiggy.koordinates.core.e eVarF = aVar2.f();
            if (eVarF != null) {
                double d2 = eVarF.b;
                double d3 = eVarF.f85061a;
                if (d3 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    eVar.a(Double.valueOf(d3));
                    eVar.b(Double.valueOf(d2));
                }
            }
        } else {
            in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
            eVar.a(Double.valueOf(eVar2.f85061a));
            eVar.b(Double.valueOf(eVar2.b));
        }
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).p();
        listP.getClass();
        String strL = in.swiggy.android.utils.toolargetool.d.l(bVar, listP);
        in.swiggy.koordinates.core.e eVar3 = (!wVar.e(strL != null ? strL : "") || (aVar3 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue()) == null) ? null : aVar3.f84847a;
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (hashSet.add(((in.swiggy.android.tejas.oldapi.models.cart.d1) obj2).getPlanID())) {
                arrayList7.add(obj2);
            }
        }
        List listE0 = CollectionsKt.E0(linkedHashSet);
        String strL2 = l(mroParentCartMetadata != null ? mroParentCartMetadata.getCartAddressId() : null, bVar);
        Double dValueOf = eVar3 != null ? Double.valueOf(eVar3.f85061a) : null;
        Double dValueOf2 = eVar3 != null ? Double.valueOf(eVar3.b) : null;
        in.swiggy.android.tejas.feature.irctc.b bVarB = com.facebook.appevents.f.b ? aVar2.b() : null;
        if (mroParentCartMetadata == null || (cartType = mroParentCartMetadata.getCartType()) == null) {
            cartType = "REGULAR";
        }
        in.swiggy.android.tejas.oldapi.models.cart.c cartJourneyCtx = mroParentCartMetadata != null ? mroParentCartMetadata.getCartJourneyCtx() : null;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails = mroParentCartMetadata != null ? mroParentCartMetadata.getTipDetails() : null;
        List<String> selectedDeliveryInstructions = mroParentCartMetadata != null ? mroParentCartMetadata.getSelectedDeliveryInstructions() : null;
        String couponCode = mroParentCartMetadata != null ? mroParentCartMetadata.getCouponCode() : null;
        List<in.swiggy.android.tejas.oldapi.models.cart.i> cartUpdateCouponRequest = mroParentCartMetadata != null ? mroParentCartMetadata.getCartUpdateCouponRequest() : null;
        Map<String, String> cartSavedPreferences = in.swiggy.android.widget.rxcards.viewmodels.rig.o.F(iFeatureFlags) ? mroParentCartMetadata != null ? mroParentCartMetadata.getCartSavedPreferences() : null : null;
        String cartId = mroParentCartMetadata != null ? mroParentCartMetadata.getCartId() : null;
        String cartId2 = mroParentCartMetadata != null ? mroParentCartMetadata.getCartId() : null;
        String originalCartId = mroParentCartMetadata != null ? mroParentCartMetadata.getOriginalCartId() : null;
        boolean zIsIncognitoCart = mroParentCartMetadata != null ? mroParentCartMetadata.isIncognitoCart() : false;
        Integer numIsCouponValid = mroParentCartMetadata != null ? mroParentCartMetadata.isCouponValid() : null;
        String discountMessage = mroParentCartMetadata != null ? mroParentCartMetadata.getDiscountMessage() : null;
        String discountMessageType = mroParentCartMetadata != null ? mroParentCartMetadata.getDiscountMessageType() : null;
        return new in.swiggy.android.tejas.oldapi.models.cart.b0(arrayList6, arrayList, strL2, cartType, zIsIncognitoCart, eVar, dValueOf, dValueOf2, tipDetails, couponCode, cartUpdateCouponRequest, cartSavedPreferences, mroParentCartMetadata != null ? mroParentCartMetadata.getAdsCartVoucherCrossSellWidget() : null, arrayList7, listE0, mroParentCartMetadata != null ? mroParentCartMetadata.getAddressNudgeCheck() : false, cartJourneyCtx, selectedDeliveryInstructions, bVarB, numIsCouponValid, discountMessage, discountMessageType, cartId, cartId2, originalCartId, 60309552, 1022);
    }

    public static final void h(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void i(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void j(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            com.google.gson.internal.c.i(i4, defpackage.w.u("fromIndex: ", ", toIndex: ", i2, i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final void k(androidx.sqlite.a aVar) {
        aVar.getClass();
        ListBuilder listBuilderB = kotlin.collections.z.b();
        androidx.sqlite.c cVarU1 = aVar.u1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cVarU1.s1()) {
            try {
                listBuilderB.add(cVarU1.R0(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(cVarU1, th);
                    throw th2;
                }
            }
        }
        com.google.android.gms.dynamite.f.S(cVarU1, null);
        ListIterator listIterator = kotlin.collections.z.a(listBuilderB).listIterator(0);
        while (true) {
            kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
            if (!dVar.hasNext()) {
                return;
            }
            String str = (String) dVar.next();
            if (kotlin.text.x.x(str, "room_fts_content_sync_", false)) {
                in.swiggy.android.network.interceptors.v.k(aVar, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static String l(String str, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        String strO = com.bumptech.glide.e.o(bVar);
        if (strO == null || StringsKt.T(strO)) {
            strO = null;
        }
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return strO;
    }

    public static final String n(in.swiggy.android.dls.compose.superbutton.y yVar, String str, androidx.compose.runtime.i0 i0Var) {
        yVar.getClass();
        i0Var.j0(870700777);
        StringBuilder sb = new StringBuilder(yVar.f44526h);
        if (str != null && !(yVar.f44521c instanceof in.swiggy.android.dls.compose.superbutton.c)) {
            sb.append(",");
            sb.append(str);
        }
        sb.append(",");
        sb.append(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.full_width_button_accessibility_class_name));
        String str2 = yVar.f44527i;
        if (str2 != null) {
            sb.append(",");
            sb.append(str2);
        }
        String string = sb.toString();
        i0Var.s(false);
        return string;
    }

    public static BookingCardListFragment o() {
        return new BookingCardListFragment();
    }

    public static CombinedInventoryFragment p() {
        return new CombinedInventoryFragment();
    }

    public static in.swiggy.android.tejas.oldapi.models.cart.d r(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.repositories.cart.impl.a aVar2, IFeatureFlags iFeatureFlags, Integer num) {
        List<in.swiggy.android.tejas.oldapi.models.cart.d1> list;
        sharedPreferences.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        if (num == null) {
            int i2 = sharedPreferences.getInt("planID", 0);
            if (i2 == 0 || !((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
                aVar2.f62754a.t = 0;
            } else {
                aVar2.f62754a.t = i2;
            }
            return ((in.swiggy.android.repositories.cart.impl.c) aVar2).I0();
        }
        in.swiggy.android.tejas.oldapi.models.cart.d dVarI0 = ((in.swiggy.android.repositories.cart.impl.c) aVar2).I0();
        int iIntValue = num.intValue();
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).T();
        List<in.swiggy.android.tejas.oldapi.models.cart.d1> list2 = dVarI0.subscriptionCartItems;
        if (list2 != null) {
            list2.clear();
        }
        if (iIntValue != 0 && zT && (list = dVarI0.subscriptionCartItems) != null) {
            in.swiggy.android.tejas.oldapi.models.cart.d1 d1Var = new in.swiggy.android.tejas.oldapi.models.cart.d1();
            d1Var.b(num);
            d1Var.c();
            list.add(d1Var);
        }
        return dVarI0;
    }

    public static final ResolvedTextDirection s(androidx.compose.ui.text.x0 x0Var, int i2) {
        androidx.compose.ui.text.w0 w0Var = x0Var.f8700a;
        androidx.compose.ui.text.x xVar = x0Var.b;
        if (w0Var.f8684a.b.length() != 0) {
            int iD = xVar.d(i2);
            if ((i2 != 0 && iD == xVar.d(i2 - 1)) || (i2 != w0Var.f8684a.b.length() && iD == xVar.d(i2 + 1))) {
                return x0Var.a(i2);
            }
        }
        return x0Var.h(i2);
    }

    public static Intent t(String str, String str2) {
        str.getClass();
        str2.getClass();
        String strN = defpackage.w.n("https://api.whatsapp.com/send?phone=+91", str2, "&text=", URLEncoder.encode(str, "UTF-8"));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(strN));
        intent.setPackage("com.whatsapp");
        return intent;
    }

    public static final void u(in.swiggy.android.listingkit.interfaces.k kVar, String str, String str2, Function1 function1) {
        String strT;
        List<String> listPathSegments;
        String strHost;
        kVar.getClass();
        str.getClass();
        String strSubstring = "";
        String str3 = str2 == null ? "" : str2;
        if (kotlin.text.x.x(str3, "swiggy://", false)) {
            strT = kotlin.text.x.t(str3, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(str3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(str3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(str3, "toing://", false)) {
            strT = kotlin.text.x.t(str3, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(str3, "instamart://", false) ? kotlin.text.x.t(str3, "instamart://", "https://www.swiggy.com/", false) : str3;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(str3, "swiggy://", false) || kotlin.text.x.x(str3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str3, "instamart://", false) || kotlin.text.x.x(str3, "swiggydiners://", false) || kotlin.text.x.x(str3, "toing://", false)) {
            try {
                int length = str3.length();
                int iQ = StringsKt.Q(str3, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str3.charAt(iQ + 1) == '/' && str3.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str3.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    strSubstring = str3.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (strHost = httpUrlV.getHost()) != null) {
            strSubstring = strHost;
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        if (strSubstring.equals("pageRefresh")) {
            function1.invoke(str2);
        } else {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, str, str2, null, 4);
        }
    }

    public static boolean v(IFeatureFlags iFeatureFlags, String str) {
        if (!com.airbnb.lottie.compose.a.C(iFeatureFlags, "wp_invalid_discovery_deeplink_handling_enabled", true) || str == null || StringsKt.T(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(StringsKt.u0(str).toString());
            if (!kotlin.text.x.q(uri.getHost(), "discovery", true)) {
                return false;
            }
            String query = uri.getQuery();
            if (query != null && !StringsKt.T(query)) {
                return false;
            }
            String path = uri.getPath();
            return path == null || StringsKt.T(path) || Intrinsics.e(uri.getPath(), RemoteSettings.FORWARD_SLASH_STRING);
        } catch (Exception unused) {
            return false;
        }
    }

    public static ArrayList w(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            Object obj = jSONArray.get(i2);
            if (obj instanceof JSONObject) {
                arrayList.add(x((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                arrayList.add(w((JSONArray) obj));
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static HashMap x(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                map.put(next, x((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                map.put(next, w((JSONArray) obj));
            } else {
                map.put(next, obj);
            }
        }
        return map;
    }

    public static void y(Activity activity) {
        activity.getClass();
        activity.startActivity(new Intent(activity, (Class<?>) SettingsActivity.class));
    }

    public static MapBuilder z(MenuRoute menuRoute) {
        menuRoute.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        String str = menuRoute.c0;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                mapBuilder.put("source-widget-id", str);
            }
        }
        MapBuilder mapBuilder2 = new MapBuilder();
        String str2 = menuRoute.T;
        if (str2 != null) {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null) {
            }
        }
        String str3 = menuRoute.U;
        if (str3 != null) {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 != null) {
            }
        }
        String str4 = menuRoute.V;
        if (str4 != null) {
            if (StringsKt.T(str4)) {
                str4 = null;
            }
            if (str4 != null) {
            }
        }
        Long l2 = menuRoute.W;
        if (l2 != null) {
            Long l3 = l2.longValue() > 0 ? l2 : null;
            if (l3 != null) {
                mapBuilder2.put("menuComparisonFixtureDelayMs", String.valueOf(l3.longValue()));
            }
        }
        mapBuilder.putAll(mapBuilder2.b());
        return mapBuilder.b();
    }

    public abstract String m();

    public KeyFactory q() throws JoseException {
        String strM = m();
        try {
            return KeyFactory.getInstance(strM);
        } catch (NoSuchAlgorithmException e2) {
            org.jose4j.jwe.h.j("Couldn't find ", strM, " KeyFactory! ", e2);
            return null;
        } catch (NoSuchProviderException e3) {
            throw new JoseException("Cannot get KeyFactory instance with provider null", e3);
        }
    }
}
