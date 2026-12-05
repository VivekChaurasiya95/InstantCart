package in.swiggy.android.widget.list.expandable.cta.di;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.c0;
import androidx.collection.m0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.grid.p;
import androidx.compose.foundation.lazy.grid.q;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.focus.t;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import com.facebook.internal.x;
import com.google.android.material.datepicker.z;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.renderer.compose.view.k;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.orderplatform.order.v2.LeafOrderStatus;
import in.swiggy.address.formV2.ui.common.d;
import in.swiggy.android.accounts.caching.c;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.interfaces.f;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.compose.screen.host.ma;
import in.swiggy.android.composer.feature.voiceSearch.data.VoiceSearchStates;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.e;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.icon.compose.b;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.dls.im.componentkit.items.n0;
import io.reactivex.internal.operators.observable.o;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f74593a;
    public static volatile Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b f74594c;

    public static boolean A(IFeatureFlags iFeatureFlags) {
        return com.airbnb.lottie.compose.a.C(iFeatureFlags, "android_feature_flag_segmented_asset_aggregator_instamart", true);
    }

    public static GiftingIMVariantSelectionFragment B(IMProductWithAnalytics iMProductWithAnalytics, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("IM_PRODUCT", iMProductWithAnalytics);
        bundle.putBoolean("SHOW_CROSS_SELL", false);
        bundle.putString("SCREEN_NAME", str);
        bundle.putString("STORE_ID", str2);
        bundle.putBoolean("IS_GIFTING", true);
        GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragment = new GiftingIMVariantSelectionFragment();
        giftingIMVariantSelectionFragment.setArguments(bundle);
        MvvmBottomSheetDialogFragment.I1(giftingIMVariantSelectionFragment);
        return giftingIMVariantSelectionFragment;
    }

    public static final String C(LeafOrderStatus leafOrderStatus) {
        leafOrderStatus.getClass();
        return leafOrderStatus instanceof LeafOrderStatus.Unrecognized ? "UNRECOGNIZED" : leafOrderStatus.toString();
    }

    public static final int D(Dimension dimension, Context context) {
        context.getClass();
        DimensionType type = dimension != null ? dimension.getType() : null;
        int i2 = type == null ? -1 : in.swiggy.android.categoryTab.a.f31061a[type.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? context.getResources().getDimensionPixelSize(g.dimen_32dp) : (int) (dimension.getValue() * Resources.getSystem().getDisplayMetrics().density);
        }
        return (int) (dimension.getValue() * context.getResources().getDisplayMetrics().widthPixels);
    }

    public static final SearchStackBehaviour E(IFeatureFlags iFeatureFlags, SearchEntryPoint searchEntryPoint) {
        iFeatureFlags.getClass();
        searchEntryPoint.getClass();
        if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
            return SearchStackBehaviour.Default;
        }
        String value = iFeatureFlags.getValue("search_stack_behaviour");
        if (value == null) {
            value = "default";
        }
        return value.equals("requery") ? SearchStackBehaviour.Requery : SearchStackBehaviour.Default;
    }

    public static final double F(View view) {
        Rect rect = new Rect();
        return view.getLocalVisibleRect(rect) ? (((double) rect.width()) / ((double) view.getMeasuredWidth())) * 100.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static final boolean G(n0 n0Var, n0 n0Var2) {
        String str;
        n0Var.getClass();
        n0Var2.getClass();
        if (n0Var == n0Var2) {
            return true;
        }
        String str2 = n0Var.o0;
        if (str2 != null) {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null && (str = n0Var2.o0) != null) {
                String str3 = StringsKt.T(str) ? null : str;
                if (str3 != null) {
                    return str2.equals(str3);
                }
            }
        }
        return false;
    }

    public static final float H(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static final int I(float f2, int i2, int i3) {
        return i2 + ((int) Math.round(((double) (i3 - i2)) * ((double) f2)));
    }

    public static LandingCollectionFragment J(Bundle bundle) {
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.g("", "landing-page"));
        LandingCollectionFragment landingCollectionFragment = new LandingCollectionFragment();
        landingCollectionFragment.setArguments(bundle);
        return landingCollectionFragment;
    }

    public static final void K(RecyclerView recyclerView, f fVar, int i2, boolean z) {
        float x;
        View viewC;
        View viewC2;
        recyclerView.getClass();
        if (fVar == null) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        View viewC3 = linearLayoutManager != null ? linearLayoutManager.C(i2) : null;
        int iD1 = linearLayoutManager != null ? linearLayoutManager.d1() : 0;
        int iH2 = fVar.H2();
        if (iD1 >= iH2) {
            iD1 = iH2;
        }
        if (z) {
            x = (linearLayoutManager == null || (viewC2 = linearLayoutManager.C(iD1)) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : viewC2.getY();
        } else {
            x = (linearLayoutManager == null || (viewC = linearLayoutManager.C(iD1)) == null) ? -200.0f : viewC.getX();
        }
        if (z) {
            if (viewC3 != null) {
                fVar.A2(new Pair(Float.valueOf(x), Float.valueOf(viewC3.getY())), viewC3.getHeight());
            }
        } else if (viewC3 != null) {
            fVar.A2(new Pair(Float.valueOf(x), Float.valueOf(viewC3.getX())), viewC3.getWidth());
        }
    }

    public static final void L(RecyclerView recyclerView, int i2, boolean z) {
        recyclerView.getClass();
        if (z) {
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : 0;
            int iC1 = ((linearLayoutManager != null ? linearLayoutManager.c1() : 0) + iY0) / 2;
            int i3 = i2 > 2 ? iC1 >= i2 ? iY0 - (iC1 - i2) : iY0 + (i2 - iC1) : 0;
            v0 adapter = recyclerView.getAdapter();
            int iE = adapter != null ? adapter.e() : -1;
            if (i3 < 0 || i3 >= iE) {
                return;
            }
            z zVar = new z(recyclerView.getContext(), 9);
            zVar.f11538a = i3;
            if (linearLayoutManager != null) {
                linearLayoutManager.O0(zVar);
            }
        }
    }

    public static void M() {
        b = null;
        f74593a = null;
    }

    public static int N(com.afollestad.materialdialogs.b bVar, Integer num, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        AppCompatActivity appCompatActivity = bVar.f13902k;
        appCompatActivity.getClass();
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{num.intValue()});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            return (color != 0 || function0 == null) ? color : ((Number) function0.invoke()).intValue();
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final AppCompatActivity O(Fragment fragment) {
        fragment.getClass();
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof AppCompatActivity) {
            return (AppCompatActivity) activity;
        }
        return null;
    }

    public static final CollectionActivity P(Fragment fragment) {
        fragment.getClass();
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof CollectionActivity) {
            return (CollectionActivity) activity;
        }
        return null;
    }

    public static final HomeActivity Q(Fragment fragment) {
        fragment.getClass();
        FragmentActivity activity = fragment.getActivity();
        if (activity instanceof HomeActivity) {
            return (HomeActivity) activity;
        }
        return null;
    }

    public static o R(Object obj, io.reactivex.functions.c cVar) {
        return new o(obj, cVar);
    }

    public static final int S(p pVar) {
        Orientation orientation = pVar.q;
        List list = pVar.f3849m;
        boolean z = orientation == Orientation.Vertical;
        if (list.isEmpty()) {
            return 0;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < list.size()) {
            q qVar = (q) list.get(i2);
            int i5 = z ? qVar.u : qVar.v;
            if (i5 == -1) {
                i2++;
            } else {
                int iMax = 0;
                while (i2 < list.size()) {
                    q qVar2 = (q) list.get(i2);
                    if ((z ? qVar2.u : qVar2.v) != i5) {
                        break;
                    }
                    iMax = Math.max(iMax, (int) (z ? ((q) list.get(i2)).s & 4294967295L : ((q) list.get(i2)).s >> 32));
                    i2++;
                }
                i3 += iMax;
                i4++;
            }
        }
        return (i3 / i4) + pVar.s;
    }

    public static final void a(y2 y2Var, Function0 function0, m mVar, int i2) {
        y2Var.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-819443636);
        int i3 = 2;
        int i4 = (i0Var.g(y2Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            u.b(n2.e(n.b, 1.0f), null, androidx.compose.ui.graphics.i0.b(16777215), 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(1608986256, new in.swiggy.android.compose.instamart.giftcard.customization.ui.g(function0, y2Var, i3), i0Var), i0Var, 1573254, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.g(y2Var, function0, i2, 3);
        }
    }

    public static final void b(int i2, m mVar, String str, String str2, List list, Function0 function0, Function1 function1) {
        List list2;
        String str3;
        list.getClass();
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1237023491);
        int i3 = i2 | 27648 | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function0) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            i0Var.j0(1347728719);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.compose.search.screen.m(7);
                i0Var.t0(objU);
            }
            list2 = list;
            androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(1762505233, new in.swiggy.android.composer.common.genericpermission.a(list2, function1, function0), i0Var), i0Var, 390, 2);
            i0Var.s(false);
            str = "Cancel";
            str3 = "Settings";
        } else {
            list2 = list;
            i0Var.c0();
            str3 = str2;
        }
        String str4 = str;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(list2, str4, str3, function1, function0, i2, 6);
        }
    }

    public static final void c(List list, Function1 function1, Function0 function0, m mVar, int i2) {
        Function0 function2 = function0;
        i0 i0Var = (i0) mVar;
        i0Var.l0(791998438);
        String str = "Cancel";
        String str2 = "Settings";
        int i3 = i2 | (i0Var.g("Grant permission to select contact") ? 4 : 2) | (i0Var.i(list) ? 32 : 16) | (i0Var.g("Cancel") ? 256 : 128) | (i0Var.g("Settings") ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (i3 & 74899) != 74898)) {
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            n nVar = n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(nVar, jQ1, fVarB), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5));
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVarM);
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
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            x.g("Grant permission to select contact", TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, j2.a(nVar, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8176);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            int i4 = i3 & 57344;
            boolean z = i4 == 16384;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new d(13, function1);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new b(i.dls_clear_filled_24dp), "Close", in.swiggy.android.composer.utils.a.c(qVarO2, (Function0) objU), null, false, i0Var, 48, 24);
            i0Var.s(true);
            String str3 = (String) CollectionsKt.W(0, list);
            d(null, null, 1, str3 == null ? "" : str3, i0Var, 384, 3);
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, nVar);
            String str4 = (String) CollectionsKt.W(1, list);
            d(qVarM2, null, 2, str4 == null ? "" : str4, i0Var, 390, 2);
            String str5 = (String) CollectionsKt.W(2, list);
            d(null, null, 3, str5 == null ? "" : str5, i0Var, 384, 3);
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            boolean z2 = i4 == 16384;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new d(14, function1);
                i0Var.t0(objU2);
            }
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            e eVar = e.f44492a;
            in.swiggy.android.dls.compose.superbutton.w wVar2 = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            r rVar = r.b;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar, bVar, eVar, wVar2, rVar, buttonElevationConfig, str, (String) null, hVar, (Function0) objU2, 1024), qVarA, null, null, null, null, i0Var, 0, 60);
            androidx.compose.ui.q qVarA2 = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar2 = new in.swiggy.android.dls.compose.superbutton.o(null);
            boolean z3 = ((i3 & 458752) == 131072) | (i4 == 16384);
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.address.formV2.ui.buildingPhoto.o(function0, function1, 3);
                i0Var.t0(objU3);
            }
            function2 = function0;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar2, rVar, buttonElevationConfig, str2, (String) null, hVar, (Function0) objU3, 1024), qVarA2, null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.genericpermission.a(list, function1, function2, i2);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.ui.f fVar, int i2, String str, m mVar, int i3, int i4) {
        androidx.compose.ui.q qVar2;
        int i5;
        androidx.compose.ui.f fVar2;
        androidx.compose.ui.q qVar3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-717959991);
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
        int i7 = i5 | 48 | (i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024);
        boolean z = false;
        if (i0Var.Z(i7 & 1, (i7 & 1171) != 1170)) {
            n nVar = n.b;
            androidx.compose.ui.q qVar4 = i6 != 0 ? nVar : qVar2;
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(z)), fVar3, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVar4);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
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
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarO, wVar.r0(), androidx.compose.foundation.shape.g.f4514a);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            androidx.compose.ui.q qVar5 = qVar4;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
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
            String strValueOf = String.valueOf(i2);
            TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            x.g(strValueOf, textStyleV2, textColor, qVarA, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var.s(true);
            x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, ((i7 >> 9) & 14) | 432, 0, 8184);
            i0Var.s(true);
            qVar3 = qVar5;
            fVar2 = fVar3;
        } else {
            i0Var.c0();
            fVar2 = fVar;
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.g(qVar3, fVar2, i2, str, i3, i4, 2);
        }
    }

    public static final LinearGradient e(long j2, long j3, List list, List list2, int i2) {
        com.google.android.play.core.splitinstall.l.g0(list, list2);
        int iJ = com.google.android.play.core.splitinstall.l.j(list);
        return new LinearGradient(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), com.google.android.play.core.splitinstall.l.U(iJ, list), com.google.android.play.core.splitinstall.l.V(iJ, list2, list), in.swiggy.android.nux.loginlimit.h.X(i2));
    }

    public static final void f(Function0 function0, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2014553108);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(i4, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU, 15);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.finish_creating_your_shopping_list);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jI = wVar.I();
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            b1 b1VarK = in.swiggy.android.composer.common.g.k(g0Var.r, i0Var);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.composer.feature.remindNudge.c(16);
                i0Var.t0(objU2);
            }
            in.swiggy.android.commons.utils.c.p(strA, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2), jI, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK, false, i0Var, 0, 0, 196600);
            i0Var = i0Var;
            b bVar = androidx.transition.h.f12101d;
            if (bVar == null) {
                bVar = new b(i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar;
            }
            IconColor iconColor = IconColor.COLOR_PRIMARY;
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), "search_icon_view"), iconColor, false, i0Var, 3120, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 4);
        }
    }

    public static final void g(in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c cVar, Function0 function0, m mVar, int i2) {
        i0 i0Var;
        Function0 function1;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(83814743);
        int i3 = i2 | (i0Var2.g(cVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16);
        n nVar = n.b;
        int i4 = i3 | (i0Var2.g(nVar) ? 256 : 128);
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            boolean zG = i0Var2.g(cVar.f78292c);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.widget.searchsuggestion.showall.v2.compose.a.show_all_suggestion_v2_action_open);
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(n2.e(nVar, 1.0f), (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
            boolean zG2 = ((i4 & 14) == 4) | i0Var2.g(strA) | ((i4 & 112) == 32);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.dish.compose.factory.j(19, cVar, strA, function0);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU2), "layout_show_all");
            i0Var2.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarJ, 16.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = j.d(i0Var2, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), 1.0f), "divider_view");
            i0Var2.j0(468356887);
            z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarJ2, wVar.w1(), androidx.compose.ui.graphics.i0.b), i0Var2, 0);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var2.j0(1043118094);
            d0 d0Var2 = (d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            float fS0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).s0();
            s0 s0Var = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY3_NEUTRAL_BOLD, i0Var2).f8379a;
            s0 s0Var2 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_REGULAR, i0Var2).f8379a;
            s0 s0Var3 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_BOLD, i0Var2).f8379a;
            i0Var2.j0(468356887);
            w wVar2 = (w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            long jF = wVar2.f();
            long j2 = s0Var2.b;
            com.google.android.gms.dynamite.f.M(j2);
            long jB = com.google.android.gms.internal.ads.a.b(fS0, j2, j2 & 1095216660480L);
            long j3 = s0Var.f8639h;
            com.google.android.gms.dynamite.f.M(j3);
            s0 s0VarA = s0.a(s0Var, jF, jB, s0Var2.f8634c, s0Var2.f8637f, com.google.android.gms.internal.ads.a.b(fS0, j3, j3 & 1095216660480L), null, 65368);
            i0Var2.j0(468356887);
            w wVar3 = (w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            long j4 = wVar3.j();
            long j5 = s0Var3.b;
            com.google.android.gms.dynamite.f.M(j5);
            long jB2 = com.google.android.gms.internal.ads.a.b(fS0, j5, j5 & 1095216660480L);
            long j6 = s0Var.f8639h;
            com.google.android.gms.dynamite.f.M(j6);
            s0 s0VarA2 = s0.a(s0Var, j4, jB2, s0Var3.f8634c, s0Var3.f8637f, com.google.android.gms.internal.ads.a.b(fS0, j6, j6 & 1095216660480L), null, 65368);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            for (in.swiggy.android.widget.searchsuggestion.showall.v2.compose.b bVar : cVar.f78293d) {
                int i5 = dVar.i(bVar.b ? s0VarA2 : s0VarA);
                try {
                    dVar.c(bVar.f78291a);
                    dVar.f(i5);
                } catch (Throwable th) {
                    dVar.f(i5);
                    throw th;
                }
            }
            androidx.compose.ui.text.h hVarJ = dVar.j();
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            r1 r1Var = new r1(1.0f, true);
            i0Var2.j0(1043118094);
            d0 d0Var3 = (d0) i0Var2.k(e0.f44707a);
            i0Var2.s(false);
            d0Var3.getClass();
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(r1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(3);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO2, (Function1) objU3), EntityTileTextContainer.TITLE);
            int i6 = 4;
            x.d(qVarJ3, hVarJ, textStyleV2, textColor, 0, null, 0, false, null, null, false, i0Var2, 3456, 2032);
            i0Var = i0Var2;
            b bVar2 = androidx.transition.h.f12101d;
            if (bVar2 == null) {
                bVar2 = new b(i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar2;
            }
            IconColor iconColor = IconColor.TEXT_COLOR_MED_EMPHASIS;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(i6);
                i0Var.t0(objU4);
            }
            function1 = function0;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU4), "icon"), iconColor, false, i0Var, 3120, 16);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.e(cVar, function1, i2);
        }
    }

    public static final void h(in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c cVar, Function0 function0, androidx.compose.ui.q qVar, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(732617728);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(1484956777, new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.e(cVar, function0), i0Var), i0Var, 54, 0);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(cVar, function0, qVar2, i2, 24);
        }
    }

    public static final void i(final y2 y2Var, final y2 y2Var2, final y2 y2Var3, final y2 y2Var4, final String str, final List list, final boolean z, final ThemeType themeType, final y2 y2Var5, final Function1 function1, final Function0 function0, final Function1 function2, m mVar, int i2) {
        ThemeColorMode themeColorMode;
        y2Var.getClass();
        y2Var2.getClass();
        y2Var3.getClass();
        y2Var4.getClass();
        str.getClass();
        list.getClass();
        themeType.getClass();
        y2Var5.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1944301907);
        int i3 = i2 | (i0Var.g(y2Var) ? 4 : 2);
        boolean zG = i0Var.g(y2Var2);
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        int i4 = i3 | (zG ? 32 : 16) | (i0Var.g(y2Var3) ? 256 : 128) | (i0Var.g(y2Var4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str) ? 16384 : 8192) | (i0Var.i(list) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.h(z) ? 1048576 : 524288) | (i0Var.e(themeType.ordinal()) ? 8388608 : 4194304) | (i0Var.g(y2Var5) ? 67108864 : 33554432) | (i0Var.i(function1) ? 536870912 : 268435456);
        char c3 = i0Var.i(function0) ? (char) 4 : (char) 2;
        if (!i0Var.i(function2)) {
            c2 = 16;
        }
        if (i0Var.Z(i4 & 1, ((306783379 & i4) == 306783378 && ((c3 | c2) & 19) == 18) ? false : true)) {
            int i5 = in.swiggy.android.composer.feature.voiceSearch.ui.g.f38993a[themeType.ordinal()];
            if (i5 != 1) {
                themeColorMode = i5 != 2 ? ThemeColorMode.Light : ThemeColorMode.InstamartLight;
            } else {
                themeColorMode = ThemeColorMode.POP;
            }
            final ThemeColorMode themeColorMode2 = themeColorMode;
            n nVar = n.b;
            androidx.compose.ui.q qVarW = n2.w(nVar, null, 3);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVarW);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            u.b(androidx.compose.ui.draw.n.a(n2.w(n2.e(nVar, 1.0f), null, 3), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), null, wVar.Q1(), 0L, null, 2.0f, androidx.compose.runtime.internal.g.d(-2144013381, new Function2() { // from class: in.swiggy.android.composer.feature.voiceSearch.ui.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    i0 i0Var2;
                    boolean z2;
                    String str2;
                    String strM;
                    String str3;
                    boolean z3;
                    String strA;
                    i0 i0Var3;
                    String str4;
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
                    i0 i0Var4 = (i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        VoiceSearchStates voiceSearchStates = (VoiceSearchStates) y2Var.getValue();
                        int i6 = voiceSearchStates == null ? -1 : g.b[voiceSearchStates.ordinal()];
                        n nVar2 = n.b;
                        y2 y2Var6 = y2Var2;
                        ThemeType themeType2 = themeType;
                        androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.f7682e;
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                        w0 w0Var = l.f6605a;
                        if (i6 == -1 || i6 == 1) {
                            i0Var4.j0(-1843772216);
                            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, 7);
                            Object objU = i0Var4.U();
                            if (objU == w0Var) {
                                objU = new in.swiggy.android.composer.feature.remindNudge.c(18);
                                i0Var4.t0(objU);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarO, true, (Function1) objU);
                            Object objU2 = i0Var4.U();
                            if (objU2 == w0Var) {
                                objU2 = new in.swiggy.android.composer.feature.remindNudge.c(23);
                                i0Var4.t0(objU2);
                            }
                            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU2);
                            a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 48);
                            int iHashCode2 = Long.hashCode(i0Var4.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                            androidx.compose.ui.q qVarD2 = j.d(i0Var4, qVarA);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function4 = androidx.compose.ui.node.f.b;
                            i0Var4.n0();
                            if (i0Var4.S) {
                                i0Var4.l(function4);
                            } else {
                                i0Var4.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var4, a0VarA2, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
                            String str5 = (String) y2Var6.getValue();
                            long jF = com.google.android.gms.dynamite.f.b0(i0Var4).f();
                            b1 b1VarK = in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var4).f44743l, i0Var4);
                            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, 56.0f, 32.0f, 56.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                            Object objU3 = i0Var4.U();
                            if (objU3 == w0Var) {
                                objU3 = new in.swiggy.android.composer.feature.remindNudge.c(9);
                                i0Var4.t0(objU3);
                            }
                            in.swiggy.android.commons.utils.c.p(str5, in.swiggy.android.swiggylynx.utils.f.g(qVarO2, (Function1) objU3), jF, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1VarK, false, i0Var4, 0, 0, 196088);
                            y2 y2Var7 = y2Var4;
                            if (StringsKt.T((CharSequence) y2Var7.getValue())) {
                                i0Var2 = i0Var4;
                                z2 = false;
                                i0Var2.j0(823165817);
                            } else {
                                i0Var4.j0(828840057);
                                String str6 = (String) y2Var7.getValue();
                                long jB = com.google.android.gms.dynamite.f.b0(i0Var4).B();
                                b1 b1VarK2 = in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var4).f44735d, i0Var4);
                                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar2, 56.0f, 8.0f, 56.0f, 8.0f);
                                Object objU4 = i0Var4.U();
                                if (objU4 == w0Var) {
                                    objU4 = new in.swiggy.android.composer.feature.remindNudge.c(10);
                                    i0Var4.t0(objU4);
                                }
                                in.swiggy.android.commons.utils.c.p(str6, in.swiggy.android.swiggylynx.utils.f.g(qVarN, (Function1) objU4), jB, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK2, false, i0Var4, 0, 0, 196600);
                                i0Var2 = i0Var4;
                                z2 = false;
                            }
                            i0Var2.s(z2);
                            int i7 = g.f38993a[themeType2.ordinal()];
                            if (i7 != 1) {
                                str2 = i7 != 2 ? "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/listening_food.lottie" : "https://instamart-media-assets.swiggy.com/native-instamart-assets/listening_im.lottie";
                            } else {
                                str2 = "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/listening_pop.lottie";
                            }
                            com.airbnb.lottie.j value = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var2, 0, 62).getValue();
                            androidx.compose.ui.q qVarO3 = n2.o(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !StringsKt.T((CharSequence) y2Var7.getValue()) ? 24.0f : 44.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 56.0f);
                            Object objU5 = i0Var2.U();
                            if (objU5 == w0Var) {
                                objU5 = new in.swiggy.android.composer.feature.remindNudge.c(11);
                                i0Var2.t0(objU5);
                            }
                            i0 i0Var5 = i0Var2;
                            com.airbnb.lottie.compose.c.b(value, in.swiggy.android.swiggylynx.utils.f.g(qVarO3, (Function1) objU5), false, null, Integer.MAX_VALUE, false, nVar3, false, i0Var5, 1572864, 1572864, 4128700);
                            i0Var5.s(true);
                            i0Var5.s(false);
                        } else {
                            boolean z4 = z;
                            y2 y2Var8 = y2Var5;
                            if (i6 == 2) {
                                i0Var4.j0(-1840410979);
                                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, 7);
                                Object objU6 = i0Var4.U();
                                if (objU6 == w0Var) {
                                    objU6 = new in.swiggy.android.composer.feature.remindNudge.c(12);
                                    i0Var4.t0(objU6);
                                }
                                androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarO4, (Function1) objU6);
                                a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 48);
                                int iHashCode3 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                                androidx.compose.ui.q qVarD3 = j.d(i0Var4, qVarA2);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function5 = androidx.compose.ui.node.f.b;
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function5);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, a0VarA3, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var4, kVarM3, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var4, qVarD3, androidx.compose.ui.node.f.f7794d);
                                String str7 = (String) y2Var6.getValue();
                                long jF2 = com.google.android.gms.dynamite.f.b0(i0Var4).f();
                                b1 b1VarK3 = in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var4).f44743l, i0Var4);
                                androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                Object objU7 = i0Var4.U();
                                if (objU7 == w0Var) {
                                    objU7 = new in.swiggy.android.composer.feature.remindNudge.c(13);
                                    i0Var4.t0(objU7);
                                }
                                in.swiggy.android.commons.utils.c.p(str7, in.swiggy.android.swiggylynx.utils.f.g(qVarO5, (Function1) objU7), jF2, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK3, false, i0Var4, 0, 0, 196600);
                                y2 y2Var9 = y2Var3;
                                if (!StringsKt.T((CharSequence) y2Var9.getValue()) || ((Collection) y2Var8.getValue()).isEmpty()) {
                                    strM = (String) y2Var9.getValue();
                                } else {
                                    strM = androidx.camera.camera2.internal.l.m(CollectionsKt.U((List) y2Var8.getValue()), "Added ", ((List) y2Var8.getValue()).size() > 1 ? androidx.camera.camera2.internal.l.j(((List) y2Var8.getValue()).size() - 1, " +", " other item") : "");
                                }
                                String str8 = strM;
                                long jB2 = com.google.android.gms.dynamite.f.b0(i0Var4).B();
                                b1 b1VarK4 = in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var4).f44735d, i0Var4);
                                androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(nVar2, 32.0f, 8.0f, 32.0f, 30.0f);
                                Object objU8 = i0Var4.U();
                                if (objU8 == w0Var) {
                                    objU8 = new in.swiggy.android.composer.feature.remindNudge.c(14);
                                    i0Var4.t0(objU8);
                                }
                                in.swiggy.android.commons.utils.c.p(str8, androidx.compose.ui.semantics.r.b(qVarN2, false, (Function1) objU8), jB2, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 2, 0, null, b1VarK4, false, i0Var4, 0, 3120, 185848);
                                int i8 = g.f38993a[themeType2.ordinal()];
                                if (i8 != 1) {
                                    str3 = i8 != 2 ? "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/listening_food.lottie" : "https://instamart-media-assets.swiggy.com/native-instamart-assets/listening_im.lottie";
                                } else {
                                    str3 = "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/listening_pop.lottie";
                                }
                                com.airbnb.lottie.j value2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str3), null, i0Var4, 0, 62).getValue();
                                androidx.compose.ui.q qVarO6 = n2.o(nVar2, 56.0f);
                                Object objU9 = i0Var4.U();
                                if (objU9 == w0Var) {
                                    objU9 = new in.swiggy.android.composer.feature.remindNudge.c(15);
                                    i0Var4.t0(objU9);
                                }
                                com.airbnb.lottie.compose.c.b(value2, in.swiggy.android.swiggylynx.utils.f.g(qVarO6, (Function1) objU9), false, null, Integer.MAX_VALUE, false, nVar3, false, i0Var4, 1572864, 1572864, 4128700);
                                if (!z4 || ((Collection) y2Var8.getValue()).isEmpty()) {
                                    z3 = false;
                                    i0Var4.j0(-617162416);
                                } else {
                                    i0Var4.j0(-606142133);
                                    Function1 function6 = function2;
                                    boolean zG2 = i0Var4.g(function6) | i0Var4.g(y2Var8);
                                    Object objU10 = i0Var4.U();
                                    if (zG2 || objU10 == w0Var) {
                                        z3 = false;
                                        objU10 = new e(function6, y2Var8, 0);
                                        i0Var4.t0(objU10);
                                    } else {
                                        z3 = false;
                                    }
                                    in.swiggy.android.widget.list.expandable.cta.di.a.f((Function0) objU10, i0Var4, z3 ? 1 : 0);
                                }
                                i0Var4.s(z3);
                                i0Var4.s(true);
                                i0Var4.s(z3);
                            } else if (i6 == 3) {
                                i0Var4.j0(-1836832184);
                                androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var4.k(i1.f8070l);
                                Object objU11 = i0Var4.U();
                                if (objU11 == w0Var) {
                                    objU11 = defpackage.w.d(i0Var4);
                                }
                                androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) objU11;
                                if (z4) {
                                    i0Var4.j0(-1836757505);
                                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.composer.d.shopping_list_voice_header);
                                    i0Var4.s(false);
                                } else {
                                    i0Var4.j0(-1836648571);
                                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.composer.d.voice_search_success);
                                    i0Var4.s(false);
                                }
                                String str9 = strA;
                                String strB0 = z4 ? CollectionsKt.b0((Iterable) y2Var8.getValue(), ", ", null, null, null, 62) : (String) y2Var6.getValue();
                                androidx.compose.ui.q qVarO7 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, 7);
                                Object objU12 = i0Var4.U();
                                if (objU12 == w0Var) {
                                    objU12 = new in.swiggy.android.composer.feature.remindNudge.c(19);
                                    i0Var3 = i0Var4;
                                    i0Var3.t0(objU12);
                                } else {
                                    i0Var3 = i0Var4;
                                }
                                androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarO7, true, (Function1) objU12);
                                boolean zG3 = i0Var3.g(y2Var6);
                                Object objU13 = i0Var3.U();
                                if (zG3 || objU13 == w0Var) {
                                    objU13 = new defpackage.r(y2Var6, 9);
                                    i0Var3.t0(objU13);
                                }
                                androidx.compose.ui.q qVarN3 = androidx.compose.foundation.p.n(t.c(androidx.compose.ui.semantics.r.a(qVarB2, (Function1) objU13), rVar), false, 3);
                                a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 48);
                                int iHashCode4 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                                androidx.compose.ui.q qVarD4 = j.d(i0Var3, qVarN3);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function7 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function7);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA4, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var3, kVarM4, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var3, qVarD4, androidx.compose.ui.node.f.f7794d);
                                i0Var3.j0(468356887);
                                w wVar2 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var3.s(false);
                                long jF3 = wVar2.f();
                                i0Var3.j0(1076531830);
                                g0 g0Var = (g0) i0Var3.k(l0.f44793a);
                                i0Var3.s(false);
                                b1 b1VarK5 = in.swiggy.android.composer.common.g.k(g0Var.f44743l, i0Var3);
                                i0 i0Var6 = i0Var3;
                                androidx.compose.ui.q qVarO8 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                Object objU14 = i0Var6.U();
                                if (objU14 == w0Var) {
                                    objU14 = new in.swiggy.android.composer.feature.remindNudge.c(20);
                                    i0Var6.t0(objU14);
                                }
                                in.swiggy.android.commons.utils.c.p(str9, in.swiggy.android.swiggylynx.utils.f.g(qVarO8, (Function1) objU14), jF3, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK5, false, i0Var6, 0, 0, 196600);
                                com.facebook.appevents.internal.e.e(themeColorMode2, androidx.compose.runtime.internal.g.d(-828841434, new in.swiggy.android.composer.feature.appUpdate.a(strB0, 7), i0Var6), i0Var6, 48);
                                int i9 = g.f38993a[themeType2.ordinal()];
                                if (i9 != 1) {
                                    str4 = i9 != 2 ? "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/success_food.lottie" : "https://instamart-media-assets.swiggy.com/native-instamart-assets/success_im.lottie";
                                } else {
                                    str4 = "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/success_pop.lottie";
                                }
                                com.airbnb.lottie.j value3 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str4), null, i0Var6, 0, 62).getValue();
                                androidx.compose.ui.q qVarO9 = n2.o(nVar2, 56.0f);
                                Object objU15 = i0Var6.U();
                                if (objU15 == w0Var) {
                                    objU15 = new in.swiggy.android.composer.feature.remindNudge.c(21);
                                    i0Var6.t0(objU15);
                                }
                                com.airbnb.lottie.compose.c.b(value3, in.swiggy.android.swiggylynx.utils.f.g(qVarO9, (Function1) objU15), false, null, Integer.MAX_VALUE, false, nVar3, false, i0Var6, 1572864, 1572864, 4128700);
                                ((androidx.compose.ui.hapticfeedback.c) aVar).a(0);
                                Unit unit = Unit.f87273a;
                                Object objU16 = i0Var6.U();
                                if (objU16 == w0Var) {
                                    objU16 = new VoiceSearchHalfCardScreenKt$VoiceSearchHalfCardScreen$3$1$8$4$1(rVar, null);
                                    i0Var6.t0(objU16);
                                }
                                androidx.compose.runtime.j.g(i0Var6, unit, (Function2) objU16);
                                i0Var6.s(true);
                                i0Var6.s(false);
                            } else {
                                if (i6 != 4) {
                                    throw defpackage.w.y(1187456549, i0Var4, false);
                                }
                                i0Var4.j0(-1832607287);
                                Object objU17 = i0Var4.U();
                                if (objU17 == w0Var) {
                                    objU17 = defpackage.w.d(i0Var4);
                                }
                                androidx.compose.ui.focus.r rVar2 = (androidx.compose.ui.focus.r) objU17;
                                androidx.compose.ui.q qVarN4 = androidx.compose.foundation.p.n(t.c(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), rVar2), false, 3);
                                a0 a0VarA5 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 48);
                                int iHashCode5 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
                                androidx.compose.ui.q qVarD5 = j.d(i0Var4, qVarN4);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function8 = androidx.compose.ui.node.f.b;
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function8);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, a0VarA5, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var4, kVarM5, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var4, qVarD5, androidx.compose.ui.node.f.f7794d);
                                String str10 = (String) y2Var6.getValue();
                                i0Var4.j0(468356887);
                                w wVar3 = (w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var4.s(false);
                                long jF4 = wVar3.f();
                                i0Var4.j0(1076531830);
                                g0 g0Var2 = (g0) i0Var4.k(l0.f44793a);
                                i0Var4.s(false);
                                b1 b1VarK6 = in.swiggy.android.composer.common.g.k(g0Var2.f44743l, i0Var4);
                                List list2 = list;
                                androidx.compose.ui.q qVarN5 = androidx.compose.foundation.layout.k.n(nVar2, 56.0f, list2.isEmpty() ? 42.0f : 32.0f, 56.0f, list2.isEmpty() ? 38.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                Object objU18 = i0Var4.U();
                                if (objU18 == w0Var) {
                                    objU18 = new in.swiggy.android.composer.feature.remindNudge.c(22);
                                    i0Var4.t0(objU18);
                                }
                                in.swiggy.android.commons.utils.c.p(str10, androidx.compose.ui.semantics.r.a(qVarN5, (Function1) objU18), jF4, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1VarK6, false, i0Var4, 0, 0, 196088);
                                in.swiggy.android.listingkit.e.g(list2, function1, i0Var4, 0);
                                in.swiggy.android.widget.grid.rxcards.view.di.b.e(str, function0, themeType2, i0Var4, 0);
                                Unit unit2 = Unit.f87273a;
                                Object objU19 = i0Var4.U();
                                if (objU19 == w0Var) {
                                    objU19 = new VoiceSearchHalfCardScreenKt$VoiceSearchHalfCardScreen$3$1$9$2$1(rVar2, null);
                                    i0Var4.t0(objU19);
                                }
                                androidx.compose.runtime.j.g(i0Var4, unit2, (Function2) objU19);
                                i0Var4.s(true);
                                i0Var4.s(false);
                            }
                        }
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1769472, 26);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ma(y2Var, y2Var2, y2Var3, y2Var4, str, list, z, themeType, y2Var5, function1, function0, function2, i2);
        }
    }

    public static final m0 j(m0 m0Var) {
        int i2 = m0Var.f2170g;
        if (i2 == 0) {
            m0 m0Var2 = androidx.collection.v0.f2203a;
            m0Var2.getClass();
            return m0Var2;
        }
        m0 m0Var3 = new m0(i2);
        Object[] objArr = m0Var.b;
        long[] jArr = m0Var.f2166c;
        int i3 = m0Var.f2168e;
        while (i3 != Integer.MAX_VALUE) {
            int i4 = (int) ((jArr[i3] >> 31) & 2147483647L);
            m0Var3.g(objArr[i3]);
            i3 = i4;
        }
        return m0Var3;
    }

    public static final float k(float f2, float f3, float f4) {
        return ((f3 / 29.0f) * (f4 - 6.5f)) + f2;
    }

    public static final float l(float f2, float f3, float f4, boolean z) {
        float f5 = (f3 / 17.0f) * (17.0f - f4);
        return z ? f2 - f5 : f2 + f5;
    }

    public static byte[] m(short[] sArr) {
        byte[] bArr = new byte[sArr.length];
        for (int i2 = 0; i2 < sArr.length; i2++) {
            bArr[i2] = (byte) sArr[i2];
        }
        return bArr;
    }

    public static short[] n(byte[] bArr) {
        short[] sArr = new short[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sArr[i2] = (short) (bArr[i2] & 255);
        }
        return sArr;
    }

    public static byte[][] o(short[][] sArr) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, sArr.length, sArr[0].length);
        for (int i2 = 0; i2 < sArr.length; i2++) {
            for (int i3 = 0; i3 < sArr[0].length; i3++) {
                bArr[i2][i3] = (byte) sArr[i2][i3];
            }
        }
        return bArr;
    }

    public static short[][] p(byte[][] bArr) {
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, bArr.length, bArr[0].length);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            for (int i3 = 0; i3 < bArr[0].length; i3++) {
                sArr[i2][i3] = (short) (bArr[i2][i3] & 255);
            }
        }
        return sArr;
    }

    public static byte[][][] q(short[][][] sArr) {
        int length = sArr.length;
        short[][] sArr2 = sArr[0];
        byte[][][] bArr = (byte[][][]) Array.newInstance((Class<?>) Byte.TYPE, length, sArr2.length, sArr2[0].length);
        for (int i2 = 0; i2 < sArr.length; i2++) {
            for (int i3 = 0; i3 < sArr[0].length; i3++) {
                for (int i4 = 0; i4 < sArr[0][0].length; i4++) {
                    bArr[i2][i3][i4] = (byte) sArr[i2][i3][i4];
                }
            }
        }
        return bArr;
    }

    public static short[][][] r(byte[][][] bArr) {
        int length = bArr.length;
        byte[][] bArr2 = bArr[0];
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, length, bArr2.length, bArr2[0].length);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            for (int i3 = 0; i3 < bArr[0].length; i3++) {
                for (int i4 = 0; i4 < bArr[0][0].length; i4++) {
                    sArr[i2][i3][i4] = (short) (bArr[i2][i3][i4] & 255);
                }
            }
        }
        return sArr;
    }

    public static com.google.android.gms.common.api.internal.o s(Looper looper, Object obj, String str) {
        com.google.android.gms.common.internal.c0.j(obj, "Listener must not be null");
        com.google.android.gms.common.internal.c0.j(looper, "Looper must not be null");
        com.google.android.gms.common.internal.c0.j(str, "Listener type must not be null");
        return new com.google.android.gms.common.api.internal.o(looper, obj, str);
    }

    public static com.google.android.gms.common.api.internal.o t(Object obj, String str, Executor executor) {
        com.google.android.gms.common.internal.c0.j(obj, "Listener must not be null");
        com.google.android.gms.common.internal.c0.j(executor, "Executor must not be null");
        return new com.google.android.gms.common.api.internal.o(obj, str, executor);
    }

    public static com.google.android.gms.common.api.internal.m u(Object obj, String str) {
        com.google.android.gms.common.internal.c0.j(obj, "Listener must not be null");
        com.google.android.gms.common.internal.c0.g(str, "Listener type must not be empty");
        return new com.google.android.gms.common.api.internal.m(obj, str);
    }

    public static boolean v(short[] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean z = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            z &= sArr[length] == sArr2[length];
        }
        return z;
    }

    public static boolean w(short[][] sArr, short[][] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean zV = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            zV &= v(sArr[length], sArr2[length]);
        }
        return zV;
    }

    public static final float x(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / 3)) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final String y(Context context) {
        context.getClass();
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null || string.length() == 0 || "9774d56d682e549c".equals(string) || "unknown".equals(string) || "000000000000000".equals(string)) {
                return null;
            }
            return string;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(14), 4);
        }
    }

    public static final com.swiggy.android.dw.renderer.view.utils.g z(Typography typography) {
        Float fValueOf = Float.valueOf(-0.015000001f);
        Float fValueOf2 = Float.valueOf(-0.015789473f);
        Float fValueOf3 = Float.valueOf(-0.01875f);
        Float fValueOf4 = Float.valueOf(-0.016666668f);
        Float fValueOf5 = Float.valueOf(-0.005882353f);
        Float fValueOf6 = Float.valueOf(-0.025f);
        Float fValueOf7 = Float.valueOf(-1.5f);
        Float fValueOf8 = Float.valueOf(-0.014285714f);
        Float fValueOf9 = Float.valueOf(-0.0125f);
        Float fValueOf10 = Float.valueOf(-4.0f);
        Float fValueOf11 = Float.valueOf(-1.0f);
        Float fValueOf12 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Float fValueOf13 = Float.valueOf(-3.0f);
        Float fValueOf14 = Float.valueOf(1.0f);
        Float fValueOf15 = Float.valueOf(2.0f);
        Float fValueOf16 = Float.valueOf(-2.0f);
        typography.getClass();
        int i2 = 4;
        switch (com.swiggy.android.dw.renderer.view.utils.h.f25830a[typography.ordinal()]) {
            case 1:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf14, i2);
            case 2:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf15, fValueOf3);
            case 3:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf15, fValueOf8);
            case 4:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf15, fValueOf8);
            case 5:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf10, fValueOf12, fValueOf8);
            case 6:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf15, fValueOf9);
            case 7:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf15, fValueOf9);
            case 8:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf11, fValueOf14, fValueOf);
            case 9:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf12, fValueOf);
            case 10:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf10, fValueOf15, fValueOf4);
            case 11:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf10, fValueOf15, fValueOf9);
            case 12:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf14, i2);
            case 13:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf11, fValueOf15, fValueOf2);
            case 14:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf14, fValueOf2);
            case 15:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf14, i2);
            case 16:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf15, i2);
            case 17:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf14, i2);
            case 18:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf12, Float.valueOf(-0.023076924f));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf14, i2);
            case 20:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf12, fValueOf3);
            case 21:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, Float.valueOf(3.0f), i2);
            case 22:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf10, fValueOf15, fValueOf4);
            case 23:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf10, fValueOf12, i2);
            case 24:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf14, fValueOf5);
            case 25:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf12, fValueOf5);
            case 26:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf12, i2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf13, fValueOf14, Float.valueOf(0.13333334f));
            case 28:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf15, fValueOf13, Float.valueOf(-0.022727273f));
            case 29:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf15, fValueOf16, Float.valueOf(-0.0055555557f));
            case 30:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf15, fValueOf11, fValueOf9);
            case 31:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf14, fValueOf11, Float.valueOf(-0.028571429f));
            case 32:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf14, fValueOf16, fValueOf6);
            case 33:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf14, fValueOf7, fValueOf6);
            case 34:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf14, fValueOf7, Float.valueOf(-0.02f));
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf15, fValueOf16, i2);
            case 36:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf11, fValueOf15, Float.valueOf(-0.023636363f));
            case 37:
                return new com.swiggy.android.dw.renderer.view.utils.g(fValueOf16, fValueOf12, Float.valueOf(-0.025999999f));
            default:
                Float f2 = null;
                return new com.swiggy.android.dw.renderer.view.utils.g(f2, f2, 7);
        }
    }
}
