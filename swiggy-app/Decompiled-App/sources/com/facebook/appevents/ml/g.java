package com.facebook.appevents.ml;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.j1;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.material.k1;
import androidx.compose.material.q1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.node.b2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.t1;
import androidx.work.impl.i;
import androidx.work.impl.model.p;
import com.appsflyer.attribution.RequestError;
import com.google.android.exoplayer2.ParserException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.messaging.Constants;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import com.moengage.pushbase.internal.l;
import com.moengage.pushbase.internal.n;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.presentation.food.v2.WidgetType;
import defpackage.w;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragment;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.image.compose.ImageScaleType;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import java.util.regex.Pattern;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.c0;
import kotlinx.datetime.internal.format.parser.m;
import kotlinx.datetime.internal.format.parser.o;
import kotlinx.datetime.internal.format.parser.s;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    public static final void A(a aVar) {
        boolean z;
        int i2;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return;
        }
        try {
            aVar.getClass();
            int[] iArr = aVar.f16175a;
            int i3 = 1;
            if (1 >= iArr.length) {
                return;
            }
            int length = iArr.length;
            int i4 = 1;
            for (int i5 = 1; i5 < length; i5++) {
                i4 *= aVar.f16175a[i5];
            }
            int i6 = aVar.f16175a[0];
            int[] iArr2 = {i6, i4};
            aVar.f16175a = iArr2;
            IntRange intRange = new IntRange(1, 1, 1);
            int i7 = intRange.b;
            int i8 = intRange.f87488c;
            if (i8 > 0) {
                if (1 <= i7) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (1 >= i7) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i3 = i7;
            }
            while (z) {
                if (i3 != i7) {
                    i2 = i3 + i8;
                } else {
                    if (!z) {
                        throw new NoSuchElementException();
                    }
                    i2 = i3;
                    z = false;
                }
                i6 *= iArr2[i3];
                i3 = i2;
            }
            float[] fArr = new float[i6];
            System.arraycopy(aVar.f16176c, 0, fArr, 0, Math.min(aVar.b, i6));
            aVar.f16176c = fArr;
            aVar.b = i6;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
        }
    }

    public static String B(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, boolean z) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("xp_gifting_cart_static_html_link");
        if (value == null) {
            value = "";
        }
        if (!StringsKt.T(value)) {
            return w.k("swiggy://webviewV2?isFromBottomBar=false&webview_url=", Uri.encode(value));
        }
        String string = sharedPreferences.getString("web_cart_url", "");
        return (z && com.google.android.play.core.appupdate.b.v0(string)) ? w.k("swiggy://webviewV2?isFromBottomBar=false&webview_url=", string) : "swiggy://webviewV2?isFromBottomBar=false&webview_url=https://payments.swiggy.com/?state=GIFTING_CART";
    }

    public static CustomIntentChooserBottomSheetFragment C() {
        int i2 = CustomIntentChooserBottomSheetFragment.Y;
        Bundle bundleU1 = CustomBottomSheetDialogFragment.u1(true, false, false);
        CustomIntentChooserBottomSheetFragment customIntentChooserBottomSheetFragment = new CustomIntentChooserBottomSheetFragment();
        customIntentChooserBottomSheetFragment.setArguments(bundleU1);
        return customIntentChooserBottomSheetFragment;
    }

    public static final String D(WidgetType widgetType) {
        widgetType.getClass();
        return widgetType instanceof WidgetType.Unrecognized ? "UNRECOGNIZED" : widgetType.toString();
    }

    public static final String E(RefundsState refundsState) {
        refundsState.getClass();
        int i2 = in.swiggy.android.analytics_sdk.data.a.f30148a[refundsState.ordinal()];
        if (i2 == 1) {
            return "complete";
        }
        if (i2 == 2) {
            return Order.ORDER_STATUS_PROCESSING;
        }
        if (i2 == 3) {
            return "";
        }
        p.j();
        return null;
    }

    public static boolean F(String str) {
        if (com.bumptech.glide.d.a0(str)) {
            return false;
        }
        return Pattern.compile("^[0-9]{10}$", 2).matcher(str.trim()).matches();
    }

    public static final void G(Context context, Bundle bundle, t tVar) {
        Context context2;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(19), 7);
            com.moengage.pushbase.a aVar = com.moengage.pushbase.a.b;
            int i2 = 0;
            if (aVar == null) {
                synchronized (com.moengage.pushbase.a.class) {
                    try {
                        aVar = com.moengage.pushbase.a.b;
                        if (aVar == null) {
                            aVar = new com.moengage.pushbase.a(i2);
                        }
                        com.moengage.pushbase.a.b = aVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (aVar.C(bundle)) {
                String string = bundle.getString("gcm_campaign_id", "");
                if (string != null && !StringsKt.T(string)) {
                    androidx.compose.ui.graphics.layer.a aVar2 = new androidx.compose.ui.graphics.layer.a(2);
                    if (StringsKt.K(string, "DTSDK", false)) {
                        string = string.substring(0, StringsKt.R(string, "DTSDK", 0, false, 6));
                        bundle.putString("gcm_campaign_id", string);
                    }
                    aVar2.a(string, "gcm_campaign_id");
                    if (bundle.containsKey("moe_action_id")) {
                        aVar2.a(bundle.getString("moe_action_id"), "gcm_action_id");
                    }
                    m(bundle, aVar2, tVar);
                    String str = "NOTIFICATION_CLICKED_MOE";
                    String str2 = tVar.f24462a.f24344a;
                    str2.getClass();
                    t tVarB = q.b(str2);
                    if (tVarB == null) {
                        context2 = context;
                    } else {
                        context2 = context;
                        tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new i(tVarB, context2, str, aVar2, 2)));
                    }
                    l.c(context2, tVar).f(bundle);
                    return;
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new n(20), 6);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new n(19), 4);
        }
    }

    public static final void H(Context context, t tVar, Bundle bundle, boolean z) {
        context.getClass();
        bundle.getClass();
        try {
            com.moengage.pushbase.a aVar = com.moengage.pushbase.a.b;
            int i2 = 0;
            if (aVar == null) {
                synchronized (com.moengage.pushbase.a.class) {
                    try {
                        aVar = com.moengage.pushbase.a.b;
                        if (aVar == null) {
                            aVar = new com.moengage.pushbase.a(i2);
                        }
                        com.moengage.pushbase.a.b = aVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (aVar.C(bundle)) {
                String string = bundle.getString("gcm_campaign_id", "");
                if (string != null && !StringsKt.T(string)) {
                    androidx.compose.ui.graphics.layer.a aVar2 = new androidx.compose.ui.graphics.layer.a(2);
                    aVar2.f7128a = false;
                    if (StringsKt.K(string, "DTSDK", false)) {
                        bundle.putString("gcm_campaign_id", string.substring(0, StringsKt.R(string, "DTSDK", 0, false, 6)));
                    }
                    aVar2.a(bundle.getString("gcm_campaign_id"), "gcm_campaign_id");
                    if (z) {
                        aVar2.a(Boolean.TRUE, "moe_direct_posting");
                    }
                    m(bundle, aVar2, tVar);
                    String str = "NOTIFICATION_RECEIVED_MOE";
                    String str2 = tVar.f24462a.f24344a;
                    str2.getClass();
                    t tVarB = q.b(str2);
                    if (tVarB == null) {
                        return;
                    }
                    tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new i(tVarB, context, str, aVar2, 2)));
                    return;
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(21), 7);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new n(22), 4);
        }
    }

    public static final a I(a aVar, int i2) {
        a aVar2;
        a aVar3 = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            aVar.getClass();
            int[] iArr = aVar.f16175a;
            int i3 = 0;
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = iArr[2];
            int i7 = (i5 - i2) + 1;
            a aVar4 = new a(new int[]{i4, i7, i6});
            float[] fArr = aVar.f16176c;
            float[] fArr2 = aVar4.f16176c;
            int i8 = 0;
            while (i8 < i4) {
                int i9 = i3;
                while (i9 < i6) {
                    int i10 = i3;
                    while (i10 < i7) {
                        int i11 = i10 * i6;
                        int i12 = (i8 * i7 * i6) + i11 + i9;
                        int i13 = (i8 * i5 * i6) + i11 + i9;
                        fArr2[i12] = Float.MIN_VALUE;
                        int i14 = i3;
                        while (i14 < i2) {
                            aVar2 = aVar3;
                            try {
                                fArr2[i12] = Math.max(fArr2[i12], fArr[(i14 * i6) + i13]);
                                i14++;
                                aVar3 = aVar2;
                            } catch (Throwable th) {
                                th = th;
                                com.facebook.internal.instrument.crashshield.a.a(th, g.class);
                                return aVar2;
                            }
                        }
                        i10++;
                        i3 = 0;
                    }
                    i9++;
                    i3 = 0;
                }
                i8++;
                i3 = 0;
            }
            return aVar4;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar3;
        }
    }

    public static final a J(a aVar, a aVar2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            aVar.getClass();
            aVar2.getClass();
            int i2 = aVar.f16175a[0];
            int[] iArr = aVar2.f16175a;
            int i3 = iArr[0];
            int i4 = iArr[1];
            a aVar3 = new a(new int[]{i2, i4});
            float[] fArr = aVar.f16176c;
            float[] fArr2 = aVar2.f16176c;
            float[] fArr3 = aVar3.f16176c;
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i4; i6++) {
                    int i7 = (i5 * i4) + i6;
                    fArr3[i7] = 0.0f;
                    for (int i8 = 0; i8 < i3; i8++) {
                        fArr3[i7] = (fArr[(i5 * i3) + i8] * fArr2[(i8 * i4) + i6]) + fArr3[i7];
                    }
                }
            }
            return aVar3;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final String K(String str, JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(str)) {
            return "";
        }
        Object obj = jSONObject.get(str);
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            return str2;
        }
        throw new IllegalStateException(str.concat(" must be a string").toString());
    }

    public static final void L(a aVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return;
        }
        try {
            aVar.getClass();
            float[] fArr = aVar.f16176c;
            int length = fArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (fArr[i2] < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fArr[i2] = 0.0f;
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
        }
    }

    public static final void M(View view, Function1 function1) {
        view.getClass();
        Object tag = view.getTag();
        View.OnLayoutChangeListener onLayoutChangeListener = tag instanceof View.OnLayoutChangeListener ? (View.OnLayoutChangeListener) tag : null;
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
            view.setTag(null);
        }
        if (function1 == null) {
            return;
        }
        View.OnLayoutChangeListener fVar = new androidx.camera.view.f(function1, 6);
        view.setTag(fVar);
        view.addOnLayoutChangeListener(fVar);
    }

    public static void N(androidx.constraintlayout.widget.a aVar, View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + aVar.b;
        try {
            int i2 = androidx.constraintlayout.motion.utils.a.f9200a[aVar.f9432c.ordinal()];
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z = true;
            switch (i2) {
                case 1:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iR = (r((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (r((int) (fArr[3] * 255.0f)) << 24) | (r((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | r((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iR);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((r((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (r((int) (fArr[3] * 255.0f)) << 24) | (r((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | r((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + aVar.b);
                case 6:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z));
                    return;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e2) {
            StringBuilder sbV = w.v("Cannot access method ", str, " on View \"");
            sbV.append(in.swiggy.android.widgetlist.menufooter.di.a.y(view));
            sbV.append("\"");
            Log.e("CustomSupport", sbV.toString(), e2);
        } catch (NoSuchMethodException e3) {
            StringBuilder sbV2 = w.v("No method ", str, " on View \"");
            sbV2.append(in.swiggy.android.widgetlist.menufooter.di.a.y(view));
            sbV2.append("\"");
            Log.e("CustomSupport", sbV2.toString(), e3);
        } catch (InvocationTargetException e4) {
            StringBuilder sbV3 = w.v("Cannot invoke method ", str, " on View \"");
            sbV3.append(in.swiggy.android.widgetlist.menufooter.di.a.y(view));
            sbV3.append("\"");
            Log.e("CustomSupport", sbV3.toString(), e4);
        }
    }

    public static final void O(ComposeView composeView, c0 c0Var) {
        composeView.getClass();
        c0Var.getClass();
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dlsutils.d(c0Var, 1), true, 2114709125));
    }

    public static final void P(a aVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return;
        }
        try {
            aVar.getClass();
            int[] iArr = aVar.f16175a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            float[] fArr = aVar.f16176c;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 * i3;
                int i6 = i5 + i3;
                float f2 = Float.MIN_VALUE;
                for (int i7 = i5; i7 < i6; i7++) {
                    float f3 = fArr[i7];
                    if (f3 > f2) {
                        f2 = f3;
                    }
                }
                float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                for (int i8 = i5; i8 < i6; i8++) {
                    float fExp = (float) Math.exp(fArr[i8] - f2);
                    fArr[i8] = fExp;
                    f4 += fExp;
                }
                while (i5 < i6) {
                    fArr[i5] = fArr[i5] / f4;
                    i5++;
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
        }
    }

    public static final m Q(Integer num, Integer num2, Integer num3, kotlinx.datetime.internal.format.q qVar, String str, boolean z) {
        int iIntValue;
        int iIntValue2 = num.intValue() + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return R(z, qVar, str, iIntValue2, iIntValue);
        }
        m mVarR = R(z, qVar, str, iIntValue2, iIntValue2);
        while (iIntValue2 < iMin) {
            EmptyList emptyList = EmptyList.f87280a;
            iIntValue2++;
            mVarR = new m(emptyList, a0.j(R(z, qVar, str, iIntValue2, iIntValue2), org.jose4j.mac.a.a(a0.j(new m(z.c(new o(" ")), emptyList), mVarR))));
        }
        if (iIntValue3 > iIntValue) {
            return org.jose4j.mac.a.a(a0.j(new m(z.c(new o(x.s(iIntValue3 - iIntValue, " "))), EmptyList.f87280a), mVarR));
        }
        return iIntValue3 == iIntValue ? mVarR : new m(EmptyList.f87280a, a0.j(R(z, qVar, str, iIntValue3 + 1, iIntValue), mVarR));
    }

    public static final m R(boolean z, kotlinx.datetime.internal.format.q qVar, String str, int i2, int i3) {
        if (i3 < (z ? 1 : 0) + 1) {
            defpackage.e.f("Check failed.");
            return null;
        }
        ListBuilder listBuilderB = z.b();
        if (z) {
            listBuilderB.add(new o("-"));
        }
        listBuilderB.add(new kotlinx.datetime.internal.format.parser.f(z.c(new s(Integer.valueOf(i2 - (z ? 1 : 0)), Integer.valueOf(i3 - (z ? 1 : 0)), qVar, str, z))));
        return new m(z.a(listBuilderB), EmptyList.f87280a);
    }

    public static final ArrayList S(Collection collection) {
        collection.getClass();
        return collection instanceof ArrayList ? (ArrayList) collection : new ArrayList(collection);
    }

    public static final long T(IconColor iconColor, androidx.compose.runtime.m mVar) {
        long jD;
        iconColor.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(1173376063);
        switch (in.swiggy.android.dls.icon.c.f45158a[iconColor.ordinal()]) {
            case 1:
                i0Var.j0(-1961999098);
                i0Var.j0(468356887);
                jD = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                break;
            case 2:
                i0Var.j0(-1961997175);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar.X();
                i0Var.s(false);
                break;
            case 3:
                i0Var.j0(-1961995257);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar2.k();
                i0Var.s(false);
                break;
            case 4:
                i0Var.j0(-1961993401);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar3.F0();
                i0Var.s(false);
                break;
            case 5:
                i0Var.j0(-1961991216);
                i0Var.j0(468356887);
                jD = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                break;
            case 6:
                i0Var.j0(-1961988686);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar4.r0();
                i0Var.s(false);
                break;
            case 7:
                i0Var.j0(-1961986062);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar5.B();
                i0Var.s(false);
                break;
            case 8:
                i0Var.j0(-1961983537);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar6.j();
                i0Var.s(false);
                break;
            case 9:
                i0Var.j0(-1961981138);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar7.f();
                i0Var.s(false);
                break;
            case 10:
                i0Var.j0(-1961978770);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar8.M1();
                i0Var.s(false);
                break;
            case 11:
                i0Var.j0(-1961976730);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar9.w1();
                i0Var.s(false);
                break;
            case 12:
                i0Var.j0(-1961974872);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar10.T1();
                i0Var.s(false);
                break;
            case 13:
                i0Var.j0(-1961972459);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar11.j0();
                i0Var.s(false);
                break;
            case 14:
                i0Var.j0(-1961969676);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar12.X0();
                i0Var.s(false);
                break;
            case 15:
                i0Var.j0(-1961967056);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar13.C1();
                i0Var.s(false);
                break;
            case 16:
                i0Var.j0(-1961964494);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar14.M();
                i0Var.s(false);
                break;
            case 17:
                i0Var.j0(-1961961903);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar15.L();
                i0Var.s(false);
                break;
            case 18:
                i0Var.j0(-1961959343);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar16 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar16.A0();
                i0Var.s(false);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                i0Var.j0(-1961957112);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar17 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar17.N();
                i0Var.s(false);
                break;
            case 20:
                i0Var.j0(-1961954643);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar18 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar18.D();
                i0Var.s(false);
                break;
            case 21:
                i0Var.j0(-1961951915);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar19 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar19.q();
                i0Var.s(false);
                break;
            case 22:
                i0Var.j0(-1961949235);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar20 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar20.D();
                i0Var.s(false);
                break;
            case 23:
                i0Var.j0(-1961946704);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar21 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar21.O();
                i0Var.s(false);
                break;
            case 24:
                i0Var.j0(-1961944438);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar22 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar22.k0();
                i0Var.s(false);
                break;
            case 25:
                i0Var.j0(-1961942358);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar23 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar23.F1();
                i0Var.s(false);
                break;
            case 26:
                i0Var.j0(-1961940245);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar24 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar24.Y();
                i0Var.s(false);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                i0Var.j0(-1961938397);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar25 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar25.o0();
                i0Var.s(false);
                break;
            case 28:
                i0Var.j0(-1961936666);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar26 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar26.Q0();
                i0Var.s(false);
                break;
            case 29:
                i0Var.j0(-1961934743);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar27 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar27.G0();
                i0Var.s(false);
                break;
            case 30:
                i0Var.j0(-1961932102);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar28 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar28.z1();
                i0Var.s(false);
                break;
            case 31:
                i0Var.j0(-1961929493);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar29 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar29.s1();
                i0Var.s(false);
                break;
            case 32:
                i0Var.j0(-1961927086);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar30 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar30.Y0();
                i0Var.s(false);
                break;
            case 33:
                i0Var.j0(-1961924692);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar31 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar31.I0();
                i0Var.s(false);
                break;
            case 34:
                i0Var.j0(-1961922089);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar32 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar32.d1();
                i0Var.s(false);
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                i0Var.j0(-1961919146);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar33 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar33.i();
                i0Var.s(false);
                break;
            case 36:
                i0Var.j0(-1961916529);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar34 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar34.i1();
                i0Var.s(false);
                break;
            case 37:
                i0Var.j0(-1961914195);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar35 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar35.b();
                i0Var.s(false);
                break;
            case 38:
                i0Var.j0(-1961911595);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar36 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar36.n1();
                i0Var.s(false);
                break;
            case 39:
                i0Var.j0(-1961908747);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar37 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar37.Q();
                i0Var.s(false);
                break;
            case 40:
                i0Var.j0(-1961905767);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar38 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar38.g0();
                i0Var.s(false);
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                i0Var.j0(-1961903091);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar39 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar39.e0();
                i0Var.s(false);
                break;
            case 42:
                i0Var.j0(-1961900721);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar40 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar40.b1();
                i0Var.s(false);
                break;
            case 43:
                i0Var.j0(-1961898383);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar41 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar41.L1();
                i0Var.s(false);
                break;
            case 44:
                i0Var.j0(-1961896213);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar42 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar42.h();
                i0Var.s(false);
                break;
            case 45:
                i0Var.j0(-1961894032);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar43 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar43.H();
                i0Var.s(false);
                break;
            case 46:
                i0Var.j0(-1961891507);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar44 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar44.e0();
                i0Var.s(false);
                break;
            case 47:
                i0Var.j0(-1961889009);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar45 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar45.b1();
                i0Var.s(false);
                break;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                i0Var.j0(-1961886571);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar46 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar46.U1();
                i0Var.s(false);
                break;
            case 49:
                i0Var.j0(-1961883881);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar47 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar47.z();
                i0Var.s(false);
                break;
            case 50:
                i0Var.j0(-1961881458);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar48 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar48.D0();
                i0Var.s(false);
                break;
            case 51:
                i0Var.j0(-1961879156);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar49 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar49.h0();
                i0Var.s(false);
                break;
            case 52:
                i0Var.j0(-1961877141);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar50 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar50.A1();
                i0Var.s(false);
                break;
            case 53:
                i0Var.j0(-1961875058);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar51 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar51.j1();
                i0Var.s(false);
                break;
            case 54:
                i0Var.j0(-1961872784);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar52 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar52.T();
                i0Var.s(false);
                break;
            case 55:
                i0Var.j0(-1961870513);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar53 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar53.v0();
                i0Var.s(false);
                break;
            case 56:
                i0Var.j0(-1961868174);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar54 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar54.U0();
                i0Var.s(false);
                break;
            case 57:
                i0Var.j0(-1961865906);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar55 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar55.n();
                i0Var.s(false);
                break;
            case 58:
                i0Var.j0(-1961863763);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar56 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar56.t0();
                i0Var.s(false);
                break;
            case 59:
                i0Var.j0(-1961861749);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar57 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar57.G();
                i0Var.s(false);
                break;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                i0Var.j0(-1961859896);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar58 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar58.F();
                i0Var.s(false);
                break;
            case 61:
                i0Var.j0(-1961858103);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar59 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar59.R0();
                i0Var.s(false);
                break;
            case 62:
                i0Var.j0(-1961856114);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar60 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar60.c1();
                i0Var.s(false);
                break;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                i0Var.j0(-1961854003);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar61 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar61.N1();
                i0Var.s(false);
                break;
            case 64:
                i0Var.j0(-1961851858);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar62 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar62.B0();
                i0Var.s(false);
                break;
            case 65:
                i0Var.j0(-1961849616);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar63 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar63.y0();
                i0Var.s(false);
                break;
            case 66:
                i0Var.j0(-1961847345);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar64 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar64.M0();
                i0Var.s(false);
                break;
            case 67:
                i0Var.j0(-1961844777);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar65 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar65.p1();
                i0Var.s(false);
                break;
            case 68:
                i0Var.j0(-1961841928);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar66 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar66.g1();
                i0Var.s(false);
                break;
            case 69:
                i0Var.j0(-1961839015);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar67 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar67.P();
                i0Var.s(false);
                break;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                i0Var.j0(-1961836432);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar68 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar68.T0();
                i0Var.s(false);
                break;
            case 71:
                i0Var.j0(-1961834415);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar69 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar69.L1();
                i0Var.s(false);
                break;
            case 72:
                i0Var.j0(-1961831724);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar70 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar70.r();
                i0Var.s(false);
                break;
            case 73:
                i0Var.j0(-1961829103);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar71 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar71.l1();
                i0Var.s(false);
                break;
            case 74:
                i0Var.j0(-1961826509);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar72 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar72.Z();
                i0Var.s(false);
                break;
            case 75:
                i0Var.j0(-1961823920);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar73 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar73.S1();
                i0Var.s(false);
                break;
            case 76:
                i0Var.j0(-1961821193);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar74 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar74.S();
                i0Var.s(false);
                break;
            case 77:
                i0Var.j0(-1961818479);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar75 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar75.O1();
                i0Var.s(false);
                break;
            case 78:
                i0Var.j0(-1961815919);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar76 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar76.z0();
                i0Var.s(false);
                break;
            case 79:
                i0Var.j0(-1961813523);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar77 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar77.m1();
                i0Var.s(false);
                break;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                i0Var.j0(-1961811251);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar78 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar78.x1();
                i0Var.s(false);
                break;
            case 81:
                i0Var.j0(-1961808749);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar79 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar79.Y1();
                i0Var.s(false);
                break;
            case 82:
                i0Var.j0(-1961805995);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar80 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar80.d();
                i0Var.s(false);
                break;
            case 83:
                i0Var.j0(-1961803212);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar81 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar81.e1();
                i0Var.s(false);
                break;
            case 84:
                i0Var.j0(-1961800230);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar82 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar82.s0();
                i0Var.s(false);
                break;
            case 85:
                i0Var.j0(-1961797780);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar83 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar83.o();
                i0Var.s(false);
                break;
            case 86:
                i0Var.j0(-1961795698);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar84 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar84.K1();
                i0Var.s(false);
                break;
            case 87:
                i0Var.j0(-1961793192);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar85 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar85.m();
                i0Var.s(false);
                break;
            case 88:
                i0Var.j0(-1961790278);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar86 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar86.c();
                i0Var.s(false);
                break;
            case 89:
                i0Var.j0(-1961787236);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar87 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar87.J1();
                i0Var.s(false);
                break;
            case 90:
                i0Var.j0(-1961784592);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar88 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar88.v1();
                i0Var.s(false);
                break;
            case 91:
                i0Var.j0(-1961782353);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar89 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar89.V1();
                i0Var.s(false);
                break;
            case 92:
                i0Var.j0(-1961779784);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar90 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar90.D1();
                i0Var.s(false);
                break;
            case 93:
                i0Var.j0(-1961777528);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar91 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar91.H1();
                i0Var.s(false);
                break;
            case 94:
                i0Var.j0(-1961775374);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar92 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar92.A();
                i0Var.s(false);
                break;
            case 95:
                i0Var.j0(-1961772844);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar93 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar93.J0();
                i0Var.s(false);
                break;
            case 96:
                i0Var.j0(-1961770185);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar94 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar94.E1();
                i0Var.s(false);
                break;
            case 97:
                i0Var.j0(-1961767367);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar95 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar95.c0();
                i0Var.s(false);
                break;
            case 98:
                i0Var.j0(-1961764586);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar96 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar96.u1();
                i0Var.s(false);
                break;
            case 99:
                i0Var.j0(-1961762129);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar97 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar97.N0();
                i0Var.s(false);
                break;
            case 100:
                i0Var.j0(-1961759691);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar98 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar98.Z0();
                i0Var.s(false);
                break;
            case 101:
                i0Var.j0(-1961756904);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar99 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar99.h1();
                i0Var.s(false);
                break;
            case 102:
                i0Var.j0(-1961754549);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar100 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar100.q1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                i0Var.j0(-1961752466);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar101 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar101.O0();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                i0Var.j0(-1961750290);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar102 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar102.f1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                i0Var.j0(-1961747786);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar103 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar103.y();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                i0Var.j0(-1961745001);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar104 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar104.n0();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                i0Var.j0(-1961742086);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar105 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar105.y1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                i0Var.j0(-1961739247);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar106 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar106.J();
                i0Var.s(false);
                break;
            case 109:
                i0Var.j0(-1961736419);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar107 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar107.P1();
                i0Var.s(false);
                break;
            case 110:
                i0Var.j0(-1961733318);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar108 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar108.u();
                i0Var.s(false);
                break;
            case 111:
                i0Var.j0(-1961730343);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar109 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar109.B1();
                i0Var.s(false);
                break;
            case 112:
                i0Var.j0(-1961727399);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar110 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar110.x0();
                i0Var.s(false);
                break;
            case 113:
                i0Var.j0(-1961724323);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar111 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar111.e();
                i0Var.s(false);
                break;
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                i0Var.j0(-1961721222);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar112 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar112.f0();
                i0Var.s(false);
                break;
            case 115:
                i0Var.j0(-1961718247);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar113 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar113.b0();
                i0Var.s(false);
                break;
            case 116:
                i0Var.j0(-1961715303);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar114 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar114.G1();
                i0Var.s(false);
                break;
            case 117:
                i0Var.j0(-1961712655);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar115 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar115.H0();
                i0Var.s(false);
                break;
            case 118:
                i0Var.j0(-1961710255);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar116 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar116.l0();
                i0Var.s(false);
                break;
            case 119:
                i0Var.j0(-1961707921);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar117 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar117.q0();
                i0Var.s(false);
                break;
            case 120:
                i0Var.j0(-1961705649);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar118 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar118.u0();
                i0Var.s(false);
                break;
            case 121:
                i0Var.j0(-1961703377);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar119 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar119.W0();
                i0Var.s(false);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                i0Var.j0(-1961700940);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar120 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar120.E0();
                i0Var.s(false);
                break;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                i0Var.j0(-1961698348);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar121 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar121.m0();
                i0Var.s(false);
                break;
            case 124:
                i0Var.j0(-1961695756);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar122 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar122.t1();
                i0Var.s(false);
                break;
            case 125:
                i0Var.j0(-1961692967);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar123 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar123.E();
                i0Var.s(false);
                break;
            case 126:
                i0Var.j0(-1961690417);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar124 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar124.p0();
                i0Var.s(false);
                break;
            case 127:
                i0Var.j0(-1961688210);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar125 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar125.V();
                i0Var.s(false);
                break;
            case 128:
                i0Var.j0(-1961686001);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar126 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar126.i0();
                i0Var.s(false);
                break;
            case 129:
                i0Var.j0(-1961683859);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar127 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar127.d0();
                i0Var.s(false);
                break;
            default:
                throw w.y(-1961991160, i0Var, false);
        }
        i0Var.s(false);
        return jD;
    }

    public static final a U(a aVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.f16175a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            a aVar2 = new a(new int[]{i3, i2});
            float[] fArr = aVar.f16176c;
            float[] fArr2 = aVar2.f16176c;
            for (int i4 = 0; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i3; i5++) {
                    fArr2[(i5 * i2) + i4] = fArr[(i4 * i3) + i5];
                }
            }
            return aVar2;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final a V(a aVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.f16175a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            a aVar2 = new a(new int[]{i4, i3, i2});
            float[] fArr = aVar.f16176c;
            float[] fArr2 = aVar2.f16176c;
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i3; i6++) {
                    for (int i7 = 0; i7 < i4; i7++) {
                        fArr2[androidx.compose.ui.unit.a.a(i6, i2, i7 * i2 * i3, i5)] = fArr[androidx.compose.ui.unit.a.a(i6, i4, i5 * i3 * i4, i7)];
                    }
                }
            }
            return aVar2;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final void a(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, Function0 function0) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-220526396);
        int i3 = 2;
        int i4 = (i0Var.i(function0) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.dodigitalmenu.b.ic_close_sheet, i0Var, 0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.o(nVar, 32.0f), androidx.compose.foundation.shape.g.f4514a);
            boolean z = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(17, function0);
                i0Var.t0(objU);
            }
            k1.b(cVarA0, "close", j.a(qVarA, t1.a(), new e0(0, (Function0) objU)), 0L, i0Var, 56, 8);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.g(function0, qVar, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x0111  */
    /* JADX WARN: Code duplicated, block: B:60:0x013c  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x0240  */
    /* JADX WARN: Code duplicated, block: B:80:0x024a  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void b(androidx.compose.ui.q qVar, Function0 function0, String str, in.swiggy.android.dls.icon.compose.b bVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        String str2;
        in.swiggy.android.dls.icon.compose.b bVar2;
        int i5;
        boolean z;
        in.swiggy.android.dls.icon.compose.b bVar3;
        y1 y1VarW;
        int i6;
        boolean zF;
        long jZ;
        long jI0;
        boolean z2;
        Object objU;
        Function0 function1;
        function0.getClass();
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(388492719);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i4 | (i0Var.i(function0) ? 32 : 16);
        if ((i2 & 384) == 0) {
            str2 = str;
            i7 |= i0Var.g(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i3 & 8) == 0) {
            bVar2 = bVar;
            int i8 = i0Var.g(bVar2) ? Barcode.FORMAT_PDF417 : 1024;
            i5 = i7 | i8;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) == 0 && !i0Var.F()) {
                    i0Var.c0();
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                    }
                } else if ((i3 & 8) != 0) {
                    bVar2 = in.swiggy.android.listingkit.e.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                        in.swiggy.android.listingkit.e.b = bVar2;
                    }
                    i5 &= -7169;
                }
                i6 = i5;
                in.swiggy.android.dls.icon.compose.b bVar4 = bVar2;
                i0Var.t();
                j0 j0Var = (j0) i0Var.k(k0.f44780a);
                zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(in.swiggy.android.composer.common.s.f37745a));
                androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
                if (zF) {
                    i0Var.j0(-320637597);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jZ = wVar.Z();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-320636588);
                    i0Var.s(false);
                    jZ = androidx.compose.ui.graphics.a0.f7009e;
                }
                int i9 = j0Var.f44774d;
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, jZ, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, i9)));
                if (zF) {
                    i0Var.j0(-320629215);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jI0 = wVar2.z0();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-320626720);
                    jI0 = u.i0(CardThemeColor.COLOR_BORDER_SECONDARY, i0Var);
                    i0Var.s(false);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.f(qVarD, 1.0f, jI0, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, i9))), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, i9)));
                if ((i6 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.accounts.components.ui.screen.d(18, function0);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarA, false, null, null, null, (Function0) objU, 15);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = j.d(i0Var, qVarK);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                Function1 function5 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function5);
                Function2 function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(n2.e(androidx.compose.foundation.layout.k.l(androidx.compose.ui.n.b, 16.0f, 10.0f), 1.0f), androidx.compose.ui.b.f6882e);
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
                int iHashCode2 = Long.hashCode(i0Var.T);
                k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = j.d(i0Var, qVarA2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD3, function6, 1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, ((i6 >> 6) & 14) | 432, 0, 8176);
                i0Var = i0Var;
                bVar2 = bVar4;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "Search", null, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3120 | ((i6 >> 9) & 14), 20);
                i0Var.s(true);
                i0Var.s(true);
            } else {
                i0Var.c0();
            }
            bVar3 = bVar2;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(qVar, function0, str, bVar3, i2, i3, 5);
            }
        }
        bVar2 = bVar;
        i5 = i7 | i8;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) == 0) {
                if ((i3 & 8) != 0) {
                    bVar2 = in.swiggy.android.listingkit.e.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                        in.swiggy.android.listingkit.e.b = bVar2;
                    }
                    i5 &= -7169;
                }
            } else if ((i3 & 8) != 0) {
                bVar2 = in.swiggy.android.listingkit.e.b;
                if (bVar2 == null) {
                    bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                    in.swiggy.android.listingkit.e.b = bVar2;
                }
                i5 &= -7169;
            }
            i6 = i5;
            in.swiggy.android.dls.icon.compose.b bVar5 = bVar2;
            i0Var.t();
            j0 j0Var2 = (j0) i0Var.k(k0.f44780a);
            zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(in.swiggy.android.composer.common.s.f37745a));
            androidx.compose.ui.q qVarE2 = n2.e(qVar, 1.0f);
            if (zF) {
                i0Var.j0(-320637597);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jZ = wVar3.Z();
                i0Var.s(false);
            } else {
                i0Var.j0(-320636588);
                i0Var.s(false);
                jZ = androidx.compose.ui.graphics.a0.f7009e;
            }
            int i10 = j0Var2.f44774d;
            androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(qVarE2, jZ, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, i10)));
            if (zF) {
                i0Var.j0(-320629215);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jI0 = wVar4.z0();
                i0Var.s(false);
            } else {
                i0Var.j0(-320626720);
                jI0 = u.i0(CardThemeColor.COLOR_BORDER_SECONDARY, i0Var);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarA3 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.f(qVarD4, 1.0f, jI0, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, i10))), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, i10)));
            if ((i6 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU = i0Var.U();
            if (z2) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(18, function0);
                i0Var.t0(objU);
            } else {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(18, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(qVarA3, false, null, null, null, (Function0) objU, 15);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD5 = j.d(i0Var, qVarK2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM3, function8);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD5, function11);
            androidx.compose.ui.q qVarA4 = androidx.compose.foundation.layout.w.f3660a.a(n2.e(androidx.compose.foundation.layout.k.l(androidx.compose.ui.n.b, 16.0f, 10.0f), 1.0f), androidx.compose.ui.b.f6882e);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode4 = Long.hashCode(i0Var.T);
            k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD6 = j.d(i0Var, qVarA4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function8);
            androidx.activity.a.u(iHashCode4, i0Var, function9, i0Var, function10);
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD6, function11, 1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, ((i6 >> 6) & 14) | 432, 0, 8176);
            i0Var = i0Var;
            bVar2 = bVar5;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "Search", null, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3120 | ((i6 >> 9) & 14), 20);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        bVar3 = bVar2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(qVar, function0, str, bVar3, i2, i3, 5);
        }
    }

    public static final void c(String str, Integer num, String str2, String str3, boolean z, y yVar, ImageScaleType imageScaleType, boolean z2, in.swiggy.android.widget.image.compose.c cVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z3;
        androidx.compose.ui.layout.n nVar;
        androidx.compose.foundation.shape.f fVarB;
        str.getClass();
        str2.getClass();
        str3.getClass();
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1284092314);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(num) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(str3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(yVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.e(imageScaleType == null ? -1 : imageScaleType.ordinal()) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            z3 = z2;
            i3 |= i0Var.h(z3) ? 8388608 : 4194304;
        } else {
            z3 = z2;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= i0Var.g(cVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= i0Var.g(qVar) ? 536870912 : 268435456;
        }
        if (i0Var.Z(i3 & 1, (i3 & 306783379) != 306783378)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            imageScaleType.getClass();
            int i4 = in.swiggy.android.widget.image.compose.b.f73531a[imageScaleType.ordinal()];
            if (i4 == 1) {
                nVar = androidx.compose.ui.layout.o.f7684g;
            } else if (i4 == 2) {
                nVar = androidx.compose.ui.layout.o.b;
            } else if (i4 == 3) {
                nVar = androidx.compose.ui.layout.o.f7679a;
            } else {
                if (i4 != 4) {
                    p.j();
                    return;
                }
                nVar = androidx.compose.ui.layout.o.f7682e;
            }
            androidx.compose.ui.layout.n nVar2 = nVar;
            if (cVar != null) {
                fVarB = androidx.compose.foundation.shape.g.c(cVar.f73532a, cVar.b, cVar.f73534d, cVar.f73533c);
            } else {
                fVarB = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar, fVarB);
            int i5 = i3 & 14;
            boolean z4 = ((458752 & i3) == 131072) | (i5 == 4);
            Object objU2 = i0Var.U();
            if (z4 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.deal.and.offer.compose.i(yVar, str, 1);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            qVarA.getClass();
            lVar.getClass();
            function0.getClass();
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarA, lVar, null, false, null, null, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(5, function0), 28);
            androidx.compose.ui.q qVarI2 = androidx.compose.ui.n.b;
            if (z) {
                qVarI2 = in.swiggy.android.widget.compose.kit.e.i(qVarI2, lVar);
            }
            androidx.compose.ui.q qVarThen = qVarI.then(qVarI2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z5 = ((i3 & 896) == 256) | (i5 == 4);
            Object objU3 = i0Var.U();
            if (z5 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var.t0(objU3);
            }
            z2.a(n2.f3607c, null, false, androidx.compose.runtime.internal.g.d(-1261981118, new androidx.compose.material.i2((h1) objU3, num, context, str2, z3, str3, nVar2), i0Var), i0Var, 3078, 6);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.n(str, num, str2, str3, z, yVar, imageScaleType, z2, cVar, qVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0169  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void d(androidx.compose.ui.q qVar, androidx.compose.ui.f fVar, int i2, String str, androidx.compose.runtime.m mVar, int i3, int i4) {
        androidx.compose.ui.q qVar2;
        int i5;
        androidx.compose.ui.f fVar2;
        boolean z;
        boolean z2;
        androidx.compose.ui.q qVar3;
        androidx.compose.ui.f fVar3;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVar4;
        androidx.compose.ui.f fVar4;
        Function0 function0;
        i0 i0Var = (i0) mVar;
        i0Var.l0(464780072);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            qVar2 = qVar;
        } else if ((i3 & 6) == 0) {
            qVar2 = qVar;
            i5 = i3 | (i0Var.g(qVar2) ? 4 : 2);
        } else {
            qVar2 = qVar;
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                fVar2 = fVar;
                i5 |= i0Var.g(fVar2) ? 32 : 16;
            }
            z = false;
            if ((i5 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i5 & 1, z2)) {
                nVar = androidx.compose.ui.n.b;
                if (i6 != 0) {
                    qVar4 = nVar;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 != 0) {
                    fVar4 = androidx.compose.ui.b.f6888k;
                } else {
                    fVar4 = fVar2;
                }
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(z)), fVar4, i0Var, (((((i5 << 3) & 896) | ((i5 & 14) | 48)) >> 3) & 112) | 6);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = j.d(i0Var, qVar4);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                androidx.compose.ui.q qVarO = n2.o(nVar, 31.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarO, wVar.r0(), androidx.compose.foundation.shape.g.f4514a);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = j.d(i0Var, qVarD2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
                androidx.compose.ui.q qVar5 = qVar4;
                String strValueOf = String.valueOf(i2);
                androidx.compose.ui.f fVar5 = fVar4;
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                com.facebook.internal.x.g(strValueOf, textStyleV2, textColor, qVarA, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                i0Var.s(true);
                com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8184);
                i0Var.s(true);
                fVar3 = fVar5;
                qVar3 = qVar5;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                fVar3 = fVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.g(qVar3, fVar3, i2, str, i3, i4, 3);
            }
        }
        i5 |= 48;
        fVar2 = fVar;
        z = false;
        if ((i5 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i5 & 1, z2)) {
            nVar = androidx.compose.ui.n.b;
            if (i6 != 0) {
                qVar4 = nVar;
            } else {
                qVar4 = qVar2;
            }
            if (i7 != 0) {
                fVar4 = androidx.compose.ui.b.f6888k;
            } else {
                fVar4 = fVar2;
            }
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(z)), fVar4, i0Var, (((((i5 << 3) & 896) | ((i5 & 14) | 48)) >> 3) & 112) | 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = j.d(i0Var, qVar4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM3, function7);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD4, function10);
            androidx.compose.ui.q qVarO2 = n2.o(nVar, 31.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(qVarO2, wVar2.r0(), androidx.compose.foundation.shape.g.f4514a);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD6 = j.d(i0Var, qVarD5);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function6);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function7);
            androidx.activity.a.u(iHashCode4, i0Var, function8, i0Var, function9);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function10);
            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
            androidx.compose.ui.q qVar6 = qVar4;
            String strValueOf2 = String.valueOf(i2);
            androidx.compose.ui.f fVar6 = fVar4;
            TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
            com.facebook.internal.x.g(strValueOf2, textStyleV3, textColor2, qVarA2, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var.s(true);
            com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor2, null, 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8184);
            i0Var.s(true);
            fVar3 = fVar6;
            qVar3 = qVar6;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            fVar3 = fVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.g(qVar3, fVar3, i2, str, i3, i4, 3);
        }
    }

    public static final void e(in.swiggy.grouporder.states.n nVar, boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function0 function1;
        Function2 function5;
        androidx.compose.ui.n nVar2;
        boolean z2;
        boolean z3;
        Function0 function6 = function0;
        nVar.getClass();
        function6.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-117249363);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(nVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function6) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = j.d(i0Var, nVar3);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function12);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar3, 20.0f, 24.0f, 20.0f, 32.0f);
            int i4 = i3;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function8);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function9);
            androidx.activity.a.u(iHashCode2, i0Var, function10, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function12);
            int i5 = in.swiggy.grouporder.screens.c.f84541a[nVar.f84572f.ordinal()];
            if (i5 == 1) {
                i0Var.j0(-804048129);
                function2 = function9;
                function3 = function12;
                function4 = function10;
                function1 = function7;
                function5 = function8;
                nVar2 = nVar3;
                androidx.compose.foundation.p.a(coil.compose.b.h(nVar.f84568a, i0Var, 0), null, n2.g(n2.e(nVar3, 1.0f), 180.0f), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25008, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw w.y(-580128222, i0Var, false);
                }
                i0Var.j0(-803606906);
                in.swiggy.grouporder.states.t tVar = nVar.f84573g;
                if (tVar == null) {
                    i0Var.j0(-803606907);
                    z3 = false;
                } else {
                    z3 = false;
                    i0Var.j0(-803606906);
                    com.bumptech.glide.f.a(tVar, i0Var, 0);
                }
                i0Var.s(z3);
                i0Var.s(z3);
                function3 = function12;
                function2 = function9;
                function4 = function10;
                nVar2 = nVar3;
                function1 = function7;
                function5 = function8;
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.n nVar4 = nVar2;
            Function2 function13 = function5;
            com.facebook.internal.x.g(nVar.b, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarO, 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.facebook.internal.x.g(nVar.f84569c, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar4, 36.0f));
            androidx.camera.core.c.a(nVar.f84570d, nVar.f84571e, null, i0Var, 0);
            i0Var.s(true);
            if (z) {
                function6 = function0;
                z2 = false;
                i0Var.j0(1847537339);
            } else {
                i0Var.j0(1851083894);
                androidx.compose.ui.q qVarE = n2.e(nVar4, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode3 = Long.hashCode(i0Var.T);
                k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function13);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function2);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function11);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function3);
                function6 = function0;
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.b((i4 >> 6) & 14, i0Var, null, function6);
                i0Var.s(true);
                z2 = false;
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(nVar, z, function6, i2, 13);
        }
    }

    public static final void f(Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        Function0 function2 = function0;
        Function0 function3 = function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1476417125);
        int i3 = i2 | (i0Var.i(function2) ? 4 : 2) | (i0Var.i(function3) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(nVar, jQ1, fVarB), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            com.facebook.internal.x.g("Turn on precise location", TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, j2.a(nVar, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(21, function2);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_clear_filled_24dp), "Close", v.v(nVar, (Function0) objU), null, false, i0Var, 48, 24);
            i0Var.s(true);
            d(null, null, 1, "Go to Settings", i0Var, 3456, 3);
            d(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, nVar), null, 2, "Select Location", i0Var, 3462, 2);
            d(null, fVar, 3, "Grant location permission to Swiggy", i0Var, 3504, 1);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            in.swiggy.android.dls.compose.superbutton.w wVar2 = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            function2 = function0;
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, lVar, bVar, eVar, wVar2, rVar, buttonElevationConfig, "Cancel", (String) null, hVar, function2, 1024), qVarA, null, null, null, null, i0Var, 0, 60);
            androidx.compose.ui.q qVarA2 = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar2 = new in.swiggy.android.dls.compose.superbutton.o(null);
            boolean z2 = ((i3 & 112) == 32) | (i4 == 4);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                function3 = function1;
                objU2 = new in.swiggy.address.v5.ui.permissionCard.c(function3, function2, 2);
                i0Var.t0(objU2);
            } else {
                function3 = function1;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar2, rVar, buttonElevationConfig, "Settings", (String) null, hVar, (Function0) objU2, 1024), qVarA2, null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.h(function2, function3, i2, 6);
        }
    }

    public static final void g(Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-325011530);
        int i3 = (i0Var.i(function0) ? 32 : 16) | i2 | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(-1562064025);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.food.pmm.g(12);
                i0Var.t0(objU);
            }
            androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(-1387361980, new in.swiggy.address.formV2.ui.common.h(function0, function1, 4), i0Var), i0Var, 390, 2);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.h(function0, function1, i2, 5);
        }
    }

    public static ArrayList h(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jSONArray.get(i2);
            Object objI = null;
            if (obj == null) {
                obj = null;
            }
            if (obj instanceof JSONArray) {
                objI = h((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                objI = i((JSONObject) obj);
            } else if (!Intrinsics.e(obj, JSONObject.NULL)) {
                objI = obj;
            }
            arrayList.add(objI);
        }
        return arrayList;
    }

    public static TreeMap i(JSONObject jSONObject) throws JSONException {
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            Object objI = null;
            if (obj == null) {
                obj = null;
            }
            if (obj instanceof JSONArray) {
                objI = h((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                objI = i((JSONObject) obj);
            } else if (!Intrinsics.e(obj, JSONObject.NULL)) {
                objI = obj;
            }
            next.getClass();
            treeMap.put(next, objI);
        }
        return treeMap;
    }

    public static final boolean j(androidx.compose.ui.draganddrop.f fVar, long j2) {
        if (!fVar.f7911a.n) {
            return false;
        }
        androidx.compose.ui.node.t tVar = (androidx.compose.ui.node.t) androidx.compose.ui.node.k.j(fVar).G.f7780d;
        if (!tVar.X.n) {
            return false;
        }
        long jE0 = tVar.e0(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE0 & 4294967295L));
        long j3 = fVar.q;
        float f2 = ((int) (j3 >> 32)) + fIntBitsToFloat;
        float f3 = ((int) (j3 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f2) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f3;
    }

    public static final void k(androidx.compose.ui.draganddrop.f fVar, f.b bVar) {
        fVar.b1(bVar);
        fVar.d1(bVar);
    }

    public static final void l(b2 b2Var, Function1 function1) {
        if (function1.invoke(b2Var) != TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal) {
            return;
        }
        androidx.compose.ui.node.k.o(b2Var, function1);
    }

    public static final void m(Bundle bundle, androidx.compose.ui.graphics.layer.a aVar, t tVar) {
        bundle.getClass();
        try {
            if (bundle.containsKey("shownOffline")) {
                aVar.a(Boolean.TRUE, "shownOffline");
            }
            if (bundle.containsKey("moe_push_source")) {
                aVar.a(bundle.getString("moe_push_source"), "source");
            }
            if (bundle.containsKey("from_appOpen")) {
                String string = bundle.getString("from_appOpen");
                aVar.a(string != null ? Boolean.valueOf(Boolean.parseBoolean(string)) : null, "from_appOpen");
            }
            n(bundle, aVar, tVar);
            String string2 = bundle.getString("moe_cid_attr");
            if (string2 == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string2);
            if (jSONObject.length() == 0) {
                return;
            }
            String string3 = bundle.getString("moeFeatures");
            if (string3 != null) {
                JSONObject jSONObject2 = new JSONObject(string3);
                String string4 = jSONObject2.has("gKey") ? jSONObject2.getString("gKey") : null;
                if (string4 != null) {
                    aVar.a(string4, "group_key");
                }
                String string5 = jSONObject2.has("nId") ? jSONObject2.getString("nId") : null;
                if (string5 != null) {
                    aVar.a(string5, Constants.MessagePayloadKeys.COLLAPSE_KEY);
                }
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    String string6 = jSONObject.getString(next);
                    next.getClass();
                    aVar.a(string6, next);
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.campaigns.core.internal.utils.a(next, 21), 4);
                }
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new n(17), 4);
        }
    }

    public static final void n(Bundle bundle, androidx.compose.ui.graphics.layer.a aVar, t tVar) {
        String string;
        String strOptString;
        try {
            String string2 = bundle.getString("moeFeatures");
            JSONObject jSONObject = string2 != null ? new JSONObject(string2) : null;
            if (jSONObject != null && (strOptString = jSONObject.optString("displayName")) != null) {
                Object obj = StringsKt.T(strOptString) ? null : strOptString;
                if (obj != null) {
                    aVar.a(obj, "template_name");
                }
            }
            if (bundle.containsKey("moe_template_meta") && (string = bundle.getString("moe_template_meta")) != null && string.length() != 0) {
                JSONObject jSONObject2 = new JSONObject(string);
                String string3 = jSONObject2.getString("templateName");
                string3.getClass();
                int i2 = jSONObject2.getInt("cardId");
                int i3 = jSONObject2.getInt("widgetId");
                if (!StringsKt.T(string3)) {
                    aVar.a(string3, "template_name");
                }
                if (i2 != -1) {
                    aVar.a(Integer.valueOf(i2), "card_id");
                }
                if (i3 != -1) {
                    aVar.a(Integer.valueOf(i3), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new n(18), 4);
        }
    }

    public static final void o(a aVar, a aVar2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return;
        }
        try {
            aVar.getClass();
            aVar2.getClass();
            int[] iArr = aVar.f16175a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            float[] fArr = aVar.f16176c;
            float[] fArr2 = aVar2.f16176c;
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i3; i6++) {
                    for (int i7 = 0; i7 < i4; i7++) {
                        int iA = androidx.compose.ui.unit.a.a(i6, i4, i5 * i3 * i4, i7);
                        fArr[iA] = fArr[iA] + fArr2[i7];
                    }
                }
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
        }
    }

    public static final void p(View view, Boolean bool) {
        view.getClass();
        if (bool == null) {
            return;
        }
        view.clearAnimation();
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", bool.booleanValue() ? 0.0f : 1.0f, bool.booleanValue() ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public static void q(String str, boolean z) throws ParserException {
        if (!z) {
            throw ParserException.a(str, null);
        }
    }

    public static int r(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    public static final a s(a[] aVarArr) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            int i2 = aVarArr[0].f16175a[0];
            int i3 = 0;
            for (a aVar : aVarArr) {
                i3 += aVar.f16175a[1];
            }
            a aVar2 = new a(new int[]{i2, i3});
            float[] fArr = aVar2.f16176c;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 * i3;
                for (a aVar3 : aVarArr) {
                    float[] fArr2 = aVar3.f16176c;
                    int i6 = aVar3.f16175a[1];
                    System.arraycopy(fArr2, i4 * i6, fArr, i5, i6);
                    i5 += i6;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final a t(a aVar, a aVar2) {
        a aVar3;
        a aVar4 = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            aVar.getClass();
            aVar2.getClass();
            int[] iArr = aVar.f16175a;
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int[] iArr2 = aVar2.f16175a;
            int i6 = iArr2[0];
            int i7 = (i4 - i6) + 1;
            int i8 = iArr2[2];
            a aVar5 = new a(new int[]{i3, i7, i8});
            float[] fArr = aVar.f16176c;
            float[] fArr2 = aVar5.f16176c;
            float[] fArr3 = aVar2.f16176c;
            int i9 = 0;
            while (i9 < i3) {
                int i10 = i2;
                while (i10 < i8) {
                    int i11 = i2;
                    while (i11 < i7) {
                        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        aVar3 = aVar4;
                        int i12 = i2;
                        while (i12 < i6) {
                            while (i2 < i5) {
                                try {
                                    f2 = (fArr[((i12 + i11) * i5) + (i4 * i5 * i9) + i2] * fArr3[(((i12 * i5) + i2) * i8) + i10]) + f2;
                                    i2++;
                                } catch (Throwable th) {
                                    th = th;
                                    com.facebook.internal.instrument.crashshield.a.a(th, g.class);
                                    return aVar3;
                                }
                            }
                            i12++;
                            i2 = 0;
                        }
                        fArr2[androidx.compose.ui.unit.a.a(i11, i8, i7 * i8 * i9, i10)] = f2;
                        i11++;
                        aVar4 = aVar3;
                        i2 = 0;
                    }
                    i10++;
                    i2 = 0;
                }
                i9++;
                i2 = 0;
            }
            return aVar5;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = null;
        }
    }

    public static CameraDevice.StateCallback u(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new j1();
        }
        return arrayList.size() == 1 ? (CameraDevice.StateCallback) arrayList.get(0) : new i1(arrayList);
    }

    public static final a v(a aVar, a aVar2, a aVar3) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            aVar.getClass();
            aVar2.getClass();
            aVar3.getClass();
            int i2 = aVar.f16175a[0];
            int i3 = aVar3.f16175a[0];
            a aVarJ = J(aVar, aVar2);
            float[] fArr = aVar3.f16176c;
            float[] fArr2 = aVarJ.f16176c;
            for (int i4 = 0; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = (i4 * i3) + i5;
                    fArr2[i6] = fArr2[i6] + fArr[i5];
                }
            }
            return aVarJ;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final a w(String[] strArr, a aVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            return null;
        }
        try {
            aVar.getClass();
            int length = strArr.length;
            int i2 = aVar.f16175a[1];
            a aVar2 = new a(new int[]{length, 128, i2});
            float[] fArr = aVar2.f16176c;
            float[] fArr2 = aVar.f16176c;
            for (int i3 = 0; i3 < length; i3++) {
                int[] iArrC = h.f16201a.c(strArr[i3]);
                for (int i4 = 0; i4 < 128; i4++) {
                    System.arraycopy(fArr2, iArrC[i4] * i2, fArr, (i2 * i4) + (i2 * 128 * i3), i2);
                }
            }
            return aVar2;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, g.class);
            return null;
        }
    }

    public static final float x(float f2) {
        float f3 = f2 - 6.0f;
        return androidx.compose.ui.unit.g.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0 ? f3 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final void y(View view, boolean z, boolean z2) {
        view.getClass();
        view.animate().cancel();
        if (!z) {
            if (view.getVisibility() == 0 && view.getAlpha() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && z2) {
                view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(450L).setListener(new in.swiggy.android.food.utils.c(view, 3)).start();
                return;
            } else {
                view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setVisibility(8);
                return;
            }
        }
        if (view.getVisibility() != 0) {
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(450L).setListener(null).start();
        } else if (view.getAlpha() < 1.0f) {
            view.animate().alpha(1.0f).setDuration(450L).setListener(null).start();
        }
    }

    public static void z(String str, Context context, Function1 function1) {
        str.getClass();
        context.getClass();
        com.google.android.play.core.appupdate.b.u0(str, new androidx.compose.animation.core.a((Object) context, (Object) str, (Serializable) "", (kotlin.f) function1, 26));
    }
}
