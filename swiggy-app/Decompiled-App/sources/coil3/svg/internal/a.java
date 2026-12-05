package coil3.svg.internal;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.TtsSpan;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.k0;
import androidx.activity.l0;
import androidx.collection.b0;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.foundation.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v2;
import androidx.compose.runtime.composer.gapbuffer.g;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.n0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import androidx.compose.ui.text.e1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.databinding.ObservableField;
import androidx.databinding.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.compose.LifecycleEffectKt;
import com.facebook.k;
import com.facebook.p;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.commonapp.databinding.u0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.compose.screen.host.jc;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.databinding.q0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.viewmodels.i;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.collection.viewmodel.c;
import in.swiggy.android.imCart.crouton.p002enum.Transition;
import in.swiggy.android.listingkit.utils.d;
import in.swiggy.android.mndutils.litemode.e;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.LegalDrinkingAgeConfig;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.TextBoxHeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.grid.text.box.v2.compose.kit.GridTextBoxV2Alignment;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.select.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f13869a = 5;

    public static String A(d dVar) {
        try {
            return new z(p0.g(new Pair("entity_type", m.c(dVar.f55471a)), new Pair("is_capping_enabled", m.a(Boolean.valueOf(dVar.b))), new Pair("entity_id", m.c(dVar.f55472c)), new Pair("page", m.c(dVar.f55473d)), new Pair("collection_id", m.c(dVar.f55474e)))).toString();
        } catch (Exception e2) {
            w.g(e2.getMessage());
            return "-";
        }
    }

    public static final File B() {
        File file = new File(k.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final void C(View view, int i2, boolean z) {
        view.getClass();
        if (z) {
            if (i2 == Transition.UP_DOWN.ordinal()) {
                view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                view.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 7), 3020L);
            } else if (i2 == Transition.UP.ordinal()) {
                view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
            } else if (i2 == Transition.DOWN.ordinal()) {
                view.animate().translationY(500.0f).setDuration(300L).start();
            }
        }
    }

    public static void D(DiscoveryFragment discoveryFragment, ViewGroup viewGroup) {
        boolean z = viewGroup.findViewWithTag("dineout_lite_switching") != null;
        if (viewGroup.getChildCount() <= 0 || z) {
            viewGroup.removeAllViews();
            androidx.databinding.z zVarD = h.d(discoveryFragment.getLayoutInflater().cloneInContext(new ContextThemeWrapper(viewGroup.getContext(), ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).X4().b())), t.home_shimmer_dineout, viewGroup, true, null);
            zVarD.getClass();
            q0 q0Var = (q0) zVarD;
            q0Var.Z(new c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false));
            q0Var.J(discoveryFragment);
            q0Var.j();
        }
    }

    public static void E(DiscoveryFragment discoveryFragment, ViewGroup viewGroup) {
        if (viewGroup.findViewWithTag("dineout_lite_switching") != null) {
            return;
        }
        viewGroup.removeAllViews();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(viewGroup.getContext(), ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).X4().b());
        int i2 = 1;
        androidx.databinding.z zVarD = h.d(discoveryFragment.getLayoutInflater().cloneInContext(contextThemeWrapper), in.swiggy.android.mndutils.k.dineout_lite_switching_layout, viewGroup, true, null);
        zVarD.getClass();
        in.swiggy.android.mndutils.databinding.a aVar = (in.swiggy.android.mndutils.databinding.a) zVarD;
        aVar.f10142e.setTag("dineout_lite_switching");
        synchronized (in.swiggy.android.mndutils.litemode.a.f57155a) {
            in.swiggy.android.mndutils.litemode.a.f57158e = true;
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(new int[]{f.subBrandsDinecashPrimary, f.colorBorderTertiary});
        typedArrayObtainStyledAttributes.getClass();
        try {
            e eVar = new e(typedArrayObtainStyledAttributes.getColor(0, 0), typedArrayObtainStyledAttributes.getColor(1, 0));
            typedArrayObtainStyledAttributes.recycle();
            aVar.Z(eVar);
            aVar.J(discoveryFragment);
            aVar.j();
            if (in.swiggy.android.mndutils.litemode.a.d()) {
                in.swiggy.android.mndutils.litemode.a.f57159f = eVar;
                if (!in.swiggy.android.mndutils.litemode.a.f57156c) {
                    int i3 = in.swiggy.android.mndutils.litemode.a.f57160g;
                }
                eVar.U3(new in.swiggy.android.mndutils.litemode.b(eVar, in.swiggy.android.mndutils.litemode.a.f57160g, i2));
            }
            aVar.f10142e.addOnAttachStateChangeListener(new androidx.appcompat.view.menu.e(eVar, 3));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static final boolean F(StackTraceElement stackTraceElement) {
        stackTraceElement.getClass();
        String className = stackTraceElement.getClassName();
        className.getClass();
        if (x.x(className, "com.facebook", false)) {
            return true;
        }
        String className2 = stackTraceElement.getClassName();
        className2.getClass();
        return x.x(className2, "com.meta", false);
    }

    public static final boolean G(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stackTraceElement.getClass();
                if (F(stackTraceElement)) {
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    if (!x.x(className, "com.facebook.appevents.codeless", false)) {
                        String className2 = stackTraceElement.getClassName();
                        className2.getClass();
                        if (!x.x(className2, "com.facebook.appevents.suggestedevents", false)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    methodName.getClass();
                    if (x.x(methodName, "onClick", false)) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        methodName2.getClass();
                        if (x.x(methodName2, "onItemClick", false)) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            methodName3.getClass();
                            if (!x.x(methodName3, "onTouch", false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final in.swiggy.android.dodigitalmenu.lda.a H(RestaurantMenuConfig restaurantMenuConfig) {
        LegalDrinkingAgeConfig legalDrinkingAgeConfig;
        int i2;
        if (restaurantMenuConfig == null || restaurantMenuConfig.f65271a != DigitalMenuVersion.DIGITAL_MENU_VERSION_V2 || (legalDrinkingAgeConfig = restaurantMenuConfig.f65276g) == null || !legalDrinkingAgeConfig.f65263a || (i2 = legalDrinkingAgeConfig.b) <= 0) {
            return null;
        }
        return new in.swiggy.android.dodigitalmenu.lda.a(i2, legalDrinkingAgeConfig.f65264c, legalDrinkingAgeConfig.f65265d, legalDrinkingAgeConfig.f65266e, legalDrinkingAgeConfig.f65267f, legalDrinkingAgeConfig.f65268g);
    }

    public static final StringBuilder I() {
        return new StringBuilder();
    }

    public static String J(Uri uri, List list, Set set) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (set.contains(str)) {
                return uri.getQueryParameter(str);
            }
        }
        return null;
    }

    public static String K(Bundle bundle, Set set, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (set.contains(str)) {
                return bundle.getString(str);
            }
        }
        return null;
    }

    public static final JSONObject L(String str) {
        File fileB = B();
        if (fileB != null && str != null) {
            try {
                return new JSONObject(com.facebook.internal.x.x0(new FileInputStream(new File(fileB, str))));
            } catch (Exception unused) {
                s(str);
            }
        }
        return null;
    }

    public static final void M(View view) {
        view.getClass();
        view.setOnTouchListener(new in.swiggy.android.a(13));
    }

    public static final void N(String str, JSONArray jSONArray, com.facebook.m mVar) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, JSONArrayInstrumentation.toString(jSONArray));
            JSONObject jSONObjectT = com.facebook.internal.x.T();
            if (jSONObjectT != null) {
                Iterator<String> itKeys = jSONObjectT.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectT.get(next));
                }
            }
            String str2 = p.f16375j;
            com.moengage.pushbase.a.M(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{k.b()}, 1)), jSONObject, mVar).d();
        } catch (JSONException unused) {
        }
    }

    public static final void O(View view, ObservableField observableField) {
        Float f2;
        view.getClass();
        int iFloatValue = (observableField == null || (f2 = (Float) observableField.e()) == null) ? -2 : (int) f2.floatValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height == iFloatValue) {
            return;
        }
        layoutParams.height = iFloatValue;
        view.requestLayout();
    }

    public static boolean P(int i2) {
        return f13869a <= i2;
    }

    public static boolean Q(DiscoveryFragment discoveryFragment) {
        MutableLiveData mutableLiveData;
        if (s.H(discoveryFragment.B1()) && in.swiggy.android.mndutils.litemode.a.b && !in.swiggy.android.mndutils.litemode.a.f57157d) {
            q qVar = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).I4().get())).f85010f.getValue()).b;
            if (!in.swiggy.android.mndutils.litemode.a.f57161h && !(qVar instanceof l) && !(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.p)) {
                i iVar = (i) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).M2.b;
                if (!((iVar == null || (mutableLiveData = iVar.F) == null) ? false : Intrinsics.e(mutableLiveData.getValue(), Boolean.TRUE))) {
                    return true;
                }
                in.swiggy.android.mndutils.litemode.a.f57161h = true;
                return false;
            }
        }
        return false;
    }

    public static void R(FrameLayout frameLayout, DiscoveryFragment discoveryFragment) {
        View childAt;
        DLSLottieAnimationView dLSLottieAnimationView;
        DLSLottieAnimationView dLSLottieAnimationView2;
        in.swiggy.android.web.loader.a aVar;
        if (frameLayout == null || (childAt = frameLayout.getChildAt(0)) == null) {
            return;
        }
        in.swiggy.android.web.databinding.c cVar = (in.swiggy.android.web.databinding.c) h.a(childAt);
        if (cVar != null && (aVar = cVar.x) != null) {
            aVar.d();
        }
        if (((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42251m.f64514f) {
            if (cVar == null || (dLSLottieAnimationView2 = cVar.w) == null) {
                return;
            }
            dLSLottieAnimationView2.i();
            return;
        }
        if (cVar == null || (dLSLottieAnimationView = cVar.w) == null) {
            return;
        }
        dLSLottieAnimationView.j();
    }

    public static in.swiggy.android.mxn.d S(WidgetBorder widgetBorder, in.swiggy.android.commons.utils.contextservice.c cVar) {
        Float fValueOf = Float.valueOf(widgetBorder.getHeight());
        String color = widgetBorder.getColor();
        if (color == null) {
            return null;
        }
        return new in.swiggy.android.mxn.d(in.swiggy.android.utils.k.d(fValueOf.floatValue(), cVar) * 1.5f, color);
    }

    public static in.swiggy.android.mxn.c T(WidgetBorderStyle widgetBorderStyle, in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        if (widgetBorderStyle != null) {
            WidgetBorder top = widgetBorderStyle.getTop();
            in.swiggy.android.mxn.d dVarS = top != null ? S(top, cVar) : null;
            WidgetBorder bottom = widgetBorderStyle.getBottom();
            in.swiggy.android.mxn.d dVarS2 = bottom != null ? S(bottom, cVar) : null;
            WidgetBorder left = widgetBorderStyle.getLeft();
            in.swiggy.android.mxn.d dVarS3 = left != null ? S(left, cVar) : null;
            WidgetBorder right = widgetBorderStyle.getRight();
            in.swiggy.android.mxn.d dVarS4 = right != null ? S(right, cVar) : null;
            if (dVarS != null || dVarS2 != null || dVarS3 != null || dVarS4 != null) {
                return new in.swiggy.android.mxn.c(dVarS, dVarS3, dVarS4, dVarS2);
            }
        }
        return null;
    }

    public static in.swiggy.android.mxn.e U(CornerRadius cornerRadius, in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        if (cornerRadius == null) {
            return null;
        }
        if (cornerRadius.getTopRight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && cornerRadius.getTopLeft() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && cornerRadius.getBottomLeft() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && cornerRadius.getBottomRight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return null;
        }
        return new in.swiggy.android.mxn.e(in.swiggy.android.utils.k.d(cornerRadius.getTopLeft(), cVar) * 1.5f, in.swiggy.android.utils.k.d(cornerRadius.getTopRight(), cVar) * 1.5f, in.swiggy.android.utils.k.d(cornerRadius.getBottomLeft(), cVar) * 1.5f, in.swiggy.android.utils.k.d(cornerRadius.getBottomRight(), cVar) * 1.5f);
    }

    public static final TtsSpan V(e1 e1Var) {
        if (e1Var instanceof e1) {
            return new TtsSpan.VerbatimBuilder(e1Var.f8399a).build();
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    public static final in.swiggy.android.widget.grid.text.box.v2.compose.kit.a W(TextBoxHeaderStyling textBoxHeaderStyling, LabelFont labelFont, TextColor textColor) {
        TextColor textColor2;
        int iIntValue;
        Integer maxLines;
        String textColor3;
        TextColor textColorP;
        LabelFont textFontName = textBoxHeaderStyling != null ? textBoxHeaderStyling.getTextFontName() : null;
        if (textFontName != null) {
            labelFont = textFontName;
        }
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
        TextStyleV2 textStyleV2L0 = dlsFontZ == dlsFont ? androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)) : com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
        if (textBoxHeaderStyling == null || (textColor3 = textBoxHeaderStyling.getTextColor()) == null) {
            textColor2 = textColor;
        } else {
            if (StringsKt.T(textColor3)) {
                textColor3 = null;
            }
            if (textColor3 == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(textColor3, textColor)) == null) {
                textColor2 = textColor;
            } else {
                textColor2 = textColorP;
            }
        }
        if (textBoxHeaderStyling == null || (maxLines = textBoxHeaderStyling.getMaxLines()) == null) {
            iIntValue = 1;
        } else {
            if (maxLines.intValue() <= 0) {
                maxLines = null;
            }
            if (maxLines != null) {
                iIntValue = maxLines.intValue();
            } else {
                iIntValue = 1;
            }
        }
        return new in.swiggy.android.widget.grid.text.box.v2.compose.kit.a(textStyleV2L0, textColor2, iIntValue, (textBoxHeaderStyling != null ? textBoxHeaderStyling.getAlignment() : null) == LabelAlignment.CenterAlignment ? GridTextBoxV2Alignment.CENTER : GridTextBoxV2Alignment.START, textBoxHeaderStyling != null && textBoxHeaderStyling.getShowSeparator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.animation.core.v1, androidx.compose.runtime.tooling.j] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList X(g gVar, int i2, Integer num) {
        ?? jVar = new androidx.compose.runtime.tooling.j(gVar);
        i2 = gVar.q(i2);
        androidx.compose.runtime.composer.gapbuffer.b bVarA = gVar.a(i2);
        while (i2 >= 0) {
            jVar.l(gVar.i(i2), gVar.k(i2) ? gVar.p(i2, gVar.b) : androidx.compose.runtime.l.f6605a, gVar.f6385a.j(i2), num);
            if (i2 >= 0) {
                androidx.compose.runtime.composer.gapbuffer.b bVar = bVarA;
                bVarA = gVar.a(i2);
                i2 = gVar.q(i2);
                num = bVar;
            } else {
                num = bVarA;
            }
        }
        return (ArrayList) jVar.b;
    }

    public static void Y(n nVar, org.jsoup.nodes.n nVar2) {
        org.jsoup.nodes.n nVarO = nVar2;
        int i2 = 0;
        while (nVarO != null) {
            nVar.c(nVarO, i2);
            if (nVarO.g() > 0) {
                nVarO = (org.jsoup.nodes.n) nVarO.k().get(0);
                i2++;
            } else {
                while (nVarO.o() == null && i2 > 0) {
                    nVar.a(nVarO, i2);
                    nVarO = nVarO.f90290a;
                    i2--;
                }
                nVar.a(nVarO, i2);
                if (nVarO == nVar2) {
                    return;
                } else {
                    nVarO = nVarO.o();
                }
            }
        }
    }

    public static void Z(String str, String str2) {
        if (P(2)) {
            LogInstrumentation.v(str, str2);
        }
    }

    public static final void a(boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2, int i3) {
        boolean z2;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-361453782);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            z2 = z;
        } else if ((i2 & 6) == 0) {
            z2 = z;
            i4 = (i0Var.h(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        int i6 = 0;
        int i7 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            boolean z3 = i5 != 0 ? true : z2;
            androidx.navigationevent.d dVar = (androidx.navigationevent.d) i0Var.k(androidx.navigationevent.compose.b.f11228a);
            k0 k0Var = (k0) i0Var.k(androidx.activity.compose.q.f155a);
            if (k0Var == null) {
                i0Var.j0(1208426157);
                View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                view.getClass();
                while (true) {
                    if (view == null) {
                        k0Var = null;
                        break;
                    }
                    Object tag = view.getTag(l0.view_tree_on_back_pressed_dispatcher_owner);
                    k0 k0Var2 = tag instanceof k0 ? (k0) tag : null;
                    if (k0Var2 != null) {
                        k0Var = k0Var2;
                        break;
                    } else {
                        Object objI0 = com.google.android.play.core.appupdate.b.i0(view);
                        view = objI0 instanceof View ? (View) objI0 : null;
                    }
                }
                i0Var.s(false);
            } else {
                i0Var.j0(1208423708);
                i0Var.s(false);
            }
            if (k0Var == null) {
                i0Var.j0(1208428160);
                Object baseContext = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof k0) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                k0Var = (k0) baseContext;
                i0Var.s(false);
            } else {
                i0Var.j0(1208423789);
                i0Var.s(false);
            }
            Object obj = dVar == null ? k0Var : dVar;
            if (obj == null) {
                com.google.gson.internal.c.t("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj2 = objU;
            if (objU == w0Var) {
                androidx.activity.compose.internal.c cVar = new androidx.activity.compose.internal.c(dVar != null ? dVar.getF33883i() : null, k0Var != null ? k0Var.getOnBackPressedDispatcher() : null);
                i0Var.t0(cVar);
                obj2 = cVar;
            }
            androidx.activity.compose.internal.c cVar2 = (androidx.activity.compose.internal.c) obj2;
            long j2 = i0Var.T;
            boolean zG = i0Var.g(cVar2) | i0Var.f(j2);
            Object objU2 = i0Var.U();
            Object obj3 = objU2;
            if (zG || objU2 == w0Var) {
                androidx.activity.compose.n nVar = new androidx.activity.compose.n(new androidx.activity.compose.f(obj, j2));
                nVar.f152c = new androidx.activity.compose.b(i7);
                i0Var.t0(nVar);
                obj3 = nVar;
            }
            androidx.activity.compose.n nVar2 = (androidx.activity.compose.n) obj3;
            i0Var.j0(-585289004);
            boolean zI = i0Var.i(nVar2) | ((i4 & 112) == 32);
            Object objU3 = i0Var.U();
            Object obj4 = objU3;
            if (zI || objU3 == w0Var) {
                androidx.activity.compose.g gVar = new androidx.activity.compose.g(i6, nVar2, function0);
                i0Var.t0(gVar);
                obj4 = gVar;
            }
            androidx.compose.runtime.j.k((Function0) obj4, i0Var);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i8 = i4 & 14;
            int i9 = (i0Var.i(nVar2) ? 1 : 0) | (i8 != 4 ? 0 : 1);
            Object objU4 = i0Var.U();
            Object obj5 = objU4;
            if (i9 != 0 || objU4 == w0Var) {
                androidx.activity.compose.h hVar = new androidx.activity.compose.h(nVar2, z3, i6);
                i0Var.t0(hVar);
                obj5 = hVar;
            }
            LifecycleEffectKt.LifecycleStartEffect(boolValueOf, nVar2, null, (Function1) obj5, i0Var, i8, 4);
            boolean zI2 = i0Var.i(cVar2) | i0Var.i(nVar2);
            Object objU5 = i0Var.U();
            Object obj6 = objU5;
            if (zI2 || objU5 == w0Var) {
                androidx.activity.compose.i iVar = new androidx.activity.compose.i(i6, cVar2, nVar2);
                i0Var.t0(iVar);
                obj6 = iVar;
            }
            androidx.compose.runtime.j.d(cVar2, nVar2, (Function1) obj6, i0Var);
            i0Var.s(false);
            z2 = z3;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.activity.compose.j(z2, function0, i2, i3);
        }
    }

    public static void a0(String str, String str2) {
        if (P(5)) {
            LogInstrumentation.w(str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    public static final void b(in.swiggy.grouporder.states.d dVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        i0 i0Var;
        Function0 function0;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function1;
        Function2 function5;
        ?? r8;
        boolean z2;
        boolean z3;
        dVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-461720428);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var2.g(dVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        int i5 = i3;
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            Object objU = i0Var2.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = new in.swiggy.grouporder.states.k();
                i0Var2.t0(objU);
            }
            in.swiggy.grouporder.states.k kVar = (in.swiggy.grouporder.states.k) objU;
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function6);
            } else {
                i0Var2.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function11);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar, 20.0f, 28.0f, 20.0f, 32.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function6);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var2, function9, i0Var2, function10);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function11);
            String str = dVar.b;
            String str2 = dVar.f84551a;
            com.facebook.internal.x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8184);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            com.facebook.internal.x.g(dVar.f84552c, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            i0 i0Var3 = i0Var2;
            if (str2 == null || str2.length() == 0) {
                function0 = function6;
                function2 = function7;
                function3 = function8;
                function4 = function9;
                function1 = function10;
                function5 = function11;
                r8 = 0;
                i0Var3.j0(-1465602166);
            } else {
                i0Var3.j0(-1462846545);
                androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.foundation.shape.g.b(16.0f));
                c0 c0VarA = com.facebook.appevents.j.a(com.google.android.gms.dynamite.f.b0(i0Var3).X1(), 1.0f);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarD3, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(16.0f));
                z0 z0VarD2 = r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarG);
                i0Var3.n0();
                if (i0Var3.S) {
                    function0 = function6;
                    i0Var3.l(function0);
                } else {
                    function0 = function6;
                    i0Var3.w0();
                }
                function2 = function7;
                androidx.compose.runtime.j.r(i0Var3, z0VarD2, function2);
                function3 = function8;
                androidx.compose.runtime.j.r(i0Var3, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var3, function9, i0Var3, function10);
                androidx.compose.runtime.j.r(i0Var3, qVarD4, function11);
                androidx.compose.ui.q qVarG2 = n2.g(n2.s(nVar, 232.0f), 232.0f);
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                androidx.camera.core.impl.utils.executor.i.h(kVar, str2, wVar.a(qVarG2, gVar2), i0Var3, 6);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                androidx.compose.ui.q qVarA = wVar.a(n2.o(androidx.compose.foundation.layout.k.k(nVar, 16.0f), 20.0f), androidx.compose.ui.b.f6880c);
                boolean z4 = (i5 & 14) == 4;
                Object objU2 = i0Var3.U();
                if (z4 || objU2 == obj) {
                    objU2 = new in.swiggy.android.widget_item_textbanner.c(dVar, 20);
                    i0Var3.t0(objU2);
                }
                function5 = function11;
                function1 = function10;
                function4 = function9;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.grouporder.c.expand_qr, i0Var3, 0), "expand", in.swiggy.android.composer.utils.a.c(qVarA, (Function0) objU2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.a0.b, 5), i0Var3, 1572920, 56);
                x0.u(i0Var3, true, nVar, 28.0f, i0Var3);
                r8 = 0;
            }
            i0Var3.s(r8);
            androidx.camera.core.c.a(dVar.f84553d, dVar.f84554e, null, i0Var3, r8);
            i0Var3.s(true);
            if (z) {
                z2 = true;
                i4 = 6;
                z3 = false;
                i0Var3.j0(1683521844);
            } else {
                i0Var3.j0(1688158483);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var3, i0Var3);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i4 = 6;
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var3, 6);
                int iHashCode4 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarO);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var3, function4, i0Var3, function1);
                androidx.compose.runtime.j.r(i0Var3, qVarD5, function5);
                z3 = false;
                o.b(0, i0Var3, null, dVar.f84556g);
                z2 = true;
                i0Var3.s(true);
            }
            i0Var3.s(z3);
            i0Var3.s(z2);
            i0Var = i0Var3;
        } else {
            i4 = 6;
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, dVar, i4);
        }
    }

    public static final void b0(String str, String str2) {
        File fileB = B();
        if (fileB == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileB, str));
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public static final void c(in.swiggy.dls.componentkit.orderitemcard.models.k kVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        ?? r2;
        Function2 function2;
        Function2 function3;
        androidx.compose.ui.n nVar;
        i0 i0Var;
        char c2;
        Function2 function4;
        androidx.compose.ui.n nVar2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(635501850);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var2.i(kVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(n2.g(n2.e(androidx.compose.ui.draw.n.a(nVar3, fVarD), 1.0f), 56.0f), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.dls.componentkit.orderitemcard.ui.a.f81400a), new androidx.compose.ui.graphics.a0(in.swiggy.dls.componentkit.orderitemcard.ui.a.f81403e)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            in.swiggy.dls.componentkit.orderitemcard.models.j jVar = kVar.f81386a;
            List list = kVar.b;
            String str = jVar.f81382a;
            boolean z = jVar.f81385e;
            String str2 = jVar.f81384d;
            String str3 = jVar.f81383c;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarC, jVar.f81382a == null ? 12.0f : 8.0f, 8.0f, 8.0f, 8.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function8);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
            androidx.compose.ui.q qVarA = j2.a(n2.e(n2.c(nVar3, 1.0f), 1.0f), z ? 0.69f : 1.0f);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar2, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function8);
            if (str != null) {
                i0Var2.j0(-195498034);
                nVar = nVar3;
                function2 = function6;
                function4 = function7;
                c2 = 0;
                function3 = function5;
                androidx.compose.foundation.p.a(coil.compose.b.h(str, i0Var2, 0), in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.restaurant_image_description, new Object[]{str3}, i0Var2), n2.s(n2.g(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar3, androidx.compose.foundation.shape.g.b(8.0f)), in.swiggy.dls.componentkit.orderitemcard.ui.a.f81409k, androidx.compose.ui.graphics.i0.b), 40.0f), 40.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24576, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var = i0Var2;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 12.0f, i0Var, false);
            } else {
                function2 = function6;
                function3 = function5;
                nVar = nVar3;
                i0Var = i0Var2;
                c2 = 0;
                function4 = function7;
                i0Var.j0(-198235520);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarC2 = n2.c(j2.a(nVar, 1.0f), 1.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarC2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function2);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.restuarant, new Object[]{str3}, i0Var);
            boolean zG = i0Var.g(strZ);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.android.widget.menu.header.compose.p(strZ, 12);
                i0Var.t0(objU);
            }
            Function2 function9 = function4;
            i0Var2 = i0Var;
            Function2 function10 = function2;
            androidx.compose.ui.n nVar4 = nVar;
            Function2 function11 = function3;
            com.facebook.internal.x.g(str3, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
            if (str2.length() > 0) {
                i0Var2.j0(1090883346);
                String strZ2 = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.restuarant_address, new Object[]{str2}, i0Var2);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.ml.g.x(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zG2 = i0Var2.g(strZ2);
                Object objU2 = i0Var2.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.menu.header.compose.p(strZ2, 13);
                    i0Var2.t0(objU2);
                }
                nVar2 = nVar4;
                com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) objU2), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
            } else {
                nVar2 = nVar4;
                i0Var2.j0(1086845162);
            }
            i0Var2.s(false);
            boolean z2 = true;
            i0Var2.s(true);
            i0Var2.s(true);
            if (z) {
                i0Var2.j0(-1956584588);
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, 1, n2.c(nVar2, 1.0f));
                i2 i2VarA3 = g2.a(androidx.compose.foundation.layout.k.b, fVar, i0Var2, 54);
                int iHashCode4 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarM);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA3, function11);
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function10);
                androidx.activity.a.u(iHashCode4, i0Var2, function9, i0Var2, function1);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function8);
                if (list.isEmpty()) {
                    i0Var2.j0(-701961051);
                } else {
                    i0Var2.j0(-696974360);
                    String str4 = ((in.swiggy.dls.componentkit.orderitemcard.models.h) list.get(0)).f81378d;
                    String strZ3 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (str4.length() > 0) {
                        i0Var2.j0(2055731018);
                        strZ3 = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.order_status, new Object[]{str4}, i0Var2);
                    } else {
                        i0Var2.j0(-696798623);
                    }
                    i0Var2.s(false);
                    Integer num = ((in.swiggy.dls.componentkit.orderitemcard.models.h) list.get(0)).f81379e;
                    TextColor textColor = ((in.swiggy.dls.componentkit.orderitemcard.models.h) list.get(0)).f81380f;
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new v2(fVar2), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    boolean zG3 = i0Var2.g(strZ3);
                    Object objU3 = i0Var2.U();
                    if (zG3 || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.widget.menu.header.compose.p(strZ3, 14);
                        i0Var2.t0(objU3);
                    }
                    com.facebook.appevents.codeless.i.e(str4, num, androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU3), textColor, i0Var2, 0, 0);
                }
                i0Var2.s(false);
                z2 = true;
                i0Var2.s(true);
            } else {
                i0Var2.j0(-1961314940);
            }
            i0Var2.s(false);
            x0.u(i0Var2, z2, nVar2, 12.0f, i0Var2);
            r2 = z2;
        } else {
            r2 = 1;
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.dls.componentkit.orderitemcard.ui.d(kVar, i2, r2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    public static final void d(boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        long j2;
        h0 h0VarB;
        i0 i0Var = (i0) mVar;
        i0Var.l0(320229290);
        int i4 = 4;
        int i5 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jM1 = wVar.m1();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jQ1 = wVar2.Q1();
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            androidx.compose.ui.r rVar = (androidx.compose.ui.r) ((d0) objU).getCoroutineContext().get(androidx.compose.ui.b.p);
            if (((Boolean) i0Var.k(u1.f8147a)).booleanValue()) {
                z2 = false;
                j2 = jQ1;
                i0Var.j0(829069316);
                i0Var.s(false);
                h0VarB = null;
            } else {
                if (Intrinsics.c(rVar != null ? Float.valueOf(rVar.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    z2 = false;
                    j2 = jQ1;
                    i0Var.j0(829069316);
                    i0Var.s(false);
                    h0VarB = null;
                } else {
                    i0Var.j0(829118296);
                    androidx.compose.animation.core.i0 i0VarH = androidx.compose.animation.core.u1.h("Search results shimmer", i0Var, 0);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new androidx.compose.animation.core.x(14);
                        i0Var.t0(objU2);
                    }
                    j2 = jQ1;
                    h0VarB = androidx.compose.animation.core.u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, (androidx.compose.animation.core.w) objU2, 2), RepeatMode.Restart), "Search results shimmer progress", i0Var, 29112, 0);
                    z2 = false;
                    i0Var.s(false);
                }
            }
            androidx.compose.ui.q qVarThen = qVar.then(n2.f3607c);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
            i0Var.s(z2);
            d0Var.getClass();
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.layout.k.o(qVarThen, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new le(15);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU3);
            boolean zG = i0Var.g(h0VarB);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new in.swiggy.address.requestAddress.ui.d(h0VarB, i4);
                i0Var.t0(objU4);
            }
            Function0 function0 = (Function0) objU4;
            qVarA.getClass();
            function0.getClass();
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.h.b(androidx.compose.ui.graphics.i0.h(qVarA, new le(14)), new jc(j2, function0, 1));
            boolean zF = i0Var.f(jM1) | ((i5 & 14) == 4);
            Object objU5 = i0Var.U();
            if (zF || objU5 == w0Var) {
                i3 = 0;
                objU5 = new in.swiggy.android.compose.search.result.loading.b(jM1, i3, z);
                i0Var.t0(objU5);
            } else {
                i3 = 0;
            }
            f2.c(qVarB2, (Function1) objU5, i0Var, i3);
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.loading.c(z, qVar, i2, i3);
        }
    }

    public static /* synthetic */ String e(int i2) {
        if (i2 == 1) {
            return "com.amazon.identity.token.accessToken";
        }
        if (i2 == 2) {
            return "com.amazon.identity.token.refreshToken";
        }
        throw null;
    }

    public static final void f(int i2, StringBuilder sb) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("?");
            if (i3 < i2 - 1) {
                sb.append(",");
            }
        }
    }

    public static final void g(Restaurant restaurant, Map map) {
        restaurant.getClass();
        String strO = restaurant.o();
        if (strO != null && !StringsKt.T(strO)) {
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_VALUES, String.valueOf(restaurant.o()));
        }
        if (!StringsKt.T(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.c.b(restaurant))) {
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_TYPE, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.c.b(restaurant));
        }
        if (!StringsKt.T(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.c.a(restaurant))) {
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.c.a(restaurant));
        }
        if (StringsKt.T(com.bumptech.glide.f.u(restaurant))) {
            return;
        }
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.RX_OFFER_DETAIL, com.bumptech.glide.f.x(restaurant));
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.RX_OFFER_FOOTER_TEXT, com.bumptech.glide.f.u(restaurant));
    }

    public static final String h(String str, TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        int i2 = in.swiggy.android.dls.textview.w.b[textStyleV2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            return str;
        }
        Locale locale = Locale.ROOT;
        return o6.q(locale, str, locale);
    }

    public static final void i(LinearLayout linearLayout, List list) {
        linearLayout.getClass();
        if (list == null) {
            list = EmptyList.f87280a;
        }
        Context context = linearLayout.getContext();
        context.getClass();
        in.swiggy.android.nux.loginlimit.h.m(linearLayout, list, context);
    }

    public static final androidx.compose.ui.text.h j(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1445207563);
        in.swiggy.android.dls.compose.textview.a aVar = new in.swiggy.android.dls.compose.textview.a();
        fVar.invoke(aVar, i0Var, 56);
        androidx.compose.ui.text.h hVarJ = aVar.f44532a.j();
        i0Var.s(false);
        return hVarJ;
    }

    public static final List k(g gVar) {
        boolean z = gVar.f6389f;
        int[] iArr = gVar.b;
        if (z || gVar.f6386c == 0) {
            return EmptyList.f87280a;
        }
        androidx.compose.runtime.tooling.j jVar = new androidx.compose.runtime.tooling.j(gVar);
        int iQ = gVar.f6392i;
        Object objValueOf = Integer.valueOf(gVar.f6395l - androidx.compose.runtime.composer.gapbuffer.j.b(iQ, iArr));
        while (iQ >= 0) {
            jVar.l(gVar.i(iQ), gVar.k(iQ) ? gVar.p(iQ, iArr) : androidx.compose.runtime.l.f6605a, gVar.f6385a.j(iQ), objValueOf);
            objValueOf = gVar.a(iQ);
            iQ = gVar.q(iQ);
        }
        return (ArrayList) jVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.animation.core.v1, androidx.compose.runtime.tooling.j] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.composer.gapbuffer.b] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List l(androidx.compose.runtime.composer.gapbuffer.k kVar, Integer num, int i2, Integer num2) {
        int iG;
        int iS;
        androidx.collection.l0 l0Var;
        if (kVar.w || kVar.p() == 0) {
            return EmptyList.f87280a;
        }
        ?? jVar = new androidx.compose.runtime.tooling.j(kVar);
        if (num2 != null) {
            iG = num2.intValue();
        } else {
            iG = kVar.v;
            if (iG < 0) {
                iG = kVar.G(i2, kVar.b);
            }
        }
        if (num == 0) {
            int iP = kVar.f6416i - kVar.P(kVar.r(i2), kVar.b);
            b0 b0Var = kVar.s;
            num = Integer.valueOf(iP + ((b0Var == null || (l0Var = (androidx.collection.l0) b0Var.b(i2)) == null) ? 0 : l0Var.b));
        }
        int iR = kVar.r(i2) * 5;
        int[] iArr = kVar.b;
        if (iR < iArr.length) {
            iS = kVar.s(i2);
        } else {
            int iG2 = iG >= 0 ? kVar.G(iG, iArr) : iG;
            iS = kVar.s(iG);
            int i3 = iG;
            iG = iG2;
            i2 = i3;
        }
        while (i2 >= 0) {
            jVar.l(iS, (kVar.b[(kVar.r(i2) * 5) + 1] & 536870912) != 0 ? kVar.t(i2) : androidx.compose.runtime.l.f6605a, kVar.Q(i2), num);
            num = kVar.b(i2);
            if (iG >= 0) {
                int iG3 = kVar.G(iG, kVar.b);
                iS = kVar.s(iG);
                int i4 = iG;
                iG = iG3;
                i2 = i4;
            } else {
                i2 = iG;
            }
        }
        return (ArrayList) jVar.b;
    }

    public static List m(androidx.compose.runtime.composer.gapbuffer.k kVar) {
        return l(kVar, null, kVar.t, null);
    }

    public static final void n(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        UndeliveredElementException undeliveredElementExceptionO = o(function1, obj, null);
        if (undeliveredElementExceptionO != null) {
            f0.c(undeliveredElementExceptionO, coroutineContext);
        }
    }

    public static final UndeliveredElementException o(Function1 function1, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            function1.invoke(obj);
            return undeliveredElementException;
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException(defpackage.w.j(obj, "Exception in undelivered element handler for "), th);
            }
            kotlin.e.a(undeliveredElementException, th);
            return undeliveredElementException;
        }
    }

    public static List q(DiscoveryFragment discoveryFragment) {
        androidx.databinding.z zVar = (androidx.databinding.z) ((in.swiggy.android.commonapp.databinding.z0) discoveryFragment.t1()).A.b;
        a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
        if (a1Var == null) {
            return EmptyList.f87280a;
        }
        FrameLayout frameLayout = a1Var.D;
        androidx.databinding.z zVar2 = (androidx.databinding.z) a1Var.z.b;
        ArrayList arrayListL = kotlin.collections.a0.l(frameLayout);
        in.swiggy.android.commonapp.databinding.q0 q0Var = zVar2 instanceof in.swiggy.android.commonapp.databinding.q0 ? (in.swiggy.android.commonapp.databinding.q0) zVar2 : null;
        if (q0Var != null && ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42251m.c()) {
            arrayListL.add(q0Var.K);
            arrayListL.remove(frameLayout);
        }
        if (((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).W3.b) {
            androidx.databinding.z zVar3 = (androidx.databinding.z) a1Var.G.b;
            s0 s0Var = zVar3 instanceof s0 ? (s0) zVar3 : null;
            if (s0Var != null && ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42251m.c()) {
                arrayListL.add(s0Var.G);
                arrayListL.remove(frameLayout);
            }
        }
        if (((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).W3.b) {
            androidx.databinding.z zVar4 = (androidx.databinding.z) a1Var.H.b;
            u0 u0Var = zVar4 instanceof u0 ? (u0) zVar4 : null;
            if (u0Var != null && ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42251m.c()) {
                arrayListL.add(u0Var.G);
                arrayListL.remove(frameLayout);
            }
        }
        return arrayListL;
    }

    public static void r(String str, String str2) {
        if (P(3)) {
            LogInstrumentation.d(str, str2);
        }
    }

    public static final void s(String str) {
        File fileB = B();
        if (fileB == null || str == null) {
            return;
        }
        new File(fileB, str).delete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t(FragmentManager fragmentManager, int i2, int i3, Intent intent) {
        List<Fragment> fragments = fragmentManager.getFragments();
        fragments.getClass();
        for (Fragment fragment : fragments) {
            in.swiggy.android.foodcart.partialcart.f fVar = fragment instanceof in.swiggy.android.foodcart.partialcart.f ? (in.swiggy.android.foodcart.partialcart.f) fragment : null;
            if (fVar != null) {
                fVar.y0(i2, i3, intent);
            }
            if (fragment.isAdded()) {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                t(childFragmentManager, i2, i3, intent);
            }
        }
    }

    public static final void u(DaggerAppCompatActivity daggerAppCompatActivity, int i2, int i3, Intent intent) {
        FragmentManager supportFragmentManager = daggerAppCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        t(supportFragmentManager, i2, i3, intent);
    }

    public static final void v(androidx.compose.ui.graphics.drawscope.d dVar, long j2, int i2, int i3, int i4, int i5) {
        androidx.compose.ui.graphics.drawscope.d.j(dVar, j2, (((long) Float.floatToRawIntBits(dVar.getLayoutDirection() == LayoutDirection.Rtl ? (Float.intBitsToFloat((int) (dVar.h() >> 32)) - i2) - i4 : i2)) << 32) | (((long) Float.floatToRawIntBits(i3)) & 4294967295L), (((long) Float.floatToRawIntBits(i4)) << 32) | (((long) Float.floatToRawIntBits(i5)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
    }

    public static void w(String str, String str2) {
        if (P(6)) {
            LogInstrumentation.e(str, str2);
        }
    }

    public static void x(String str, String str2, Throwable th) {
        if (P(6)) {
            LogInstrumentation.e(str, str2, th);
        }
    }

    public static final Integer y(androidx.compose.runtime.composer.gapbuffer.h hVar, androidx.compose.runtime.q qVar) {
        g gVarF = hVar.f();
        try {
            return z(gVarF, qVar, 0, gVarF.f6386c);
        } finally {
            gVarF.c();
        }
    }

    public static final Integer z(g gVar, androidx.compose.runtime.q qVar, int i2, int i3) {
        Integer numZ;
        int[] iArr = gVar.b;
        while (true) {
            if (i2 >= i3) {
                return null;
            }
            int i4 = iArr[(i2 * 5) + 3] + i2;
            if (gVar.j(i2) && gVar.i(i2) == 206 && Intrinsics.e(gVar.p(i2, iArr), androidx.compose.runtime.o.f6623e)) {
                Object objH = gVar.h(i2, 0);
                n0 n0Var = objH instanceof n0 ? (n0) objH : null;
                androidx.compose.runtime.f2 f2Var = n0Var != null ? n0Var.f6617a : null;
                androidx.compose.runtime.f0 f0Var = f2Var instanceof androidx.compose.runtime.f0 ? (androidx.compose.runtime.f0) f2Var : null;
                if (f0Var != null && f0Var.f6520a == qVar) {
                    return Integer.valueOf(i2);
                }
            }
            if (gVar.d(i2) && (numZ = z(gVar, qVar, i2 + 1, i4)) != null) {
                return Integer.valueOf(numZ.intValue());
            }
            i2 = i4;
        }
    }
}
