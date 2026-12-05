package in.swiggy.android.apputils;

import android.net.Uri;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30329a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f30330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f30331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f30332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f30334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f30335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f30336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f30337j;

    public static final boolean a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("enable_deeplink_start_up_events");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return value.equals("true");
    }

    public static final boolean b(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("david_skeleton_loader");
        if (value == null) {
            value = "control";
        }
        return value.equals("test_skip_skeleton");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    public static final DoTextInfoV2 c(TextInfoV2 textInfoV2) {
        TextStyle textStyleL;
        String title;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        LabelFont font2;
        DlsFont dlsFontZ;
        String title2;
        TextStyleV2 textStyleV2I0 = null;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(textInfoV2 != null ? textInfoV2.getColor() : null, "text_color_high_emphasis");
        boolean zV0 = (textInfoV2 == null || (title2 = textInfoV2.getTitle()) == null) ? false : com.google.android.play.core.appupdate.b.v0(title2);
        if (textInfoV2 == null || (font2 = textInfoV2.getFont()) == null || (dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font2, null)) == null) {
            textStyleL = null;
        } else {
            if (dlsFontZ == DlsFont.NOT_FOUND) {
                dlsFontZ = null;
            }
            if (dlsFontZ != null) {
                textStyleL = in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ);
            } else {
                textStyleL = null;
            }
        }
        if (textStyleL != null) {
            textStyleV2I0 = com.facebook.appevents.c.I0(textStyleL);
        } else if (textInfoV2 != null && (font = textInfoV2.getFont()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) != null) {
            textStyleV2I0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
        }
        if (textInfoV2 == null || (title = textInfoV2.getTitle()) == null) {
            title = "";
        }
        return new DoTextInfoV2(title, textColorC, textStyleV2I0, zV0);
    }

    public static final boolean d(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("android_dynamic_free_del_enabled");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return value.equals("true");
    }

    public static final boolean e(String str) {
        str.getClass();
        try {
            Set<String> queryParameterNames = Uri.parse(str).getQueryParameterNames();
            queryParameterNames.getClass();
            Set<String> set = queryParameterNames;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str2 : set) {
                    str2.getClass();
                    if (kotlin.text.x.x(str2, "utm_", false) || kotlin.text.x.x(str2, "af_", false) || str2.equals("media_source")) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final boolean f(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("pocket_hero_3_xp");
        if (value == null) {
            value = "no_phm3";
        }
        boolean zEquals = value.equals("ph_m4");
        String value2 = iFeatureFlags.getValue("pocket_hero_3");
        if (value2 == null) {
            value2 = "true";
        }
        return value2.equals("true") && zEquals;
    }

    public static final List g(List list, boolean z, in.swiggy.android.dash.timeline.list.viewModel.t tVar) {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (list.size() <= 2 || iAvailableProcessors <= 1) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objInvoke = tVar.invoke(it.next());
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
            return arrayList;
        }
        List list2 = list;
        ArrayList arrayListM = CollectionsKt.M(list2, ((list.size() + iAvailableProcessors) - 1) / iAvailableProcessors);
        if (z) {
            return (List) kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new UtilsKt$parallelMap$1(arrayListM, tVar, null));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Object objInvoke2 = tVar.invoke(it2.next());
            if (objInvoke2 != null) {
                arrayList2.add(objInvoke2);
            }
        }
        return arrayList2;
    }

    public static final List h(List list, boolean z, Function2 function2) {
        list.getClass();
        if (z) {
            return (List) kotlinx.coroutines.n.z(o0.f88175a, new UtilsKt$parallelMap$3(list, function2, null));
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            Object objInvoke = function2.invoke(Integer.valueOf(i2), obj);
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static final in.swiggy.dls.componentkit.dineout.rdp.datamodel.a i(TextLimiterInternal textLimiterInternal) {
        textLimiterInternal.getClass();
        return new in.swiggy.dls.componentkit.dineout.rdp.datamodel.a(c(textLimiterInternal.getText()), textLimiterInternal.getMaxConciseLines(), c(textLimiterInternal.getExpandOption()), c(textLimiterInternal.getCollapseOption()));
    }
}
