package in.swiggy.android.widget.grid.rxcards.view.di;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.m0;
import androidx.activity.o0;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.a1;
import androidx.cardview.widget.CardView;
import androidx.compose.animation.core.u;
import androidx.compose.animation.w1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.grid.y;
import androidx.compose.foundation.p;
import androidx.compose.material.g0;
import androidx.compose.material.i1;
import androidx.compose.material.j4;
import androidx.compose.material.k1;
import androidx.compose.material.k4;
import androidx.compose.material.t2;
import androidx.compose.material.t4;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.d;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.internal.f;
import androidx.recyclerview.widget.e1;
import coil.request.CachePolicy;
import com.facebook.appevents.cloudbridge.c;
import com.google.android.gms.internal.p001authapiphone.zzab;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import defpackage.o;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.b2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.compose.screen.host.r3;
import in.swiggy.android.compose.screen.host.r4;
import in.swiggy.android.composer.common.d0;
import in.swiggy.android.composer.common.h0;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.listeners.m;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.searchcommons.i;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.utils.g;
import in.swiggy.android.view.SearchRecyclerView;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragmentV2;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewFactKind;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewImageShape;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewRatingAsset;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewRatingFill;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewTrailingIcon;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.vegmode.VegModeView;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ComposeView f73033a;

    public static int A(int i2, FragmentActivity fragmentActivity) {
        Window window;
        Window window2;
        int statusBarColor = (fragmentActivity == null || (window2 = fragmentActivity.getWindow()) == null) ? -100000001 : window2.getStatusBarColor();
        if (fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            window.setStatusBarColor(i2);
        }
        g0(fragmentActivity, !Q(i2));
        return statusBarColor;
    }

    public static float B(float f2, float f3, float f4, float f5, float f6) {
        return S(f2, f3, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.min(1.0f, f4 == f5 ? 0.0f : (f6 - f4) / (f5 - f4))));
    }

    public static final boolean C(int i2, int i3) {
        return i2 == i3;
    }

    public static h D(String str) {
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = g.c(g.INSTANCE, str, "<b>", "</b>");
        d dVar = new d();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                int i2 = dVar.i(new s0(0L, 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
                try {
                    dVar.c(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                    dVar.f(i2);
                } catch (Throwable th) {
                    dVar.f(i2);
                    throw th;
                }
            } else {
                dVar.c(hVar.a());
            }
        }
        return dVar.j();
    }

    public static final Activity E(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return E(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean F(IMPdpActivity iMPdpActivity) {
        c m2Var;
        Window window = iMPdpActivity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (window == null || decorView == null) {
            return false;
        }
        v vVar = new v(decorView);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        return m2Var.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void G(ICartService iCartService, f fVar) {
        iCartService.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart != null) {
            fVar.invoke(cart);
        } else {
            iCartService.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartService, new com.moengage.pushbase.internal.action.b(iCartService, fVar, false, 29), 0 == true ? 1 : 0));
        }
    }

    public static zzab H(Context context) {
        return new zzab(context);
    }

    public static Intent I(Context context) {
        context.getClass();
        return new Intent(context, (Class<?>) SystemCheckActivity.class);
    }

    public static CustomIntentChooserBottomSheetFragmentV2 J(String str, AppType appType) {
        str.getClass();
        appType.getClass();
        int i2 = CustomIntentChooserBottomSheetFragmentV2.c0;
        Bundle bundleU1 = CustomBottomSheetDialogFragment.u1(true, false, true);
        CustomIntentChooserBottomSheetFragmentV2 customIntentChooserBottomSheetFragmentV2 = new CustomIntentChooserBottomSheetFragmentV2();
        customIntentChooserBottomSheetFragmentV2.setArguments(bundleU1);
        customIntentChooserBottomSheetFragmentV2.X = str;
        customIntentChooserBottomSheetFragmentV2.Y = appType;
        return customIntentChooserBottomSheetFragmentV2;
    }

    public static String K(int i2, int i3, String str) {
        String strT;
        List<String> listPathSegments;
        String strHost;
        if (str.length() != 0) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            if (!lowerCase.equals("na") && !x.x(str, "swiggydiners", false)) {
                if (x.x(str, "swiggy://", false)) {
                    strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (x.x(str, "toing://", false)) {
                    strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                }
                HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                String strSubstring = "";
                if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                    try {
                        int length = str.length();
                        int iQ = StringsKt.Q(str, ':', 0, 6);
                        int i4 = iQ + 2;
                        if (length > i4 && str.charAt(iQ + 1) == '/' && str.charAt(i4) == '/') {
                            int i5 = iQ + 3;
                            int i6 = i5;
                            while (i6 < length) {
                                char cCharAt = str.charAt(i6);
                                if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                    break;
                                }
                                i6++;
                            }
                            strSubstring = str.substring(i5, i6);
                        }
                    } catch (Exception unused) {
                    }
                } else if (httpUrlV != null && (strHost = httpUrlV.getHost()) != null) {
                    strSubstring = strHost;
                }
                String strQuery = httpUrlV != null ? httpUrlV.query() : null;
                if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                    a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    new ArrayList(listPathSegments);
                }
                if (httpUrlV != null) {
                    httpUrlV.encodedPath();
                }
                if (strSubstring.equals("timeline") || strSubstring.equals("go") || strSubstring.equals("stores")) {
                    return str.concat(w.g(i2, i3, (strQuery == null || strQuery.length() == 0) ? "?vpos=" : "&vpos=", "&hpos="));
                }
            }
        }
        return str;
    }

    public static final void L(View view, boolean z, Integer num) {
        view.getClass();
        if (z) {
            view.setBackgroundResource(i.bg_search_presearch_removal);
        } else {
            view.setBackgroundColor(num != null ? num.intValue() : view.getResources().getColor(in.swiggy.android.commonsui.ui.f.white));
        }
    }

    public static final void M(View view, boolean z, boolean z2) {
        view.getClass();
        int i2 = z2 ? 750 : 10;
        float f2 = z ? 1.0f : 0.0f;
        if (!z2) {
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(f2);
            return;
        }
        if (z) {
            view.setVisibility(0);
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            view.setVisibility(0);
            view.setAlpha(1.0f);
        }
        view.animate().setDuration(i2).setInterpolator(new AccelerateInterpolator()).alpha(f2).withEndAction(new in.swiggy.android.bottombar.c(view, z)).getClass();
    }

    public static final void N(SearchRecyclerView searchRecyclerView, int i2, b2 b2Var) {
        searchRecyclerView.getClass();
        searchRecyclerView.setHideOnTouch(true);
        searchRecyclerView.setPos(i2);
        searchRecyclerView.setOnTouch(b2Var);
    }

    public static final void O(List list, com.afollestad.materialdialogs.b bVar) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(bVar);
        }
    }

    public static final boolean P(IFeatureFlags iFeatureFlags) {
        String value = iFeatureFlags.getValue("enable_cart_plugin_v2");
        if (value == null) {
            value = "true";
        }
        return value.equals("true");
    }

    public static boolean Q(int i2) {
        return ((double) ((((((float) (Color.red(i2) * 299)) + ((float) (Color.green(i2) * 587))) + ((float) (Color.blue(i2) * Ed448PrivateKeyParameters.SIGNATURE_SIZE))) / 1000.0f) / 255.0f)) < 0.5d && Color.alpha(i2) >= 128;
    }

    public static final boolean R(com.moengage.core.internal.model.t tVar, SQLiteDatabase sQLiteDatabase, String str) {
        tVar.getClass();
        sQLiteDatabase.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 14), 7);
        Cursor cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase, "PRAGMA table_info(MESSAGES)", null);
        cursorRawQuery.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            if (!cursorRawQuery.moveToFirst()) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(28), 7);
                cursorRawQuery.close();
                return false;
            }
            do {
                int columnIndex = cursorRawQuery.getColumnIndex("name");
                if (columnIndex != -1) {
                    String string = cursorRawQuery.getString(columnIndex);
                    string.getClass();
                    arrayList.add(string);
                }
            } while (cursorRawQuery.moveToNext());
            return arrayList.contains(str);
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.d(29), 4);
            } finally {
                cursorRawQuery.close();
            }
        }
    }

    public static float S(float f2, float f3, float f4) {
        return a1.a(f3, f2, f4, f2);
    }

    public static Pair T(e eVar, List list) {
        list.getClass();
        Iterator it = list.iterator();
        float f2 = Float.POSITIVE_INFINITY;
        in.swiggy.address.ui.map.data.c cVar = null;
        while (it.hasNext()) {
            in.swiggy.address.ui.map.data.c cVar2 = (in.swiggy.address.ui.map.data.c) it.next();
            e eVar2 = cVar2.f28925c;
            LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
            LatLng latLng2 = new LatLng(eVar2.f85061a, eVar2.b);
            float[] fArr = {-1.0f};
            Location.distanceBetween(latLng.f21233a, latLng.b, latLng2.f21233a, latLng2.b, fArr);
            float f3 = fArr[0];
            if (f3 < f2) {
                cVar = cVar2;
                f2 = f3;
            }
        }
        if (cVar != null) {
            return new Pair(Float.valueOf(f2), cVar);
        }
        return null;
    }

    public static final void U(View view, m mVar, int i2) {
        view.getClass();
        mVar.getClass();
        view.post(new in.swiggy.android.mxn.instamart.bindingadapter.a(view, mVar, i2, 2));
    }

    public static final int V(String str) {
        str.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return -16777216;
        }
    }

    public static final int[] W(List list) {
        int color;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                color = Color.parseColor((String) it.next());
            } catch (Exception unused) {
                color = -16777216;
            }
            arrayList.add(Integer.valueOf(color));
        }
        return CollectionsKt.D0(arrayList);
    }

    public static void X(Throwable th) {
        throw io.reactivex.internal.util.b.d(th);
    }

    public static final androidx.navigation3.scene.b Y(in.swiggy.android.commonsui.ui.fragment.e eVar, List list, List list2, List list3) {
        int size = list2.size();
        androidx.navigation3.scene.b iVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            iVar = ((androidx.navigation3.scene.g) list2.get(i2)).a(eVar, list);
            if (iVar != null) {
                break;
            }
        }
        if (iVar == null) {
            iVar = new androidx.navigation3.scene.i(((androidx.navigation3.runtime.g) CollectionsKt.c0(list)).b, (androidx.navigation3.runtime.g) CollectionsKt.c0(list), CollectionsKt.Q(list));
        }
        int size2 = list3.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (list3.get(i3) != null) {
                defpackage.e.c();
                return null;
            }
            iVar = iVar instanceof r4 ? (r4) iVar : null;
            iVar.getClass();
        }
        return iVar;
    }

    public static final int Z(String str, int i2) {
        str.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void a(in.swiggy.android.dls.icon.compose.b bVar, String str, q qVar, IconColor iconColor, boolean z, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        boolean z2;
        int i8;
        q qVar3;
        IconColor iconColor2;
        boolean z3;
        IconColor iconColor3;
        boolean z4;
        androidx.compose.ui.graphics.a0 a0Var;
        long jC;
        y1 y1VarW;
        bVar.getClass();
        int i9 = bVar.f45166a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-237242477);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (iconColor == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = iconColor.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    z2 = z;
                    if (i0Var.h(z2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) == 9362 || !i0Var.I()) {
                    if (i10 != 0) {
                        qVar3 = n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i5 != 0) {
                        iconColor2 = null;
                    } else {
                        iconColor2 = iconColor;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        i0Var.j0(-356747599);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                        q qVarY = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                        i0Var.j0(-356742404);
                        a0Var = iconColor2 != null ? new androidx.compose.ui.graphics.a0(com.facebook.appevents.ml.g.T(iconColor2, i0Var)) : null;
                        i0Var.s(false);
                        i0Var.j0(-356742521);
                        if (a0Var == null) {
                            jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                        } else {
                            jC = a0Var.f7017a;
                        }
                        i0Var.s(false);
                        k1.b(cVarA0, str, qVarY, jC, i0Var, i4 & 112, 0);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-356739154);
                        k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                        i0Var.s(false);
                    }
                    iconColor3 = iconColor2;
                    z4 = z3;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    z4 = z2;
                    iconColor3 = iconColor;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.icon.compose.a(bVar, str, qVar3, iconColor3, z4, i2, i3);
                }
            }
            i4 |= 24576;
            z2 = z;
            if ((i4 & 9363) == 9362) {
                if (i10 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i5 != 0) {
                    iconColor2 = null;
                } else {
                    iconColor2 = iconColor;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    i0Var.j0(-356747599);
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                    q qVarY2 = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                    i0Var.j0(-356742404);
                    if (iconColor2 != null) {
                    }
                    i0Var.s(false);
                    i0Var.j0(-356742521);
                    if (a0Var == null) {
                        jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                    } else {
                        jC = a0Var.f7017a;
                    }
                    i0Var.s(false);
                    k1.b(cVarA1, str, qVarY2, jC, i0Var, i4 & 112, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-356739154);
                    k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                    i0Var.s(false);
                }
                iconColor3 = iconColor2;
                z4 = z3;
            } else {
                if (i10 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i5 != 0) {
                    iconColor2 = null;
                } else {
                    iconColor2 = iconColor;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    i0Var.j0(-356747599);
                    androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                    q qVarY3 = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                    i0Var.j0(-356742404);
                    if (iconColor2 != null) {
                    }
                    i0Var.s(false);
                    i0Var.j0(-356742521);
                    if (a0Var == null) {
                        jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                    } else {
                        jC = a0Var.f7017a;
                    }
                    i0Var.s(false);
                    k1.b(cVarA2, str, qVarY3, jC, i0Var, i4 & 112, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-356739154);
                    k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                    i0Var.s(false);
                }
                iconColor3 = iconColor2;
                z4 = z3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.icon.compose.a(bVar, str, qVar3, iconColor3, z4, i2, i3);
            }
        }
        i4 |= 384;
        qVar2 = qVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (iconColor == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = iconColor.ordinal();
            }
            if (i0Var.e(iOrdinal)) {
                i6 = Barcode.FORMAT_PDF417;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                if (i0Var.h(z2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i4 & 9363) == 9362) {
                if (i10 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i5 != 0) {
                    iconColor2 = null;
                } else {
                    iconColor2 = iconColor;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    i0Var.j0(-356747599);
                    androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                    q qVarY4 = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                    i0Var.j0(-356742404);
                    if (iconColor2 != null) {
                    }
                    i0Var.s(false);
                    i0Var.j0(-356742521);
                    if (a0Var == null) {
                        jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                    } else {
                        jC = a0Var.f7017a;
                    }
                    i0Var.s(false);
                    k1.b(cVarA3, str, qVarY4, jC, i0Var, i4 & 112, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-356739154);
                    k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                    i0Var.s(false);
                }
                iconColor3 = iconColor2;
                z4 = z3;
            } else {
                if (i10 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i5 != 0) {
                    iconColor2 = null;
                } else {
                    iconColor2 = iconColor;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    i0Var.j0(-356747599);
                    androidx.compose.ui.graphics.painter.c cVarA4 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                    q qVarY5 = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                    i0Var.j0(-356742404);
                    if (iconColor2 != null) {
                    }
                    i0Var.s(false);
                    i0Var.j0(-356742521);
                    if (a0Var == null) {
                        jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                    } else {
                        jC = a0Var.f7017a;
                    }
                    i0Var.s(false);
                    k1.b(cVarA4, str, qVarY5, jC, i0Var, i4 & 112, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-356739154);
                    k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                    i0Var.s(false);
                }
                iconColor3 = iconColor2;
                z4 = z3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.icon.compose.a(bVar, str, qVar3, iconColor3, z4, i2, i3);
            }
        }
        i4 |= 24576;
        z2 = z;
        if ((i4 & 9363) == 9362) {
            if (i10 != 0) {
                qVar3 = n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i5 != 0) {
                iconColor2 = null;
            } else {
                iconColor2 = iconColor;
            }
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (z3) {
                i0Var.j0(-356747599);
                androidx.compose.ui.graphics.painter.c cVarA5 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                q qVarY6 = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                i0Var.j0(-356742404);
                if (iconColor2 != null) {
                }
                i0Var.s(false);
                i0Var.j0(-356742521);
                if (a0Var == null) {
                    jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                } else {
                    jC = a0Var.f7017a;
                }
                i0Var.s(false);
                k1.b(cVarA5, str, qVarY6, jC, i0Var, i4 & 112, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-356739154);
                k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                i0Var.s(false);
            }
            iconColor3 = iconColor2;
            z4 = z3;
        } else {
            if (i10 != 0) {
                qVar3 = n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i5 != 0) {
                iconColor2 = null;
            } else {
                iconColor2 = iconColor;
            }
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (z3) {
                i0Var.j0(-356747599);
                androidx.compose.ui.graphics.painter.c cVarA6 = com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0);
                q qVarY7 = androidx.compose.foundation.layout.n2.y(qVar3, null, 1);
                i0Var.j0(-356742404);
                if (iconColor2 != null) {
                }
                i0Var.s(false);
                i0Var.j0(-356742521);
                if (a0Var == null) {
                    jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(androidx.compose.material.i0.f5646a)).f7017a, 14);
                } else {
                    jC = a0Var.f7017a;
                }
                i0Var.s(false);
                k1.b(cVarA6, str, qVarY7, jC, i0Var, i4 & 112, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-356739154);
                k1.b(com.google.android.play.core.appupdate.b.A0(i9, i0Var, 0), str, androidx.compose.foundation.layout.n2.y(qVar3, null, 1), androidx.compose.ui.graphics.a0.f7015k, i0Var, (i4 & 112) | 3072, 0);
                i0Var.s(false);
            }
            iconColor3 = iconColor2;
            z4 = z3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.icon.compose.a(bVar, str, qVar3, iconColor3, z4, i2, i3);
        }
    }

    public static final void a0(View view, int i2, int i3) {
        boolean z;
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        boolean z2 = true;
        if (i2 <= 0 || layoutParams.width == i2) {
            z = false;
        } else {
            layoutParams.width = i2;
            z = true;
        }
        if (i3 <= 0 || layoutParams.height == i3) {
            z2 = z;
        } else {
            layoutParams.height = i3;
        }
        if (z2) {
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void b(final String str, final String str2, final float f2, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        str2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-153233418);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, false, false, androidx.compose.runtime.internal.g.d(-1578078598, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.feature.kycDownloader.ui.b
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    ((Boolean) obj2).getClass();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((androidx.compose.foundation.layout.v) obj).getClass();
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                        n nVar = n.b;
                        q qVarO = k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        q qVarD = j.d(i0Var2, qVarO);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        TextStyle textStyle = TextStyle.SUBHEADER1_BOLD;
                        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        com.facebook.internal.x.f(str, textStyle, textColor, k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 0, null, 0, false, null, false, i0Var2, 432, 1008);
                        TextStyle textStyle2 = TextStyle.BODY2_REGULAR;
                        TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        com.facebook.internal.x.f(str2, textStyle2, textColor2, k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 0, null, 0, false, null, false, i0Var2, 432, 1008);
                        t2.b(f2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 8.0f), androidx.compose.foundation.shape.g.f4514a), com.google.android.gms.dynamite.f.b0(i0Var2).I(), com.google.android.gms.dynamite.f.b0(i0Var2).r0(), i0Var2, 0);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 100663296, 255);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(str, str2, f2, i2, 7);
        }
    }

    public static final void b0(EditText editText) {
        editText.getClass();
        editText.setLongClickable(false);
        editText.setTextIsSelectable(false);
        editText.setCustomSelectionActionModeCallback(new in.swiggy.android.searchcommons.c(0));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x0148  */
    /* JADX WARN: Code duplicated, block: B:106:0x014b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0155  */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0169 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:118:0x017e  */
    /* JADX WARN: Code duplicated, block: B:119:0x019b  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:139:0x0237  */
    /* JADX WARN: Code duplicated, block: B:142:0x024d  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    public static final void c(androidx.compose.foundation.lazy.grid.a aVar, q qVar, y yVar, a2 a2Var, androidx.compose.foundation.layout.j jVar, androidx.compose.foundation.layout.g gVar, c0 c0Var, boolean z, androidx.compose.foundation.e eVar, Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        y yVar2;
        int i5;
        a2 a2Var2;
        int i6;
        int i7;
        androidx.compose.foundation.layout.j jVar2;
        int i8;
        int i9;
        androidx.compose.foundation.e eVarA;
        int i10;
        boolean z2;
        boolean z3;
        i0 i0Var;
        androidx.compose.foundation.layout.g gVar2;
        q qVar3;
        y yVar3;
        a2 a2Var3;
        androidx.compose.foundation.layout.j jVar3;
        androidx.compose.foundation.e eVar2;
        c0 c0Var2;
        boolean z4;
        y1 y1VarW;
        int i11;
        q qVar4;
        y yVarA;
        a2 a2VarA;
        androidx.compose.foundation.layout.j jVar4;
        u uVarA;
        boolean zG;
        Object objU;
        androidx.compose.foundation.gestures.j jVar5;
        int i12;
        int i13;
        androidx.compose.foundation.layout.f fVar;
        y yVar4;
        c0 c0Var3;
        boolean z5;
        androidx.compose.foundation.layout.g gVar3;
        a2 a2Var4;
        androidx.compose.foundation.layout.j jVar6;
        int i14;
        int i15;
        int i16;
        boolean z6;
        Object objU2;
        int i17;
        int i18;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2072102870);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i19 = i3 & 2;
        if (i19 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var2.g(qVar2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if ((i3 & 4) == 0) {
                    yVar2 = yVar;
                    int i20 = i0Var2.g(yVar2) ? 256 : 128;
                    i4 |= i20;
                } else {
                    yVar2 = yVar;
                }
                i4 |= i20;
            } else {
                yVar2 = yVar;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    a2Var2 = a2Var;
                    if (i0Var2.g(a2Var2)) {
                        i6 = Barcode.FORMAT_PDF417;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 24576;
                if ((i2 & 196608) == 0) {
                    if ((i3 & 32) == 0) {
                        jVar2 = jVar;
                        if (i0Var2.g(jVar2)) {
                            i18 = 131072;
                        }
                        i7 |= i18;
                    } else {
                        jVar2 = jVar;
                    }
                    i18 = Streams.DEFAULT_BUFFER_SIZE;
                    i7 |= i18;
                } else {
                    jVar2 = jVar;
                }
                i8 = 1572864 | i7;
                if ((i2 & 12582912) == 0) {
                    i8 = 5767168 | i7;
                }
                i9 = 100663296 | i8;
                if ((805306368 & i2) == 0) {
                    if ((i3 & 512) == 0) {
                        eVarA = eVar;
                        int i21 = i0Var2.g(eVarA) ? 536870912 : 268435456;
                        i9 |= i21;
                    } else {
                        eVarA = eVar;
                    }
                    i9 |= i21;
                } else {
                    eVarA = eVar;
                }
                if (i0Var2.i(function1)) {
                    i10 = 4;
                } else {
                    i10 = 2;
                }
                z2 = false;
                if ((i9 & 306783379) == 306783378 || (i10 & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i9 & 1, z3)) {
                    i0Var2.e0();
                    i11 = i2 & 1;
                    w0 w0Var = l.f6605a;
                    if (i11 != 0 || i0Var2.F()) {
                        if (i19 != 0) {
                            qVar4 = n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if ((i3 & 4) != 0) {
                            yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                            i9 &= -897;
                        } else {
                            yVarA = yVar2;
                        }
                        if (i5 != 0) {
                            a2VarA = k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if ((i3 & 32) != 0) {
                            i9 &= -458753;
                            jVar4 = k.f3587c;
                        } else {
                            jVar4 = jVar2;
                        }
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG || objU == w0Var) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        jVar5 = (androidx.compose.foundation.gestures.j) objU;
                        i12 = i9 & (-29360129);
                        i13 = i3 & 512;
                        fVar = k.f3586a;
                        if (i13 != 0) {
                            yVar4 = yVarA;
                            c0Var3 = jVar5;
                            i10 = i10;
                            z5 = true;
                            z2 = false;
                            a2Var4 = a2VarA;
                            jVar6 = jVar4;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i14 = 32;
                            i15 = 4;
                            i12 = i9 & (-1908408321);
                            gVar3 = fVar;
                        } else {
                            yVar4 = yVarA;
                            c0Var3 = jVar5;
                            z5 = true;
                            gVar3 = fVar;
                            a2Var4 = a2VarA;
                            jVar6 = jVar4;
                        }
                        i0Var2.t();
                        i16 = (i12 & 14) | ((i12 >> 15) & 112);
                        boolean z7 = ((((i16 & 14) ^ 6) > i15 || !i0Var2.g(aVar)) && (i16 & 6) != i15) ? z2 : true;
                        if (((i16 & 112) ^ 48) > i14 && i0Var2.g(gVar3)) {
                            z2 = true;
                        }
                        z6 = z7 | z2;
                        objU2 = i0Var2.U();
                        i17 = 3;
                        if (z6 || objU2 == w0Var) {
                            objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                            i0Var2.t0(objU2);
                        }
                        int i22 = i12 >> 3;
                        i0Var = i0Var2;
                        androidx.compose.foundation.layout.g gVar4 = gVar3;
                        q qVar5 = qVar4;
                        androidx.compose.foundation.lazy.grid.n.b(qVar5, yVar4, (androidx.compose.foundation.lazy.grid.c) objU2, a2Var4, c0Var3, z5, eVarA, jVar6, gVar4, function1, i0Var, (i22 & 234881024) | (i22 & 14) | 196608 | (i22 & 112) | (i12 & 7168) | (57344 & i12) | (29360128 & i22) | ((i12 << 12) & 1879048192), ((i12 >> 18) & 14) | ((i10 << 3) & 112));
                        qVar3 = qVar5;
                        yVar3 = yVar4;
                        a2Var3 = a2Var4;
                        c0Var2 = c0Var3;
                        z4 = z5;
                        eVar2 = eVarA;
                        jVar3 = jVar6;
                        gVar2 = gVar4;
                    } else {
                        i0Var2.c0();
                        if ((i3 & 4) != 0) {
                            i9 &= -897;
                        }
                        if ((i3 & 32) != 0) {
                            i9 &= -458753;
                        }
                        int i23 = i9 & (-29360129);
                        if ((i3 & 512) != 0) {
                            i23 = i9 & (-1908408321);
                        }
                        gVar3 = gVar;
                        c0Var3 = c0Var;
                        z5 = z;
                        a2Var4 = a2Var2;
                        jVar6 = jVar2;
                        i12 = i23;
                        qVar4 = qVar2;
                        yVar4 = yVar2;
                    }
                    i14 = 32;
                    i15 = 4;
                    i0Var2.t();
                    i16 = (i12 & 14) | ((i12 >> 15) & 112);
                    if (((i16 & 14) ^ 6) > i15) {
                    }
                    if (((i16 & 112) ^ 48) > i14) {
                        z2 = true;
                    }
                    z6 = z7 | z2;
                    objU2 = i0Var2.U();
                    i17 = 3;
                    if (z6) {
                        objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                        i0Var2.t0(objU2);
                    }
                    int i24 = i12 >> 3;
                    i0Var = i0Var2;
                    androidx.compose.foundation.layout.g gVar5 = gVar3;
                    q qVar6 = qVar4;
                    androidx.compose.foundation.lazy.grid.n.b(qVar6, yVar4, (androidx.compose.foundation.lazy.grid.c) objU2, a2Var4, c0Var3, z5, eVarA, jVar6, gVar5, function1, i0Var, (i24 & 234881024) | (i24 & 14) | 196608 | (i24 & 112) | (i12 & 7168) | (57344 & i12) | (29360128 & i24) | ((i12 << 12) & 1879048192), ((i12 >> 18) & 14) | ((i10 << 3) & 112));
                    qVar3 = qVar6;
                    yVar3 = yVar4;
                    a2Var3 = a2Var4;
                    c0Var2 = c0Var3;
                    z4 = z5;
                    eVar2 = eVarA;
                    jVar3 = jVar6;
                    gVar2 = gVar5;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    gVar2 = gVar;
                    qVar3 = qVar2;
                    yVar3 = yVar2;
                    a2Var3 = a2Var2;
                    jVar3 = jVar2;
                    eVar2 = eVarA;
                    c0Var2 = c0Var;
                    z4 = z;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new androidx.compose.foundation.lazy.grid.f(aVar, qVar3, yVar3, a2Var3, jVar3, gVar2, c0Var2, z4, eVar2, function1, i2, i3);
                }
            }
            i4 |= 3072;
            a2Var2 = a2Var;
            i7 = i4 | 24576;
            if ((i2 & 196608) == 0) {
                if ((i3 & 32) == 0) {
                    jVar2 = jVar;
                    if (i0Var2.g(jVar2)) {
                        i18 = 131072;
                    }
                    i7 |= i18;
                } else {
                    jVar2 = jVar;
                }
                i18 = Streams.DEFAULT_BUFFER_SIZE;
                i7 |= i18;
            } else {
                jVar2 = jVar;
            }
            i8 = 1572864 | i7;
            if ((i2 & 12582912) == 0) {
                i8 = 5767168 | i7;
            }
            i9 = 100663296 | i8;
            if ((805306368 & i2) == 0) {
                if ((i3 & 512) == 0) {
                    eVarA = eVar;
                    if (i0Var2.g(eVarA)) {
                    }
                    i9 |= i21;
                } else {
                    eVarA = eVar;
                }
                i9 |= i21;
            } else {
                eVarA = eVar;
            }
            if (i0Var2.i(function1)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            z2 = false;
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                i11 = i2 & 1;
                w0 w0Var2 = l.f6605a;
                if (i11 != 0) {
                    if (i19 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i3 & 4) != 0) {
                        yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                        i9 &= -897;
                    } else {
                        yVarA = yVar2;
                    }
                    if (i5 != 0) {
                        a2VarA = k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if ((i3 & 32) != 0) {
                        i9 &= -458753;
                        jVar4 = k.f3587c;
                    } else {
                        jVar4 = jVar2;
                    }
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    jVar5 = (androidx.compose.foundation.gestures.j) objU;
                    i12 = i9 & (-29360129);
                    i13 = i3 & 512;
                    fVar = k.f3586a;
                    if (i13 != 0) {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        i10 = i10;
                        z5 = true;
                        z2 = false;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i14 = 32;
                        i15 = 4;
                        i12 = i9 & (-1908408321);
                        gVar3 = fVar;
                    } else {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        z5 = true;
                        gVar3 = fVar;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        i14 = 32;
                        i15 = 4;
                    }
                } else {
                    if (i19 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i3 & 4) != 0) {
                        yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                        i9 &= -897;
                    } else {
                        yVarA = yVar2;
                    }
                    if (i5 != 0) {
                        a2VarA = k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if ((i3 & 32) != 0) {
                        i9 &= -458753;
                        jVar4 = k.f3587c;
                    } else {
                        jVar4 = jVar2;
                    }
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    jVar5 = (androidx.compose.foundation.gestures.j) objU;
                    i12 = i9 & (-29360129);
                    i13 = i3 & 512;
                    fVar = k.f3586a;
                    if (i13 != 0) {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        i10 = i10;
                        z5 = true;
                        z2 = false;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i14 = 32;
                        i15 = 4;
                        i12 = i9 & (-1908408321);
                        gVar3 = fVar;
                    } else {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        z5 = true;
                        gVar3 = fVar;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        i14 = 32;
                        i15 = 4;
                    }
                }
                i0Var2.t();
                i16 = (i12 & 14) | ((i12 >> 15) & 112);
                if (((i16 & 14) ^ 6) > i15) {
                }
                if (((i16 & 112) ^ 48) > i14) {
                    z2 = true;
                }
                z6 = z7 | z2;
                objU2 = i0Var2.U();
                i17 = 3;
                if (z6) {
                    objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                    i0Var2.t0(objU2);
                }
                int i25 = i12 >> 3;
                i0Var = i0Var2;
                androidx.compose.foundation.layout.g gVar6 = gVar3;
                q qVar7 = qVar4;
                androidx.compose.foundation.lazy.grid.n.b(qVar7, yVar4, (androidx.compose.foundation.lazy.grid.c) objU2, a2Var4, c0Var3, z5, eVarA, jVar6, gVar6, function1, i0Var, (i25 & 234881024) | (i25 & 14) | 196608 | (i25 & 112) | (i12 & 7168) | (57344 & i12) | (29360128 & i25) | ((i12 << 12) & 1879048192), ((i12 >> 18) & 14) | ((i10 << 3) & 112));
                qVar3 = qVar7;
                yVar3 = yVar4;
                a2Var3 = a2Var4;
                c0Var2 = c0Var3;
                z4 = z5;
                eVar2 = eVarA;
                jVar3 = jVar6;
                gVar2 = gVar6;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                gVar2 = gVar;
                qVar3 = qVar2;
                yVar3 = yVar2;
                a2Var3 = a2Var2;
                jVar3 = jVar2;
                eVar2 = eVarA;
                c0Var2 = c0Var;
                z4 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new androidx.compose.foundation.lazy.grid.f(aVar, qVar3, yVar3, a2Var3, jVar3, gVar2, c0Var2, z4, eVar2, function1, i2, i3);
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                yVar2 = yVar;
                if (i0Var2.g(yVar2)) {
                }
                i4 |= i20;
            } else {
                yVar2 = yVar;
            }
            i4 |= i20;
        } else {
            yVar2 = yVar;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                a2Var2 = a2Var;
                if (i0Var2.g(a2Var2)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i4 | 24576;
            if ((i2 & 196608) == 0) {
                if ((i3 & 32) == 0) {
                    jVar2 = jVar;
                    if (i0Var2.g(jVar2)) {
                        i18 = 131072;
                    }
                    i7 |= i18;
                } else {
                    jVar2 = jVar;
                }
                i18 = Streams.DEFAULT_BUFFER_SIZE;
                i7 |= i18;
            } else {
                jVar2 = jVar;
            }
            i8 = 1572864 | i7;
            if ((i2 & 12582912) == 0) {
                i8 = 5767168 | i7;
            }
            i9 = 100663296 | i8;
            if ((805306368 & i2) == 0) {
                if ((i3 & 512) == 0) {
                    eVarA = eVar;
                    if (i0Var2.g(eVarA)) {
                    }
                    i9 |= i21;
                } else {
                    eVarA = eVar;
                }
                i9 |= i21;
            } else {
                eVarA = eVar;
            }
            if (i0Var2.i(function1)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            z2 = false;
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var2.Z(i9 & 1, z3)) {
                i0Var2.e0();
                i11 = i2 & 1;
                w0 w0Var3 = l.f6605a;
                if (i11 != 0) {
                    if (i19 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i3 & 4) != 0) {
                        yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                        i9 &= -897;
                    } else {
                        yVarA = yVar2;
                    }
                    if (i5 != 0) {
                        a2VarA = k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if ((i3 & 32) != 0) {
                        i9 &= -458753;
                        jVar4 = k.f3587c;
                    } else {
                        jVar4 = jVar2;
                    }
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    jVar5 = (androidx.compose.foundation.gestures.j) objU;
                    i12 = i9 & (-29360129);
                    i13 = i3 & 512;
                    fVar = k.f3586a;
                    if (i13 != 0) {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        i10 = i10;
                        z5 = true;
                        z2 = false;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i14 = 32;
                        i15 = 4;
                        i12 = i9 & (-1908408321);
                        gVar3 = fVar;
                    } else {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        z5 = true;
                        gVar3 = fVar;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        i14 = 32;
                        i15 = 4;
                    }
                } else {
                    if (i19 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i3 & 4) != 0) {
                        yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                        i9 &= -897;
                    } else {
                        yVarA = yVar2;
                    }
                    if (i5 != 0) {
                        a2VarA = k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if ((i3 & 32) != 0) {
                        i9 &= -458753;
                        jVar4 = k.f3587c;
                    } else {
                        jVar4 = jVar2;
                    }
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    jVar5 = (androidx.compose.foundation.gestures.j) objU;
                    i12 = i9 & (-29360129);
                    i13 = i3 & 512;
                    fVar = k.f3586a;
                    if (i13 != 0) {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        i10 = i10;
                        z5 = true;
                        z2 = false;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i14 = 32;
                        i15 = 4;
                        i12 = i9 & (-1908408321);
                        gVar3 = fVar;
                    } else {
                        yVar4 = yVarA;
                        c0Var3 = jVar5;
                        z5 = true;
                        gVar3 = fVar;
                        a2Var4 = a2VarA;
                        jVar6 = jVar4;
                        i14 = 32;
                        i15 = 4;
                    }
                }
                i0Var2.t();
                i16 = (i12 & 14) | ((i12 >> 15) & 112);
                if (((i16 & 14) ^ 6) > i15) {
                }
                if (((i16 & 112) ^ 48) > i14) {
                    z2 = true;
                }
                z6 = z7 | z2;
                objU2 = i0Var2.U();
                i17 = 3;
                if (z6) {
                    objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                    i0Var2.t0(objU2);
                }
                int i26 = i12 >> 3;
                i0Var = i0Var2;
                androidx.compose.foundation.layout.g gVar7 = gVar3;
                q qVar8 = qVar4;
                androidx.compose.foundation.lazy.grid.n.b(qVar8, yVar4, (androidx.compose.foundation.lazy.grid.c) objU2, a2Var4, c0Var3, z5, eVarA, jVar6, gVar7, function1, i0Var, (i26 & 234881024) | (i26 & 14) | 196608 | (i26 & 112) | (i12 & 7168) | (57344 & i12) | (29360128 & i26) | ((i12 << 12) & 1879048192), ((i12 >> 18) & 14) | ((i10 << 3) & 112));
                qVar3 = qVar8;
                yVar3 = yVar4;
                a2Var3 = a2Var4;
                c0Var2 = c0Var3;
                z4 = z5;
                eVar2 = eVarA;
                jVar3 = jVar6;
                gVar2 = gVar7;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                gVar2 = gVar;
                qVar3 = qVar2;
                yVar3 = yVar2;
                a2Var3 = a2Var2;
                jVar3 = jVar2;
                eVar2 = eVarA;
                c0Var2 = c0Var;
                z4 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new androidx.compose.foundation.lazy.grid.f(aVar, qVar3, yVar3, a2Var3, jVar3, gVar2, c0Var2, z4, eVar2, function1, i2, i3);
            }
        }
        i4 |= 3072;
        a2Var2 = a2Var;
        i7 = i4 | 24576;
        if ((i2 & 196608) == 0) {
            if ((i3 & 32) == 0) {
                jVar2 = jVar;
                if (i0Var2.g(jVar2)) {
                    i18 = 131072;
                }
                i7 |= i18;
            } else {
                jVar2 = jVar;
            }
            i18 = Streams.DEFAULT_BUFFER_SIZE;
            i7 |= i18;
        } else {
            jVar2 = jVar;
        }
        i8 = 1572864 | i7;
        if ((i2 & 12582912) == 0) {
            i8 = 5767168 | i7;
        }
        i9 = 100663296 | i8;
        if ((805306368 & i2) == 0) {
            if ((i3 & 512) == 0) {
                eVarA = eVar;
                if (i0Var2.g(eVarA)) {
                }
                i9 |= i21;
            } else {
                eVarA = eVar;
            }
            i9 |= i21;
        } else {
            eVarA = eVar;
        }
        if (i0Var2.i(function1)) {
            i10 = 4;
        } else {
            i10 = 2;
        }
        z2 = false;
        if ((i9 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i9 & 1, z3)) {
            i0Var2.e0();
            i11 = i2 & 1;
            w0 w0Var4 = l.f6605a;
            if (i11 != 0) {
                if (i19 != 0) {
                    qVar4 = n.b;
                } else {
                    qVar4 = qVar2;
                }
                if ((i3 & 4) != 0) {
                    yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                    i9 &= -897;
                } else {
                    yVarA = yVar2;
                }
                if (i5 != 0) {
                    a2VarA = k.a();
                } else {
                    a2VarA = a2Var2;
                }
                if ((i3 & 32) != 0) {
                    i9 &= -458753;
                    jVar4 = k.f3587c;
                } else {
                    jVar4 = jVar2;
                }
                uVarA = w1.a(i0Var2);
                zG = i0Var2.g(uVarA);
                objU = i0Var2.U();
                if (zG) {
                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                    i0Var2.t0(objU);
                } else {
                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                    i0Var2.t0(objU);
                }
                jVar5 = (androidx.compose.foundation.gestures.j) objU;
                i12 = i9 & (-29360129);
                i13 = i3 & 512;
                fVar = k.f3586a;
                if (i13 != 0) {
                    yVar4 = yVarA;
                    c0Var3 = jVar5;
                    i10 = i10;
                    z5 = true;
                    z2 = false;
                    a2Var4 = a2VarA;
                    jVar6 = jVar4;
                    eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    i14 = 32;
                    i15 = 4;
                    i12 = i9 & (-1908408321);
                    gVar3 = fVar;
                } else {
                    yVar4 = yVarA;
                    c0Var3 = jVar5;
                    z5 = true;
                    gVar3 = fVar;
                    a2Var4 = a2VarA;
                    jVar6 = jVar4;
                    i14 = 32;
                    i15 = 4;
                }
            } else {
                if (i19 != 0) {
                    qVar4 = n.b;
                } else {
                    qVar4 = qVar2;
                }
                if ((i3 & 4) != 0) {
                    yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
                    i9 &= -897;
                } else {
                    yVarA = yVar2;
                }
                if (i5 != 0) {
                    a2VarA = k.a();
                } else {
                    a2VarA = a2Var2;
                }
                if ((i3 & 32) != 0) {
                    i9 &= -458753;
                    jVar4 = k.f3587c;
                } else {
                    jVar4 = jVar2;
                }
                uVarA = w1.a(i0Var2);
                zG = i0Var2.g(uVarA);
                objU = i0Var2.U();
                if (zG) {
                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                    i0Var2.t0(objU);
                } else {
                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                    i0Var2.t0(objU);
                }
                jVar5 = (androidx.compose.foundation.gestures.j) objU;
                i12 = i9 & (-29360129);
                i13 = i3 & 512;
                fVar = k.f3586a;
                if (i13 != 0) {
                    yVar4 = yVarA;
                    c0Var3 = jVar5;
                    i10 = i10;
                    z5 = true;
                    z2 = false;
                    a2Var4 = a2VarA;
                    jVar6 = jVar4;
                    eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    i14 = 32;
                    i15 = 4;
                    i12 = i9 & (-1908408321);
                    gVar3 = fVar;
                } else {
                    yVar4 = yVarA;
                    c0Var3 = jVar5;
                    z5 = true;
                    gVar3 = fVar;
                    a2Var4 = a2VarA;
                    jVar6 = jVar4;
                    i14 = 32;
                    i15 = 4;
                }
            }
            i0Var2.t();
            i16 = (i12 & 14) | ((i12 >> 15) & 112);
            if (((i16 & 14) ^ 6) > i15) {
            }
            if (((i16 & 112) ^ 48) > i14) {
                z2 = true;
            }
            z6 = z7 | z2;
            objU2 = i0Var2.U();
            i17 = 3;
            if (z6) {
                objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                i0Var2.t0(objU2);
            } else {
                objU2 = new androidx.compose.foundation.lazy.grid.c(new androidx.compose.foundation.contextmenu.f(i17, aVar, gVar3));
                i0Var2.t0(objU2);
            }
            int i27 = i12 >> 3;
            i0Var = i0Var2;
            androidx.compose.foundation.layout.g gVar8 = gVar3;
            q qVar9 = qVar4;
            androidx.compose.foundation.lazy.grid.n.b(qVar9, yVar4, (androidx.compose.foundation.lazy.grid.c) objU2, a2Var4, c0Var3, z5, eVarA, jVar6, gVar8, function1, i0Var, (i27 & 234881024) | (i27 & 14) | 196608 | (i27 & 112) | (i12 & 7168) | (57344 & i12) | (29360128 & i27) | ((i12 << 12) & 1879048192), ((i12 >> 18) & 14) | ((i10 << 3) & 112));
            qVar3 = qVar9;
            yVar3 = yVar4;
            a2Var3 = a2Var4;
            c0Var2 = c0Var3;
            z4 = z5;
            eVar2 = eVarA;
            jVar3 = jVar6;
            gVar2 = gVar8;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            gVar2 = gVar;
            qVar3 = qVar2;
            yVar3 = yVar2;
            a2Var3 = a2Var2;
            jVar3 = jVar2;
            eVar2 = eVarA;
            c0Var2 = c0Var;
            z4 = z;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.grid.f(aVar, qVar3, yVar3, a2Var3, jVar3, gVar2, c0Var2, z4, eVar2, function1, i2, i3);
        }
    }

    public static final void c0(TextView textView, String str) {
        textView.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            textView.setTextColor(Color.parseColor(str));
        } catch (Exception unused) {
        }
    }

    public static final void d(q qVar, z0 z0Var, int i2, boolean z, String str, Function1 function1, in.swiggy.android.dls.icon.compose.b bVar, in.swiggy.android.dls.icon.compose.b bVar2, androidx.compose.runtime.m mVar, int i3) {
        q qVar2;
        String strZ;
        str.getClass();
        function1.getClass();
        bVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(761770518);
        int i4 = i3 | 6 | (i0Var.g(z0Var) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(bVar) ? 1048576 : 524288) | (i0Var.g(bVar2) ? 8388608 : 4194304);
        byte b = 0;
        if (i0Var.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            if (z) {
                i0Var.j0(-701418640);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.tab_selected, new Object[]{str}, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-701353447);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.tab, new Object[]{str}, i0Var);
                i0Var.s(false);
            }
            n nVar = n.b;
            q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.u(74.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 30.0f), z0Var);
            boolean zG = i0Var.g(strZ);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new i1(strZ, 17);
                i0Var.t0(objU);
            }
            q qVarA2 = r.a(qVarA, (Function1) objU);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jG0 = wVar.g0();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jB = wVar2.B();
            boolean z2 = ((458752 & i4) == 131072) | ((i4 & 896) == 256);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.composer.common.c0(i2, b, function1);
                i0Var.t0(objU2);
            }
            j4.a(z, (Function0) objU2, androidx.compose.runtime.internal.g.d(23934235, new d0(z, str, b, b), i0Var), androidx.compose.runtime.internal.g.d(196348316, new o(z, bVar, bVar2, str, 11), i0Var), qVarA2, false, jG0, jB, i0Var, ((i4 >> 9) & 14) | 3456);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.b(qVar2, z0Var, i2, z, str, function1, bVar, bVar2, i3);
        }
    }

    public static final void d0(int i2, FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            Context applicationContext = fragmentActivity.getApplicationContext();
            applicationContext.getClass();
            Resources resources = applicationContext.getResources();
            int identifier = resources.getIdentifier("config_navBarInteractionMode", "integer", "android");
            int integer = identifier != 0 ? resources.getInteger(identifier) : 0;
            int i3 = fragmentActivity.getResources().getConfiguration().orientation;
            if (Build.VERSION.SDK_INT < 27) {
                fragmentActivity.getWindow().setNavigationBarColor(fragmentActivity.getApplicationContext().getColor(R.color.black));
                return;
            }
            if ((integer == 0 || integer == 1) && i3 == 2) {
                fragmentActivity.getWindow().setNavigationBarColor(i2);
                return;
            }
            if (integer == 0 || integer == 1) {
                fragmentActivity.getWindow().clearFlags(134217728);
                fragmentActivity.getWindow().setNavigationBarColor(Color.argb(kotlin.math.c.b(0.9f * Color.alpha(i2)), Color.red(i2), Color.green(i2), Color.blue(i2)));
            } else {
                fragmentActivity.getWindow().clearFlags(134217728);
                fragmentActivity.getWindow().setNavigationBarColor(fragmentActivity.getApplicationContext().getColor(R.color.transparent));
            }
        }
    }

    public static final void e(String str, Function0 function0, ThemeType themeType, androidx.compose.runtime.m mVar, int i2) {
        ThemeColorMode themeColorMode;
        androidx.compose.ui.graphics.painter.c cVarA0;
        str.getClass();
        themeType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1279971196);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.e(themeType.ordinal()) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            ThemeType themeType2 = ThemeType.POP;
            if (themeType == themeType2) {
                themeColorMode = ThemeColorMode.POP;
            } else {
                themeColorMode = themeType == ThemeType.INSTAMART_LIGHT ? ThemeColorMode.InstamartLight : ThemeColorMode.Light;
            }
            ThemeColorMode themeColorMode2 = themeColorMode;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (themeType == themeType2) {
                i0Var.j0(-1059023685);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_mic_violet_bright, i0Var, 0);
                i0Var.s(false);
            } else if (themeType == ThemeType.INSTAMART_LIGHT) {
                i0Var.j0(-1058890044);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_mic_blue, i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-1058808607);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_mic_with_bg, i0Var, 0);
                i0Var.s(false);
            }
            q qVarO = androidx.compose.foundation.layout.n2.o(nVar, 48.0f);
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(29, function0);
                i0Var.t0(objU);
            }
            p.a(cVarA0, "Microphone", p.k(qVarO, false, null, null, null, (Function0) objU, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            com.facebook.appevents.internal.e.e(themeColorMode2, androidx.compose.runtime.internal.g.d(1673801127, new in.swiggy.android.composer.feature.appUpdate.a(str, 6), i0Var), i0Var, 48);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(str, function0, themeType, i2, 14);
        }
    }

    public static final void e0(EditText editText, Function0 function0, Function0 function1) {
        editText.getClass();
        editText.setOnEditorActionListener(new in.swiggy.android.dochatbot.viewmodels.o(function0, function1, 2));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:63:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void f(String str, Integer num, androidx.compose.ui.layout.p pVar, q qVar, String str2, androidx.compose.runtime.m mVar, int i2, int i3) {
        String str3;
        boolean z;
        i0 i0Var;
        y1 y1VarW;
        androidx.compose.ui.graphics.painter.c cVarA0;
        Context context;
        Integer num2;
        boolean zG;
        Object objU;
        w0 w0Var;
        Object objU2;
        q qVarJ;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1356954759);
        int i4 = (i0Var2.g(str) ? 4 : 2) | i2 | (i0Var2.g(num) ? 32 : 16);
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i5 = i4 | 24576;
        int i6 = i3 & 32;
        if (i6 == 0) {
            if ((196608 & i2) == 0) {
                str3 = str2;
                i5 |= i0Var2.g(str3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            }
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i5 & 1, z)) {
                cVarA0 = null;
                if (i6 != 0) {
                    str3 = null;
                }
                context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                if (num.intValue() != 0) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                if (num2 == null) {
                    i0Var2.j0(807340799);
                } else {
                    i0Var2.j0(807340800);
                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num2.intValue(), i0Var2, 0);
                }
                i0Var2.s(false);
                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                zG = i0Var2.g(context) | ((i5 & 14) == 4);
                objU = i0Var2.U();
                w0Var = l.f6605a;
                if (zG || objU == w0Var) {
                    coil.request.i iVar = new coil.request.i(context);
                    iVar.f13340c = str;
                    iVar.n = Boolean.TRUE;
                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                    iVar.q = cachePolicy;
                    iVar.p = cachePolicy;
                    objU = iVar.b();
                    i0Var2.t0(objU);
                }
                coil.request.k kVar = (coil.request.k) objU;
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = new p0(27);
                    i0Var2.t0(objU2);
                }
                q qVarA = r.a(qVar, (Function1) objU2);
                qVarJ = n.b;
                if (str3 != null) {
                    qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVarJ, str3);
                }
                i0Var = i0Var2;
                coil.compose.l.b(kVar, null, qVarA.then(qVarJ), cVar, cVar, cVar, null, null, null, pVar, null, i0Var, 299056, 390, 11200);
            } else {
                i0Var = i0Var2;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r3(str, num, pVar, qVar, str3, i2, i3, 5);
            }
        }
        i5 = 221184 | i4;
        str3 = str2;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i5 & 1, z)) {
            cVarA0 = null;
            if (i6 != 0) {
                str3 = null;
            }
            context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            if (num.intValue() != 0) {
                num2 = num;
            } else {
                num2 = null;
            }
            if (num2 == null) {
                i0Var2.j0(807340799);
            } else {
                i0Var2.j0(807340800);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(num2.intValue(), i0Var2, 0);
            }
            i0Var2.s(false);
            androidx.compose.ui.graphics.painter.c cVar2 = cVarA0;
            zG = i0Var2.g(context) | ((i5 & 14) == 4);
            objU = i0Var2.U();
            w0Var = l.f6605a;
            if (zG) {
                coil.request.i iVar2 = new coil.request.i(context);
                iVar2.f13340c = str;
                iVar2.n = Boolean.TRUE;
                CachePolicy cachePolicy2 = CachePolicy.ENABLED;
                iVar2.q = cachePolicy2;
                iVar2.p = cachePolicy2;
                objU = iVar2.b();
                i0Var2.t0(objU);
            } else {
                coil.request.i iVar3 = new coil.request.i(context);
                iVar3.f13340c = str;
                iVar3.n = Boolean.TRUE;
                CachePolicy cachePolicy3 = CachePolicy.ENABLED;
                iVar3.q = cachePolicy3;
                iVar3.p = cachePolicy3;
                objU = iVar3.b();
                i0Var2.t0(objU);
            }
            coil.request.k kVar2 = (coil.request.k) objU;
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new p0(27);
                i0Var2.t0(objU2);
            }
            q qVarA2 = r.a(qVar, (Function1) objU2);
            qVarJ = n.b;
            if (str3 != null) {
                qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVarJ, str3);
            }
            i0Var = i0Var2;
            coil.compose.l.b(kVar2, null, qVarA2.then(qVarJ), cVar2, cVar2, cVar2, null, null, null, pVar, null, i0Var, 299056, 390, 11200);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(str, num, pVar, qVar, str3, i2, i3, 5);
        }
    }

    public static final void f0(String str, View view, boolean z) {
        view.getClass();
        view.post(new androidx.camera.camera2.internal.w1(str, view, z, 8));
    }

    public static final void g(q qVar, int i2, List list, long j2, androidx.compose.runtime.m mVar, int i3) {
        long j3;
        int i4;
        List list2;
        i0 i0Var;
        q qVar2;
        y1 y1VarW;
        h0 h0Var;
        list.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1126565907);
        int i5 = i3 | 6;
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.i(list) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            j3 = j2;
            i5 |= i0Var2.f(j3) ? 2048 : 1024;
        } else {
            j3 = j2;
        }
        int i6 = i5;
        if (i0Var2.Z(i6 & 1, (i6 & 1171) != 1170)) {
            boolean zIsEmpty = list.isEmpty();
            n nVar = n.b;
            if (zIsEmpty) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    h0Var = new h0(nVar, i2, list, j3, i3, 0);
                }
            } else {
                qVar2 = nVar;
                i4 = i2;
                list2 = list;
                k4 k4Var = (k4) list2.get(kotlin.ranges.r.d(i4, 0, list2.size() - 1));
                i0Var = i0Var2;
                y2 y2VarA = androidx.compose.animation.core.e.a(k4Var.f5714a, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), "IndicatorOffset", i0Var, 432, 8);
                y2 y2VarA2 = androidx.compose.animation.core.e.a(k4Var.b, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), "IndicatorWidth", i0Var, 432, 8);
                q qVarL = com.facebook.appevents.codeless.i.L(qVar2, -1.0f);
                boolean zG = i0Var.g(y2VarA) | ((i6 & 7168) == 2048) | i0Var.g(y2VarA2);
                Object objU = i0Var.U();
                if (zG || objU == l.f6605a) {
                    com.swiggy.android.dw.renderer.compose.view.w wVar = new com.swiggy.android.dw.renderer.compose.view.w(j2, y2VarA, y2VarA2, 3);
                    i0Var.t0(wVar);
                    objU = wVar;
                }
                f2.c(qVarL, (Function1) objU, i0Var, 0);
            }
            y1VarW.f6839d = h0Var;
        }
        i4 = i2;
        list2 = list;
        i0Var = i0Var2;
        i0Var.c0();
        qVar2 = qVar;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            h0Var = new h0(qVar2, i4, list2, j2, i3, 1);
            y1VarW.f6839d = h0Var;
        }
    }

    public static void g0(FragmentActivity fragmentActivity, boolean z) {
        c m2Var;
        Window window = fragmentActivity != null ? fragmentActivity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window == null || decorView == null) {
            return;
        }
        v vVar = new v(decorView);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.B();
        m2Var.Z(z);
    }

    public static final void h(in.swiggy.android.widget.searchsuggestion.itemnew.compose.c cVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1576719000);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.e(qVar, 1.0f), "new_comms");
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarJ);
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
            boolean zT = StringsKt.T(cVar.f78177c);
            n nVar = n.b;
            if (zT) {
                i0Var.j0(-1306537682);
            } else {
                i0Var.j0(-1294480697);
                f(cVar.f78177c, cVar.f78178d, androidx.compose.ui.layout.o.f7679a, androidx.compose.foundation.layout.n2.o(nVar, 12.0f), "icon", i0Var, 200064, 16);
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, 4.0f));
            }
            i0Var.s(false);
            com.facebook.internal.x.g(cVar.f78176a, TextStyleV2.BODY3_NEUTRAL_REGULAR, cVar.b, in.swiggy.android.widget.compose.kit.e.j(nVar, "comms_text"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(cVar, qVar, i2, 13);
        }
    }

    public static final void h0(View view, boolean z) {
        view.getClass();
        view.post(new in.swiggy.android.bottombar.c(view, 2, z));
    }

    public static final void i(in.swiggy.android.widget.searchsuggestion.itemnew.compose.i iVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q qVarD;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1142643508);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            SearchSuggestionItemNewRatingAsset searchSuggestionItemNewRatingAsset = iVar.b;
            SearchSuggestionItemNewRatingFill searchSuggestionItemNewRatingFill = iVar.f78212c;
            RatingAssetBracket ratingAssetBracketQ0 = q0(searchSuggestionItemNewRatingAsset);
            long jD = in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracketQ0, i0Var);
            boolean z = searchSuggestionItemNewRatingFill == SearchSuggestionItemNewRatingFill.PARTIAL_FILLED;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            q qVarE = n.b;
            if (z) {
                i0Var.j0(-1417577661);
                q qVarD2 = p.d(qVarE, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slate00), fVarB);
                switch (in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78231d[ratingAssetBracketQ0.ordinal()]) {
                    case 1:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_grey_20;
                        break;
                    case 2:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_yellow_20;
                        break;
                    case 3:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_green_20;
                        break;
                    case 4:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_green2_5_20;
                        break;
                    case 5:
                    case 6:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_green_20;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                qVarD = p.d(qVarD2, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i4), fVarB);
                i0Var.s(false);
            } else {
                i0Var.j0(-1417405673);
                i0Var.s(false);
                qVarD = p.d(qVarE, jD, fVarB);
            }
            if (searchSuggestionItemNewRatingFill == SearchSuggestionItemNewRatingFill.FILLED_MATCH_PARENT) {
                qVarE = androidx.compose.foundation.layout.n2.e(qVarE, 1.0f);
            }
            q qVarThen = qVar.then(qVarE).then(qVarD);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarThen);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.a(androidx.compose.ui.platform.i1.n.a(LayoutDirection.Ltr), androidx.compose.runtime.internal.g.d(-1413491666, new androidx.compose.foundation.text.selection.e(ratingAssetBracketQ0, z, iVar, jD), i0Var), i0Var, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(iVar, qVar, i2, 16);
        }
    }

    public static boolean i0(FragmentActivity fragmentActivity, boolean z) {
        Window window;
        View decorView = (fragmentActivity == null || (window = fragmentActivity.getWindow()) == null) ? null : window.getDecorView();
        boolean z2 = false;
        if (decorView != null) {
            z2 = decorView.getSystemUiVisibility() == (decorView.getSystemUiVisibility() | 1280);
            if (z) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
                A(fragmentActivity.getColor(in.swiggy.android.commonsui.ui.f.transparent), fragmentActivity);
                return z2;
            }
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-1281));
        }
        return z2;
    }

    public static final void j(in.swiggy.android.widget.searchsuggestion.itemnew.compose.d dVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2015627226);
        int i3 = (i0Var.g(dVar) ? 32 : 16) | i2 | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            LocaleList locales = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).getLocales();
            locales.getClass();
            Locale locale = locales.isEmpty() ? Locale.getDefault() : locales.get(0);
            in.swiggy.android.widget.searchsuggestion.itemnew.compose.i iVar = dVar.f78185h;
            if (iVar == null) {
                i0Var.j0(-386747784);
                i0Var.s(false);
            } else {
                i0Var.j0(-386747783);
                q(iVar, new v2(androidx.compose.ui.b.f6888k), i0Var, 0);
                com.swiggy.gandalf.widgets.v2.h.v(n.b, 2.0f, i0Var, false);
            }
            boolean z = dVar.f78182e;
            String strQ = dVar.b;
            if (z) {
                strQ = o6.q(locale, strQ, locale);
            }
            TextStyleV2 textStyleV2 = dVar.f78180c;
            TextColor textColor = dVar.f78181d;
            SearchSuggestionItemNewFactKind searchSuggestionItemNewFactKind = dVar.f78179a;
            int i4 = searchSuggestionItemNewFactKind == SearchSuggestionItemNewFactKind.LOCATION ? 2 : 1;
            switch (in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78233f[searchSuggestionItemNewFactKind.ordinal()]) {
                case 1:
                    str = "category_text";
                    break;
                case 2:
                    str = "type_text";
                    break;
                case 3:
                    str = "location_text";
                    break;
                case 4:
                    str = "distance_text";
                    break;
                case 5:
                    str = "price_text";
                    break;
                case 6:
                    str = "ratings_text";
                    break;
                case 7:
                    str = "sla_text";
                    break;
                case 8:
                    str = "subtitle";
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            com.facebook.internal.x.g(strQ, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(qVar, str), 1, null, i4, false, null, false, null, null, null, i0Var, 24576, 0, 8096);
            i0Var = i0Var;
            u(dVar.f78183f, dVar.f78184g, i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(dVar, qVar, i2, 16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j0(String str, String str2, ComponentActivity componentActivity) {
        str.getClass();
        boolean zEquals = str.equals("lightContent");
        Boolean boolValueOf = str2 == null ? null : Boolean.valueOf(str2.equals("lightContent"));
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : zEquals;
        boolean z = componentActivity instanceof in.swiggy.android.commonsui.ui.service.a;
        boolean z2 = false;
        int iN = z ? ((in.swiggy.android.commonsui.ui.service.a) componentActivity).n() : 0;
        int iE = z ? ((in.swiggy.android.commonsui.ui.service.a) componentActivity).E() : 0;
        int i2 = 1;
        androidx.activity.u.a(componentActivity, zEquals ? new o0(0, 0, 2, new m0(i2)) : new o0(0, 0, 1, new m0(z2)), zBooleanValue ? new o0(iE, iE, 2, new m0(i2)) : new o0(iN, iE, 1, new m0(z2)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    public static final void k(List list, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q r1Var;
        float f2;
        boolean z;
        q qVarJ;
        List list2 = list;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1030275824);
        int i3 = 2;
        int i4 = (i0Var.i(list2) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        boolean z2 = true;
        boolean z3 = false;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            float f3 = 1.0f;
            q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.layout.n2.e(qVar, 1.0f));
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarB);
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
            i0Var.j0(2105527417);
            int i5 = 0;
            for (Object obj : list2) {
                int i6 = i5 + 1;
                String str = null;
                if (i5 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.d dVar = (in.swiggy.android.widget.searchsuggestion.itemnew.compose.d) obj;
                SearchSuggestionItemNewFactKind searchSuggestionItemNewFactKind = dVar.f78179a;
                SearchSuggestionItemNewFactKind searchSuggestionItemNewFactKind2 = SearchSuggestionItemNewFactKind.LOCATION;
                q qVar2 = n.b;
                if (searchSuggestionItemNewFactKind == searchSuggestionItemNewFactKind2) {
                    if (f3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                    }
                    r1Var = new r1(f3 <= Float.MAX_VALUE ? f3 : Float.MAX_VALUE, z3);
                } else {
                    r1Var = qVar2;
                }
                j(dVar, r1Var, i0Var, 6);
                if (i5 != a0.i(list2)) {
                    i0Var.j0(-864054821);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.searchsuggestion.itemnew.compose.a.search_suggestion_item_new_dot);
                    float f4 = f3;
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                    TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    q qVarM = k.m(3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3, qVar2);
                    switch (in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78233f[dVar.f78179a.ordinal()]) {
                        case 1:
                            str = "category_dot";
                            if (str != null && (qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar2, str)) != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var2 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8160);
                            i0Var = i0Var2;
                            break;
                        case 2:
                            str = "type_dot";
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var3 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var3, 25008, 0, 8160);
                            i0Var = i0Var3;
                            break;
                        case 3:
                            str = "location_dot";
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var4 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var4, 25008, 0, 8160);
                            i0Var = i0Var4;
                            break;
                        case 4:
                            str = "distance_dot";
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var5 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var5, 25008, 0, 8160);
                            i0Var = i0Var5;
                            break;
                        case 5:
                            str = "price_dot";
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var6 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var6, 25008, 0, 8160);
                            i0Var = i0Var6;
                            break;
                        case 6:
                            str = "ratings_dot";
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var7 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var7, 25008, 0, 8160);
                            i0Var = i0Var7;
                            break;
                        case 7:
                            str = "sla_dot";
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var8 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var8, 25008, 0, 8160);
                            i0Var = i0Var8;
                            break;
                        case 8:
                            if (str != null) {
                                qVar2 = qVarJ;
                            }
                            i0 i0Var9 = i0Var;
                            f2 = f4;
                            z = z3;
                            com.facebook.internal.x.g(strA, textStyleV2, textColor, qVarM.then(qVar2), 1, null, 0, false, null, false, null, null, null, i0Var9, 25008, 0, 8160);
                            i0Var = i0Var9;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return;
                    }
                } else {
                    f2 = f3;
                    z = z3;
                    i0Var.j0(-877545680);
                }
                i0Var.s(z);
                z3 = z;
                i5 = i6;
                f3 = f2;
                i3 = 2;
                z2 = true;
                list2 = list;
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.k(list, qVar, i2, 2);
        }
    }

    public static final void k0(TextView textView, boolean z) {
        textView.getClass();
        if (z) {
            textView.setPaintFlags(textView.getPaintFlags() | 16);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
        }
    }

    public static final void l(in.swiggy.android.widget.searchsuggestion.itemnew.compose.l lVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1128585897);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        n nVar = n.b;
        int i4 = i3 | (i0Var.g(nVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(androidx.compose.ui.platform.i1.n);
            boolean zG = i0Var.g(lVar.f78217c);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.searchsuggestion.itemnew.compose.a.search_suggestion_item_new_view_similar_restaurants);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.searchsuggestion.itemnew.compose.a.search_suggestion_item_new_action_select);
            boolean zG2 = ((i4 & 14) == 4) | i0Var.g(strA);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.j jVar = lVar.f78218d;
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.f fVar = lVar.f78224j;
                listBuilderB.add(jVar.f78214a);
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.c cVar = lVar.f78221g;
                if (cVar != null) {
                    String str = cVar.f78176a;
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        listBuilderB.add(str);
                    }
                }
                Iterator it = lVar.f78222h.iterator();
                while (it.hasNext()) {
                    listBuilderB.add(((in.swiggy.android.widget.searchsuggestion.itemnew.compose.d) it.next()).b);
                }
                if (lVar.f78223i) {
                    listBuilderB.add(strA);
                }
                if (fVar != null) {
                    String str2 = fVar.f78187a;
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        listBuilderB.add(str2);
                    }
                }
                if (fVar != null) {
                    String str3 = fVar.b;
                    String str4 = StringsKt.T(str3) ? null : str3;
                    if (str4 != null) {
                        listBuilderB.add(str4);
                    }
                }
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = listBuilderA.listIterator(0);
                while (true) {
                    kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    Object next = dVar.next();
                    if (!StringsKt.T((String) next)) {
                        arrayList.add(next);
                    }
                }
                objU2 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
                i0Var.t0(objU2);
            }
            String str5 = (String) objU2;
            q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            q qVarL = k.l(qVarE, 16.0f, 8.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarL);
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
            androidx.compose.runtime.j.a(androidx.compose.ui.platform.i1.n.a(LayoutDirection.Ltr), androidx.compose.runtime.internal.g.d(151642915, new com.swiggy.android.dw.renderer.compose.view.j(lVar, lVar2, function0, str5, strA2, layoutDirection, strA, 11), i0Var), i0Var, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.searchsuggestion.itemnew.compose.n(lVar, function0, i2);
        }
    }

    public static final void l0(View view, boolean z) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        int dimensionPixelSize = z ? view.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_6dp) : 0;
        int i2 = z ? -2 : -1;
        if (marginLayoutParams.height == i2 && marginLayoutParams.topMargin == dimensionPixelSize) {
            return;
        }
        marginLayoutParams.height = i2;
        marginLayoutParams.topMargin = dimensionPixelSize;
        marginLayoutParams.bottomMargin = dimensionPixelSize;
        view.setLayoutParams(marginLayoutParams);
    }

    public static final void m(in.swiggy.android.widget.searchsuggestion.itemnew.compose.l lVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1625132538);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(1214655409, new in.swiggy.android.widget.searchsuggestion.itemnew.compose.n(lVar, function0), i0Var), i0Var, 54, 0);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(lVar, function0, qVar2, i2, 20);
        }
    }

    public static final void m0(ConstraintLayout constraintLayout, boolean z) {
        constraintLayout.getClass();
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        e1 e1Var = layoutParams instanceof e1 ? (e1) layoutParams : null;
        if (e1Var != null) {
            ((ViewGroup.MarginLayoutParams) e1Var).height = z ? -2 : 0;
            constraintLayout.setLayoutParams(e1Var);
        }
    }

    public static final void n(in.swiggy.android.widget.searchsuggestion.itemnew.compose.e eVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1693483052);
        int i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            f(eVar.f78186a, eVar.b, androidx.compose.ui.layout.o.b, androidx.compose.foundation.layout.n2.g(n.b, 34.0f), "leading_image", i0Var, 200064, 16);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(eVar, i2, 24);
        }
    }

    public static final boolean n0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase, "select DISTINCT tbl_name from sqlite_master where tbl_name = 'INAPPS'", null);
            return cursorRawQuery != null && cursorRawQuery.getCount() > 0;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    public static final void o(in.swiggy.android.widget.searchsuggestion.itemnew.compose.f fVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        n nVar;
        boolean z;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1219670696);
        int i3 = (i0Var.g(fVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = fVar.f78189d;
            String str2 = fVar.b;
            String str3 = fVar.f78187a;
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i4);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.g(qVar, 22.0f), "offer_container");
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.runtime.j.a(androidx.compose.ui.platform.i1.n.a(LayoutDirection.Ltr), androidx.compose.runtime.internal.g.d(-875833646, new in.swiggy.android.discovery.gifting.d(jN, 5, (byte) 0), i0Var), i0Var, 56);
            n nVar2 = n.b;
            q qVarO = k.o(androidx.compose.foundation.layout.n2.g(nVar2, 22.0f), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            p.a(com.google.android.play.core.appupdate.b.A0(fVar.f78188c, i0Var, 0), null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.o(nVar2, 12.0f), "offer_icon"), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            if (str3.length() > 0) {
                x0.t(i0Var, -2025271111, nVar2, 3.0f, i0Var);
                str = str2;
                nVar = nVar2;
                z = false;
                com.facebook.internal.x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar2, "offer_text"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
            } else {
                nVar = nVar2;
                z = false;
                str = str2;
                i0Var.j0(-2050905228);
            }
            i0Var.s(z);
            if (str.length() > 0) {
                x0.t(i0Var, -2024745940, nVar, 3.0f, i0Var);
                i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_SWIGGY_ONE, in.swiggy.android.widget.compose.kit.e.j(nVar, "one_exclusive_text"), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
                i0Var = i0Var2;
            } else {
                i0Var.j0(-2050905228);
            }
            i0Var.s(z);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(fVar, qVar, i2, 15);
        }
    }

    public static void o0(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final void p(in.swiggy.android.widget.searchsuggestion.itemnew.compose.h hVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.foundation.shape.f fVarB;
        i0 i0Var = (i0) mVar;
        i0Var.l0(42272204);
        int i3 = (i0Var.g(hVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            SearchSuggestionItemNewImageShape searchSuggestionItemNewImageShape = hVar.f78209c;
            String str = hVar.f78208a;
            int i4 = in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78232e[searchSuggestionItemNewImageShape.ordinal()];
            if (i4 == 1) {
                fVarB = androidx.compose.foundation.shape.g.f4514a;
            } else {
                if (i4 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                fVarB = androidx.compose.foundation.shape.g.b(14.0f);
            }
            q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.o(n.b, 65.0f), CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarK = k.k(p.f(p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 0.7f, in.swiggy.android.dls.compose.theme.a.r0, fVarB), 0.5f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarK);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (StringsKt.T(str)) {
                i0Var.j0(1351406544);
            } else {
                i0Var.j0(1378925089);
                f(str, hVar.b, androidx.compose.ui.layout.o.f7679a, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.f3607c, fVarB), null, i0Var, 384, 48);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(hVar, i2, 23);
        }
    }

    public static int p0(Context context, TextColor textColor) {
        Object next;
        context.getClass();
        if (textColor == null) {
            return 0;
        }
        Iterator<E> it = TextColor.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((TextColor) next).name(), textColor.name()));
        TextColor textColor2 = (TextColor) next;
        if (textColor2 == null) {
            return 0;
        }
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        return context.getColor(kotlin.jvm.internal.m.O(theme, textColor2.getColorAttr()));
    }

    public static final void q(in.swiggy.android.widget.searchsuggestion.itemnew.compose.i iVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(73250916);
        int i3 = (i0Var.g(iVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        int i4 = 18;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            RatingAssetBracket ratingAssetBracketQ0 = q0(iVar.f78211a);
            int i5 = in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78230c[iVar.b.ordinal()];
            if (i5 == 1) {
                i0Var.j0(1674662973);
                q qVarD = p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.o(qVar, 12.0f), androidx.compose.foundation.shape.g.f4514a), in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracketQ0, i0Var), androidx.compose.ui.graphics.i0.b);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD2 = j.d(i0Var, qVarD);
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
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.instamart_widgets.di.b.H(ratingAssetBracketQ0), i0Var, 0), null, k.n(androidx.compose.foundation.layout.n2.f3607c, 3.0f, 2.0f, 3.0f, 3.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(true);
                i0Var.s(false);
            } else if (i5 != 2) {
                i0Var.j0(1674713963);
                i(iVar, qVar, i0Var, i3 & 126);
                i0Var.s(false);
            } else {
                i0Var.j0(1674698591);
                p.a(com.google.android.play.core.appupdate.b.A0(r0(ratingAssetBracketQ0, true), i0Var, 0), null, k.o(androidx.compose.foundation.layout.n2.o(qVar, 12.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(iVar, qVar, i2, i4);
        }
    }

    public static final RatingAssetBracket q0(SearchSuggestionItemNewRatingAsset searchSuggestionItemNewRatingAsset) {
        switch (in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78230c[searchSuggestionItemNewRatingAsset.ordinal()]) {
            case 1:
                return RatingAssetBracket.EXPERIMENT_OFF;
            case 2:
                return RatingAssetBracket.NEW;
            case 3:
                return RatingAssetBracket.GREY;
            case 4:
                return RatingAssetBracket.ORANGE;
            case 5:
                return RatingAssetBracket.GREEN;
            case 6:
                return RatingAssetBracket.GREEN_2;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final void r(int i2, androidx.compose.runtime.m mVar, q qVar, String str) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-723840245);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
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
            int i4 = i3;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            n nVar = n.b;
            com.facebook.internal.x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar, "similar_rest"), 1, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8096);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, 4.0f));
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_arrow, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            p.a(cVarA0, null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.p(nVar, 4.0f, 6.0f), "chevron"), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.f(), 5), i0Var, 56, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.b(str, qVar, i2, 2);
        }
    }

    public static final int r0(RatingAssetBracket ratingAssetBracket, boolean z) {
        if (!z) {
            return in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_white;
        }
        switch (in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78231d[ratingAssetBracket.ordinal()]) {
            case 1:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_grey;
            case 2:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_orange;
            case 3:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_green;
            case 4:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_green_2;
            case 5:
            case 6:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_green;
            default:
                androidx.work.impl.model.p.j();
                return 0;
        }
    }

    public static final void s(in.swiggy.android.widget.searchsuggestion.itemnew.compose.l lVar, String str, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(862336471);
        int i3 = i2 | (i0Var.g(lVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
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
            in.swiggy.android.widget.searchsuggestion.itemnew.compose.j jVar = lVar.f78218d;
            List list = lVar.f78222h;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n nVar = n.b;
            t(jVar, k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), i0Var, 0);
            in.swiggy.android.widget.searchsuggestion.itemnew.compose.c cVar = lVar.f78221g;
            if (cVar == null) {
                i0Var.j0(1452391776);
            } else {
                i0Var.j0(1452391777);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                h(cVar, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14)), i0Var, 0);
            }
            i0Var.s(false);
            if (list.isEmpty()) {
                i0Var.j0(1443955189);
            } else {
                i0Var.j0(1452703389);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                k(list, k.o(nVar, 16.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), i0Var, 0);
            }
            i0Var.s(false);
            if (lVar.f78223i) {
                i0Var.j0(1452993301);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                r((i3 >> 3) & 14, i0Var, k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), str);
            } else {
                i0Var.j0(1443955189);
            }
            i0Var.s(false);
            in.swiggy.android.widget.searchsuggestion.itemnew.compose.f fVar = lVar.f78224j;
            if (fVar == null) {
                i0Var.j0(1453207634);
            } else {
                i0Var.j0(1453207635);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                o(fVar, k.o(nVar, 14.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(lVar, str, qVar, i2, 21);
        }
    }

    public static final void s0(View view, float f2) {
        view.getClass();
        view.setTranslationY((view.getHeight() * f2) / 100.0f);
    }

    public static final void t(in.swiggy.android.widget.searchsuggestion.itemnew.compose.j jVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(975453912);
        int i3 = i2 | (i0Var.g(jVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.f78229a[jVar.b.ordinal()];
            if (i4 == 1) {
                i0Var.j0(-840223);
                com.facebook.internal.x.g(jVar.f78214a, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(qVar, EntityTileTextContainer.TITLE), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                if (i4 != 2) {
                    throw w.y(1108349150, i0Var, false);
                }
                i0Var.j0(-426714);
                List<in.swiggy.android.widget.searchsuggestion.itemnew.compose.k> list = jVar.f78215c;
                float fS0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).s0();
                b1 b1VarF = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_REGULAR, i0Var);
                b1 b1VarF2 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_BOLD, i0Var);
                s0 s0Var = b1VarF.f8379a;
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long jF = wVar.f();
                s0 s0Var2 = b1VarF.f8379a;
                long j2 = s0Var2.b;
                com.google.android.gms.dynamite.f.M(j2);
                long jB = com.google.android.gms.internal.ads.a.b(fS0, j2, j2 & 1095216660480L);
                long j3 = s0Var2.f8639h;
                com.google.android.gms.dynamite.f.M(j3);
                s0 s0VarA = s0.a(s0Var, jF, jB, null, null, com.google.android.gms.internal.ads.a.b(fS0, j3, j3 & 1095216660480L), null, 65404);
                s0 s0Var3 = b1VarF2.f8379a;
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long j4 = wVar2.j();
                s0 s0Var4 = b1VarF2.f8379a;
                long j5 = s0Var4.b;
                com.google.android.gms.dynamite.f.M(j5);
                long jB2 = com.google.android.gms.internal.ads.a.b(fS0, j5, j5 & 1095216660480L);
                long j6 = s0Var4.f8639h;
                com.google.android.gms.dynamite.f.M(j6);
                s0 s0VarA2 = s0.a(s0Var3, j4, jB2, null, null, com.google.android.gms.internal.ads.a.b(fS0, j6, j6 & 1095216660480L), null, 65404);
                d dVar = new d();
                for (in.swiggy.android.widget.searchsuggestion.itemnew.compose.k kVar : list) {
                    int i5 = dVar.i(kVar.b ? s0VarA2 : s0VarA);
                    try {
                        dVar.c(kVar.f78216a);
                        dVar.f(i5);
                    } catch (Throwable th) {
                        dVar.f(i5);
                        throw th;
                    }
                }
                com.facebook.internal.x.d(in.swiggy.android.widget.compose.kit.e.j(qVar, EntityTileTextContainer.TITLE), dVar.j(), TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, 1, null, 2, false, null, null, false, i0Var, 1600896, 1952);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(jVar, qVar, i2, 14);
        }
    }

    public static void t0(ExtendedDigest extendedDigest, int i2) {
        extendedDigest.update((byte) (i2 >>> 24));
        extendedDigest.update((byte) (i2 >>> 16));
        extendedDigest.update((byte) (i2 >>> 8));
        extendedDigest.update((byte) i2);
    }

    public static final void u(SearchSuggestionItemNewTrailingIcon searchSuggestionItemNewTrailingIcon, TextColor textColor, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(740904571);
        int i3 = (i0Var.e(searchSuggestionItemNewTrailingIcon.ordinal()) ? 32 : 16) | i2 | (i0Var.e(textColor.ordinal()) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = in.swiggy.android.widget.searchsuggestion.itemnew.compose.o.b[searchSuggestionItemNewTrailingIcon.ordinal()];
            if (i4 != 1) {
                n nVar = n.b;
                if (i4 == 2) {
                    x0.t(i0Var, 451404484, nVar, 3.0f, i0Var);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_arrow, i0Var, 0), null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, androidx.compose.foundation.layout.n2.p(nVar, 4.0f, 6.0f).then(new v2(androidx.compose.ui.b.f6888k))), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 56, 56);
                    i0Var.s(false);
                } else {
                    if (i4 != 3 && i4 != 4) {
                        throw w.y(-955273260, i0Var, false);
                    }
                    x0.t(i0Var, 452046525, nVar, 2.0f, i0Var);
                    p.a(com.google.android.play.core.appupdate.b.A0(Icon.ONE_BLCK_EXPRESS_12_DP.getResId(), i0Var, 0), null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1, androidx.compose.foundation.layout.n2.o(nVar, 12.0f)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
                    i0Var.s(false);
                }
            } else {
                i0Var.j0(-955272321);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(searchSuggestionItemNewTrailingIcon, textColor, i2, 17);
        }
    }

    public static final void u0(OrderTrackingStatusCardView orderTrackingStatusCardView) {
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.g(orderTrackingStatusCardView);
        if (orderTrackingStatusCardView.isMinimized) {
            qVar.i(orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.getId(), 7, orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().x.getId(), 6, 0);
        } else {
            qVar.i(orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().M.getId(), 7, orderTrackingStatusCardView.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().H.getId(), 6, 0);
        }
        qVar.b(orderTrackingStatusCardView);
        orderTrackingStatusCardView.u();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x0123  */
    /* JADX WARN: Code duplicated, block: B:81:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0141  */
    /* JADX WARN: Code duplicated, block: B:83:0x014d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0183  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void v(final List list, final int i2, final Function1 function1, q qVar, final boolean z, boolean z2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        final Function1 function2;
        q qVar2;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        int i8;
        final boolean z5;
        y1 y1VarW;
        Function2 function3;
        i0 i0Var;
        final q qVar3;
        final boolean z6;
        boolean z7;
        long jD1;
        long jC;
        int i9;
        list.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-29885790);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.i(list) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            function2 = function1;
            i5 |= i0Var2.i(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        int i10 = i4 & 8;
        if (i10 == 0) {
            if ((i3 & 3072) == 0) {
                qVar2 = qVar;
                i5 |= i0Var2.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i3 & 24576) == 0) {
                if (i0Var2.h(z)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (i0Var2.h(z3)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i7;
                }
                if ((74899 & i5) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i0Var2.Z(i5 & 1, z4)) {
                    if (i10 != 0) {
                        qVar3 = n.b;
                        i0Var = i0Var2;
                    } else {
                        i0Var = i0Var2;
                        qVar3 = qVar2;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (list.isEmpty()) {
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            return;
                        }
                        final int i11 = 0;
                        function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i11) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        i8 = i2;
                        q qVar4 = qVar3;
                        z7 = z6;
                        final int iD = kotlin.ranges.r.d(i8, 0, list.size() - 1);
                        final androidx.compose.foundation.shape.f fVarA = androidx.compose.foundation.shape.g.a(100);
                        if (z7) {
                            i0Var.j0(-1268921147);
                            i0Var.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var.s(false);
                            jD1 = wVar.d1();
                            i0Var.s(false);
                        } else {
                            i0Var.j0(-1268857659);
                            i0Var.s(false);
                            jD1 = androidx.compose.ui.graphics.a0.b;
                        }
                        final long j2 = jD1;
                        q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.g(qVar4, 38.0f), 1.0f), fVarA);
                        if (z7) {
                            i0Var.j0(1344550868);
                            i0Var.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var.s(false);
                            jC = wVar2.l1();
                            i0Var.s(false);
                        } else if (z) {
                            i0Var.j0(1344553127);
                            i0Var.s(false);
                            jC = androidx.compose.ui.graphics.a0.f7009e;
                        } else {
                            i0Var.j0(1344553491);
                            i0Var.s(false);
                            jC = androidx.compose.ui.graphics.i0.c(4293980405L);
                        }
                        i0Var2 = i0Var;
                        androidx.compose.foundation.layout.z2.a(p.d(qVarA, jC, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(1329253004, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.g0
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                final int i12 = 0;
                                final int i13 = 1;
                                i0 i0Var3 = (i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    final List list2 = list;
                                    int iB = androidx.compose.ui.unit.g.b((74.0f * list2.size()) + 8.0f + ((list2.size() - 1) * 8.0f), yVar.d());
                                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                    final int i14 = iD;
                                    final long j3 = j2;
                                    final androidx.compose.foundation.shape.f fVar = fVarA;
                                    final Function1 function4 = function1;
                                    if (iB > 0) {
                                        i0Var3.j0(178088781);
                                        final int i15 = 0;
                                        t4.a(i14, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1427137295, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                            @Override // kotlin.jvm.functions.c
                                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                                switch (i12) {
                                                    case 0:
                                                        List list3 = (List) obj4;
                                                        int iIntValue2 = ((Integer) obj6).intValue();
                                                        list3.getClass();
                                                        in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i14, list3, j3, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                        break;
                                                    default:
                                                        List list4 = (List) obj4;
                                                        int iIntValue3 = ((Integer) obj6).intValue();
                                                        list4.getClass();
                                                        in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i14, list4, j3, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, i0Var3), g.f37673a, androidx.compose.runtime.internal.g.d(-1265292559, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj4, Object obj5) {
                                                int i16 = i15;
                                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                                Function1 function5 = function4;
                                                int i17 = i14;
                                                List list3 = list2;
                                                boolean z8 = true;
                                                switch (i16) {
                                                    case 0:
                                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                        int iIntValue2 = ((Integer) obj5).intValue();
                                                        i0 i0Var4 = (i0) mVar3;
                                                        if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            int i18 = 0;
                                                            for (Object obj6 : list3) {
                                                                int i19 = i18 + 1;
                                                                if (i18 < 0) {
                                                                    kotlin.collections.a0.p();
                                                                    throw null;
                                                                }
                                                                a0 a0Var = (a0) obj6;
                                                                in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                                androidx.compose.foundation.shape.f fVar2 = fVar;
                                                                if (bVar != null) {
                                                                    i0Var4.j0(-1513818086);
                                                                    boolean z9 = i17 == i18 ? z8 : false;
                                                                    String str = a0Var.f37637a;
                                                                    boolean zG = i0Var4.g(function5) | i0Var4.e(i18);
                                                                    Object objU = i0Var4.U();
                                                                    if (zG || objU == w0Var) {
                                                                        objU = new in.swiggy.android.atlas.polygon.c(i18, 2, function5);
                                                                        i0Var4.t0(objU);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i18, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                                    i0Var4.s(false);
                                                                } else {
                                                                    i0Var4.j0(-1513311546);
                                                                    boolean z10 = i17 == i18;
                                                                    String str2 = a0Var.f37637a;
                                                                    boolean zG2 = i0Var4.g(function5) | i0Var4.e(i18);
                                                                    Object objU2 = i0Var4.U();
                                                                    if (zG2 || objU2 == w0Var) {
                                                                        objU2 = new in.swiggy.android.atlas.polygon.c(i18, 3, function5);
                                                                        i0Var4.t0(objU2);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i18, z10, str2, (Function1) objU2, i0Var4, 0);
                                                                    i0Var4.s(false);
                                                                }
                                                                i18 = i19;
                                                                z8 = true;
                                                            }
                                                        } else {
                                                            i0Var4.c0();
                                                        }
                                                        return Unit.f87273a;
                                                    default:
                                                        androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                        int iIntValue3 = ((Integer) obj5).intValue();
                                                        i0 i0Var5 = (i0) mVar4;
                                                        if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                            int i20 = 0;
                                                            for (Object obj7 : list3) {
                                                                int i21 = i20 + 1;
                                                                if (i20 < 0) {
                                                                    kotlin.collections.a0.p();
                                                                    throw null;
                                                                }
                                                                a0 a0Var2 = (a0) obj7;
                                                                in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                                androidx.compose.foundation.shape.f fVar3 = fVar;
                                                                if (bVar2 != null) {
                                                                    i0Var5.j0(1303953115);
                                                                    boolean z11 = i17 == i20;
                                                                    String str3 = a0Var2.f37637a;
                                                                    boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                    Object objU3 = i0Var5.U();
                                                                    if (zG3 || objU3 == w0Var) {
                                                                        objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                        i0Var5.t0(objU3);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                                    i0Var5.s(false);
                                                                } else {
                                                                    i0Var5.j0(1304459655);
                                                                    boolean z12 = i17 == i20;
                                                                    String str4 = a0Var2.f37637a;
                                                                    boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                    Object objU4 = i0Var5.U();
                                                                    if (zG4 || objU4 == w0Var) {
                                                                        objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                        i0Var5.t0(objU4);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                                    i0Var5.s(false);
                                                                }
                                                                i20 = i21;
                                                            }
                                                        } else {
                                                            i0Var5.c0();
                                                        }
                                                        return Unit.f87273a;
                                                }
                                            }
                                        }, i0Var3), i0Var3, 14377392);
                                        i0Var3.s(false);
                                    } else {
                                        i0Var3.j0(179682491);
                                        final int i16 = 1;
                                        t4.b(i14, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, androidx.compose.runtime.internal.g.d(839724752, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                            @Override // kotlin.jvm.functions.c
                                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                                switch (i13) {
                                                    case 0:
                                                        List list3 = (List) obj4;
                                                        int iIntValue2 = ((Integer) obj6).intValue();
                                                        list3.getClass();
                                                        in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i14, list3, j3, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                        break;
                                                    default:
                                                        List list4 = (List) obj4;
                                                        int iIntValue3 = ((Integer) obj6).intValue();
                                                        list4.getClass();
                                                        in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i14, list4, j3, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, i0Var3), g.b, androidx.compose.runtime.internal.g.d(-854082352, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj4, Object obj5) {
                                                int i17 = i16;
                                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                                Function1 function5 = function4;
                                                int i18 = i14;
                                                List list3 = list2;
                                                boolean z8 = true;
                                                switch (i17) {
                                                    case 0:
                                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                        int iIntValue2 = ((Integer) obj5).intValue();
                                                        i0 i0Var4 = (i0) mVar3;
                                                        if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            int i19 = 0;
                                                            for (Object obj6 : list3) {
                                                                int i110 = i19 + 1;
                                                                if (i19 < 0) {
                                                                    kotlin.collections.a0.p();
                                                                    throw null;
                                                                }
                                                                a0 a0Var = (a0) obj6;
                                                                in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                                androidx.compose.foundation.shape.f fVar2 = fVar;
                                                                if (bVar != null) {
                                                                    i0Var4.j0(-1513818086);
                                                                    boolean z9 = i18 == i19 ? z8 : false;
                                                                    String str = a0Var.f37637a;
                                                                    boolean zG = i0Var4.g(function5) | i0Var4.e(i19);
                                                                    Object objU = i0Var4.U();
                                                                    if (zG || objU == w0Var) {
                                                                        objU = new in.swiggy.android.atlas.polygon.c(i19, 2, function5);
                                                                        i0Var4.t0(objU);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i19, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                                    i0Var4.s(false);
                                                                } else {
                                                                    i0Var4.j0(-1513311546);
                                                                    boolean z10 = i18 == i19;
                                                                    String str2 = a0Var.f37637a;
                                                                    boolean zG2 = i0Var4.g(function5) | i0Var4.e(i19);
                                                                    Object objU2 = i0Var4.U();
                                                                    if (zG2 || objU2 == w0Var) {
                                                                        objU2 = new in.swiggy.android.atlas.polygon.c(i19, 3, function5);
                                                                        i0Var4.t0(objU2);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i19, z10, str2, (Function1) objU2, i0Var4, 0);
                                                                    i0Var4.s(false);
                                                                }
                                                                i19 = i110;
                                                                z8 = true;
                                                            }
                                                        } else {
                                                            i0Var4.c0();
                                                        }
                                                        return Unit.f87273a;
                                                    default:
                                                        androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                        int iIntValue3 = ((Integer) obj5).intValue();
                                                        i0 i0Var5 = (i0) mVar4;
                                                        if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                            int i20 = 0;
                                                            for (Object obj7 : list3) {
                                                                int i21 = i20 + 1;
                                                                if (i20 < 0) {
                                                                    kotlin.collections.a0.p();
                                                                    throw null;
                                                                }
                                                                a0 a0Var2 = (a0) obj7;
                                                                in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                                androidx.compose.foundation.shape.f fVar3 = fVar;
                                                                if (bVar2 != null) {
                                                                    i0Var5.j0(1303953115);
                                                                    boolean z11 = i18 == i20;
                                                                    String str3 = a0Var2.f37637a;
                                                                    boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                    Object objU3 = i0Var5.U();
                                                                    if (zG3 || objU3 == w0Var) {
                                                                        objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                        i0Var5.t0(objU3);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                                    i0Var5.s(false);
                                                                } else {
                                                                    i0Var5.j0(1304459655);
                                                                    boolean z12 = i18 == i20;
                                                                    String str4 = a0Var2.f37637a;
                                                                    boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                    Object objU4 = i0Var5.U();
                                                                    if (zG4 || objU4 == w0Var) {
                                                                        objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                        i0Var5.t0(objU4);
                                                                    }
                                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                                    i0Var5.s(false);
                                                                }
                                                                i20 = i21;
                                                            }
                                                        } else {
                                                            i0Var5.c0();
                                                        }
                                                        return Unit.f87273a;
                                                }
                                            }
                                        }, i0Var3), i0Var3, 1794480);
                                        i0Var3.s(false);
                                    }
                                } else {
                                    i0Var3.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var2, 3072, 6);
                        qVar2 = qVar4;
                        z5 = z7;
                    }
                    y1VarW.f6839d = function3;
                }
                i8 = i2;
                i0Var2.c0();
                z5 = z3;
                y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    final int i12 = 1;
                    final q qVar5 = qVar2;
                    final int i13 = i8;
                    function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i12) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i13, function1, qVar5, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i13, function1, qVar5, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function3;
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((74899 & i5) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i0Var2.Z(i5 & 1, z4)) {
                if (i10 != 0) {
                    qVar3 = n.b;
                    i0Var = i0Var2;
                } else {
                    i0Var = i0Var2;
                    qVar3 = qVar2;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (list.isEmpty()) {
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    }
                    final int i14 = 0;
                    function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i14) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    i8 = i2;
                    q qVar6 = qVar3;
                    z7 = z6;
                    final int iD2 = kotlin.ranges.r.d(i8, 0, list.size() - 1);
                    final androidx.compose.foundation.shape.f fVarA2 = androidx.compose.foundation.shape.g.a(100);
                    if (z7) {
                        i0Var.j0(-1268921147);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jD1 = wVar3.d1();
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1268857659);
                        i0Var.s(false);
                        jD1 = androidx.compose.ui.graphics.a0.b;
                    }
                    final long j3 = jD1;
                    q qVarA2 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.g(qVar6, 38.0f), 1.0f), fVarA2);
                    if (z7) {
                        i0Var.j0(1344550868);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jC = wVar4.l1();
                        i0Var.s(false);
                    } else if (z) {
                        i0Var.j0(1344553127);
                        i0Var.s(false);
                        jC = androidx.compose.ui.graphics.a0.f7009e;
                    } else {
                        i0Var.j0(1344553491);
                        i0Var.s(false);
                        jC = androidx.compose.ui.graphics.i0.c(4293980405L);
                    }
                    i0Var2 = i0Var;
                    androidx.compose.foundation.layout.z2.a(p.d(qVarA2, jC, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(1329253004, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.g0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            final int i15 = 0;
                            final int i16 = 1;
                            i0 i0Var3 = (i0) mVar2;
                            if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                final List list2 = list;
                                int iB = androidx.compose.ui.unit.g.b((74.0f * list2.size()) + 8.0f + ((list2.size() - 1) * 8.0f), yVar.d());
                                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                final int i17 = iD2;
                                final long j4 = j3;
                                final androidx.compose.foundation.shape.f fVar = fVarA2;
                                final Function1 function4 = function1;
                                if (iB > 0) {
                                    i0Var3.j0(178088781);
                                    final int i18 = 0;
                                    t4.a(i17, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1427137295, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                        @Override // kotlin.jvm.functions.c
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            switch (i15) {
                                                case 0:
                                                    List list3 = (List) obj4;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    list3.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i17, list3, j4, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                    break;
                                                default:
                                                    List list4 = (List) obj4;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    list4.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i17, list4, j4, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var3), g.f37673a, androidx.compose.runtime.internal.g.d(-1265292559, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj4, Object obj5) {
                                            int i19 = i18;
                                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                                            Function1 function5 = function4;
                                            int i110 = i17;
                                            List list3 = list2;
                                            boolean z8 = true;
                                            switch (i19) {
                                                case 0:
                                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue2 = ((Integer) obj5).intValue();
                                                    i0 i0Var4 = (i0) mVar3;
                                                    if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        int i111 = 0;
                                                        for (Object obj6 : list3) {
                                                            int i112 = i111 + 1;
                                                            if (i111 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var = (a0) obj6;
                                                            in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                            androidx.compose.foundation.shape.f fVar2 = fVar;
                                                            if (bVar != null) {
                                                                i0Var4.j0(-1513818086);
                                                                boolean z9 = i110 == i111 ? z8 : false;
                                                                String str = a0Var.f37637a;
                                                                boolean zG = i0Var4.g(function5) | i0Var4.e(i111);
                                                                Object objU = i0Var4.U();
                                                                if (zG || objU == w0Var) {
                                                                    objU = new in.swiggy.android.atlas.polygon.c(i111, 2, function5);
                                                                    i0Var4.t0(objU);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i111, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            } else {
                                                                i0Var4.j0(-1513311546);
                                                                boolean z10 = i110 == i111;
                                                                String str2 = a0Var.f37637a;
                                                                boolean zG2 = i0Var4.g(function5) | i0Var4.e(i111);
                                                                Object objU2 = i0Var4.U();
                                                                if (zG2 || objU2 == w0Var) {
                                                                    objU2 = new in.swiggy.android.atlas.polygon.c(i111, 3, function5);
                                                                    i0Var4.t0(objU2);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i111, z10, str2, (Function1) objU2, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            }
                                                            i111 = i112;
                                                            z8 = true;
                                                        }
                                                    } else {
                                                        i0Var4.c0();
                                                    }
                                                    return Unit.f87273a;
                                                default:
                                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue3 = ((Integer) obj5).intValue();
                                                    i0 i0Var5 = (i0) mVar4;
                                                    if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        int i20 = 0;
                                                        for (Object obj7 : list3) {
                                                            int i21 = i20 + 1;
                                                            if (i20 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var2 = (a0) obj7;
                                                            in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                            androidx.compose.foundation.shape.f fVar3 = fVar;
                                                            if (bVar2 != null) {
                                                                i0Var5.j0(1303953115);
                                                                boolean z11 = i110 == i20;
                                                                String str3 = a0Var2.f37637a;
                                                                boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU3 = i0Var5.U();
                                                                if (zG3 || objU3 == w0Var) {
                                                                    objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                    i0Var5.t0(objU3);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            } else {
                                                                i0Var5.j0(1304459655);
                                                                boolean z12 = i110 == i20;
                                                                String str4 = a0Var2.f37637a;
                                                                boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU4 = i0Var5.U();
                                                                if (zG4 || objU4 == w0Var) {
                                                                    objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                    i0Var5.t0(objU4);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            }
                                                            i20 = i21;
                                                        }
                                                    } else {
                                                        i0Var5.c0();
                                                    }
                                                    return Unit.f87273a;
                                            }
                                        }
                                    }, i0Var3), i0Var3, 14377392);
                                    i0Var3.s(false);
                                } else {
                                    i0Var3.j0(179682491);
                                    final int i19 = 1;
                                    t4.b(i17, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, androidx.compose.runtime.internal.g.d(839724752, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                        @Override // kotlin.jvm.functions.c
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            switch (i16) {
                                                case 0:
                                                    List list3 = (List) obj4;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    list3.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i17, list3, j4, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                    break;
                                                default:
                                                    List list4 = (List) obj4;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    list4.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i17, list4, j4, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var3), g.b, androidx.compose.runtime.internal.g.d(-854082352, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj4, Object obj5) {
                                            int i110 = i19;
                                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                                            Function1 function5 = function4;
                                            int i111 = i17;
                                            List list3 = list2;
                                            boolean z8 = true;
                                            switch (i110) {
                                                case 0:
                                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue2 = ((Integer) obj5).intValue();
                                                    i0 i0Var4 = (i0) mVar3;
                                                    if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        int i112 = 0;
                                                        for (Object obj6 : list3) {
                                                            int i113 = i112 + 1;
                                                            if (i112 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var = (a0) obj6;
                                                            in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                            androidx.compose.foundation.shape.f fVar2 = fVar;
                                                            if (bVar != null) {
                                                                i0Var4.j0(-1513818086);
                                                                boolean z9 = i111 == i112 ? z8 : false;
                                                                String str = a0Var.f37637a;
                                                                boolean zG = i0Var4.g(function5) | i0Var4.e(i112);
                                                                Object objU = i0Var4.U();
                                                                if (zG || objU == w0Var) {
                                                                    objU = new in.swiggy.android.atlas.polygon.c(i112, 2, function5);
                                                                    i0Var4.t0(objU);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i112, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            } else {
                                                                i0Var4.j0(-1513311546);
                                                                boolean z10 = i111 == i112;
                                                                String str2 = a0Var.f37637a;
                                                                boolean zG2 = i0Var4.g(function5) | i0Var4.e(i112);
                                                                Object objU2 = i0Var4.U();
                                                                if (zG2 || objU2 == w0Var) {
                                                                    objU2 = new in.swiggy.android.atlas.polygon.c(i112, 3, function5);
                                                                    i0Var4.t0(objU2);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i112, z10, str2, (Function1) objU2, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            }
                                                            i112 = i113;
                                                            z8 = true;
                                                        }
                                                    } else {
                                                        i0Var4.c0();
                                                    }
                                                    return Unit.f87273a;
                                                default:
                                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue3 = ((Integer) obj5).intValue();
                                                    i0 i0Var5 = (i0) mVar4;
                                                    if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        int i20 = 0;
                                                        for (Object obj7 : list3) {
                                                            int i21 = i20 + 1;
                                                            if (i20 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var2 = (a0) obj7;
                                                            in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                            androidx.compose.foundation.shape.f fVar3 = fVar;
                                                            if (bVar2 != null) {
                                                                i0Var5.j0(1303953115);
                                                                boolean z11 = i111 == i20;
                                                                String str3 = a0Var2.f37637a;
                                                                boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU3 = i0Var5.U();
                                                                if (zG3 || objU3 == w0Var) {
                                                                    objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                    i0Var5.t0(objU3);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            } else {
                                                                i0Var5.j0(1304459655);
                                                                boolean z12 = i111 == i20;
                                                                String str4 = a0Var2.f37637a;
                                                                boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU4 = i0Var5.U();
                                                                if (zG4 || objU4 == w0Var) {
                                                                    objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                    i0Var5.t0(objU4);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            }
                                                            i20 = i21;
                                                        }
                                                    } else {
                                                        i0Var5.c0();
                                                    }
                                                    return Unit.f87273a;
                                            }
                                        }
                                    }, i0Var3), i0Var3, 1794480);
                                    i0Var3.s(false);
                                }
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var2, 3072, 6);
                    qVar2 = qVar6;
                    z5 = z7;
                }
                y1VarW.f6839d = function3;
            }
            i8 = i2;
            i0Var2.c0();
            z5 = z3;
            y1VarW = i0Var2.w();
            if (y1VarW != null) {
                final int i15 = 1;
                final q qVar7 = qVar2;
                final int i16 = i8;
                function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i15) {
                            case 0:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i16, function1, qVar7, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i16, function1, qVar7, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function3;
            }
        }
        i5 |= 3072;
        qVar2 = qVar;
        if ((i3 & 24576) == 0) {
            if (i0Var2.h(z)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i5 |= i9;
        }
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((196608 & i3) == 0) {
                z3 = z2;
                if (i0Var2.h(z3)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i7;
            }
            if ((74899 & i5) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i0Var2.Z(i5 & 1, z4)) {
                if (i10 != 0) {
                    qVar3 = n.b;
                    i0Var = i0Var2;
                } else {
                    i0Var = i0Var2;
                    qVar3 = qVar2;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (list.isEmpty()) {
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    }
                    final int i17 = 0;
                    function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i17) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    i8 = i2;
                    q qVar8 = qVar3;
                    z7 = z6;
                    final int iD3 = kotlin.ranges.r.d(i8, 0, list.size() - 1);
                    final androidx.compose.foundation.shape.f fVarA3 = androidx.compose.foundation.shape.g.a(100);
                    if (z7) {
                        i0Var.j0(-1268921147);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jD1 = wVar5.d1();
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1268857659);
                        i0Var.s(false);
                        jD1 = androidx.compose.ui.graphics.a0.b;
                    }
                    final long j4 = jD1;
                    q qVarA3 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.g(qVar8, 38.0f), 1.0f), fVarA3);
                    if (z7) {
                        i0Var.j0(1344550868);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jC = wVar6.l1();
                        i0Var.s(false);
                    } else if (z) {
                        i0Var.j0(1344553127);
                        i0Var.s(false);
                        jC = androidx.compose.ui.graphics.a0.f7009e;
                    } else {
                        i0Var.j0(1344553491);
                        i0Var.s(false);
                        jC = androidx.compose.ui.graphics.i0.c(4293980405L);
                    }
                    i0Var2 = i0Var;
                    androidx.compose.foundation.layout.z2.a(p.d(qVarA3, jC, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(1329253004, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.g0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            final int i18 = 0;
                            final int i19 = 1;
                            i0 i0Var3 = (i0) mVar2;
                            if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                final List list2 = list;
                                int iB = androidx.compose.ui.unit.g.b((74.0f * list2.size()) + 8.0f + ((list2.size() - 1) * 8.0f), yVar.d());
                                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                final int i110 = iD3;
                                final long j5 = j4;
                                final androidx.compose.foundation.shape.f fVar = fVarA3;
                                final Function1 function4 = function1;
                                if (iB > 0) {
                                    i0Var3.j0(178088781);
                                    final int i111 = 0;
                                    t4.a(i110, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1427137295, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                        @Override // kotlin.jvm.functions.c
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            switch (i18) {
                                                case 0:
                                                    List list3 = (List) obj4;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    list3.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i110, list3, j5, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                    break;
                                                default:
                                                    List list4 = (List) obj4;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    list4.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i110, list4, j5, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var3), g.f37673a, androidx.compose.runtime.internal.g.d(-1265292559, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj4, Object obj5) {
                                            int i112 = i111;
                                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                                            Function1 function5 = function4;
                                            int i113 = i110;
                                            List list3 = list2;
                                            boolean z8 = true;
                                            switch (i112) {
                                                case 0:
                                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue2 = ((Integer) obj5).intValue();
                                                    i0 i0Var4 = (i0) mVar3;
                                                    if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        int i114 = 0;
                                                        for (Object obj6 : list3) {
                                                            int i115 = i114 + 1;
                                                            if (i114 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var = (a0) obj6;
                                                            in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                            androidx.compose.foundation.shape.f fVar2 = fVar;
                                                            if (bVar != null) {
                                                                i0Var4.j0(-1513818086);
                                                                boolean z9 = i113 == i114 ? z8 : false;
                                                                String str = a0Var.f37637a;
                                                                boolean zG = i0Var4.g(function5) | i0Var4.e(i114);
                                                                Object objU = i0Var4.U();
                                                                if (zG || objU == w0Var) {
                                                                    objU = new in.swiggy.android.atlas.polygon.c(i114, 2, function5);
                                                                    i0Var4.t0(objU);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i114, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            } else {
                                                                i0Var4.j0(-1513311546);
                                                                boolean z10 = i113 == i114;
                                                                String str2 = a0Var.f37637a;
                                                                boolean zG2 = i0Var4.g(function5) | i0Var4.e(i114);
                                                                Object objU2 = i0Var4.U();
                                                                if (zG2 || objU2 == w0Var) {
                                                                    objU2 = new in.swiggy.android.atlas.polygon.c(i114, 3, function5);
                                                                    i0Var4.t0(objU2);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i114, z10, str2, (Function1) objU2, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            }
                                                            i114 = i115;
                                                            z8 = true;
                                                        }
                                                    } else {
                                                        i0Var4.c0();
                                                    }
                                                    return Unit.f87273a;
                                                default:
                                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue3 = ((Integer) obj5).intValue();
                                                    i0 i0Var5 = (i0) mVar4;
                                                    if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        int i20 = 0;
                                                        for (Object obj7 : list3) {
                                                            int i21 = i20 + 1;
                                                            if (i20 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var2 = (a0) obj7;
                                                            in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                            androidx.compose.foundation.shape.f fVar3 = fVar;
                                                            if (bVar2 != null) {
                                                                i0Var5.j0(1303953115);
                                                                boolean z11 = i113 == i20;
                                                                String str3 = a0Var2.f37637a;
                                                                boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU3 = i0Var5.U();
                                                                if (zG3 || objU3 == w0Var) {
                                                                    objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                    i0Var5.t0(objU3);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            } else {
                                                                i0Var5.j0(1304459655);
                                                                boolean z12 = i113 == i20;
                                                                String str4 = a0Var2.f37637a;
                                                                boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU4 = i0Var5.U();
                                                                if (zG4 || objU4 == w0Var) {
                                                                    objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                    i0Var5.t0(objU4);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            }
                                                            i20 = i21;
                                                        }
                                                    } else {
                                                        i0Var5.c0();
                                                    }
                                                    return Unit.f87273a;
                                            }
                                        }
                                    }, i0Var3), i0Var3, 14377392);
                                    i0Var3.s(false);
                                } else {
                                    i0Var3.j0(179682491);
                                    final int i112 = 1;
                                    t4.b(i110, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, androidx.compose.runtime.internal.g.d(839724752, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                        @Override // kotlin.jvm.functions.c
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            switch (i19) {
                                                case 0:
                                                    List list3 = (List) obj4;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    list3.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i110, list3, j5, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                    break;
                                                default:
                                                    List list4 = (List) obj4;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    list4.getClass();
                                                    in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i110, list4, j5, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var3), g.b, androidx.compose.runtime.internal.g.d(-854082352, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj4, Object obj5) {
                                            int i113 = i112;
                                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                                            Function1 function5 = function4;
                                            int i114 = i110;
                                            List list3 = list2;
                                            boolean z8 = true;
                                            switch (i113) {
                                                case 0:
                                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue2 = ((Integer) obj5).intValue();
                                                    i0 i0Var4 = (i0) mVar3;
                                                    if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        int i115 = 0;
                                                        for (Object obj6 : list3) {
                                                            int i116 = i115 + 1;
                                                            if (i115 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var = (a0) obj6;
                                                            in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                            androidx.compose.foundation.shape.f fVar2 = fVar;
                                                            if (bVar != null) {
                                                                i0Var4.j0(-1513818086);
                                                                boolean z9 = i114 == i115 ? z8 : false;
                                                                String str = a0Var.f37637a;
                                                                boolean zG = i0Var4.g(function5) | i0Var4.e(i115);
                                                                Object objU = i0Var4.U();
                                                                if (zG || objU == w0Var) {
                                                                    objU = new in.swiggy.android.atlas.polygon.c(i115, 2, function5);
                                                                    i0Var4.t0(objU);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i115, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            } else {
                                                                i0Var4.j0(-1513311546);
                                                                boolean z10 = i114 == i115;
                                                                String str2 = a0Var.f37637a;
                                                                boolean zG2 = i0Var4.g(function5) | i0Var4.e(i115);
                                                                Object objU2 = i0Var4.U();
                                                                if (zG2 || objU2 == w0Var) {
                                                                    objU2 = new in.swiggy.android.atlas.polygon.c(i115, 3, function5);
                                                                    i0Var4.t0(objU2);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i115, z10, str2, (Function1) objU2, i0Var4, 0);
                                                                i0Var4.s(false);
                                                            }
                                                            i115 = i116;
                                                            z8 = true;
                                                        }
                                                    } else {
                                                        i0Var4.c0();
                                                    }
                                                    return Unit.f87273a;
                                                default:
                                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                    int iIntValue3 = ((Integer) obj5).intValue();
                                                    i0 i0Var5 = (i0) mVar4;
                                                    if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        int i20 = 0;
                                                        for (Object obj7 : list3) {
                                                            int i21 = i20 + 1;
                                                            if (i20 < 0) {
                                                                kotlin.collections.a0.p();
                                                                throw null;
                                                            }
                                                            a0 a0Var2 = (a0) obj7;
                                                            in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                            androidx.compose.foundation.shape.f fVar3 = fVar;
                                                            if (bVar2 != null) {
                                                                i0Var5.j0(1303953115);
                                                                boolean z11 = i114 == i20;
                                                                String str3 = a0Var2.f37637a;
                                                                boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU3 = i0Var5.U();
                                                                if (zG3 || objU3 == w0Var) {
                                                                    objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                    i0Var5.t0(objU3);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            } else {
                                                                i0Var5.j0(1304459655);
                                                                boolean z12 = i114 == i20;
                                                                String str4 = a0Var2.f37637a;
                                                                boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                                Object objU4 = i0Var5.U();
                                                                if (zG4 || objU4 == w0Var) {
                                                                    objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                    i0Var5.t0(objU4);
                                                                }
                                                                in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                                i0Var5.s(false);
                                                            }
                                                            i20 = i21;
                                                        }
                                                    } else {
                                                        i0Var5.c0();
                                                    }
                                                    return Unit.f87273a;
                                            }
                                        }
                                    }, i0Var3), i0Var3, 1794480);
                                    i0Var3.s(false);
                                }
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var2, 3072, 6);
                    qVar2 = qVar8;
                    z5 = z7;
                }
                y1VarW.f6839d = function3;
            }
            i8 = i2;
            i0Var2.c0();
            z5 = z3;
            y1VarW = i0Var2.w();
            if (y1VarW != null) {
                final int i18 = 1;
                final q qVar9 = qVar2;
                final int i19 = i8;
                function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i18) {
                            case 0:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i19, function1, qVar9, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i19, function1, qVar9, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function3;
            }
        }
        i5 |= 196608;
        z3 = z2;
        if ((74899 & i5) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (i0Var2.Z(i5 & 1, z4)) {
            if (i10 != 0) {
                qVar3 = n.b;
                i0Var = i0Var2;
            } else {
                i0Var = i0Var2;
                qVar3 = qVar2;
            }
            if (i6 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (list.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    return;
                }
                final int i110 = 0;
                function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i110) {
                            case 0:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i2, function2, qVar3, z, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i8 = i2;
                q qVar10 = qVar3;
                z7 = z6;
                final int iD4 = kotlin.ranges.r.d(i8, 0, list.size() - 1);
                final androidx.compose.foundation.shape.f fVarA4 = androidx.compose.foundation.shape.g.a(100);
                if (z7) {
                    i0Var.j0(-1268921147);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jD1 = wVar7.d1();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1268857659);
                    i0Var.s(false);
                    jD1 = androidx.compose.ui.graphics.a0.b;
                }
                final long j5 = jD1;
                q qVarA4 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.g(qVar10, 38.0f), 1.0f), fVarA4);
                if (z7) {
                    i0Var.j0(1344550868);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jC = wVar8.l1();
                    i0Var.s(false);
                } else if (z) {
                    i0Var.j0(1344553127);
                    i0Var.s(false);
                    jC = androidx.compose.ui.graphics.a0.f7009e;
                } else {
                    i0Var.j0(1344553491);
                    i0Var.s(false);
                    jC = androidx.compose.ui.graphics.i0.c(4293980405L);
                }
                i0Var2 = i0Var;
                androidx.compose.foundation.layout.z2.a(p.d(qVarA4, jC, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(1329253004, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.g0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        final int i111 = 0;
                        final int i112 = 1;
                        i0 i0Var3 = (i0) mVar2;
                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            final List list2 = list;
                            int iB = androidx.compose.ui.unit.g.b((74.0f * list2.size()) + 8.0f + ((list2.size() - 1) * 8.0f), yVar.d());
                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                            final int i113 = iD4;
                            final long j6 = j5;
                            final androidx.compose.foundation.shape.f fVar = fVarA4;
                            final Function1 function4 = function1;
                            if (iB > 0) {
                                i0Var3.j0(178088781);
                                final int i114 = 0;
                                t4.a(i113, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1427137295, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                        switch (i111) {
                                            case 0:
                                                List list3 = (List) obj4;
                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                list3.getClass();
                                                in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i113, list3, j6, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                break;
                                            default:
                                                List list4 = (List) obj4;
                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                list4.getClass();
                                                in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i113, list4, j6, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var3), g.f37673a, androidx.compose.runtime.internal.g.d(-1265292559, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        int i115 = i114;
                                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                                        Function1 function5 = function4;
                                        int i116 = i113;
                                        List list3 = list2;
                                        boolean z8 = true;
                                        switch (i115) {
                                            case 0:
                                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                int iIntValue2 = ((Integer) obj5).intValue();
                                                i0 i0Var4 = (i0) mVar3;
                                                if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                    int i117 = 0;
                                                    for (Object obj6 : list3) {
                                                        int i118 = i117 + 1;
                                                        if (i117 < 0) {
                                                            kotlin.collections.a0.p();
                                                            throw null;
                                                        }
                                                        a0 a0Var = (a0) obj6;
                                                        in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                        androidx.compose.foundation.shape.f fVar2 = fVar;
                                                        if (bVar != null) {
                                                            i0Var4.j0(-1513818086);
                                                            boolean z9 = i116 == i117 ? z8 : false;
                                                            String str = a0Var.f37637a;
                                                            boolean zG = i0Var4.g(function5) | i0Var4.e(i117);
                                                            Object objU = i0Var4.U();
                                                            if (zG || objU == w0Var) {
                                                                objU = new in.swiggy.android.atlas.polygon.c(i117, 2, function5);
                                                                i0Var4.t0(objU);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i117, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                            i0Var4.s(false);
                                                        } else {
                                                            i0Var4.j0(-1513311546);
                                                            boolean z10 = i116 == i117;
                                                            String str2 = a0Var.f37637a;
                                                            boolean zG2 = i0Var4.g(function5) | i0Var4.e(i117);
                                                            Object objU2 = i0Var4.U();
                                                            if (zG2 || objU2 == w0Var) {
                                                                objU2 = new in.swiggy.android.atlas.polygon.c(i117, 3, function5);
                                                                i0Var4.t0(objU2);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i117, z10, str2, (Function1) objU2, i0Var4, 0);
                                                            i0Var4.s(false);
                                                        }
                                                        i117 = i118;
                                                        z8 = true;
                                                    }
                                                } else {
                                                    i0Var4.c0();
                                                }
                                                return Unit.f87273a;
                                            default:
                                                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                i0 i0Var5 = (i0) mVar4;
                                                if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    int i20 = 0;
                                                    for (Object obj7 : list3) {
                                                        int i21 = i20 + 1;
                                                        if (i20 < 0) {
                                                            kotlin.collections.a0.p();
                                                            throw null;
                                                        }
                                                        a0 a0Var2 = (a0) obj7;
                                                        in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                        androidx.compose.foundation.shape.f fVar3 = fVar;
                                                        if (bVar2 != null) {
                                                            i0Var5.j0(1303953115);
                                                            boolean z11 = i116 == i20;
                                                            String str3 = a0Var2.f37637a;
                                                            boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                            Object objU3 = i0Var5.U();
                                                            if (zG3 || objU3 == w0Var) {
                                                                objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                i0Var5.t0(objU3);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                            i0Var5.s(false);
                                                        } else {
                                                            i0Var5.j0(1304459655);
                                                            boolean z12 = i116 == i20;
                                                            String str4 = a0Var2.f37637a;
                                                            boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                            Object objU4 = i0Var5.U();
                                                            if (zG4 || objU4 == w0Var) {
                                                                objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                i0Var5.t0(objU4);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                            i0Var5.s(false);
                                                        }
                                                        i20 = i21;
                                                    }
                                                } else {
                                                    i0Var5.c0();
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                }, i0Var3), i0Var3, 14377392);
                                i0Var3.s(false);
                            } else {
                                i0Var3.j0(179682491);
                                final int i115 = 1;
                                t4.b(i113, androidx.compose.foundation.layout.k.k(nVar, 4.0f), androidx.compose.ui.graphics.a0.f7014j, 0L, androidx.compose.runtime.internal.g.d(839724752, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.common.b0
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                        switch (i112) {
                                            case 0:
                                                List list3 = (List) obj4;
                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                list3.getClass();
                                                in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i113, list3, j6, (androidx.compose.runtime.m) obj5, (iIntValue2 << 6) & 896);
                                                break;
                                            default:
                                                List list4 = (List) obj4;
                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                list4.getClass();
                                                in.swiggy.android.widget.grid.rxcards.view.di.b.g(null, i113, list4, j6, (androidx.compose.runtime.m) obj5, (iIntValue3 << 6) & 896);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var3), g.b, androidx.compose.runtime.internal.g.d(-854082352, new Function2() { // from class: in.swiggy.android.composer.common.e0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj4, Object obj5) {
                                        int i116 = i115;
                                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                                        Function1 function5 = function4;
                                        int i117 = i113;
                                        List list3 = list2;
                                        boolean z8 = true;
                                        switch (i116) {
                                            case 0:
                                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                                                int iIntValue2 = ((Integer) obj5).intValue();
                                                i0 i0Var4 = (i0) mVar3;
                                                if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                    int i118 = 0;
                                                    for (Object obj6 : list3) {
                                                        int i119 = i118 + 1;
                                                        if (i118 < 0) {
                                                            kotlin.collections.a0.p();
                                                            throw null;
                                                        }
                                                        a0 a0Var = (a0) obj6;
                                                        in.swiggy.android.dls.icon.compose.b bVar = a0Var.b;
                                                        androidx.compose.foundation.shape.f fVar2 = fVar;
                                                        if (bVar != null) {
                                                            i0Var4.j0(-1513818086);
                                                            boolean z9 = i117 == i118 ? z8 : false;
                                                            String str = a0Var.f37637a;
                                                            boolean zG = i0Var4.g(function5) | i0Var4.e(i118);
                                                            Object objU = i0Var4.U();
                                                            if (zG || objU == w0Var) {
                                                                objU = new in.swiggy.android.atlas.polygon.c(i118, 2, function5);
                                                                i0Var4.t0(objU);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar2, i118, z9, str, (Function1) objU, a0Var.b, a0Var.f37638c, i0Var4, 0);
                                                            i0Var4.s(false);
                                                        } else {
                                                            i0Var4.j0(-1513311546);
                                                            boolean z10 = i117 == i118;
                                                            String str2 = a0Var.f37637a;
                                                            boolean zG2 = i0Var4.g(function5) | i0Var4.e(i118);
                                                            Object objU2 = i0Var4.U();
                                                            if (zG2 || objU2 == w0Var) {
                                                                objU2 = new in.swiggy.android.atlas.polygon.c(i118, 3, function5);
                                                                i0Var4.t0(objU2);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar2, i118, z10, str2, (Function1) objU2, i0Var4, 0);
                                                            i0Var4.s(false);
                                                        }
                                                        i118 = i119;
                                                        z8 = true;
                                                    }
                                                } else {
                                                    i0Var4.c0();
                                                }
                                                return Unit.f87273a;
                                            default:
                                                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj4;
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                i0 i0Var5 = (i0) mVar4;
                                                if (i0Var5.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    int i20 = 0;
                                                    for (Object obj7 : list3) {
                                                        int i21 = i20 + 1;
                                                        if (i20 < 0) {
                                                            kotlin.collections.a0.p();
                                                            throw null;
                                                        }
                                                        a0 a0Var2 = (a0) obj7;
                                                        in.swiggy.android.dls.icon.compose.b bVar2 = a0Var2.b;
                                                        androidx.compose.foundation.shape.f fVar3 = fVar;
                                                        if (bVar2 != null) {
                                                            i0Var5.j0(1303953115);
                                                            boolean z11 = i117 == i20;
                                                            String str3 = a0Var2.f37637a;
                                                            boolean zG3 = i0Var5.g(function5) | i0Var5.e(i20);
                                                            Object objU3 = i0Var5.U();
                                                            if (zG3 || objU3 == w0Var) {
                                                                objU3 = new in.swiggy.android.atlas.polygon.c(i20, 4, function5);
                                                                i0Var5.t0(objU3);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.d(null, fVar3, i20, z11, str3, (Function1) objU3, a0Var2.b, a0Var2.f37638c, i0Var5, 0);
                                                            i0Var5.s(false);
                                                        } else {
                                                            i0Var5.j0(1304459655);
                                                            boolean z12 = i117 == i20;
                                                            String str4 = a0Var2.f37637a;
                                                            boolean zG4 = i0Var5.g(function5) | i0Var5.e(i20);
                                                            Object objU4 = i0Var5.U();
                                                            if (zG4 || objU4 == w0Var) {
                                                                objU4 = new in.swiggy.android.atlas.polygon.c(i20, 1, function5);
                                                                i0Var5.t0(objU4);
                                                            }
                                                            in.swiggy.android.widget.grid.rxcards.view.di.b.w(null, fVar3, i20, z12, str4, (Function1) objU4, i0Var5, 0);
                                                            i0Var5.s(false);
                                                        }
                                                        i20 = i21;
                                                    }
                                                } else {
                                                    i0Var5.c0();
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                }, i0Var3), i0Var3, 1794480);
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var2, 3072, 6);
                qVar2 = qVar10;
                z5 = z7;
            }
            y1VarW.f6839d = function3;
        }
        i8 = i2;
        i0Var2.c0();
        z5 = z3;
        y1VarW = i0Var2.w();
        if (y1VarW != null) {
            final int i111 = 1;
            final q qVar11 = qVar2;
            final int i112 = i8;
            function3 = new Function2() { // from class: in.swiggy.android.composer.common.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i111) {
                        case 0:
                            ((Integer) obj2).getClass();
                            in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i112, function1, qVar11, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, i112, function1, qVar11, z, z5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final void v0(AddItemButtonV2 addItemButtonV2, int i2) {
        addItemButtonV2.getClass();
        addItemButtonV2.B(i2);
    }

    public static final void w(q qVar, z0 z0Var, int i2, boolean z, String str, Function1 function1, androidx.compose.runtime.m mVar, int i3) {
        q qVar2;
        String strZ;
        str.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(617897939);
        int i4 = i3 | 6 | (i0Var.g(z0Var) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            if (z) {
                i0Var.j0(-432127661);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.tab_selected, new Object[]{str}, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-432062468);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.tab, new Object[]{str}, i0Var);
                i0Var.s(false);
            }
            qVar2 = n.b;
            q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.u(74.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar2), 30.0f), z0Var);
            boolean zG = i0Var.g(strZ);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new i1(strZ, 18);
                i0Var.t0(objU);
            }
            q qVarA2 = r.a(qVarA, (Function1) objU);
            boolean z2 = ((i4 & 896) == 256) | ((458752 & i4) == 131072);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.composer.common.c0(i2, i5, function1);
                i0Var.t0(objU2);
            }
            j4.b(z, (Function0) objU2, qVarA2, false, androidx.compose.runtime.internal.g.d(50466605, new d0(z, str, i5, (byte) 0), i0Var), 0L, 0L, i0Var, ((i4 >> 9) & 14) | 24576);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.y(qVar2, z0Var, i2, z, str, function1, i3);
        }
    }

    public static void w0(LynxFragment lynxFragment, String str, String str2) {
        lynxFragment.getClass();
        str.getClass();
        FragmentActivity activity = lynxFragment.getActivity();
        if (activity != null) {
            j0(str, str2, activity);
        }
    }

    public static final void x(View view, boolean z, int i2, int i3, in.swiggy.android.pageconfigs.b bVar, boolean z2) {
        view.getClass();
        if (view instanceof ConstraintLayout) {
            View viewFindViewById = view.findViewById(i2);
            View viewFindViewById2 = view.findViewById(i3);
            if (z2) {
                if (z) {
                    viewFindViewById2.setAlpha(1.0f);
                    viewFindViewById2.setVisibility(0);
                    if (bVar != null) {
                        bVar.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                viewFindViewById2.setVisibility(8);
                if (bVar != null) {
                    bVar.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            Object tag = view.getTag(in.swiggy.android.searchcommons.j.veg_mode_view);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (viewFindViewById2.getAlpha() == 1.0f && zBooleanValue && z) {
                return;
            }
            if (z) {
                viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                viewFindViewById2.post(new in.swiggy.android.food.utils.d(viewFindViewById, viewFindViewById2, bVar, view));
                return;
            }
            viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            viewFindViewById.getClass();
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams.width = -1;
            viewFindViewById.setLayoutParams(layoutParams);
            if (bVar != null) {
                bVar.invoke(Boolean.FALSE);
            }
        }
    }

    public static final void x0(VegModeView vegModeView, Integer num) {
        vegModeView.getClass();
        if (num == null) {
            ViewGroup.LayoutParams layoutParams = vegModeView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.width = -2;
                vegModeView.setLayoutParams(layoutParams);
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams2 = vegModeView.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        } else {
            layoutParams2.width = num.intValue();
            vegModeView.setLayoutParams(layoutParams2);
        }
    }

    public static String y(String str, LinkedHashMap linkedHashMap) {
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
        queryParameterNames.getClass();
        for (String str2 : queryParameterNames) {
            String queryParameter = (String) linkedHashMap.get(str2);
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter(str2);
            }
            builderClearQuery.appendQueryParameter(str2, queryParameter);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) linkedHashMap.get(entry.getKey()));
        }
        String string = builderClearQuery.build().toString();
        string.getClass();
        return string;
    }

    public static final void z(CardView cardView, float f2) {
        cardView.getClass();
        cardView.setCardBackgroundColor(cardView.getCardBackgroundColor().withAlpha((int) (f2 * 255.0f)));
    }
}
