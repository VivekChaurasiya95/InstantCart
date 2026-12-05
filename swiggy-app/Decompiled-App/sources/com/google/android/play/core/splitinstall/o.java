package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.activity.j0;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.o1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.v0;
import androidx.compose.ui.text.x;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.work.ExistingWorkPolicy;
import androidx.work.e0;
import androidx.work.t;
import androidx.work.u;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.gms.ads.y;
import com.google.android.play.core.splitinstall.o;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.commonapp.search.compose.result.p0;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextGradient;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.services.SyncSettingsWorker;
import in.swiggy.android.swiggylynx.model.address.edit.AddressFormLynxConfig;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.FormField;
import in.swiggy.android.swiggylynx.model.address.edit.LynxAddressData;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static com.google.android.material.snackbar.e f22828a = null;
    public static boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final defpackage.a f22829c = new defpackage.a(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f22830d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static float f22831e = 0.8f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f22832f = 0.65f;

    public static final String A(in.swiggy.klytics.model.common.f fVar) {
        return fVar.f84611a + ',' + fVar.f84612c;
    }

    public static AddressFormConfiguration B(EditAddressRequestPayload editAddressRequestPayload) {
        editAddressRequestPayload.getClass();
        AddressFormLynxConfig addressFormLynxConfig = editAddressRequestPayload.f64886e;
        List list = editAddressRequestPayload.b;
        if (addressFormLynxConfig != null) {
            Boolean bool = addressFormLynxConfig.f64876a;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            Boolean bool2 = addressFormLynxConfig.b;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
            Boolean bool3 = addressFormLynxConfig.f64877c;
            return new AddressFormConfiguration(zBooleanValue, zBooleanValue2, false, false, false, false, false, false, false, false, false, false, bool3 != null ? bool3.booleanValue() : true, 0, 12284, null);
        }
        boolean zContains = list.contains(FormField.ADDRESS_LINE_1);
        boolean zContains2 = list.contains(FormField.ADDRESS_LINE_2);
        FormField formField = FormField.INSTRUCTIONS;
        boolean zContains3 = list.contains(formField);
        boolean z = editAddressRequestPayload.f64884c == formField;
        boolean zContains4 = list.contains(FormField.NAME);
        boolean zContains5 = list.contains(FormField.MOBILE);
        FormField formField2 = FormField.ANNOTATIONS;
        return new AddressFormConfiguration(zContains, zContains2, zContains3, false, z, zContains4, zContains5, list.contains(formField2), false, false, false, list.contains(formField2), false, in.swiggy.android.addresskit.b.add_address_color_disabled, 5888, null);
    }

    public static DineoutRestaurantDetailFragment C() {
        return new DineoutRestaurantDetailFragment();
    }

    public static ShoppingListGenericPopup D(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        ShoppingListGenericPopup shoppingListGenericPopup = new ShoppingListGenericPopup();
        Bundle bundleG = a1.g("arg_header_text", str, "arg_description_text", str2);
        bundleG.putString("arg_primary_button_text", str3);
        bundleG.putString("arg_secondary_button_text", str4);
        shoppingListGenericPopup.setArguments(bundleG);
        return shoppingListGenericPopup;
    }

    public static final int E(x xVar, long j2, r2 r2Var) {
        float fG = r2Var != null ? r2Var.g() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i2 = (int) (4294967295L & j2);
        int iE = xVar.e(Float.intBitsToFloat(i2));
        if (Float.intBitsToFloat(i2) < xVar.f(iE) - fG || Float.intBitsToFloat(i2) > xVar.b(iE) + fG) {
            return -1;
        }
        int i3 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i3) < (-fG) || Float.intBitsToFloat(i3) > xVar.f8695d + fG) {
            return -1;
        }
        return iE;
    }

    public static final in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a F(d0 d0Var, in.swiggy.android.compass.defaulting.d dVar, in.swiggy.android.feature.location.a aVar, in.swiggy.koordinates.compass.core.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2, io.reactivex.processors.a aVar3, in.swiggy.android.discovery.pageskeleton.request.b bVar2, in.swiggy.android.analytics.newrelic.b bVar3, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, in.swiggy.android.fragmentservices.impl.e eVar, in.swiggy.android.eventMigration.b bVar4, Function0 function0, Function0 function1, in.swiggy.android.tejas.feature.home.launchconfig.d dVar2, in.swiggy.android.feature.fingerprint.bureau.a aVar4, IFeatureFlags iFeatureFlags) {
        d0Var.getClass();
        dVar.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar2.getClass();
        bVar3.getClass();
        mutableLiveData.getClass();
        mutableLiveData2.getClass();
        eVar.getClass();
        bVar4.getClass();
        dVar2.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        return new in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a(d0Var, dVar, aVar, bVar, sharedPreferences, aVar2, aVar3, bVar2, bVar3, mutableLiveData, mutableLiveData2, eVar, bVar4, function0, function1, dVar2, aVar4, iFeatureFlags);
    }

    public static String G(Destination destination) {
        String strA;
        String strB;
        String str = "Location";
        if (!com.google.android.play.core.appupdate.b.v0(destination != null ? destination.getAnnotation() : null)) {
            if (com.google.android.play.core.appupdate.b.v0(destination != null ? destination.getAddressLine() : null)) {
                if (destination != null && (strA = destination.getAddressLine()) != null) {
                    str = strA;
                }
                return str.substring(0, str.length() <= 30 ? str.length() : 30);
            }
        } else if (destination != null && (strB = destination.getAnnotation()) != null) {
            return strB;
        }
        return "Location";
    }

    public static final long H(i1 i1Var, androidx.compose.ui.geometry.c cVar, int i2) {
        m2 m2VarD = i1Var.d();
        x xVar = m2VarD != null ? m2VarD.f4920a.b : null;
        c0 c0VarC = i1Var.c();
        return (xVar == null || c0VarC == null) ? androidx.compose.ui.text.a1.b : xVar.h(cVar.i(c0VarC.x(0L)), i2, v0.b);
    }

    public static int I(int i2) {
        return i2 & 15;
    }

    public static boolean J() {
        String str = Build.MANUFACTURER;
        Locale locale = Locale.ENGLISH;
        return str.toLowerCase(locale).equals("lge") || str.toLowerCase(locale).equals("samsung");
    }

    public static final boolean K(int i2) {
        int type = Character.getType(i2);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean L(int i2) {
        return Character.isWhitespace(i2) || i2 == 160;
    }

    public static final boolean M(int i2) {
        int type;
        return (!L(i2) || (type = Character.getType(i2)) == 14 || type == 13 || i2 == 10) ? false : true;
    }

    public static final void N(PopupWindow popupWindow, View view, int i2, int i3) {
        popupWindow.getClass();
        view.getClass();
        if (!view.isAttachedToWindow() || view.getWindowToken() == null) {
            return;
        }
        try {
            popupWindow.showAsDropDown(view, i2, i3);
        } catch (WindowManager.BadTokenException unused) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        } catch (IllegalStateException unused2) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        }
    }

    public static final void O(PopupWindow popupWindow, View view, int i2, int i3) {
        popupWindow.getClass();
        view.getClass();
        if (!view.isAttachedToWindow() || view.getWindowToken() == null) {
            return;
        }
        try {
            popupWindow.showAtLocation(view, 0, i2, i3);
        } catch (WindowManager.BadTokenException unused) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        } catch (IllegalStateException unused2) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        }
    }

    public static void P(Object obj, LayoutType layoutType) {
        layoutType.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("setting_api_business_line", layoutType.getValue());
        t tVar = new t(SyncSettingsWorker.class);
        androidx.work.g gVar = new androidx.work.g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        tVar.f12388c.f12657e = gVar;
        String str = "SyncSettingsWorker" + layoutType;
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        u uVar = (u) tVar.b();
        existingWorkPolicy.getClass();
        if (obj instanceof androidx.work.multiprocess.p) {
            ((androidx.work.multiprocess.p) obj).b(str, existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c(str, existingWorkPolicy, uVar);
        }
    }

    public static void Q(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            androidx.camera.camera2.internal.compat.a.s(viewGroup, z);
        } else if (b) {
            try {
                androidx.camera.camera2.internal.compat.a.s(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                b = false;
            }
        }
    }

    public static byte[] R(int i2) {
        return new byte[]{(byte) (i2 >>> 24), (byte) ((i2 >>> 16) & 255), (byte) ((i2 >>> 8) & 255), (byte) (i2 & 255)};
    }

    public static final MarketPlaces S(BusinessLineType businessLineType) {
        businessLineType.getClass();
        businessLineType.getClass();
        int i2 = in.swiggy.android.utils.o.f68082a[businessLineType.ordinal()];
        if (i2 == 1) {
            return MarketPlaces.FOOD;
        }
        if (i2 == 2) {
            return MarketPlaces.INSTAMART;
        }
        if (i2 == 3) {
            return MarketPlaces.DINEOUT;
        }
        if (i2 == 4) {
            return MarketPlaces.EVENTS;
        }
        if (i2 == 5) {
            return MarketPlaces.GIFTING;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    public static final void a(in.swiggy.android.dls.compose.filterchip.model.d dVar, UIType uIType, float f2, float f3, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f4;
        UIType uIType2;
        float f5;
        boolean z;
        float f6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1189270658);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(uIType.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.d(f3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
            uIType2 = uIType;
            f5 = f2;
            f4 = f3;
        } else {
            in.swiggy.android.commons.utils.c cVar = dVar.f44273a;
            if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.a) {
                i0Var.j0(377186352);
                in.swiggy.android.dls.compose.filterchip.model.a aVar = (in.swiggy.android.dls.compose.filterchip.model.a) cVar;
                String str = aVar.f44265d;
                i0Var.j0(427810386);
                i0Var.s(false);
                if (StringsKt.T(str)) {
                    f6 = f2;
                    f4 = f3;
                    uIType2 = uIType;
                } else {
                    int i4 = (i3 & 112) | 384;
                    int i5 = i3 << 3;
                    int i6 = i4 | (i5 & 7168) | (i5 & 57344);
                    f6 = f2;
                    f4 = f3;
                    c(aVar.f44265d, uIType, TextColor.TEXT_COLOR_HIGH_EMPHASIS, f6, f4, i0Var, i6);
                    uIType2 = uIType;
                }
                i0Var.s(false);
                f5 = f6;
            } else {
                f4 = f3;
                uIType2 = uIType;
                if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.b) {
                    i0Var.j0(377787938);
                    in.swiggy.android.dls.compose.filterchip.model.b bVar = (in.swiggy.android.dls.compose.filterchip.model.b) cVar;
                    String str2 = bVar.f44266d;
                    if (str2 != null) {
                        z = StringsKt.T(str2) ^ true;
                    }
                    d(bVar.f44267e, z ? 6.0f : f4, i0Var, 0);
                    if (z) {
                        str2.getClass();
                        TextColor textColor = bVar.f44269g;
                        if (textColor == null) {
                            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        }
                        int i7 = i3 << 3;
                        c(str2, uIType2, textColor, f2, f4, i0Var, (i3 & 112) | (i7 & 7168) | (i7 & 57344));
                    }
                    f5 = f2;
                    i0Var.s(false);
                } else {
                    f5 = f2;
                    if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.model.c)) {
                        throw w.y(427808657, i0Var, false);
                    }
                    i0Var.j0(378571277);
                    i0Var.j0(427858660);
                    in.swiggy.android.dls.compose.filterchip.model.c cVar2 = (in.swiggy.android.dls.compose.filterchip.model.c) cVar;
                    in.swiggy.android.widget.multisizemxn.item.n nVar = cVar2.f44272f;
                    if (nVar != null) {
                        e(nVar, i0Var, 0);
                        n1.a(i0Var, n2.s(androidx.compose.ui.n.b, 6.0f));
                    }
                    i0Var.s(false);
                    c(cVar2.f44270d, uIType2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, i0Var, (i3 & 112) | 3456 | ((i3 << 3) & 57344));
                    i0Var.s(false);
                }
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.b(dVar, uIType2, f5, f4, i2);
        }
    }

    public static final void b(UIType uIType, final float f2, final float f3, final long j2, androidx.compose.runtime.m mVar, final int i2) {
        UIType uIType2;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-950263185);
        int i3 = i2 | (i0Var.e(uIType.ordinal()) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.d(f3) ? 256 : 128) | (i0Var.f(j2) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
            uIType2 = uIType;
        } else {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            uIType2 = uIType;
            q qVarJ = y.j(androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, f2), uIType2 == UIType.DEFAULT ? 13.0f : 24.0f), androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), f3);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(346922645);
            if (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                int i4 = in.swiggy.android.dls.compose.filterchip.g.f44256a[uIType2.ordinal()];
                if (i4 == 1) {
                    z = false;
                    i0Var.j0(346925080);
                    k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.swiggy_ai_cross, i0Var, 0), null, n2.g(n2.s(nVar, 12.0f), 24.0f), a0.f7015k, i0Var, 3504, 0);
                    i0Var.s(false);
                } else {
                    if (i4 != 2) {
                        throw w.y(346923782, i0Var, false);
                    }
                    i0Var.j0(346934494);
                    z = false;
                    k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, i0Var, 0), null, n2.g(n2.s(nVar, 12.0f), 13.0f), j2, i0Var, (i3 & 7168) | 432, 0);
                    i0Var.s(false);
                }
            } else {
                z = false;
            }
            i0Var.s(z);
            i0Var.s(true);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final UIType uIType3 = uIType2;
            y1VarW.f6839d = new Function2(f2, f3, j2, i2) { // from class: in.swiggy.android.dls.compose.filterchip.a
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f44202c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f44203d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(1);
                    o.b(this.f44201a, this.b, this.f44202c, this.f44203d, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final String str, final UIType uIType, TextColor textColor, float f2, float f3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final TextColor textColor2;
        float f4;
        float f5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2082760182);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(uIType.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.d(f3) ? 16384 : 8192;
        }
        int i4 = i3;
        if ((i4 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
            textColor2 = textColor;
            f4 = f2;
            f5 = f3;
        } else if (uIType == UIType.SWIGGY_AI) {
            i0Var.j0(1884148913);
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, new in.swiggy.android.dls.textview.u(TextGradient.SWIGGY_AI), null, null, i0Var, (i4 & 14) | 432, 0, 7152);
            i0Var.s(false);
            textColor2 = textColor;
            f4 = f2;
            f5 = f3;
        } else {
            i0Var.j0(1884558020);
            textColor2 = textColor;
            f4 = f2;
            long jK = androidx.compose.ui.graphics.i0.k(f4, androidx.compose.ui.text.android.k.e(textColor2, i0Var), androidx.compose.ui.text.android.k.e(TextColor.COLOR_PRIMARY, i0Var));
            boolean z = ((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity;
            f5 = f3;
            com.facebook.internal.x.e(z, androidx.compose.runtime.internal.g.d(-868292480, new in.swiggy.android.dls.compose.filterchip.f(f5, str, com.facebook.internal.x.P(b1.b(androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_REGULAR, i0Var), jK, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926), true, z, i0Var, 48)), i0Var), i0Var, 48, 0);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final float f6 = f4;
            final float f7 = f5;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.filterchip.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    o.c(str, uIType, textColor2, f6, f7, (m) obj, j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(in.swiggy.android.widget.multisizemxn.item.n nVar, float f2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1572394065);
        int i3 = 0;
        if ((((i0Var.g(nVar) ? 4 : 2) | i2 | (i0Var.d(f2) ? 32 : 16)) & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            boolean z = nVar instanceof in.swiggy.android.dls.compose.filterchip.model.e;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(-2016497092);
                Drawable drawable = (Drawable) ((in.swiggy.android.dls.compose.filterchip.model.e) nVar).b.invoke(kotlin.jvm.internal.m.s0(context));
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight < 1) {
                    intrinsicHeight = 1;
                }
                float fN0 = dVar.n0(intrinsicHeight);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                k1.a(new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7)), n2.p(nVar2, dVar.n0(intrinsicWidth >= 1 ? intrinsicWidth : 1), fN0), a0.f7015k, i0Var, 3120, 0);
                if (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                    n1.a(i0Var, n2.s(nVar2, f2));
                }
                i0Var.s(false);
            } else {
                if (!(nVar instanceof in.swiggy.android.dls.compose.filterchip.model.f)) {
                    throw w.y(-757785570, i0Var, false);
                }
                i0Var.j0(-2015786975);
                in.swiggy.android.dls.compose.filterchip.model.f fVar = (in.swiggy.android.dls.compose.filterchip.model.f) nVar;
                com.payu.crashlogger.e.f(fVar.b, fVar.f44277c, dVar.S(24.0f), fVar.f44278d ? 18.0f : 24.0f, i0Var, 0);
                if (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                    n1.a(i0Var, n2.s(nVar2, f2));
                }
                i0Var.s(false);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.d(nVar, f2, i2, i3);
        }
    }

    public static final void e(in.swiggy.android.widget.multisizemxn.item.n nVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(551382144);
        int i3 = 0;
        if ((((i0Var.g(nVar) ? 4 : 2) | i2) & 3) == 2 && i0Var.I()) {
            i0Var.c0();
        } else {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            if (nVar instanceof in.swiggy.android.dls.compose.filterchip.model.e) {
                i0Var.j0(-2024267651);
                Drawable drawable = (Drawable) ((in.swiggy.android.dls.compose.filterchip.model.e) nVar).b.invoke(kotlin.jvm.internal.m.s0(context));
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight < 1) {
                    intrinsicHeight = 1;
                }
                float fN0 = dVar.n0(intrinsicHeight);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                k1.a(new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7)), n2.p(androidx.compose.ui.n.b, dVar.n0(intrinsicWidth >= 1 ? intrinsicWidth : 1), fN0), a0.f7015k, i0Var, 3120, 0);
                i0Var.s(false);
            } else {
                if (!(nVar instanceof in.swiggy.android.dls.compose.filterchip.model.f)) {
                    throw w.y(1597268254, i0Var, false);
                }
                i0Var.j0(-2023731599);
                in.swiggy.android.dls.compose.filterchip.model.f fVar = (in.swiggy.android.dls.compose.filterchip.model.f) nVar;
                com.payu.crashlogger.e.f(fVar.b, fVar.f44277c, dVar.S(24.0f), 16.0f, i0Var, 3072);
                i0Var.s(false);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.c(nVar, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0309  */
    /* JADX WARN: Code duplicated, block: B:103:0x030d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0311  */
    /* JADX WARN: Code duplicated, block: B:106:0x0313  */
    /* JADX WARN: Code duplicated, block: B:110:0x0324  */
    /* JADX WARN: Code duplicated, block: B:114:0x0352  */
    /* JADX WARN: Code duplicated, block: B:117:0x0388  */
    /* JADX WARN: Code duplicated, block: B:118:0x038c  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:128:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:133:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d8  */
    public static final void f(in.swiggy.android.dls.compose.filterchip.model.d dVar, boolean z, q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        q qVar2;
        int i4;
        long jA;
        long jM1;
        long jF;
        boolean z2;
        y2 y2Var;
        boolean z3;
        String string;
        String strA;
        boolean zG;
        Object objU;
        int i5;
        boolean z4;
        boolean z5;
        boolean zI;
        Object objU2;
        boolean zG2;
        Object objU3;
        int iHashCode;
        Function0 function0;
        Function2 function2;
        int iHashCode2;
        i0 i0Var;
        q qVar3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1534573154);
        int i6 = i2 | (i0Var2.g(dVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i6 |= i0Var2.h(z) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i6 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i6 | (i0Var2.g(qVar2) ? 256 : 128);
        }
        int i8 = i4;
        if ((i8 & 147) == 146 && i0Var2.I()) {
            i0Var2.c0();
            qVar3 = qVar2;
            i0Var = i0Var2;
            z2 = z;
        } else {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVar4 = i7 != 0 ? nVar : qVar2;
            int iB = kotlin.math.c.b(280.0f);
            i0Var2.j0(1849434622);
            Object objU4 = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU4 == w0Var) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
            i0Var2.s(false);
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var2);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            UIType uIType = dVar.f44275d;
            boolean z6 = z && dVar.f44274c;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) h1VarB.getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "chip_scale", null, i0Var2, 3120, 20);
            if (z) {
                i0Var2.j0(1551048204);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jA = wVar.X();
                i0Var2.s(false);
            } else {
                i0Var2.j0(1551050035);
                i0Var2.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            y2 y2VarA = o1.a(jA, androidx.compose.animation.core.c.i(iB, 0, null, 6), "chip_bg", i0Var2, 384, 8);
            if (z) {
                i0Var2.j0(1551056553);
                i0Var2.j0(468356887);
                jM1 = com.airbnb.lottie.compose.a.D(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(1551058288);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jM1 = wVar2.m1();
                i0Var2.s(false);
            }
            y2 y2VarA2 = o1.a(jM1, androidx.compose.animation.core.c.i(iB, 0, null, 6), "chip_border", i0Var2, 384, 8);
            y2 y2VarA3 = androidx.compose.animation.core.e.a(z6 ? 12.0f : 0.0f, androidx.compose.animation.core.c.i(iB, 0, null, 6), "cross_width", i0Var2, 384, 8);
            y2 y2VarB2 = androidx.compose.animation.core.e.b(z6 ? 1.0f : 0.0f, androidx.compose.animation.core.c.i(iB, 0, null, 6), "cross_alpha", null, i0Var2, 3072, 20);
            if (z) {
                i0Var2.j0(1551084809);
                i0Var2.j0(468356887);
                jF = com.airbnb.lottie.compose.a.D(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(1551086545);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jF = wVar3.f();
                i0Var2.s(false);
            }
            y2 y2VarA4 = o1.a(jF, androidx.compose.animation.core.c.i(iB, 0, null, 6), "cross_tint", i0Var2, 384, 8);
            y2 y2VarA5 = androidx.compose.animation.core.e.a(z6 ? 6.0f : 0.0f, androidx.compose.animation.core.c.i(iB, 0, null, 6), "content_end", i0Var2, 384, 8);
            y2 y2VarB3 = androidx.compose.animation.core.e.b(z ? 1.0f : 0.0f, androidx.compose.animation.core.c.i(iB, 0, null, 6), "label_progress", null, i0Var2, 3072, 20);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            int i9 = i8 & 112;
            q qVarY = com.google.common.util.concurrent.c.y(uIType, z, ((a0) y2VarA.getValue()).f7017a, ((a0) y2VarA2.getValue()).f7017a, i0Var2, i9);
            z2 = z;
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.inline_chip_accessibility_class_name);
            StringBuilder sb = new StringBuilder();
            in.swiggy.android.commons.utils.c cVar = dVar.f44273a;
            if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.a) {
                sb.append(((in.swiggy.android.dls.compose.filterchip.model.a) cVar).f44265d);
            } else {
                if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.b) {
                    in.swiggy.android.dls.compose.filterchip.model.b bVar = (in.swiggy.android.dls.compose.filterchip.model.b) cVar;
                    String str = bVar.f44266d;
                    sb.append(bVar.f44268f);
                    if (str != null) {
                        y2Var = y2VarB3;
                        z3 = true;
                        if (!StringsKt.T(str)) {
                            sb.append(" ".concat(str));
                        }
                    }
                } else {
                    y2Var = y2VarB3;
                    z3 = true;
                    if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.model.c)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    sb.append(((in.swiggy.android.dls.compose.filterchip.model.c) cVar).f44270d);
                }
                sb.append(" " + strA2);
                string = sb.toString();
                if (z2) {
                    i0Var2.j0(1551140485);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.inline_chip_accessibility_cta_clear_filter);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(1551143205);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.inline_chip_accessibility_cta_apply_filter);
                    i0Var2.s(false);
                }
                String str2 = strA;
                i0Var2.j0(5004770);
                zG = i0Var2.g(y2VarB);
                objU = i0Var2.U();
                if (zG || objU == w0Var) {
                    objU = new defpackage.r(y2VarB, 10);
                    i0Var2.t0(objU);
                }
                i0Var2.s(false);
                q qVarA = androidx.compose.ui.draw.n.a(n2.g(androidx.compose.ui.graphics.i0.h(qVar4, (Function1) objU), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.filter_chip_new_height)).then(qVarY), fVarB);
                i0Var2.j0(-1746271574);
                i5 = i8 & 14;
                if (i5 == 4) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                if (i9 == 32) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
                zI = z5 | z4 | i0Var2.i(view);
                objU2 = i0Var2.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new in.swiggy.address.v5.ui.map.j(dVar, z2, view, 4);
                    i0Var2.t0(objU2);
                }
                i0Var2.s(false);
                q qVarI = androidx.compose.foundation.p.i(qVarA, lVar, null, false, str2, null, (Function0) objU2, 20);
                i0Var2.j0(5004770);
                zG2 = i0Var2.g(string);
                objU3 = i0Var2.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new androidx.compose.material.i1(string, 25);
                    i0Var2.t0(objU3);
                }
                i0Var2.s(false);
                q qVarA2 = androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode))) {
                    w.A(iHashCode, i0Var2, iHashCode, function2);
                }
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
                q qVarZ = n2.z(nVar, null, 3);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarZ);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode2))) {
                    w.A(iHashCode2, i0Var2, iHashCode2, function2);
                }
                androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
                n1.a(i0Var2, n2.s(nVar, 12.0f));
                a(dVar, uIType, ((Number) y2Var.getValue()).floatValue(), ((androidx.compose.ui.unit.g) y2VarA5.getValue()).f8729a, i0Var2, i5);
                b(uIType, ((androidx.compose.ui.unit.g) y2VarA3.getValue()).f8729a, ((Number) y2VarB2.getValue()).floatValue(), ((a0) y2VarA4.getValue()).f7017a, i0Var2, 0);
                i0Var = i0Var2;
                n1.a(i0Var, n2.s(nVar, 12.0f));
                i0Var.s(true);
                i0Var.s(true);
                qVar3 = qVar4;
            }
            y2Var = y2VarB3;
            z3 = true;
            sb.append(" " + strA2);
            string = sb.toString();
            if (z2) {
                i0Var2.j0(1551140485);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.inline_chip_accessibility_cta_clear_filter);
                i0Var2.s(false);
            } else {
                i0Var2.j0(1551143205);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.inline_chip_accessibility_cta_apply_filter);
                i0Var2.s(false);
            }
            String str3 = strA;
            i0Var2.j0(5004770);
            zG = i0Var2.g(y2VarB);
            objU = i0Var2.U();
            if (zG) {
                objU = new defpackage.r(y2VarB, 10);
                i0Var2.t0(objU);
            } else {
                objU = new defpackage.r(y2VarB, 10);
                i0Var2.t0(objU);
            }
            i0Var2.s(false);
            q qVarA3 = androidx.compose.ui.draw.n.a(n2.g(androidx.compose.ui.graphics.i0.h(qVar4, (Function1) objU), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.filter_chip_new_height)).then(qVarY), fVarB);
            i0Var2.j0(-1746271574);
            i5 = i8 & 14;
            if (i5 == 4) {
                z4 = z3;
            } else {
                z4 = false;
            }
            if (i9 == 32) {
                z5 = z3;
            } else {
                z5 = false;
            }
            zI = z5 | z4 | i0Var2.i(view);
            objU2 = i0Var2.U();
            if (zI) {
                objU2 = new in.swiggy.address.v5.ui.map.j(dVar, z2, view, 4);
                i0Var2.t0(objU2);
            } else {
                objU2 = new in.swiggy.address.v5.ui.map.j(dVar, z2, view, 4);
                i0Var2.t0(objU2);
            }
            i0Var2.s(false);
            q qVarI2 = androidx.compose.foundation.p.i(qVarA3, lVar, null, false, str3, null, (Function0) objU2, 20);
            i0Var2.j0(5004770);
            zG2 = i0Var2.g(string);
            objU3 = i0Var2.U();
            if (zG2) {
                objU3 = new androidx.compose.material.i1(string, 25);
                i0Var2.t0(objU3);
            } else {
                objU3 = new androidx.compose.material.i1(string, 25);
                i0Var2.t0(objU3);
            }
            i0Var2.s(false);
            q qVarA4 = androidx.compose.ui.semantics.r.a(qVarI2, (Function1) objU3);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarA4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function7);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S) {
                w.A(iHashCode, i0Var2, iHashCode, function2);
            } else {
                w.A(iHashCode, i0Var2, iHashCode, function2);
            }
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
            q qVarZ2 = n2.z(nVar, null, 3);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarZ2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function6);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function7);
            if (i0Var2.S) {
                w.A(iHashCode2, i0Var2, iHashCode2, function2);
            } else {
                w.A(iHashCode2, i0Var2, iHashCode2, function2);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function8);
            n1.a(i0Var2, n2.s(nVar, 12.0f));
            a(dVar, uIType, ((Number) y2Var.getValue()).floatValue(), ((androidx.compose.ui.unit.g) y2VarA5.getValue()).f8729a, i0Var2, i5);
            b(uIType, ((androidx.compose.ui.unit.g) y2VarA3.getValue()).f8729a, ((Number) y2VarB2.getValue()).floatValue(), ((a0) y2VarA4.getValue()).f7017a, i0Var2, 0);
            i0Var = i0Var2;
            n1.a(i0Var, n2.s(nVar, 12.0f));
            i0Var.s(true);
            i0Var.s(true);
            qVar3 = qVar4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.m(dVar, z2, qVar3, i2, i3, 1);
        }
    }

    public static final void g(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(957713953);
        int i3 = 2;
        int i4 = (i0Var.g(str) ? 4 : 2) | i2;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            kotlin.jvm.internal.u.b(com.facebook.appevents.codeless.i.L(n2.f3607c, 1.0f), null, androidx.compose.ui.graphics.i0.c(3875536895L), 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(1286395741, new in.swiggy.android.composer.feature.appUpdate.a(str, i5), i0Var), i0Var, 1573254, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0311  */
    /* JADX WARN: Code duplicated, block: B:79:0x0317  */
    /* JADX WARN: Code duplicated, block: B:83:0x0334  */
    /* JADX WARN: Code duplicated, block: B:86:0x034c  */
    public static final void h(in.swiggy.android.widget.explore.full.menu.compose.kit.e eVar, Function1 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q qVar2;
        androidx.compose.ui.n nVar;
        Function1 function2;
        Function0 function0;
        boolean z;
        String str;
        int i4;
        i0 i0Var;
        boolean zF;
        Object objU;
        w0 w0Var;
        in.swiggy.android.dls.icon.compose.b bVar;
        Object objU2;
        eVar.getClass();
        String str2 = eVar.f71377d;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(833979144);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var2.g(eVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            Object objU3 = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU3 == w0Var2) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jI = wVar.I();
            androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.b(in.swiggy.android.widget.compose.kit.e.m(eVar.f71379f, eVar.f71380g, i0Var2)), AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
            String str3 = eVar.f71377d;
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
            boolean z2 = (i5 & 112) == 32;
            Object objU4 = i0Var2.U();
            int i6 = 10;
            if (z2 || objU4 == w0Var2) {
                objU4 = new in.swiggy.android.widget.entity.masthead.compose.e(i6, function1);
                i0Var2.t0(objU4);
            }
            q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, str3, kVar, (Function0) objU4, 4);
            boolean z3 = (i5 & 14) == 4;
            Object objU5 = i0Var2.U();
            if (z3 || objU5 == w0Var2) {
                objU5 = new in.swiggy.android.swiggylynx.webchromeclient.a(eVar, 28);
                i0Var2.t0(objU5);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarI, true, (Function1) objU5);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function8);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.explore.full.menu.compose.a.widget_explore_full_menu_v1_background, i0Var2, 0);
            k0 k0Var = n2.f3607c;
            androidx.compose.foundation.p.a(cVarA0, null, k0Var, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.n;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar2, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function8);
            q qVarG = n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(nVar2, "menu_images"), 76.0f), 86.0f);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarG);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
            in.swiggy.android.widget.explore.full.menu.compose.kit.d dVar = eVar.f71378e;
            if (dVar == null) {
                i0Var2.j0(584746142);
                i0Var2.s(false);
                nVar = nVar2;
                z = false;
                function0 = function3;
                function2 = function7;
            } else {
                i0Var2.j0(584746143);
                String str4 = dVar.f71375a;
                in.swiggy.android.dls.imageloading.a aVar = dVar.b;
                i0Var2.j0(1866375751);
                b0 b0Var = (b0) i0Var2.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                i0Var2.s(false);
                nVar = nVar2;
                function2 = function7;
                function0 = function3;
                z = false;
                in.swiggy.android.dls.compose.imagecard.g.b(str4, aVar, k0Var, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var2, 0), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 1773952, 16256);
                i0Var2 = i0Var2;
                i0Var2.s(false);
            }
            i0Var2.s(true);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            if (StringsKt.T(str2)) {
                str = str2;
                if (!StringsKt.L(str, '\n') && !StringsKt.L(str, '\r')) {
                    i4 = 1;
                }
                i0Var = i0Var2;
                com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "explore_full_menu"), 10.0f, 12.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), i4, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8128);
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                androidx.compose.ui.n nVar3 = nVar;
                q qVarG2 = n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "arrow_shape"), 30.0f), 20.0f);
                zF = i0Var.f(jI);
                objU = i0Var.U();
                if (zF) {
                    w0Var = w0Var2;
                } else {
                    w0Var = w0Var2;
                    if (objU == w0Var) {
                    }
                    q qVarA = androidx.compose.ui.draw.h.a(qVarG2, (Function1) objU);
                    z0 z0VarD3 = r.d(gVar2, z);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarA);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, function4);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function5);
                    androidx.activity.a.u(iHashCode4, i0Var, function6, i0Var, function2);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
                    bVar = androidx.camera.core.impl.utils.p.f1630d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp);
                        androidx.camera.core.impl.utils.p.f1630d = bVar;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                    IconColor iconColor = IconColor.COLOR_BACKGROUND_PRIMARY;
                    q qVarO2 = n2.o(nVar3, 12.0f);
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(19);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU2), iconColor, false, i0Var, 3504, 16);
                    i0Var2 = i0Var;
                    i0Var2.s(true);
                    i0Var2.s(true);
                    n1.a(i0Var2, n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(n1.h(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.f6880c)), "spacer"), 16.0f), 2.0f));
                    i0Var2.s(true);
                    qVar2 = nVar3;
                }
                objU = new androidx.compose.foundation.text.c(jI, 27);
                i0Var.t0(objU);
                q qVarA2 = androidx.compose.ui.draw.h.a(qVarG2, (Function1) objU);
                z0 z0VarD4 = r.d(gVar2, z);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarA2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function5);
                androidx.activity.a.u(iHashCode5, i0Var, function6, i0Var, function2);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function8);
                bVar = androidx.camera.core.impl.utils.p.f1630d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp);
                    androidx.camera.core.impl.utils.p.f1630d = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar3 = bVar;
                IconColor iconColor2 = IconColor.COLOR_BACKGROUND_PRIMARY;
                q qVarO3 = n2.o(nVar3, 12.0f);
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(19);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, androidx.compose.ui.graphics.i0.h(qVarO3, (Function1) objU2), iconColor2, false, i0Var, 3504, 16);
                i0Var2 = i0Var;
                i0Var2.s(true);
                i0Var2.s(true);
                n1.a(i0Var2, n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(n1.h(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.f6880c)), "spacer"), 16.0f), 2.0f));
                i0Var2.s(true);
                qVar2 = nVar3;
            } else {
                str = str2;
            }
            i4 = Integer.MAX_VALUE;
            i0Var = i0Var2;
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "explore_full_menu"), 10.0f, 12.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), i4, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8128);
            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.n nVar4 = nVar;
            q qVarG3 = n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "arrow_shape"), 30.0f), 20.0f);
            zF = i0Var.f(jI);
            objU = i0Var.U();
            if (zF) {
                w0Var = w0Var2;
                if (objU == w0Var) {
                }
                q qVarA3 = androidx.compose.ui.draw.h.a(qVarG3, (Function1) objU);
                z0 z0VarD5 = r.d(gVar3, z);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarA3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD5, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function5);
                androidx.activity.a.u(iHashCode6, i0Var, function6, i0Var, function2);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function8);
                bVar = androidx.camera.core.impl.utils.p.f1630d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp);
                    androidx.camera.core.impl.utils.p.f1630d = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar4 = bVar;
                IconColor iconColor3 = IconColor.COLOR_BACKGROUND_PRIMARY;
                q qVarO4 = n2.o(nVar4, 12.0f);
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(19);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar4, null, androidx.compose.ui.graphics.i0.h(qVarO4, (Function1) objU2), iconColor3, false, i0Var, 3504, 16);
                i0Var2 = i0Var;
                i0Var2.s(true);
                i0Var2.s(true);
                n1.a(i0Var2, n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(n1.h(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar4, androidx.compose.ui.b.f6880c)), "spacer"), 16.0f), 2.0f));
                i0Var2.s(true);
                qVar2 = nVar4;
            } else {
                w0Var = w0Var2;
            }
            objU = new androidx.compose.foundation.text.c(jI, 27);
            i0Var.t0(objU);
            q qVarA4 = androidx.compose.ui.draw.h.a(qVarG3, (Function1) objU);
            z0 z0VarD6 = r.d(gVar3, z);
            int iHashCode7 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
            q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarA4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD6, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM7, function5);
            androidx.activity.a.u(iHashCode7, i0Var, function6, i0Var, function2);
            androidx.compose.runtime.j.r(i0Var, qVarD7, function8);
            bVar = androidx.camera.core.impl.utils.p.f1630d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp);
                androidx.camera.core.impl.utils.p.f1630d = bVar;
            }
            in.swiggy.android.dls.icon.compose.b bVar5 = bVar;
            IconColor iconColor4 = IconColor.COLOR_BACKGROUND_PRIMARY;
            q qVarO5 = n2.o(nVar4, 12.0f);
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(19);
                i0Var.t0(objU2);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar5, null, androidx.compose.ui.graphics.i0.h(qVarO5, (Function1) objU2), iconColor4, false, i0Var, 3504, 16);
            i0Var2 = i0Var;
            i0Var2.s(true);
            i0Var2.s(true);
            n1.a(i0Var2, n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(n1.h(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar4, androidx.compose.ui.b.f6880c)), "spacer"), 16.0f), 2.0f));
            i0Var2.s(true);
            qVar2 = nVar4;
        } else {
            i0Var2.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(eVar, function1, qVar2, i2, 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    public static final void i(in.swiggy.android.widget.menu.combo.item.compose.kit.d dVar, q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        ListBuilder listBuilderB;
        String str;
        in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar;
        dVar.getClass();
        boolean z = dVar.f74993g;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1061192584);
        int i3 = i2 | (i0Var.g(dVar) ? 4 : 2) | 48 | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar2 = dVar.q;
            String str2 = dVar.s;
            String str3 = dVar.f74988a;
            String str4 = dVar.r;
            boolean z2 = dVar.f74989c;
            String str5 = dVar.b;
            String str6 = str4;
            y2 y2VarB = androidx.compose.animation.core.e.b(z ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, "combo_header_chevron", null, i0Var, 3072, 22);
            boolean zG = i0Var.g(str6) | i0Var.g(str3) | i0Var.g(str5) | i0Var.h(z2) | i0Var.g(str2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (str6 == null) {
                    listBuilderB = kotlin.collections.z.b();
                    listBuilderB.add(str3);
                    if (z2) {
                        listBuilderB.add(str2);
                    }
                    if (str5 != null) {
                        if (StringsKt.T(str5)) {
                            str = null;
                        } else {
                            str = str5;
                        }
                        if (str != null) {
                            listBuilderB.add(str);
                        }
                    }
                    objU = CollectionsKt.b0(kotlin.collections.z.a(listBuilderB), ", ", null, null, null, 62);
                } else {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 == null) {
                        listBuilderB = kotlin.collections.z.b();
                        listBuilderB.add(str3);
                        if (z2) {
                            listBuilderB.add(str2);
                        }
                        if (str5 != null) {
                            if (StringsKt.T(str5)) {
                                str = str5;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                listBuilderB.add(str);
                            }
                        }
                        objU = CollectionsKt.b0(kotlin.collections.z.a(listBuilderB), ", ", null, null, null, 62);
                    } else {
                        objU = str6;
                    }
                }
                i0Var.t0(objU);
            }
            String str7 = (String) objU;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarE2 = in.swiggy.android.widget.compose.kit.e.e(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), new androidx.compose.ui.semantics.k(0), function0);
            boolean zG2 = ((i3 & 896) == 256) | i0Var.g(str7) | ((i3 & 14) == 4);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.dish.compose.factory.j(9, str7, dVar, function0);
                i0Var.t0(objU2);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarE2, true, (Function1) objU2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar2, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            if (dVar.f74990d) {
                i0Var.j0(-136513184);
                cVar = cVar2;
                j(cVar, i0Var, 0);
                i0Var.s(false);
            } else {
                cVar = cVar2;
                i0Var.j0(-140848224);
                i0Var.s(false);
            }
            in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar3 = cVar;
            q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), dVar.f74996j, dVar.f74994h, dVar.f74997k, dVar.f74995i);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar2, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            q qVarE3 = n2.e(nVar, 1.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            com.facebook.internal.x.g(dVar.f74988a, dVar.f74998l, dVar.f74999m, new r1(1.0f, false), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            if (z2) {
                i0Var.j0(-1109157487);
                k(androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var, 6);
            } else {
                i0Var.j0(-1114772672);
            }
            i0Var.s(false);
            i0Var.s(true);
            q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(r23, androidx.compose.ui.b.f6886i), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 2.0f, 3);
            boolean zG3 = i0Var.g(y2VarB);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new defpackage.r(y2VarB, 27);
                i0Var.t0(objU3);
            }
            q qVarH = androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU3);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_up_16dp);
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.b = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, qVarH, dVar.p, false, i0Var, 48, 16);
            i0Var = i0Var;
            i0Var.s(true);
            String str8 = (str5 == null || StringsKt.T(str5)) ? null : str5;
            if (str8 == null) {
                i0Var.j0(920716914);
                i0Var.s(false);
            } else {
                x0.D(i0Var, 920716915, r23, 2.0f, i0Var);
                com.facebook.internal.x.g(str8, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(true);
            if (z) {
                i0Var.j0(-140848224);
            } else {
                i0Var.j0(-134031200);
                j(cVar3, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(dVar, qVar2, function0, i2, 23);
        }
    }

    public static final void j(in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        long jE;
        String str = cVar.f74986g;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-900426047);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            TextColor textColor = cVar.f74985f;
            boolean zG = i0Var.g(str) | i0Var.e(textColor.ordinal());
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                Object obj = null;
                if (str != null) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    obj = (a0) (failure instanceof Result.Failure ? null : failure);
                }
                objU = obj;
                i0Var.t0(objU);
            }
            a0 a0Var = (a0) objU;
            if (a0Var == null) {
                i0Var.j0(-2020994070);
                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-2021001262);
                i0Var.s(false);
                jE = a0Var.f7017a;
            }
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(androidx.compose.foundation.layout.k.n(n2.e(androidx.compose.ui.n.b, 1.0f), cVar.b, cVar.f74982c, cVar.f74983d, cVar.f74984e), cVar.f74981a), jE, androidx.compose.ui.graphics.i0.b));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.a(cVar, i2, i4);
        }
    }

    public static final void k(q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-610139967);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(4.0f, qVar, i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarI, wVar.X(), androidx.compose.ui.graphics.i0.b), 4.0f, 2.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g("NEW", TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25014, 0, 8168);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void l(int i2, int i3, androidx.compose.runtime.m mVar, String str, String str2, String str3, String str4, Function0 function0, Function0 function1) {
        int i4;
        String str5;
        int i5;
        Function0 function2;
        int i6;
        boolean z;
        Function0 function3;
        String str6;
        y1 y1VarW;
        String str7;
        Function0 function4;
        Object objU;
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1141601896);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i7 = i3 & 16;
        if (i7 == 0) {
            if ((i2 & 24576) == 0) {
                str5 = str4;
                i4 |= i0Var.g(str5) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    function2 = function1;
                    if (i0Var.i(function2)) {
                        i6 = 131072;
                    } else {
                        i6 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i6;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i7 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    if (i5 != 0) {
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.commonsui.view.illustration.g(22);
                            i0Var.t0(objU);
                        }
                        function4 = (Function0) objU;
                    } else {
                        function4 = function2;
                    }
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1929216833, new in.swiggy.android.compose.instamart.print.composable.common.a(str, str2, str7, str3, function0, function4, 0), i0Var), i0Var, 48, 1);
                    str6 = str7;
                    function3 = function4;
                } else {
                    i0Var.c0();
                    function3 = function2;
                    str6 = str5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.common.b(str, str2, str3, function0, str6, function3, i2, i3);
                }
            }
            i4 |= 196608;
            function2 = function1;
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i7 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (i5 != 0) {
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.commonsui.view.illustration.g(22);
                        i0Var.t0(objU);
                    }
                    function4 = (Function0) objU;
                } else {
                    function4 = function2;
                }
                in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1929216833, new in.swiggy.android.compose.instamart.print.composable.common.a(str, str2, str7, str3, function0, function4, 0), i0Var), i0Var, 48, 1);
                str6 = str7;
                function3 = function4;
            } else {
                i0Var.c0();
                function3 = function2;
                str6 = str5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.common.b(str, str2, str3, function0, str6, function3, i2, i3);
            }
        }
        i4 |= 24576;
        str5 = str4;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                function2 = function1;
                if (i0Var.i(function2)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i6;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i7 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (i5 != 0) {
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.commonsui.view.illustration.g(22);
                        i0Var.t0(objU);
                    }
                    function4 = (Function0) objU;
                } else {
                    function4 = function2;
                }
                in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1929216833, new in.swiggy.android.compose.instamart.print.composable.common.a(str, str2, str7, str3, function0, function4, 0), i0Var), i0Var, 48, 1);
                str6 = str7;
                function3 = function4;
            } else {
                i0Var.c0();
                function3 = function2;
                str6 = str5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.common.b(str, str2, str3, function0, str6, function3, i2, i3);
            }
        }
        i4 |= 196608;
        function2 = function1;
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i7 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            if (i5 != 0) {
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.commonsui.view.illustration.g(22);
                    i0Var.t0(objU);
                }
                function4 = (Function0) objU;
            } else {
                function4 = function2;
            }
            in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1929216833, new in.swiggy.android.compose.instamart.print.composable.common.a(str, str2, str7, str3, function0, function4, 0), i0Var), i0Var, 48, 1);
            str6 = str7;
            function3 = function4;
        } else {
            i0Var.c0();
            function3 = function2;
            str6 = str5;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.common.b(str, str2, str3, function0, str6, function3, i2, i3);
        }
    }

    public static LinkedHashMap m(String str, String str2, String str3) {
        String strB;
        str.getClass();
        try {
            int length = str.length();
            byte[] bArr = new byte[length / 2];
            for (int i2 = 0; i2 < length; i2 += 2) {
                bArr[i2 / 2] = (byte) (Character.digit(str.charAt(i2 + 1), 16) + (Character.digit(str.charAt(i2), 16) << 4));
            }
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, CLConstants.AES_KEY_VAULT_KEY);
            byte[] bytes2 = str3.getBytes(charset);
            bytes2.getClass();
            cipher.init(2, secretKeySpec, new IvParameterSpec(bytes2));
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            bArrDoFinal.getClass();
            String string = StringsKt.u0(new String(bArrDoFinal, charset)).toString();
            string.getClass();
            JSONObject jSONObject = new JSONObject(string);
            TreeMap treeMap = new TreeMap();
            if (!jSONObject.equals(JSONObject.NULL)) {
                treeMap = com.facebook.appevents.ml.g.i(jSONObject);
            }
            Object obj = treeMap.get("ghval");
            String str4 = obj instanceof String ? (String) obj : null;
            if (str4 == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(treeMap);
            linkedHashMap.remove("ghval");
            try {
                Gson gsonCreate = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
                TreeMap treeMap2 = new TreeMap(linkedHashMap);
                String json = gsonCreate == null ? gsonCreate.toJson(treeMap2) : GsonInstrumentation.toJson(gsonCreate, treeMap2);
                json.getClass();
                strB = com.bureau.base.g.b(json);
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
                strB = "";
            }
            if (str4.equals(strB)) {
                return linkedHashMap;
            }
            throw new SecurityException("Verification failed");
        } catch (Throwable th2) {
            ExceptionSafeExecutorKt.logError(th2);
            return null;
        }
    }

    public static final Object n(io.reactivex.internal.operators.single.d dVar, kotlin.coroutines.d dVar2) {
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar2));
        mVar.t();
        io.reactivex.disposables.d dVar3 = new io.reactivex.disposables.d();
        mVar.v(new p0(dVar3, 1));
        dVar.c(new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(dVar3, mVar));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public static final int o(i1 i1Var, long j2, r2 r2Var) {
        long jX;
        int iE;
        m2 m2VarD = i1Var.d();
        if (m2VarD != null) {
            x xVar = m2VarD.f4920a.b;
            c0 c0VarC = i1Var.c();
            if (c0VarC != null && (iE = E(xVar, (jX = c0VarC.x(j2)), r2Var)) != -1) {
                return xVar.g(androidx.compose.ui.geometry.b.a((xVar.b(iE) + xVar.f(iE)) / 2.0f, jX, 1));
            }
        }
        return -1;
    }

    public static final long p(i1 i1Var, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2, int i2) {
        long jH = H(i1Var, cVar, i2);
        if (androidx.compose.ui.text.a1.c(jH)) {
            return androidx.compose.ui.text.a1.b;
        }
        long jH2 = H(i1Var, cVar2, i2);
        if (androidx.compose.ui.text.a1.c(jH2)) {
            return androidx.compose.ui.text.a1.b;
        }
        int i3 = (int) (jH >> 32);
        int i4 = (int) (jH2 & 4294967295L);
        return com.facebook.appevents.j.e(Math.min(i3, i3), Math.max(i4, i4));
    }

    public static final boolean q(androidx.compose.ui.text.x0 x0Var, int i2) {
        x xVar = x0Var.b;
        int iD = xVar.d(i2);
        return i2 == x0Var.g(iD) || i2 == xVar.c(iD, false) ? x0Var.h(i2) != x0Var.a(i2) : x0Var.a(i2) != x0Var.a(i2 - 1);
    }

    public static final boolean r(HashMap map) {
        Object obj = map != null ? map.get("sourceWidgetCached") : null;
        return Intrinsics.e(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE);
    }

    public static final String s(HashMap map) {
        Object obj;
        String string;
        if (map == null || (obj = map.get("source-widget-id")) == null || (string = obj.toString()) == null || StringsKt.T(string)) {
            return null;
        }
        return string;
    }

    public static final long t(PointF pointF) {
        float f2 = pointF.x;
        float f3 = pointF.y;
        return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
    }

    public static j0 u(androidx.activity.i0 i0Var, LifecycleOwner lifecycleOwner, Function1 function1) {
        i0Var.getClass();
        j0 j0Var = new j0(0, function1);
        if (lifecycleOwner != null) {
            i0Var.b(j0Var, lifecycleOwner);
            return j0Var;
        }
        i0Var.a(j0Var);
        return j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    public static final void v(ImageCard imageCard, in.swiggy.dls.componentkit.overlay.f fVar) {
        in.swiggy.android.listingkit.rv.a aVarJ;
        imageCard.getClass();
        in.swiggy.android.dls.databinding.i iVar = imageCard.f45168a;
        int i2 = 8;
        if (fVar == null) {
            iVar.f44999d.setVisibility(8);
            iVar.f45000e.setVisibility(8);
            iVar.f44998c.setVisibility(8);
            return;
        }
        Map map = fVar.f81475c;
        if (Intrinsics.e(map != null ? (String) map.get(XPKeys.ASYNCVIEWSTUB_ENABLED) : null, "true")) {
            int i3 = in.swiggy.dls.componentkit.i.dls_ck_overlay_for_stubbing;
            q0 q0Var = new q0(i2, imageCard, fVar);
            iVar.f44998c.setVisibility(8);
            iVar.f44999d.setVisibility(8);
            AsyncViewStub asyncViewStub = iVar.f45000e;
            if (asyncViewStub.getParent() != null) {
                asyncViewStub.setLayoutRes(i3);
                asyncViewStub.a(new com.phonepe.intent.sdk.api.c(6, q0Var, imageCard));
                return;
            }
            View view = iVar.f44997a;
            view.getClass();
            View viewFindViewById = ((ImageCard) view).findViewById(in.swiggy.android.dls.k.inflated_overlay_async);
            viewFindViewById.getClass();
            q0Var.invoke(viewFindViewById);
            asyncViewStub.setVisibility(0);
            return;
        }
        if (imageCard.b()) {
            Context context = imageCard.getContext();
            context.getClass();
            if (androidx.work.impl.utils.a.c(context) instanceof in.swiggy.dls.componentkit.b) {
                Context context2 = imageCard.getContext();
                context2.getClass();
                ComponentCallbacks2 componentCallbacks2C = androidx.work.impl.utils.a.c(context2);
                componentCallbacks2C.getClass();
                aVarJ = ((in.swiggy.dls.componentkit.b) componentCallbacks2C).J(in.swiggy.dls.componentkit.i.dls_ck_overlay_for_stubbing);
            } else {
                aVarJ = null;
            }
        } else {
            aVarJ = null;
        }
        View viewA = imageCard.a(in.swiggy.dls.componentkit.i.dls_ck_overlay_for_stubbing, aVarJ);
        Overlay overlay = viewA instanceof Overlay ? (Overlay) viewA : null;
        if (overlay != null) {
            overlay.setDataModel(fVar);
        }
    }

    public static final androidx.compose.ui.platform.k1 w(View view) {
        androidx.window.layout.util.g gVar;
        Context context = view.getContext();
        Context baseContext = context;
        while (true) {
            if (baseContext instanceof ContextWrapper) {
                if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
            }
            baseContext = null;
            break;
        }
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            androidx.compose.ui.unit.f fVarA = com.bumptech.glide.e.a(context);
            long jB = com.facebook.appevents.j.b(configuration.screenWidthDp, configuration.screenHeightDp);
            long jH0 = fVarA.H0(jB);
            return new androidx.compose.ui.platform.k1((((long) ((int) Float.intBitsToFloat((int) (jH0 & 4294967295L)))) & 4294967295L) | (((long) ((int) Float.intBitsToFloat((int) (jH0 >> 32)))) << 32), jB);
        }
        androidx.window.layout.c.f12321a.getClass();
        androidx.window.layout.b bVar = androidx.window.layout.b.f12320a;
        androidx.window.layout.d dVar = androidx.window.layout.b.b;
        dVar.getClass();
        ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            gVar = androidx.window.layout.util.f.f12330c;
        } else {
            gVar = i2 >= 30 ? androidx.window.layout.util.d.f12329c : androidx.window.layout.util.c.f12328g;
        }
        androidx.window.layout.a aVarA = gVar.a(contextWrapper2, dVar.b);
        long jHeight = (4294967295L & ((long) aVarA.a().height())) | (((long) aVarA.a().width()) << 32);
        return new androidx.compose.ui.platform.k1(jHeight, com.bumptech.glide.e.a(baseContext).q(com.facebook.appevents.cloudbridge.c.g0(jHeight)));
    }

    public static final in.swiggy.android.dls.compose.superbutton.y x(String str, in.swiggy.android.foodcartcommons.services.c cVar, Function0 function0) {
        return new in.swiggy.android.dls.compose.superbutton.y(new in.swiggy.android.dls.compose.superbutton.o(null), cVar, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1536);
    }

    public static Address y(LynxAddressData lynxAddressData) {
        String str;
        lynxAddressData.getClass();
        Address address = new Address();
        address.Q0(lynxAddressData.n);
        address.v0(lynxAddressData.b);
        address.O0(lynxAddressData.f64906l);
        address.k1(lynxAddressData.f64907m);
        address.t0(lynxAddressData.f64896a);
        address.x0(lynxAddressData.f64897c);
        address.z0(lynxAddressData.f64900f);
        address.A0(lynxAddressData.f64901g);
        address.Z0(lynxAddressData.f64903i);
        address.B0(lynxAddressData.f64902h);
        address.K0(lynxAddressData.f64904j);
        address.N0(lynxAddressData.f64905k);
        address.S0(lynxAddressData.o);
        address.T0(lynxAddressData.p);
        address.U0(lynxAddressData.q);
        address.p1(lynxAddressData.r);
        address.R0(lynxAddressData.s);
        int i2 = lynxAddressData.f64898d;
        address.y0(i2);
        String str2 = "Home";
        if (i2 == 1) {
            str = "Home";
        } else if (i2 != 2) {
            str = i2 != 4 ? "Other" : "Friends and Family";
        } else {
            str = "Work";
        }
        address.q0(str);
        Integer num = lynxAddressData.f64899e;
        if ((num == null || num.intValue() != 1) && (num == null || num.intValue() != 4)) {
            if (num != null && num.intValue() == 2) {
                str2 = "Work";
            } else {
                str2 = (num != null && num.intValue() == 3) ? "Other" : null;
            }
        }
        address.o1(str2);
        return address;
    }

    public static Destination z(TimelineState timelineState, int i2) {
        MetaInfo meta;
        List listH;
        MetaInfo meta2;
        List listH2;
        MetaInfo meta3;
        List listH3;
        MetaInfo meta4;
        List listH4;
        int size = 0;
        if (i2 == 0) {
            if (timelineState != null && (meta2 = timelineState.getMeta()) != null && (listH2 = meta2.getDestinationInfo()) != null) {
                size = listH2.size();
            }
            if (size <= 0 || timelineState == null || (meta = timelineState.getMeta()) == null || (listH = meta.getDestinationInfo()) == null) {
                return null;
            }
            return (Destination) CollectionsKt.U(listH);
        }
        if (i2 != 1) {
            return null;
        }
        if (timelineState != null && (meta4 = timelineState.getMeta()) != null && (listH4 = meta4.getDestinationInfo()) != null) {
            size = listH4.size();
        }
        if (size <= 0 || timelineState == null || (meta3 = timelineState.getMeta()) == null || (listH3 = meta3.getDestinationInfo()) == null) {
            return null;
        }
        return (Destination) CollectionsKt.c0(listH3);
    }
}
