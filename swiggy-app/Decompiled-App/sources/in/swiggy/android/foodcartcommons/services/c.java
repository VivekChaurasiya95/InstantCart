package in.swiggy.android.foodcartcommons.services;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.system.ErrnoException;
import android.system.Os;
import android.text.Layout;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.l1;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.f;
import androidx.compose.foundation.shape.g;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.y1;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import coil.request.i;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.m;
import com.google.firebase.messaging.Constants;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.android.dw.expression.u;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.n0;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.properties.h1;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.k6;
import in.swiggy.android.commonapp.databinding.o1;
import in.swiggy.android.commonapp.databinding.o2;
import in.swiggy.android.commonapp.databinding.r2;
import in.swiggy.android.commonapp.databinding.t5;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.contract.SearchAnalyticsScreen;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.SpannableTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.dls.componentkit.basecrouton.models.p0;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.math.ec.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51322a;

    public /* synthetic */ c(int i2) {
        this.f51322a = i2;
    }

    public static q A(q qVar, long j2, long j3, int i2) {
        Object failure;
        float f2 = (i2 & 8) != 0 ? 16.0f : 8.0f;
        qVar.getClass();
        f fVarB = g.b(2.14748365E9f);
        try {
            k kVar = Result.b;
            failure = h.a(qVar, new androidx.compose.foundation.text.c(j3, 14));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("UpiPlugin", thA);
        }
        q qVarD = p.d(androidx.compose.ui.draw.n.d(qVar, f2, fVarB, false, j2, j2), j3, fVarB);
        if (failure instanceof Result.Failure) {
            failure = qVarD;
        }
        return (q) failure;
    }

    public static final void B(o oVar, Bundle bundle) {
        oVar.b.o();
        c1 c1VarN = oVar.n();
        AppCompatActivity appCompatActivity = oVar.f57674a;
        appCompatActivity.getClass();
        appCompatActivity.startActivity(org.slf4j.helpers.g.q(appCompatActivity, org.slf4j.helpers.g.r(appCompatActivity, bundle), (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R((Optional) c1VarN.f7779c)));
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity != null) {
            homeActivity.setIntent(new Intent(appCompatActivity, (Class<?>) HomeActivity.class));
        }
    }

    public static final void C(o oVar) {
        ObservableBoolean observableBoolean;
        dagger.a aVarH = oVar.h();
        AppCompatActivity appCompatActivity = oVar.f57674a;
        if (((in.swiggy.android.apputils.bottombar.d) aVarH.get()).b().size() >= 2) {
            oVar.b.m();
        }
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity != null ? homeActivity.v1() : null;
        if (wVarV1 != null && (observableBoolean = wVarV1.s) != null) {
            observableBoolean.f(true);
        }
        in.swiggy.android.deeplink.interfaces.a aVar = (in.swiggy.android.deeplink.interfaces.a) oVar.p().get();
        Intent intent = appCompatActivity.getIntent();
        if (((in.swiggy.android.discovery.dynamicbottombar.b) aVar).a(appCompatActivity, intent != null ? intent.getDataString() : null)) {
            return;
        }
        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).o();
        oVar.n0();
    }

    public static final boolean D(RecyclerView recyclerView, in.swiggy.android.commonsui.rv.d dVar) {
        Iterable iterableK = r.k(0, recyclerView.getItemDecorationCount());
        if (!(iterableK instanceof Collection) || !((Collection) iterableK).isEmpty()) {
            Iterator it = iterableK.iterator();
            while (((j) it).f87490c) {
                if (recyclerView.V(((k0) it).nextInt()) == dVar) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean E(ThemeType themeType) {
        themeType.getClass();
        return themeType == ThemeType.DINEOUT_DARK;
    }

    public static final boolean F(ThemeType themeType) {
        themeType.getClass();
        return themeType == ThemeType.DINEOUT_LIGHT || themeType == ThemeType.DINEOUT_DARK;
    }

    public static boolean G(SharedPreferences sharedPreferences, String str, String str2) {
        String string = sharedPreferences.getString(str, str2);
        return string != null && string.trim().toLowerCase().equals("true");
    }

    public static final boolean H(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static final void I(o oVar, String str) {
        str.getClass();
        int i2 = LoginLimitErrorActivity.J;
        in.swiggy.android.feature.egregiouscart.d.a0(23, oVar.f57674a, "home", str);
    }

    public static final void J(String str, Throwable th) {
        Log.e("ComposeInternal", str, th);
    }

    public static final void M(Lazy lazy, String str, int i2, int i3, String str2) {
        String string = StringsKt.u0(str.substring(i2, i3)).toString();
        if (string.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getF87262a()).add(new io.ktor.http.j(string, str2));
    }

    public static final int N(String str, int i2) {
        str.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    public static final void P(TextView textView, float f2) {
        textView.getClass();
        if (f2 == -1.0f) {
            return;
        }
        if (textView.getTag() == null) {
            textView.setTag(Float.valueOf(textView.getTextSize()));
        }
        Object tag = textView.getTag();
        tag.getClass();
        textView.setTextSize(0, ((Float) tag).floatValue() * f2);
    }

    public static final void Q(View view, float f2, int i2, int i3) {
        view.getClass();
        if (f2 == -1.0f) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.width = (int) (i2 * f2);
        layoutParams.height = (int) (i3 * f2);
        view.setLayoutParams(layoutParams);
    }

    public static final void R(RecyclerView recyclerView, int i2, int i3) {
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        int iQ = layoutManager.Q();
        if (i2 < 0 || i2 >= iQ) {
            return;
        }
        d1 layoutManager2 = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.t1(i2, i3);
        }
    }

    public static final m1 S(m1 m1Var, String str, u uVar) {
        m1 m1Var2;
        Map map = h1.f26174a;
        com.swiggy.android.dw.expression.a aVar = new com.swiggy.android.dw.expression.a(uVar);
        str.getClass();
        Function2 function2 = (Function2) h1.f26174a.get(str);
        if (function2 != null && (m1Var2 = (m1) function2.invoke(m1Var, aVar)) != null) {
            return m1Var2;
        }
        com.google.gson.internal.c.t(defpackage.w.n("Property '", str, "' cannot be bound on ", kotlin.jvm.internal.q.a(m1Var.getClass()).f()));
        return null;
    }

    public static final void T(RecyclerView recyclerView, i1 i1Var) {
        recyclerView.getClass();
        if (i1Var != null) {
            recyclerView.l(i1Var);
        }
    }

    public static final void U(CroutonView croutonView) {
        croutonView.getClass();
        CardContainer cardContainer = (CardContainer) croutonView.findViewById(in.swiggy.dls.componentkit.g.crouton_card_container);
        if (cardContainer != null) {
            ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            Context context = croutonView.getContext();
            context.getClass();
            float f2 = com.facebook.appevents.c.E(context) ? 0.6f : 1.0f;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = croutonView.getContext().getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            ((ViewGroup.MarginLayoutParams) eVar).width = kotlin.math.c.b(displayMetrics.widthPixels * f2) - (croutonView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small) * 2);
            cardContainer.setLayoutParams(eVar);
        }
    }

    public static final void V(RecyclerView recyclerView, in.swiggy.android.commonsui.utils.a aVar, boolean z) {
        recyclerView.getClass();
        if (aVar != null) {
            if (!z) {
                recyclerView.p0(aVar);
            } else {
                recyclerView.p0(aVar);
                recyclerView.l(aVar);
            }
        }
    }

    public static final void W(View view, boolean z) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = z ? -1 : -2;
        } else {
            layoutParams = null;
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void X(o oVar, Map map) {
        map.getClass();
        AppCompatActivity appCompatActivity = oVar.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity != null ? homeActivity.v1() : null;
        if (wVarV1 != null) {
            wVarV1.v5().getClass();
        }
    }

    public static final void Y(CroutonView croutonView, Integer num, Float f2) {
        Float fValueOf;
        if (f2 != null) {
            fValueOf = Float.valueOf(f2.floatValue() * croutonView.getContext().getResources().getDisplayMetrics().density);
        } else if (num != null) {
            fValueOf = Float.valueOf(croutonView.getContext().getResources().getDimension(num.intValue()));
        } else {
            fValueOf = null;
        }
        if (fValueOf != null) {
            ShapeableImageView shapeableImageView = croutonView.getBinding().f80508m;
            m mVarE = croutonView.getBinding().f80508m.getShapeAppearanceModel().e();
            mVarE.c(fValueOf.floatValue());
            shapeableImageView.setShapeAppearanceModel(mVarE.a());
        }
    }

    public static final void Z(View view, boolean z) {
        view.getClass();
        if (view.getVisibility() != (z ? 0 : 8)) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static final void a(m0 m0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(802250913);
        int i3 = i2 | (i0Var.g(m0Var) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape0);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarO = androidx.compose.foundation.layout.k.o(p.d(qVarW, jN, u0Var), 4.0f, 16.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            in.swiggy.android.composer.common.g.j(androidx.compose.runtime.internal.g.d(-1904490549, new v(m0Var, 20), i0Var), i0Var, 6);
            q qVarN = androidx.compose.foundation.layout.k.n(p.d(n2.w(n2.e(nVar, 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape0), u0Var), 16.0f, 24.0f, 16.0f, 16.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            q qVarG = n2.g(n2.s(p.d(nVar, androidx.compose.ui.graphics.i0.c(4293980405L), u0Var), 200.0f), 10.0f);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            i0Var.s(true);
            i0Var.s(true);
            q qVarO2 = androidx.compose.foundation.layout.k.o(p.d(n2.w(n2.e(nVar, 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white), u0Var), 20.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.r(m0Var, 1);
                i0Var.t0(objU);
            }
            s.a(qVarO2, null, null, null, eVar, null, false, null, (Function1) objU, i0Var, 196608, 478);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i2, 0);
        }
    }

    public static final void a0(View view, Function0 function0) {
        if (function0 != null) {
            view.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(17, function0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void b(String str, float f2, float f3, androidx.compose.ui.layout.p pVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        float f4;
        int i5;
        androidx.compose.ui.layout.p pVar2;
        int i6;
        boolean z;
        float f5;
        androidx.compose.ui.layout.p pVar3;
        y1 y1VarW;
        boolean z2;
        androidx.compose.ui.layout.p pVar4;
        Context context;
        int iS;
        boolean zE;
        Object objU;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1249587770);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.d(f2) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                f4 = f3;
                i4 |= i0Var.d(f4) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    pVar2 = pVar;
                    if (i0Var.g(pVar2)) {
                        i6 = Barcode.FORMAT_PDF417;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f4;
                    }
                    if (i5 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                        z2 = true;
                    } else {
                        z2 = true;
                        pVar4 = pVar2;
                    }
                    context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f2);
                    if ((i4 & 14) != 4) {
                        z2 = false;
                    }
                    zE = i0Var.e(iS) | z2;
                    objU = i0Var.U();
                    if (zE || objU == l.f6605a) {
                        objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                        i0Var.t0(objU);
                    }
                    i iVar = new i(context);
                    iVar.f13340c = (String) objU;
                    iVar.c(0);
                    coil.compose.l.a(iVar.b(), null, androidx.compose.ui.graphics.i0.j(n2.o(androidx.compose.ui.n.b, f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), null, null, pVar4, null, i0Var, ((i4 << 9) & 3670016) | 48, 952);
                    pVar3 = pVar4;
                } else {
                    i0Var.c0();
                    f5 = f4;
                    pVar3 = pVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(str, f2, f5, pVar3, i2, i3);
                }
            }
            i4 |= 3072;
            pVar2 = pVar;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i5 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                    z2 = true;
                } else {
                    z2 = true;
                    pVar4 = pVar2;
                }
                context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f2);
                if ((i4 & 14) != 4) {
                    z2 = false;
                }
                zE = i0Var.e(iS) | z2;
                objU = i0Var.U();
                if (zE) {
                    objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                    i0Var.t0(objU);
                } else {
                    objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                    i0Var.t0(objU);
                }
                i iVar2 = new i(context);
                iVar2.f13340c = (String) objU;
                iVar2.c(0);
                coil.compose.l.a(iVar2.b(), null, androidx.compose.ui.graphics.i0.j(n2.o(androidx.compose.ui.n.b, f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), null, null, pVar4, null, i0Var, ((i4 << 9) & 3670016) | 48, 952);
                pVar3 = pVar4;
            } else {
                i0Var.c0();
                f5 = f4;
                pVar3 = pVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(str, f2, f5, pVar3, i2, i3);
            }
        }
        i4 |= 384;
        f4 = f3;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                pVar2 = pVar;
                if (i0Var.g(pVar2)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f4;
                }
                if (i5 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                    z2 = true;
                } else {
                    z2 = true;
                    pVar4 = pVar2;
                }
                context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f2);
                if ((i4 & 14) != 4) {
                    z2 = false;
                }
                zE = i0Var.e(iS) | z2;
                objU = i0Var.U();
                if (zE) {
                    objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                    i0Var.t0(objU);
                } else {
                    objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                    i0Var.t0(objU);
                }
                i iVar3 = new i(context);
                iVar3.f13340c = (String) objU;
                iVar3.c(0);
                coil.compose.l.a(iVar3.b(), null, androidx.compose.ui.graphics.i0.j(n2.o(androidx.compose.ui.n.b, f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), null, null, pVar4, null, i0Var, ((i4 << 9) & 3670016) | 48, 952);
                pVar3 = pVar4;
            } else {
                i0Var.c0();
                f5 = f4;
                pVar3 = pVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(str, f2, f5, pVar3, i2, i3);
            }
        }
        i4 |= 3072;
        pVar2 = pVar;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i7 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f4;
            }
            if (i5 != 0) {
                pVar4 = androidx.compose.ui.layout.o.b;
                z2 = true;
            } else {
                z2 = true;
                pVar4 = pVar2;
            }
            context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f2);
            if ((i4 & 14) != 4) {
                z2 = false;
            }
            zE = i0Var.e(iS) | z2;
            objU = i0Var.U();
            if (zE) {
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                i0Var.t0(objU);
            } else {
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str, iS, iS, false, false, false, null, false, false, 1984);
                i0Var.t0(objU);
            }
            i iVar4 = new i(context);
            iVar4.f13340c = (String) objU;
            iVar4.c(0);
            coil.compose.l.a(iVar4.b(), null, androidx.compose.ui.graphics.i0.j(n2.o(androidx.compose.ui.n.b, f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), null, null, pVar4, null, i0Var, ((i4 << 9) & 3670016) | 48, 952);
            pVar3 = pVar4;
        } else {
            i0Var.c0();
            f5 = f4;
            pVar3 = pVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(str, f2, f5, pVar3, i2, i3);
        }
    }

    public static final void b0(CroutonView croutonView, int i2) {
        int dimensionPixelSize = croutonView.getContext().getResources().getDimensionPixelSize(i2);
        ShapeableImageView shapeableImageView = croutonView.getBinding().f80508m;
        ViewGroup.LayoutParams layoutParams = croutonView.getBinding().f80508m.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        layoutParams.width = dimensionPixelSize;
        shapeableImageView.setLayoutParams(layoutParams);
    }

    public static final SearchAnalyticsScreen c(e1 e1Var) {
        if (Intrinsics.e(e1Var, b1.f36082a) || Intrinsics.e(e1Var, in.swiggy.android.compose.search.core.d1.f36088a)) {
            return SearchAnalyticsScreen.PreSearch;
        }
        if (Intrinsics.e(e1Var, in.swiggy.android.compose.search.core.c1.f36085a)) {
            return SearchAnalyticsScreen.Explore;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static boolean c0(boolean z, boolean z2) {
        return z && z2 && Build.VERSION.SDK_INT >= 31;
    }

    public static final boolean d0(SearchRoute searchRoute) {
        return StringsKt.T(in.swiggy.android.widget.grid.meals.view.di.a.L(searchRoute.f34585a)) && !searchRoute.f34594k;
    }

    public static boolean e0(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    public static final void f(DlsTextView dlsTextView, p0 p0Var, TextStyleV2 textStyleV2, TextColor textColor) {
        Integer num;
        String str;
        Object failure;
        TextStyleV2 textStyleV3;
        if (p0Var != null && (textStyleV3 = p0Var.b) != null) {
            dlsTextView.setTextStyleV2(textStyleV3);
        } else if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        if (p0Var == null || (str = p0Var.f80120e) == null) {
            num = null;
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    k kVar = Result.b;
                    failure = Integer.valueOf(Color.parseColor(str));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                num = (Integer) failure;
            } else {
                num = null;
            }
        }
        if (num != null) {
            dlsTextView.setTextColor(num.intValue());
            return;
        }
        if ((p0Var != null ? p0Var.f80117a : null) != null) {
            dlsTextView.setTextColor(p0Var.f80117a);
        } else if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
    }

    public static final void f0(o oVar) {
        Object objE;
        boolean zO = false;
        if (com.facebook.appevents.j.O(oVar.s().getString("android_fingerprint_logging_enabled", "true"), false)) {
            Context applicationContext = oVar.f57674a.getApplicationContext();
            applicationContext.getClass();
            Object obj = oVar.l().get();
            obj.getClass();
            String value = ((IFeatureFlags) obj).getValue("use_remote_work");
            boolean zO2 = com.facebook.appevents.j.O("true", true);
            if (value == null) {
                zO = zO2;
            } else if (!StringsKt.T(value)) {
                zO = com.facebook.appevents.j.O(value, zO2);
            }
            if (zO) {
                objE = androidx.work.multiprocess.p.c(applicationContext);
            } else {
                objE = androidx.work.impl.q.e(applicationContext);
                objE.getClass();
            }
            String string = oVar.s().getString("integrity_decrypt_key", "");
            if (string == null) {
                string = "";
            }
            String string2 = oVar.s().getString("integrity_verify_key", "");
            String str = string2 != null ? string2 : "";
            oVar.y();
            in.swiggy.android.feature.home.bookinghud.f.e0(objE, string, str);
        }
    }

    public static void g0(androidx.camera.core.impl.j jVar, ArrayList arrayList) {
        if (jVar instanceof androidx.camera.core.impl.k) {
            Iterator it = ((androidx.camera.core.impl.k) jVar).f1491a.iterator();
            while (it.hasNext()) {
                g0((androidx.camera.core.impl.j) it.next(), arrayList);
            }
        } else if (jVar instanceof l1) {
            arrayList.add(((l1) jVar).f1128a);
        } else {
            arrayList.add(new androidx.camera.camera2.internal.k0(jVar));
        }
    }

    public static final m1 h(m1 m1Var, u uVar) {
        for (com.swiggy.android.dw.schema.properties.e1 e1Var : m1Var.b().u) {
            try {
                m1Var = S(m1Var, e1Var.f26153a, in.swiggy.android.feature.egregiouscart.d.x(e1Var.b, uVar));
            } catch (IllegalArgumentException unused) {
            }
        }
        if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.i) {
            com.swiggy.android.dw.schema.model.v2.i iVar = (com.swiggy.android.dw.schema.model.v2.i) m1Var;
            List<com.swiggy.android.dw.schema.model.v2.c> list = iVar.f26045e;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (com.swiggy.android.dw.schema.model.v2.c cVar : list) {
                arrayList.add(com.swiggy.android.dw.schema.model.v2.c.c(cVar, h(cVar.b, uVar)));
            }
            return com.swiggy.android.dw.schema.model.v2.i.d(iVar, null, null, arrayList, 3);
        }
        if (!(m1Var instanceof t0)) {
            return m1Var;
        }
        t0 t0Var = (t0) m1Var;
        List<n0> list2 = t0Var.f26114e;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (n0 n0Var : list2) {
            arrayList2.add(n0.c(n0Var, h(n0Var.b, uVar)));
        }
        return t0.d(t0Var, null, null, arrayList2, 0, 0, 27);
    }

    public static final int h0(Context context, TextColor textColor, int i2) {
        Object next;
        context.getClass();
        if (textColor != null) {
            Iterator<E> it = TextColor.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((TextColor) next).name(), textColor.name()));
            TextColor textColor2 = (TextColor) next;
            if (textColor2 != null) {
                Resources.Theme theme = context.getTheme();
                theme.getClass();
                return context.getColor(kotlin.jvm.internal.m.O(theme, textColor2.getColorAttr()));
            }
        }
        return i2;
    }

    public static void i(FileDescriptor fileDescriptor) {
        try {
            Os.close(fileDescriptor);
        } catch (ErrnoException e2) {
            Log.e("ExifInterfaceUtils", "Error closing fd.", e2);
        }
    }

    public static int i0(Context context, CardThemeColor cardThemeColor) {
        Object next;
        context.getClass();
        if (cardThemeColor == null) {
            return 0;
        }
        Iterator<E> it = CardThemeColor.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((CardThemeColor) next).name(), cardThemeColor.name()));
        CardThemeColor cardThemeColor2 = (CardThemeColor) next;
        if (cardThemeColor2 == null) {
            return 0;
        }
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        return context.getColor(kotlin.jvm.internal.m.O(theme, cardThemeColor2.getColorAttr()));
    }

    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static final JSONObject j0(PriceComparisonCommsItem priceComparisonCommsItem) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String identifier = priceComparisonCommsItem.getIdentifier();
        if (identifier == null) {
            identifier = "";
        }
        jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, identifier);
        PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
        String text = textbox != null ? textbox.getText() : null;
        jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, text != null ? text : "");
        return jSONObject;
    }

    public static void k(long j2, com.bumptech.glide.util.a aVar, com.google.android.exoplayer2.extractor.v[] vVarArr) {
        int i2;
        int iQ;
        while (true) {
            if (aVar.a() <= 1) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (aVar.a() == 0) {
                    i2 = -1;
                    break;
                }
                int iQ2 = aVar.q();
                i3 += iQ2;
                if (iQ2 != 255) {
                    i2 = i3;
                    break;
                }
            }
            int i4 = 0;
            do {
                if (aVar.a() == 0) {
                    i4 = -1;
                    break;
                } else {
                    iQ = aVar.q();
                    i4 += iQ;
                }
            } while (iQ == 255);
            int i5 = aVar.b + i4;
            if (i4 == -1 || i4 > aVar.a()) {
                LogInstrumentation.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i5 = aVar.f15603c;
            } else if (i2 == 4 && i4 >= 8) {
                int iQ3 = aVar.q();
                int iV = aVar.v();
                int iD = iV == 49 ? aVar.d() : 0;
                int iQ4 = aVar.q();
                if (iV == 47) {
                    aVar.B(1);
                }
                boolean z = iQ3 == 181 && (iV == 49 || iV == 47) && iQ4 == 3;
                if (iV == 49) {
                    z &= iD == 1195456820;
                }
                if (z) {
                    l(j2, aVar, vVarArr);
                }
            }
            aVar.A(i5);
        }
    }

    public static final f1 k0(SearchRoute searchRoute, String str, long j2, in.swiggy.android.search.query.compose.q qVar, boolean z, f0 f0Var, boolean z2) {
        String strL = in.swiggy.android.widget.grid.meals.view.di.a.L(searchRoute.f34585a);
        String str2 = searchRoute.f34590g;
        in.swiggy.android.compose.search.core.z0 z0Var = new in.swiggy.android.compose.search.core.z0(strL, StringsKt.u0(strL).toString(), d0(searchRoute), strL.length() > 0, j2, 68);
        boolean z3 = searchRoute.f34594k;
        e1 e1Var = in.swiggy.android.compose.search.core.c1.f36085a;
        if (!z3 && StringsKt.T(strL)) {
            e1Var = b1.f36082a;
        }
        return new f1(z0Var, e1Var, searchRoute.f34588e, qVar, z, f0Var, z2, str2, str, 31760);
    }

    public static void l(long j2, com.bumptech.glide.util.a aVar, com.google.android.exoplayer2.extractor.v[] vVarArr) {
        long j3;
        int iQ = aVar.q();
        if ((iQ & 64) != 0) {
            aVar.B(1);
            int i2 = (iQ & 31) * 3;
            int i3 = aVar.b;
            int length = vVarArr.length;
            int i4 = 0;
            while (i4 < length) {
                com.google.android.exoplayer2.extractor.v vVar = vVarArr[i4];
                aVar.A(i3);
                vVar.c(i2, aVar);
                if (j2 != -9223372036854775807L) {
                    j3 = j2;
                    vVar.e(j3, 1, i2, 0, null);
                } else {
                    j3 = j2;
                }
                i4++;
                j2 = j3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] m(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    public static void n(androidx.exifinterface.media.b bVar, androidx.camera.core.impl.utils.c cVar, int i2) throws IOException {
        byte[] bArr = new byte[8192];
        while (i2 > 0) {
            int iMin = Math.min(i2, 8192);
            int i3 = bVar.read(bArr, 0, iMin);
            if (i3 != iMin) {
                kotlinx.io.a.B("Failed to copy the given amount of bytes from the inputstream to the output stream.");
                return;
            } else {
                i2 -= i3;
                cVar.write(bArr, 0, i3);
            }
        }
    }

    public static void o(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    public static final void q(Activity activity) {
        activity.getClass();
        activity.finish();
    }

    public static com.moengage.pushbase.model.b r(BusinessLine businessLine) {
        int i2 = in.swiggy.android.discovery.category.i.f41683a[businessLine.ordinal()];
        if (i2 == 1) {
            return in.swiggy.android.discovery.category.m.f41687d;
        }
        if (i2 == 2) {
            return in.swiggy.android.discovery.category.o.f41689d;
        }
        if (i2 == 3) {
            return in.swiggy.android.discovery.category.k.f41685d;
        }
        if (i2 != 4) {
            return i2 != 5 ? in.swiggy.android.discovery.category.j.f41684d : in.swiggy.android.discovery.category.n.f41688d;
        }
        return in.swiggy.android.discovery.category.l.f41686d;
    }

    public static final int t(o oVar) {
        Window window = oVar.f57674a.getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            WeakHashMap weakHashMap = x0.f10008a;
            k2 k2VarA = androidx.core.view.p0.a(decorView);
            if (k2VarA != null) {
                int i2 = Build.VERSION.SDK_INT;
                h2 h2Var = k2VarA.f9964a;
                return Integer.max(0, i2 < 30 ? h2Var.j().f9753d : h2Var.g(519).f9753d);
            }
        }
        return 0;
    }

    public static final float u(int i2, int i3, float[] fArr) {
        return fArr[((i2 - i3) * 2) + 1];
    }

    public static final void v(SpannableTextView spannableTextView, in.swiggy.android.dls.textview.q qVar, boolean z, String str, int i2) {
        spannableTextView.getClass();
        qVar.getClass();
        str.getClass();
        if (!z || com.google.android.play.core.appupdate.b.U(str) || i2 == -1) {
            spannableTextView.setDataModel(qVar);
            return;
        }
        ArrayList arrayListG0 = CollectionsKt.G0(qVar.f45221a);
        Drawable drawable = spannableTextView.getContext().getDrawable(i2);
        if (drawable != null) {
            Resources.Theme theme = spannableTextView.getContext().getTheme();
            theme.getClass();
            arrayListG0.add(new in.swiggy.android.dls.textview.n(drawable, Integer.valueOf(kotlin.jvm.internal.m.O(theme, in.swiggy.android.dlsutils.e.f(str, "button_background_primary"))), 4));
        }
        spannableTextView.setDataModel(new in.swiggy.android.dls.textview.q(arrayListG0, qVar.b, qVar.f45222c, qVar.f45223d));
    }

    public static final PerformanceLevel w(ArrayList arrayList) {
        Object next;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object obj = ((Pair) it.next()).f87263a;
                PerformanceLevel performanceLevel = PerformanceLevel.UNKNOWN;
                if (obj == performanceLevel) {
                    return performanceLevel;
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        float f2 = 0.0f;
        float level = 0.0f;
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            PerformanceLevel performanceLevel2 = (PerformanceLevel) pair.f87263a;
            float fFloatValue = ((Number) pair.b).floatValue();
            level += performanceLevel2.getLevel() * fFloatValue;
            f2 += fFloatValue;
        }
        int iFloor = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : (int) Math.floor(level / f2);
        PerformanceLevel.Companion.getClass();
        Iterator<E> it3 = PerformanceLevel.getEntries().iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (((PerformanceLevel) next).getLevel() != iFloor);
        PerformanceLevel performanceLevel3 = (PerformanceLevel) next;
        return performanceLevel3 == null ? PerformanceLevel.UNKNOWN : performanceLevel3;
    }

    public static final int[] x(androidx.compose.ui.text.android.n nVar, Layout layout, androidx.compose.runtime.internal.b bVar, RectF rectF, int i2, g0 g0Var) {
        androidx.compose.ui.text.android.selection.d bVar2;
        int i3;
        if (i2 == 1) {
            bVar2 = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(3, nVar.f8332f.getText(), nVar.j());
        } else {
            CharSequence text = nVar.f8332f.getText();
            bVar2 = Build.VERSION.SDK_INT >= 29 ? new androidx.compose.ui.text.android.selection.b(text, nVar.f8328a) : new androidx.compose.ui.text.android.selection.c(text);
        }
        androidx.compose.ui.text.android.selection.d dVar = bVar2;
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > nVar.e(lineForVertical) && (lineForVertical = lineForVertical + 1) >= nVar.f8333g) {
            return null;
        }
        int i4 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < nVar.g(0)) {
            return null;
        }
        int iY = y(nVar, layout, bVar, i4, rectF, dVar, g0Var, true);
        while (true) {
            i3 = i4;
            if (iY != -1 || i3 >= lineForVertical2) {
                break;
            }
            i4 = i3 + 1;
            iY = y(nVar, layout, bVar, i4, rectF, dVar, g0Var, true);
        }
        if (iY == -1) {
            return null;
        }
        int iY2 = y(nVar, layout, bVar, lineForVertical2, rectF, dVar, g0Var, false);
        while (iY2 == -1 && i3 < lineForVertical2) {
            int i5 = lineForVertical2 - 1;
            iY2 = y(nVar, layout, bVar, i5, rectF, dVar, g0Var, false);
            lineForVertical2 = i5;
        }
        if (iY2 == -1) {
            return null;
        }
        return new int[]{dVar.i(iY + 1), dVar.k(iY2 - 1)};
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0263 A[EDGE_INSN: B:144:0x0263->B:171:0x02bf BREAK  A[LOOP:5: B:154:0x027f->B:206:0x027f]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ab  */
    public static final int y(androidx.compose.ui.text.android.n nVar, Layout layout, androidx.compose.runtime.internal.b bVar, int i2, RectF rectF, androidx.compose.ui.text.android.selection.d dVar, g0 g0Var, boolean z) {
        androidx.compose.ui.text.android.f[] fVarArr;
        kotlin.ranges.i iVar;
        androidx.compose.ui.text.android.f[] fVarArr2;
        int i3;
        int iK;
        int i4;
        int i5;
        int i6;
        Bidi bidiCreateLineBidi;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i2);
        int lineBottom = layout.getLineBottom(i2);
        int lineStart = layout.getLineStart(i2);
        int lineEnd = layout.getLineEnd(i2);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i7 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i7];
        Layout layout2 = nVar.f8332f;
        int lineStart2 = layout2.getLineStart(i2);
        int iF = nVar.f(i2);
        if (i7 < (iF - lineStart2) * 2) {
            androidx.compose.ui.text.internal.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        androidx.compose.ui.text.android.d dVar2 = new androidx.compose.ui.text.android.d(nVar);
        boolean z2 = false;
        boolean z3 = layout2.getParagraphDirection(i2) == 1;
        int i8 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z3 && !zIsRtlCharAt) {
                fA = dVar2.a(lineStart2, z2, z2, true);
                fA3 = dVar2.a(lineStart2 + 1, true, true, true);
            } else if (z3 && zIsRtlCharAt) {
                fA3 = dVar2.a(lineStart2, false, false, false);
                fA = dVar2.a(lineStart2 + 1, true, true, false);
            } else {
                if (zIsRtlCharAt) {
                    fA2 = dVar2.a(lineStart2, false, false, true);
                    fA = dVar2.a(lineStart2 + 1, true, true, true);
                } else {
                    fA = dVar2.a(lineStart2, false, false, false);
                    fA2 = dVar2.a(lineStart2 + 1, true, true, false);
                }
                fA3 = fA2;
            }
            fArr[i8] = fA;
            fArr[i8 + 1] = fA3;
            i8 += 2;
            lineStart2++;
            z3 = z3;
            z2 = false;
        }
        Layout layout3 = (Layout) bVar.f6552a;
        int lineStart3 = layout3.getLineStart(i2);
        int lineEnd2 = layout3.getLineEnd(i2);
        int iJ = bVar.j(lineStart3, false);
        int iK2 = bVar.k(iJ);
        int i9 = lineStart3 - iK2;
        int i10 = lineEnd2 - iK2;
        Bidi bidiE = bVar.e(iJ);
        if (bidiE == null || (bidiCreateLineBidi = bidiE.createLineBidi(i9, i10)) == null) {
            fVarArr = new androidx.compose.ui.text.android.f[]{new androidx.compose.ui.text.android.f(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            fVarArr = new androidx.compose.ui.text.android.f[runCount];
            int i11 = 0;
            while (i11 < runCount) {
                int i12 = runCount;
                fVarArr[i11] = new androidx.compose.ui.text.android.f(bidiCreateLineBidi.getRunStart(i11) + lineStart3, bidiCreateLineBidi.getRunLimit(i11) + lineStart3, bidiCreateLineBidi.getRunLevel(i11) % 2 == 1);
                i11++;
                runCount = i12;
            }
        }
        if (z) {
            iVar = new IntRange(0, fVarArr.length - 1, 1);
        } else {
            int length = fVarArr.length - 1;
            kotlin.ranges.i.f87486d.getClass();
            iVar = new kotlin.ranges.i(length, 0, -1);
        }
        int i13 = iVar.f87487a;
        int i14 = iVar.b;
        int i15 = iVar.f87488c;
        if ((i15 <= 0 || i13 > i14) && (i15 >= 0 || i14 > i13)) {
            return -1;
        }
        while (true) {
            androidx.compose.ui.text.android.f fVar = fVarArr[i13];
            boolean z4 = fVar.f8317c;
            int iG = fVar.f8316a;
            int iN = fVar.b;
            float f2 = z4 ? fArr[((iN - 1) - lineStart) * 2] : fArr[(iG - lineStart) * 2];
            float fU = z4 ? u(iG, lineStart, fArr) : u(iN - 1, lineStart, fArr);
            float f3 = rectF.left;
            int i16 = i15;
            if (!z) {
                fVarArr2 = fVarArr;
                if (fU < f3) {
                    iN = -1;
                    break;
                }
                float f4 = rectF.right;
                if (f2 <= f4) {
                    if ((z4 || f4 < fU) && (!z4 || f3 > f2)) {
                        int i17 = iN;
                        int i18 = iG;
                        while (i17 - i18 > 1) {
                            int i19 = (i17 + i18) / 2;
                            float f5 = fArr[(i19 - lineStart) * 2];
                            int i20 = i17;
                            if ((z4 || f5 <= rectF.right) && (!z4 || f5 >= rectF.left)) {
                                i17 = i20;
                                i18 = i19;
                            } else {
                                i17 = i19;
                            }
                        }
                        i3 = z4 ? i17 : i18;
                    } else {
                        i3 = iN - 1;
                    }
                    int i21 = dVar.i(i3 + 1);
                    if (i21 == -1 || (iK = dVar.k(i21)) <= iG) {
                        iN = -1;
                        break;
                    }
                    if (i21 < iG) {
                        i21 = iG;
                    }
                    if (iK <= iN) {
                        iN = iK;
                    }
                    RectF rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lineTop, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lineBottom);
                    int i22 = i21;
                    while (true) {
                        rectF2.left = z4 ? fArr[((iN - 1) - lineStart) * 2] : fArr[(i22 - lineStart) * 2];
                        rectF2.right = z4 ? u(i22, lineStart, fArr) : u(iN - 1, lineStart, fArr);
                        if (((Boolean) g0Var.invoke(rectF2, rectF)).booleanValue()) {
                            break;
                        }
                        iN = dVar.n(iN);
                        if (iN == -1 || iN <= iG) {
                            iN = -1;
                            break;
                        }
                        i22 = dVar.i(iN);
                        if (i22 < iG) {
                            i22 = iG;
                        }
                    }
                } else {
                    iN = -1;
                    break;
                }
                iG = iN;
            } else {
                if (fU < f3) {
                    fVarArr2 = fVarArr;
                    iG = -1;
                    break;
                }
                float f6 = rectF.right;
                if (f2 <= f6) {
                    if ((z4 || f3 > f2) && (!z4 || f6 < fU)) {
                        int i23 = iN;
                        int i24 = iG;
                        while (true) {
                            i4 = i23;
                            if (i23 - i24 <= 1) {
                                break;
                            }
                            int i25 = (i4 + i24) / 2;
                            float f7 = fArr[(i25 - lineStart) * 2];
                            if ((z4 || f7 <= rectF.left) && (!z4 || f7 >= rectF.right)) {
                                i23 = i4;
                                i24 = i25;
                            } else {
                                i23 = i25;
                            }
                        }
                        i5 = z4 ? i4 : i24;
                    } else {
                        i5 = iG;
                    }
                    int iK3 = dVar.k(i5);
                    if (iK3 != -1 && (i6 = dVar.i(iK3)) < iN) {
                        if (i6 >= iG) {
                            iG = i6;
                        }
                        if (iK3 > iN) {
                            iK3 = iN;
                        }
                        fVarArr2 = fVarArr;
                        RectF rectF3 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lineTop, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lineBottom);
                        int iK4 = iK3;
                        while (true) {
                            rectF3.left = z4 ? fArr[((iK4 - 1) - lineStart) * 2] : fArr[(iG - lineStart) * 2];
                            rectF3.right = z4 ? u(iG, lineStart, fArr) : u(iK4 - 1, lineStart, fArr);
                            if (((Boolean) g0Var.invoke(rectF3, rectF)).booleanValue()) {
                                break;
                            }
                            iG = dVar.g(iG);
                            if (iG != -1 && iG < iN) {
                                iK4 = dVar.k(iG);
                                if (iK4 > iN) {
                                    iK4 = iN;
                                }
                            }
                        }
                    } else {
                        fVarArr2 = fVarArr;
                    }
                    iG = -1;
                    break;
                } else {
                    fVarArr2 = fVarArr;
                    iG = -1;
                    break;
                }
            }
            if (iG >= 0) {
                return iG;
            }
            if (i13 == i14) {
                return -1;
            }
            i13 += i16;
            i15 = i16;
            fVarArr = fVarArr2;
        }
    }

    public static final View z(o oVar) {
        r2 r2Var;
        in.swiggy.android.foodcartcommons.databinding.a aVar;
        androidx.compose.runtime.internal.b bVar;
        in.swiggy.android.foodcartcommons.databinding.a aVar2;
        k6 k6Var;
        androidx.compose.runtime.internal.b bVar2;
        t5 t5Var;
        androidx.compose.runtime.internal.b bVar3;
        in.swiggy.android.commonapp.databinding.k2 k2Var;
        androidx.compose.runtime.internal.b bVar4;
        o1 o1Var;
        androidx.compose.runtime.internal.b bVar5;
        o2 o2Var;
        r2 r2VarB;
        oVar.getClass();
        AppCompatActivity appCompatActivity = oVar.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity != null ? homeActivity.v1() : null;
        if (wVarV1 != null && wVarV1.L5()) {
            HomeActivity homeActivity2 = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity2 != null) {
                in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) homeActivity2.r1().get();
                in.swiggy.android.commonapp.databinding.f fVar = cVar.f49248c;
                if (fVar == null || (o2Var = fVar.Y) == null || (r2Var = o2Var.x) == null) {
                    r2Var = null;
                } else if (cVar.b.b && (r2VarB = cVar.b()) != null) {
                    r2Var = r2VarB;
                }
                in.swiggy.dls.componentkit.basecrouton.ui.c cVar2 = (in.swiggy.dls.componentkit.basecrouton.ui.c) homeActivity2.v1().n3.getValue();
                cVar2.getClass();
                if ((cVar2 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) && r2Var != null && (o1Var = r2Var.A) != null && (bVar5 = o1Var.w) != null && bVar5.m()) {
                    return (View) bVar5.f6553c;
                }
                if (homeActivity2.v1().u5().g() && homeActivity2.w1().Y.y.m()) {
                    return (View) homeActivity2.w1().Y.y.f6553c;
                }
                in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity2.v1().P4();
                if (cVarP4 != null && cVarP4.c() && r2Var != null && (k2Var = r2Var.B) != null && (bVar4 = k2Var.w) != null && bVar4.m()) {
                    return (View) bVar4.f6553c;
                }
                if (homeActivity2.v1().C3.b && homeActivity2.w1().C0.m()) {
                    return (View) homeActivity2.w1().C0.f6553c;
                }
                in.swiggy.dls.componentkit.basecrouton.ui.c cVar3 = (in.swiggy.dls.componentkit.basecrouton.ui.c) homeActivity2.v1().i5().w.getValue();
                cVar3.getClass();
                if ((cVar3 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) && r2Var != null && (t5Var = r2Var.C) != null && (bVar3 = t5Var.w) != null && bVar3.m()) {
                    return (View) bVar3.f6553c;
                }
                if (homeActivity2.v1().i5().i() && r2Var != null && (k6Var = r2Var.E) != null && (bVar2 = k6Var.w) != null && bVar2.m()) {
                    return (View) bVar2.f6553c;
                }
                if (homeActivity2.v1().v5().k2.b) {
                    if (homeActivity2.v1().v5().K.b) {
                        if (r2Var != null && (aVar2 = r2Var.z) != null) {
                            return aVar2.f10142e;
                        }
                    } else if (r2Var != null && (aVar = r2Var.z) != null && (bVar = aVar.w) != null) {
                        return (View) bVar.f6553c;
                    }
                }
            }
        }
        return null;
    }

    public org.bouncycastle.math.ec.q K(org.bouncycastle.math.ec.q qVar, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || qVar.j()) {
            return qVar.f89751a.l();
        }
        org.bouncycastle.math.ec.q qVarL = L(qVar, bigInteger.abs());
        if (iSignum <= 0) {
            qVarL = qVarL.m();
        }
        org.bouncycastle.math.ec.b0.g(qVarL);
        return qVarL;
    }

    public abstract org.bouncycastle.math.ec.q L(org.bouncycastle.math.ec.q qVar, BigInteger bigInteger);

    public abstract boolean d(coil.size.f fVar);

    public abstract boolean e();

    public abstract Object p();

    public String toString() {
        switch (this.f51322a) {
            case 7:
                return p().toString();
            default:
                return super.toString();
        }
    }
}
