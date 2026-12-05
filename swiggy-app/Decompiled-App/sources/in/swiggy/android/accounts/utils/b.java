package in.swiggy.android.accounts.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowInsets;
import android.widget.PopupWindow;
import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.k2;
import androidx.fragment.app.Fragment;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import com.google.android.exoplayer2.text.ttml.g;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.otpparser.OtpCallback;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import dagger.android.support.DaggerAppCompatActivity;
import defpackage.w;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.s;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.dls.filterchip.dropdown.o;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterVegClassifier;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.menuitem.MenuItemOfferCategory;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowComponent$updateUI$1$2;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;
import in.swiggy.kmm.asseturlbuilder.util.f;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static OtpCallback f29706a;
    public static in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f29707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f29708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f29709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f29710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Map f29711g;

    public static g A(g gVar, String[] strArr, Map map) {
        int i2 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i2 < length) {
                    gVar2.a((g) map.get(strArr[i2]));
                    i2++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i2 < length2) {
                    gVar.a((g) map.get(strArr[i2]));
                    i2++;
                }
            }
        }
        return gVar;
    }

    public static void B(boolean z) {
        f29710f = z;
    }

    public static final void C(float[] fArr) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = 0.213f;
        fArr[1] = 0.715f;
        fArr[2] = 0.072f;
        fArr[5] = 0.213f;
        fArr[6] = 0.715f;
        fArr[7] = 0.072f;
        fArr[10] = 0.213f;
        fArr[11] = 0.715f;
        fArr[12] = 0.072f;
    }

    public static List D(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null) {
            return EmptyList.f87280a;
        }
        if (!(objOpt instanceof JSONArray)) {
            if (!(objOpt instanceof String)) {
                return EmptyList.f87280a;
            }
            String string = StringsKt.u0((String) objOpt).toString();
            if (string.length() <= 0) {
                string = null;
            }
            List listC = string != null ? z.c(string) : null;
            return listC == null ? EmptyList.f87280a : listC;
        }
        ListBuilder listBuilderB = z.b();
        JSONArray jSONArray = (JSONArray) objOpt;
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            String strOptString = jSONArray.optString(i2);
            strOptString.getClass();
            String string2 = StringsKt.u0(strOptString).toString();
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                listBuilderB.add(string2);
            }
        }
        return z.a(listBuilderB);
    }

    public static int E(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 90;
        }
        if (i2 == 2) {
            return 180;
        }
        if (i2 == 3) {
            return 270;
        }
        com.google.gson.internal.c.t(l.i(i2, "Unsupported surface rotation: "));
        return 0;
    }

    public static final MenuItemOfferCategory F(in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory menuItemOfferCategory) {
        return (menuItemOfferCategory == null ? -1 : s.f30388a[menuItemOfferCategory.ordinal()]) == 1 ? MenuItemOfferCategory.DEALRUSH : MenuItemOfferCategory.INVALID;
    }

    public static int G(in.swiggy.android.repositories.interfaces.b bVar) {
        String strB = ((h) bVar).b("Serviceability_timer_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (StringsKt.T(strB) || strB.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            return 600;
        }
        return j.S(10, strB) * 60;
    }

    public static final void a(String str, String str2, Function0 function0, Function0 function1, m mVar, int i2) {
        i0 i0Var;
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1278860522);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        int i4 = 1;
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var = i0Var2;
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0.f7014j, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, function0, false, com.facebook.appevents.c.E((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b)), androidx.compose.runtime.internal.g.d(1528471826, new in.swiggy.address.v5.ui.common.b(i4, str, str2, function1), i0Var2), i0Var, ((i3 << 9) & 458752) | 100666752, 83);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.itemPass.a(i2, 0, str, str2, function0, function1);
        }
    }

    public static f b(f fVar, String str) {
        String strO;
        if (fVar == null) {
            return m(RemoteSettings.FORWARD_SLASH_STRING + str);
        }
        String strA = fVar.a();
        if (strA == null) {
            strA = "";
        }
        int length = strA.length();
        if (length == 0) {
            strO = w.k(RemoteSettings.FORWARD_SLASH_STRING, str);
        } else {
            strO = strA.charAt(length + (-1)) == '/' ? l.o(strA, str) : w.m(strA, RemoteSettings.FORWARD_SLASH_STRING, str);
        }
        return m(strO);
    }

    public static final void c(int i2, StringBuilder sb) {
        if (i2 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add("?");
        }
        sb.append(CollectionsKt.b0(arrayList, ",", null, null, null, 62));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041  */
    /* JADX WARN: Code duplicated, block: B:9:0x003f A[DONT_INVERT] */
    public static com.google.android.material.datepicker.c d(in.swiggy.dls.componentkit.overflow.datamodels.e eVar, Context context) {
        Unit unit;
        ArrayList arrayList = eVar.f81461a;
        context.getClass();
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(context);
        cVar.f22072c = eVar;
        Drawable drawableQ = com.bumptech.glide.e.q(context, cVar.f22071a);
        TextColor textColor = eVar.f81466g;
        if (textColor != null) {
            Resources.Theme theme = cVar.b().f10142e.getContext().getTheme();
            theme.getClass();
            int color = context.getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr()));
            if (drawableQ != null) {
                drawableQ.setTint(color);
                unit = Unit.f87273a;
            } else {
                unit = null;
            }
            if (unit == null) {
                if (drawableQ != null) {
                    drawableQ.setTintList(null);
                }
            }
        } else if (drawableQ != null) {
            drawableQ.setTintList(null);
        }
        cVar.b().w.setBackground(drawableQ);
        cVar.b().x.setAdapter(new in.swiggy.dls.componentkit.overflow.adapters.b((ThemeColorMode) cVar.f22075f, arrayList, eVar.b, new q0(7, cVar, eVar), eVar.f81465f));
        cVar.b().x.setLayoutManager(new OverflowComponent$updateUI$1$2(context));
        Function0 function0 = eVar.f81462c;
        int size = arrayList.size();
        int dimensionPixelSize = 0;
        int dimensionPixelSize2 = (size - 1) * (((in.swiggy.dls.componentkit.overflow.datamodels.e) cVar.f22072c) != null ? context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_divider_height) : 0);
        in.swiggy.dls.componentkit.overflow.datamodels.e eVar2 = (in.swiggy.dls.componentkit.overflow.datamodels.e) cVar.f22072c;
        OverflowSize overflowSize = eVar2 != null ? eVar2.b : null;
        int i2 = overflowSize == null ? -1 : in.swiggy.dls.componentkit.overflow.datamodels.c.b[overflowSize.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_big_overflow_ht);
            } else {
                if (i2 != 2) {
                    p.j();
                    return null;
                }
                dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_small_overflow_ht);
            }
        }
        PopupWindow popupWindow = new PopupWindow(cVar.b().f10142e, -2, dimensionPixelSize2 + (dimensionPixelSize * size));
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setClippingEnabled(true);
        popupWindow.setOnDismissListener(new o(1, function0));
        cVar.f22073d = popupWindow;
        return cVar;
    }

    public static final float e(float f2, float f3, float f4) {
        return ((f3 / 29.0f) * (f4 - 6.5f)) + f2;
    }

    public static final float f(float f2, float f3, float f4, boolean z) {
        float f5 = (f3 / 17.0f) * (17.0f - f4);
        return z ? f2 - f5 : f2 + f5;
    }

    public static float[] g() {
        return new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
    }

    public static androidx.core.os.g h(Handler handler) {
        return new androidx.core.os.g(handler, 0);
    }

    public static final void i(DaggerAppCompatActivity daggerAppCompatActivity, Transition transition) {
        transition.getClass();
        switch (in.swiggy.android.commonsui.extensions.a.f32259a[transition.ordinal()]) {
            case 1:
                daggerAppCompatActivity.overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity);
                break;
            case 2:
                daggerAppCompatActivity.overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_up, in.swiggy.android.commonsui.ui.b.activity_stay);
                break;
            case 3:
                daggerAppCompatActivity.overridePendingTransition(in.swiggy.android.commonsui.ui.b.slide_up_overshoot, in.swiggy.android.commonsui.ui.b.activity_stay);
                break;
            case 4:
                int i2 = in.swiggy.android.commonsui.ui.b.activity_stay;
                daggerAppCompatActivity.overridePendingTransition(i2, i2);
                break;
            case 5:
                int i3 = in.swiggy.android.commonsui.ui.b.activity_stay;
                daggerAppCompatActivity.overridePendingTransition(i3, i3);
                break;
            case 6:
                break;
            default:
                p.j();
                break;
        }
    }

    public static final void j(DaggerAppCompatActivity daggerAppCompatActivity, Transition transition) {
        transition.getClass();
        switch (in.swiggy.android.commonsui.extensions.a.f32259a[transition.ordinal()]) {
            case 1:
                daggerAppCompatActivity.overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_left_previous_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_current_activity);
                break;
            case 2:
            case 3:
                daggerAppCompatActivity.overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down);
                break;
            case 4:
                int i2 = in.swiggy.android.commonsui.ui.b.activity_stay;
                daggerAppCompatActivity.overridePendingTransition(i2, i2);
                break;
            case 5:
                daggerAppCompatActivity.overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down);
                break;
            case 6:
                break;
            default:
                p.j();
                break;
        }
    }

    public static byte[] k(File file) {
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            bufferedInputStream.read(bArr, 0, length);
            bufferedInputStream.close();
            return bArr;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("VoiceDirectionsUtils", e2.getCause());
            return bArr;
        }
    }

    public static ArrayList l() {
        ListBuilder listBuilderB = z.b();
        listBuilderB.add(Build.DISPLAY);
        listBuilderB.add(Build.VERSION.INCREMENTAL);
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            listBuilderB.add(str);
        }
        ListBuilder listBuilderA = z.a(listBuilderB);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = listBuilderA.listIterator(0);
        while (true) {
            kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
            if (!dVar.hasNext()) {
                return arrayList;
            }
            Object next = dVar.next();
            if (!StringsKt.T((String) next)) {
                arrayList.add(next);
            }
        }
    }

    public static f m(String str) {
        if (str == null) {
            return f.f84702d;
        }
        return str.length() == 0 ? f.f84703e : new f(str, "NOT CACHED");
    }

    public static int n(String str) {
        str.getClass();
        try {
            if (new File(str).isFile()) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                Long lValueOf = strExtractMetadata != null ? Long.valueOf(Long.parseLong(strExtractMetadata)) : null;
                if (lValueOf != null) {
                    return (int) (((lValueOf.longValue() % 3600000) % 60000) / 1000);
                }
            }
            return 0;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.e("VoiceDirectionsUtils", e2.getMessage());
            return 0;
        }
    }

    public static final in.swiggy.android.commonapp.navigator.c o(Fragment fragment) {
        in.swiggy.android.commonapp.navigator.b bVar;
        Context context = fragment.getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null) {
            bVar = null;
        } else {
            Object obj = commonAppApplication.l().get();
            obj.getClass();
            bVar = (in.swiggy.android.commonapp.navigator.b) obj;
        }
        if (bVar != null) {
            Optional optional = bVar.b;
            if (optional == null) {
                Intrinsics.l("discoveryFragmentNavigator");
                throw null;
            }
            if (!optional.isPresent()) {
                optional = null;
            }
            if (optional != null) {
                return (in.swiggy.android.commonapp.navigator.c) optional.get();
            }
        }
        return null;
    }

    public static InstamartVariantSelectionFragment p(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, String str, String str2, ArrayList arrayList, HashMap map) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("IM_PRODUCT", iMProductWithAnalytics);
        bundle.putBoolean("SHOW_CROSS_SELL", bool.booleanValue());
        bundle.putString("SCREEN_NAME", str);
        bundle.putString("STORE_ID", str2);
        if (arrayList != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "PARENT_DATA", arrayList);
        }
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "PARENT_WIDGET_DATA", map);
        InstamartVariantSelectionFragment instamartVariantSelectionFragment = new InstamartVariantSelectionFragment();
        instamartVariantSelectionFragment.setArguments(bundle);
        MvvmBottomSheetDialogFragment.I1(instamartVariantSelectionFragment);
        return instamartVariantSelectionFragment;
    }

    public static in.swiggy.matchhours_kit.data.a q(in.swiggy.matchhours_kit.state.f fVar) {
        if (fVar instanceof in.swiggy.matchhours_kit.state.d) {
            return ((in.swiggy.matchhours_kit.state.d) fVar).f85359c;
        }
        if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
            return ((in.swiggy.matchhours_kit.state.a) fVar).f85356c;
        }
        return null;
    }

    public static final in.swiggy.android.feature.a r(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("android_print_feature_info_v2");
        if (value == null) {
            value = "{\"max_pages\": \"300\",\"upload_half_card_lottie_url\": \"https://instamart-media-assets.swiggy.com/instamart-print-store/printer-loader.json\",\"polling_duration_ms\": \"30000\",\"allowed_mime_types\": \"application/pdf,image/*,application/msword,application/vnd.openxmlformats-officedocument.wordprocessingml.document\",\"file_limit\": \"30\",\"file_size_limit_mb\": \"100\",\"individual_file_size_mb\": \"25\",\"success_lottie_url\": \"https://instamart-media-assets.swiggy.com/IM-PD-Assets/Print-Store/Success_Lottie.json\",\"parallelism_count\": \"3\",\"allow_multiple_files\": \"true\"}";
        }
        try {
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(value, in.swiggy.android.feature.a.class);
            objA.getClass();
            return (in.swiggy.android.feature.a) objA;
        } catch (Exception unused) {
            return new in.swiggy.android.feature.a(0);
        }
    }

    public static int s(int i2, int i3, boolean z) {
        int i4 = z ? ((i3 - i2) + 360) % 360 : (i3 + i2) % 360;
        if (in.swiggy.android.instamart_widgets.di.b.O(2, in.swiggy.android.instamart_widgets.di.b.f0("CameraOrientationUtil"))) {
            StringBuilder sbU = w.u("getRelativeImageRotation: destRotationDegrees=", ", sourceRotationDegrees=", i2, i3, ", isOppositeFacing=");
            sbU.append(z);
            sbU.append(", result=");
            sbU.append(i4);
            in.swiggy.android.instamart_widgets.di.b.s("CameraOrientationUtil", sbU.toString());
        }
        return i4;
    }

    public static long t(String str) {
        if (str != null) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT, Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
                Date date = simpleDateFormat.parse(str);
                return (date != null ? date.getTime() : 0L) / 1000;
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("MenuClosingTimerViewModel", "Exception in time parsing " + e2.getMessage());
            }
        }
        return 0L;
    }

    public static String u(long j2) {
        return String.format("%2d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (((j2 % 3600000) % 60000) / 1000))}, 1));
    }

    public static final ArrayList v() {
        kotlin.enums.a entries = MenuFilterVegClassifier.getEntries();
        ArrayList arrayList = new ArrayList(b0.q(entries, 10));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuFilterVegClassifier) it.next()).name());
        }
        return arrayList;
    }

    public static final void w(BaseMvvmActivity baseMvvmActivity, androidx.work.impl.model.z zVar) {
        WindowInsets rootWindowInsets;
        Integer numZ = zVar.z();
        if (!zVar.F() && (rootWindowInsets = baseMvvmActivity.getWindow().getDecorView().getRootWindowInsets()) != null) {
            numZ = Integer.valueOf(k2.h(null, rootWindowInsets).f9964a.g(1).b);
        }
        if (numZ == null || numZ.intValue() <= 0) {
            return;
        }
        zVar.U(numZ);
    }

    public static boolean x(String str) {
        Object failure;
        String str2 = Build.BRAND;
        String str3 = Build.MANUFACTURER;
        String str4 = Build.MODEL;
        String str5 = Build.PRODUCT;
        String str6 = Build.DEVICE;
        int i2 = Build.VERSION.SDK_INT;
        String str7 = Build.VERSION.RELEASE;
        String str8 = Build.DISPLAY;
        String str9 = Build.VERSION.INCREMENTAL;
        String str10 = Build.ID;
        String str11 = Build.HARDWARE;
        String str12 = Build.BOOTLOADER;
        String str13 = Build.VERSION.SECURITY_PATCH;
        String str14 = Build.FINGERPRINT;
        ArrayList arrayListL = l();
        StringBuilder sbW = w.w("Device: brand=", str2, ", manufacturer=", str3, ", model=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", product=", str5, ", device=");
        androidx.compose.ui.unit.a.y(sbW, str6, ", sdk=", i2, ", release=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", display=", str8, ", incremental=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", id=", str10, ", hardware=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", bootloader=", str12, ", securityPatch=");
        androidx.compose.ui.unit.a.z(sbW, str13, ", fingerprint=", str14, ", firmwareIdentifiers=");
        sbW.append(arrayListL);
        sbW.append(", rawConfig=");
        sbW.append(str);
        in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", sbW.toString());
        if (str == null || StringsKt.T(str)) {
            in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=true reason=missing_config");
            return true;
        }
        String lowerCase = StringsKt.u0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.equals("true")) {
            in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=true reason=boolean_config");
            return true;
        }
        if (lowerCase.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=false reason=boolean_config");
            return false;
        }
        try {
            k kVar = Result.b;
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.optBoolean("enabled", true)) {
                in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=false reason=global_disable");
                return false;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("disableRules");
            if (jSONArrayOptJSONArray == null) {
                in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=true reason=no_disable_rules");
                return true;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    boolean zY = y(jSONObjectOptJSONObject);
                    in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Disable rule[" + i3 + "] matchesCurrentDevice=" + zY + " rule=" + jSONObjectOptJSONObject);
                    if (zY) {
                        in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=false matchedRuleIndex=" + i3);
                        return false;
                    }
                }
            }
            in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=true reason=no_matching_rule");
            failure = Boolean.TRUE;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Decision: heroImageEnabled=true reason=malformed_config error=" + thA.getMessage());
                failure = Boolean.TRUE;
            }
            return ((Boolean) failure).booleanValue();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[LOOP:2: B:62:0x0137->B:114:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[LOOP:4: B:90:0x01cd->B:122:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:72:0x0181 A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #0 {all -> 0x0184, blocks: (B:70:0x0163, B:72:0x0181), top: B:102:0x0163 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e9 A[EDGE_INSN: B:95:0x01e9->B:96:0x01ea BREAK  A[LOOP:4: B:90:0x01cd->B:122:?]] */
    public static boolean y(JSONObject jSONObject) {
        Collection<in.swiggy.android.notificationkit.utils.d> collectionA;
        boolean z;
        String str;
        List list;
        String str2;
        String str3;
        boolean z2;
        List list2;
        Iterator it;
        String string;
        Object objInvoke;
        List<String> list3;
        ArrayList arrayListL;
        Iterator it2;
        String strOptString = jSONObject.optString("manufacturer");
        strOptString.getClass();
        String string2 = StringsKt.u0(strOptString).toString();
        List listD = D("models", jSONObject);
        if (listD.isEmpty()) {
            listD = D("model", jSONObject);
        }
        List list4 = listD;
        List listD2 = D("firmwareContains", jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("systemProperties");
        if (jSONArrayOptJSONArray == null) {
            collectionA = EmptyList.f87280a;
        } else {
            ListBuilder listBuilderB = z.b();
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("name");
                    strOptString2.getClass();
                    String string3 = StringsKt.u0(strOptString2).toString();
                    List listD3 = D("values", jSONObjectOptJSONObject);
                    if (string3.length() > 0 && !listD3.isEmpty()) {
                        listBuilderB.add(new in.swiggy.android.notificationkit.utils.d(string3, listD3));
                    }
                }
            }
            collectionA = z.a(listBuilderB);
        }
        if ((string2.length() > 0 || !list4.isEmpty() || !listD2.isEmpty() || !collectionA.isEmpty()) && (string2.length() <= 0 || x.q(Build.MANUFACTURER, string2, true))) {
            if (list4.isEmpty()) {
                if (listD2.isEmpty()) {
                    list3 = listD2;
                    if (!(list3 instanceof Collection)) {
                        loop1: for (String str4 : list3) {
                            arrayListL = l();
                            if (!arrayListL.isEmpty()) {
                                it2 = arrayListL.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        continue;
                                    } else if (StringsKt.K((String) it2.next(), str4, true)) {
                                        z = true;
                                        for (in.swiggy.android.notificationkit.utils.d dVar : collectionA) {
                                            str = dVar.f60448a;
                                            list = dVar.b;
                                            str2 = null;
                                            objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
                                            if (objInvoke instanceof String) {
                                                str3 = (String) objInvoke;
                                            } else {
                                                str3 = null;
                                            }
                                            if (str3 != null) {
                                                str2 = string;
                                            }
                                            if (str2 == null) {
                                                z2 = false;
                                                break;
                                            }
                                            list2 = list;
                                            if (!(list2 instanceof Collection)) {
                                                it = list2.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z2 = false;
                                                        break;
                                                    }
                                                    if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                it = list2.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z2 = false;
                                                        break;
                                                    }
                                                    if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            StringBuilder sbW = w.w("System property ", dVar.f60448a, ": actual=", str2, " expected=");
                                            sbW.append(list);
                                            sbW.append(" matches=");
                                            sbW.append(z2);
                                            in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", sbW.toString());
                                            if (!z2) {
                                                z = false;
                                            }
                                        }
                                        if (!z) {
                                            break;
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                        break;
                        break;
                    }
                    loop1: while (r0.hasNext()) {
                        arrayListL = l();
                        if (!arrayListL.isEmpty()) {
                            it2 = arrayListL.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    continue;
                                } else if (StringsKt.K((String) it2.next(), str4, true)) {
                                    z = true;
                                    while (r11.hasNext()) {
                                        str = dVar.f60448a;
                                        list = dVar.b;
                                        str2 = null;
                                        objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
                                        if (objInvoke instanceof String) {
                                            str3 = (String) objInvoke;
                                        } else {
                                            str3 = null;
                                        }
                                        if (str3 != null) {
                                            str2 = string;
                                        }
                                        if (str2 == null) {
                                            z2 = false;
                                            break;
                                        }
                                        list2 = list;
                                        if (!(list2 instanceof Collection)) {
                                            it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z2 = false;
                                                    break;
                                                }
                                                if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                                    z2 = true;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z2 = false;
                                                    break;
                                                }
                                                if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                                    z2 = true;
                                                    break;
                                                }
                                            }
                                        }
                                        StringBuilder sbW2 = w.w("System property ", dVar.f60448a, ": actual=", str2, " expected=");
                                        sbW2.append(list);
                                        sbW2.append(" matches=");
                                        sbW2.append(z2);
                                        in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", sbW2.toString());
                                        if (!z2) {
                                            z = false;
                                        }
                                    }
                                    if (!z) {
                                        break;
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                    break;
                    break;
                }
                z = true;
                while (r11.hasNext()) {
                    str = dVar.f60448a;
                    list = dVar.b;
                    str2 = null;
                    objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
                    if (objInvoke instanceof String) {
                        str3 = (String) objInvoke;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        str2 = string;
                    }
                    if (str2 == null) {
                        z2 = false;
                        break;
                    }
                    list2 = list;
                    if (!(list2 instanceof Collection)) {
                        it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    StringBuilder sbW3 = w.w("System property ", dVar.f60448a, ": actual=", str2, " expected=");
                    sbW3.append(list);
                    sbW3.append(" matches=");
                    sbW3.append(z2);
                    in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", sbW3.toString());
                    if (!z2) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
                return true;
            }
            List<String> list5 = list4;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                for (String str5 : list5) {
                    String str6 = Build.MODEL;
                    str6.getClass();
                    if (str6.equalsIgnoreCase(StringsKt.u0(str5).toString()) || StringsKt.K(str6, StringsKt.u0(str5).toString(), true)) {
                        if (listD2.isEmpty()) {
                            z = true;
                            while (r11.hasNext()) {
                                str = dVar.f60448a;
                                list = dVar.b;
                                str2 = null;
                                objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
                                if (objInvoke instanceof String) {
                                    str3 = (String) objInvoke;
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    str2 = string;
                                }
                                if (str2 == null) {
                                    z2 = false;
                                    break;
                                }
                                list2 = list;
                                if (!(list2 instanceof Collection)) {
                                    it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                } else {
                                    it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                }
                                StringBuilder sbW4 = w.w("System property ", dVar.f60448a, ": actual=", str2, " expected=");
                                sbW4.append(list);
                                sbW4.append(" matches=");
                                sbW4.append(z2);
                                in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", sbW4.toString());
                                if (!z2) {
                                    z = false;
                                }
                            }
                            if (!z) {
                                break;
                            }
                            return true;
                        }
                        list3 = listD2;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            loop1: while (r0.hasNext()) {
                                arrayListL = l();
                                if (!arrayListL.isEmpty()) {
                                    it2 = arrayListL.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            continue;
                                        } else if (StringsKt.K((String) it2.next(), str4, true)) {
                                            z = true;
                                            while (r11.hasNext()) {
                                                str = dVar.f60448a;
                                                list = dVar.b;
                                                str2 = null;
                                                try {
                                                    objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
                                                    if (objInvoke instanceof String) {
                                                        str3 = (String) objInvoke;
                                                    } else {
                                                        str3 = null;
                                                    }
                                                } catch (Throwable th) {
                                                    in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", "Unable to read system property " + str + ComposeSessionReplayConstants.Formats.COLON_SPACE + th.getMessage());
                                                }
                                                if (str3 != null && (string = StringsKt.u0(str3).toString()) != null && string.length() > 0) {
                                                    str2 = string;
                                                }
                                                if (str2 == null) {
                                                    z2 = false;
                                                    break;
                                                }
                                                list2 = list;
                                                if (!(list2 instanceof Collection) && list2.isEmpty()) {
                                                    z2 = false;
                                                    break;
                                                }
                                                it = list2.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z2 = false;
                                                        break;
                                                    }
                                                    if (str2.equalsIgnoreCase(StringsKt.u0((String) it.next()).toString())) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                                StringBuilder sbW5 = w.w("System property ", dVar.f60448a, ": actual=", str2, " expected=");
                                                sbW5.append(list);
                                                sbW5.append(" matches=");
                                                sbW5.append(z2);
                                                in.swiggy.android.commons.utils.w.e("LiveUpdateHeroPolicy", sbW5.toString());
                                                if (!z2) {
                                                    z = false;
                                                }
                                            }
                                            if (!z) {
                                                break;
                                            }
                                            return true;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    }
                }
            }
        }
        return false;
    }

    public static Pair z(GridLayout gridLayout, ItemStyle itemStyle, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z) {
        if (gridLayout == null) {
            return new Pair(0, 0);
        }
        if (itemStyle == null) {
            return new Pair(0, 0);
        }
        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        dVar.f85378f = cVar;
        int iE = dVar.e();
        int iD = dVar.d();
        return !z ? new Pair(Integer.valueOf(iE), Integer.valueOf(iD)) : new Pair(Integer.valueOf((int) (iE * 0.56f)), Integer.valueOf((int) (iD * 0.56f)));
    }
}
