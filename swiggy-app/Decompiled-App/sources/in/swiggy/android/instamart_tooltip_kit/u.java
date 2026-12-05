package in.swiggy.android.instamart_tooltip_kit;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mndutils.datamodel.ValueSaverToolTipAssetUrls;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BucketKey$BucketKeyValue f54442a = BucketKey$BucketKeyValue.PASSIVE;
    public static final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f54443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f54444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f54445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f54446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f54447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f54448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f54449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static in.swiggy.android.mxn.feature.instamart.a f54450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f54451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f54452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static WeakReference f54453m;
    public static final Handler n;
    public static final androidx.camera.camera2.internal.i o;
    public static volatile String p;
    public static volatile InstamartToolTipUrls q;
    public static volatile Pair r;
    public static volatile String s;
    public static volatile ValueSaverToolTipAssetUrls t;
    public static volatile String u;
    public static volatile InstamartToolTipUrls v;
    public static final Map w;

    static {
        ToolTipType toolTipType = ToolTipType.HANDPICKED;
        ToolTipType toolTipType2 = ToolTipType.GOURMET;
        ToolTipType toolTipType3 = ToolTipType.MAXSAVERR;
        ToolTipType toolTipType4 = ToolTipType.INSTARUSH;
        ToolTipType toolTipType5 = ToolTipType.SWITCH;
        b = kotlin.collections.a0.j(toolTipType, toolTipType2, toolTipType3, toolTipType4, toolTipType5);
        ToolTipClassification toolTipClassification = ToolTipClassification.INSTAMART;
        Boolean bool = Boolean.TRUE;
        f54443c = kotlin.collections.p0.i(new Pair(toolTipClassification, bool), new Pair(ToolTipClassification.FOOD_MENU, bool), new Pair(ToolTipClassification.FOOD_SEARCH, bool));
        f54444d = kotlin.collections.p0.i(new Pair(toolTipType, bool), new Pair(toolTipType2, bool), new Pair(toolTipType3, bool), new Pair(toolTipType4, bool), new Pair(ToolTipType.RE_X_PRESELECT_AWARENESS, bool), new Pair(ToolTipType.RE_X_PRESELECT_INTERACTION, bool), new Pair(ToolTipType.VALUESAVER, bool), new Pair(ToolTipType.MENU_DYNAMIC_FILTER, bool), new Pair(ToolTipType.SRP_FILTER, bool), new Pair(ToolTipType.MENU_SEARCH, bool), new Pair(toolTipType5, bool), new Pair(ToolTipType.FINAL_PRICE, bool));
        f54449i = true;
        f54451k = new Object();
        f54452l = new ArrayList();
        n = new Handler(Looper.getMainLooper());
        o = new androidx.camera.camera2.internal.i(26);
        w = kotlin.collections.p0.g(new Pair(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.HANDPICKED_XP_KEY, 720), new Pair("gourmet", 720), new Pair("maxsaverr", 720), new Pair("instarush", 720), new Pair("re_x_preselect_awareness", 624), new Pair("re_x_preselect_interaction", 624), new Pair("switch_background", 720), new Pair("switch_logo", 234));
    }

    public static boolean B(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        List listC = kotlin.collections.z.c(ToolTipType.VALUESAVER);
        Boolean bool = o1.f54402a;
        return o1.b(listC, sharedPreferences, iFeatureFlags, null) != null;
    }

    public static void C(ToolTipTargetData toolTipTargetData, Function1 function1, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        ToolTipType toolTipType;
        ToolTipType toolTipType2;
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        synchronized (f54451k) {
            if (toolTipTargetData != null) {
                try {
                    toolTipType = toolTipTargetData.f57105a;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                toolTipType = null;
            }
            boolean z = z(sharedPreferences, iFeatureFlags, toolTipType, toolTipTargetData != null ? toolTipTargetData.b : null);
            if (!f54445e && z) {
                f54445e = true;
                if (toolTipTargetData != null) {
                    f54447g = false;
                    if (function1 != null) {
                        function1.invoke(toolTipTargetData);
                    }
                }
                return;
            }
            if (toolTipTargetData != null && (toolTipType2 = toolTipTargetData.f57105a) != null) {
                f54444d.put(toolTipType2, Boolean.FALSE);
            }
        }
    }

    public static void D() {
        Activity activity;
        Window window;
        try {
            n.removeCallbacks(o);
            WeakReference weakReference = f54453m;
            if (weakReference != null && (activity = (Activity) weakReference.get()) != null && (window = activity.getWindow()) != null) {
                window.clearFlags(16);
            }
            f54453m = null;
        } catch (Exception unused) {
            f54453m = null;
        }
    }

    public static void E() {
        f54450j = null;
    }

    public static void a(View view) {
        Window window;
        if (f54449i) {
            try {
                D();
                Context context = view.getContext();
                context.getClass();
                Activity activityQ = com.facebook.appevents.internal.e.q(context);
                if (activityQ != null && (window = activityQ.getWindow()) != null) {
                    window.setFlags(16, 16);
                    f54453m = new WeakReference(activityQ);
                    Handler handler = n;
                    androidx.camera.camera2.internal.i iVar = o;
                    handler.removeCallbacks(iVar);
                    handler.postDelayed(iVar, 5000L);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static boolean b(CKToolTipType cKToolTipType) {
        ToolTipClassification toolTipClassification;
        cKToolTipType.getClass();
        int i2 = o.f54401a[cKToolTipType.ordinal()];
        if (i2 == 1 || i2 == 2) {
            toolTipClassification = ToolTipClassification.FOOD_MENU;
        } else if (i2 != 3) {
            toolTipClassification = i2 != 4 ? ToolTipClassification.INSTAMART : ToolTipClassification.FOOD_MENU;
        } else {
            toolTipClassification = ToolTipClassification.FOOD_SEARCH;
        }
        Object obj = f54443c.get(toolTipClassification);
        Object obj2 = Boolean.TRUE;
        if (!Intrinsics.e(obj, obj2)) {
            return false;
        }
        Object obj3 = f54444d.get(in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType));
        if (obj3 != null) {
            obj2 = obj3;
        }
        return ((Boolean) obj2).booleanValue();
    }

    public static boolean c(Rect rect) {
        synchronized (f54451k) {
            Iterator it = f54452l.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    Rect rect2 = new Rect();
                    view.getGlobalVisibleRect(rect2);
                    if (Rect.intersects(rect, rect2)) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static void d() {
        synchronized (f54451k) {
            f54452l.clear();
        }
    }

    public static boolean e() {
        return f54447g;
    }

    public static boolean f() {
        return f54446f;
    }

    public static List g(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        Set<String> stringSet = sharedPreferences.getStringSet("prefetched_menu_tooltip_asset_urls", null);
        if (stringSet == null) {
            stringSet = EmptySet.f87282a;
        }
        return CollectionsKt.E0(stringSet);
    }

    public static InstamartToolTipUrls h(SharedPreferences sharedPreferences) {
        String name;
        sharedPreferences.getClass();
        in.swiggy.android.dosplitbill.presentation.ui.c cVar = new in.swiggy.android.dosplitbill.presentation.ui.c(13);
        if (!com.facebook.appevents.j.O(sharedPreferences.getString("instamart_label_tooltip_use_v3_asset_urls", "true"), com.facebook.appevents.j.O("true", true))) {
            return i(sharedPreferences);
        }
        try {
            return j(sharedPreferences, cVar, in.swiggy.android.commons.utils.imageutil.g.f31991c);
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
            return i(sharedPreferences);
        }
    }

    public static InstamartToolTipUrls i(SharedPreferences sharedPreferences) {
        InstamartToolTipUrls instamartToolTipUrls;
        InstamartToolTipUrls instamartToolTipUrls2;
        String string = sharedPreferences.getString("instamart_label_tooltip_asset_urls_v2", "{\n        \"handpicked\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Gourmet/HANDPICKED_%20Souporno%20.png\",\n        \"gourmet\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Gourmet/gourmet%20full%20tooltip.png\",\n        \"maxsaverr\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Updated%20background.png\",\n        \"instarush\": \"https://instamart-media-assets.swiggy.com/image/tool_tip_deal_rush.png\",\n        \"re_x_preselect_awareness\": \"https://instamart-media-assets.swiggy.com/portal/static-assets/icons/im/rex/Final_before_selection.png\",\n        \"re_x_preselect_interaction\": \"https://instamart-media-assets.swiggy.com/portal/static-assets/icons/im/rex/Final_popup_on_selection.png\",\n        \"switch_background\": \"https://instamart-media-assets.swiggy.com/IM-Assets/Tooltips/Test/switch-unified-bg-webp.webp\",\n        \"switch_logo\": \"https://instamart-media-assets.swiggy.com/IM-PD-Assets/Switch/Switch%20Logo_White.png\"\n    }");
        if (string == null) {
            string = "{\n        \"handpicked\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Gourmet/HANDPICKED_%20Souporno%20.png\",\n        \"gourmet\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Gourmet/gourmet%20full%20tooltip.png\",\n        \"maxsaverr\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Updated%20background.png\",\n        \"instarush\": \"https://instamart-media-assets.swiggy.com/image/tool_tip_deal_rush.png\",\n        \"re_x_preselect_awareness\": \"https://instamart-media-assets.swiggy.com/portal/static-assets/icons/im/rex/Final_before_selection.png\",\n        \"re_x_preselect_interaction\": \"https://instamart-media-assets.swiggy.com/portal/static-assets/icons/im/rex/Final_popup_on_selection.png\",\n        \"switch_background\": \"https://instamart-media-assets.swiggy.com/IM-Assets/Tooltips/Test/switch-unified-bg-webp.webp\",\n        \"switch_logo\": \"https://instamart-media-assets.swiggy.com/IM-PD-Assets/Switch/Switch%20Logo_White.png\"\n    }";
        }
        if (string.equals(p) && (instamartToolTipUrls2 = q) != null) {
            return instamartToolTipUrls2;
        }
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            instamartToolTipUrls = (InstamartToolTipUrls) aVar.b("{\n        \"handpicked\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Gourmet/HANDPICKED_%20Souporno%20.png\",\n        \"gourmet\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Gourmet/gourmet%20full%20tooltip.png\",\n        \"maxsaverr\": \"https://instamart-media-assets.swiggy.com/InstamartAssets/Updated%20background.png\",\n        \"instarush\": \"https://instamart-media-assets.swiggy.com/image/tool_tip_deal_rush.png\",\n        \"re_x_preselect_awareness\": \"https://instamart-media-assets.swiggy.com/portal/static-assets/icons/im/rex/Final_before_selection.png\",\n        \"re_x_preselect_interaction\": \"https://instamart-media-assets.swiggy.com/portal/static-assets/icons/im/rex/Final_popup_on_selection.png\",\n        \"switch_background\": \"https://instamart-media-assets.swiggy.com/IM-Assets/Tooltips/Test/switch-unified-bg-webp.webp\",\n        \"switch_logo\": \"https://instamart-media-assets.swiggy.com/IM-PD-Assets/Switch/Switch%20Logo_White.png\"\n    }", InstamartToolTipUrls.Companion.serializer());
        } catch (Exception unused) {
            instamartToolTipUrls = new InstamartToolTipUrls("", "", "", "", "", "", "", "");
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            instamartToolTipUrls = new InstamartToolTipUrls(n(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.HANDPICKED_XP_KEY, instamartToolTipUrls.f57095a, jSONObject), n("gourmet", instamartToolTipUrls.b, jSONObject), n("maxsaverr", instamartToolTipUrls.f57096c, jSONObject), n("instarush", instamartToolTipUrls.f57097d, jSONObject), n("re_x_preselect_awareness", instamartToolTipUrls.f57098e, jSONObject), n("re_x_preselect_interaction", instamartToolTipUrls.f57099f, jSONObject), n("switch_background", instamartToolTipUrls.f57100g, jSONObject), n("switch_logo", instamartToolTipUrls.f57101h, jSONObject));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        p = string;
        q = instamartToolTipUrls;
        return instamartToolTipUrls;
    }

    public static InstamartToolTipUrls j(SharedPreferences sharedPreferences, in.swiggy.android.dosplitbill.presentation.ui.c cVar, String str) {
        JSONObject jSONObject;
        String string = sharedPreferences.getString("instamart_label_tooltip_asset_urls_v3", "{\n        \"handpicked\": \"InstamartAssets/Gourmet/HANDPICKED_%20Souporno%20.png\",\n        \"gourmet\": \"InstamartAssets/Gourmet/gourmet%20full%20tooltip.png\",\n        \"maxsaverr\": \"InstamartAssets/Updated%20background.png\",\n        \"instarush\": \"image/tool_tip_deal_rush.png\",\n        \"re_x_preselect_awareness\": \"portal/static-assets/icons/im/rex/Final_before_selection.png\",\n        \"re_x_preselect_interaction\": \"portal/static-assets/icons/im/rex/Final_popup_on_selection.png\",\n        \"switch_background\": \"IM-Assets/Tooltips/Test/switch-unified-bg-webp.webp\",\n        \"switch_logo\": \"IM-PD-Assets/Switch/Switch%20Logo_White.png\"\n    }");
        if (string == null) {
            string = "{\n        \"handpicked\": \"InstamartAssets/Gourmet/HANDPICKED_%20Souporno%20.png\",\n        \"gourmet\": \"InstamartAssets/Gourmet/gourmet%20full%20tooltip.png\",\n        \"maxsaverr\": \"InstamartAssets/Updated%20background.png\",\n        \"instarush\": \"image/tool_tip_deal_rush.png\",\n        \"re_x_preselect_awareness\": \"portal/static-assets/icons/im/rex/Final_before_selection.png\",\n        \"re_x_preselect_interaction\": \"portal/static-assets/icons/im/rex/Final_popup_on_selection.png\",\n        \"switch_background\": \"IM-Assets/Tooltips/Test/switch-unified-bg-webp.webp\",\n        \"switch_logo\": \"IM-PD-Assets/Switch/Switch%20Logo_White.png\"\n    }";
        }
        String strM = defpackage.w.m(str, CLConstants.SALT_DELIMETER, string);
        Pair pair = r;
        if (pair != null && Intrinsics.e(pair.f87263a, strM)) {
            return (InstamartToolTipUrls) pair.b;
        }
        JSONObject jSONObject2 = new JSONObject("{\n        \"handpicked\": \"InstamartAssets/Gourmet/HANDPICKED_%20Souporno%20.png\",\n        \"gourmet\": \"InstamartAssets/Gourmet/gourmet%20full%20tooltip.png\",\n        \"maxsaverr\": \"InstamartAssets/Updated%20background.png\",\n        \"instarush\": \"image/tool_tip_deal_rush.png\",\n        \"re_x_preselect_awareness\": \"portal/static-assets/icons/im/rex/Final_before_selection.png\",\n        \"re_x_preselect_interaction\": \"portal/static-assets/icons/im/rex/Final_popup_on_selection.png\",\n        \"switch_background\": \"IM-Assets/Tooltips/Test/switch-unified-bg-webp.webp\",\n        \"switch_logo\": \"IM-PD-Assets/Switch/Switch%20Logo_White.png\"\n    }");
        try {
            jSONObject = new JSONObject(string);
        } catch (Exception unused) {
            jSONObject = jSONObject2;
        }
        InstamartToolTipUrls instamartToolTipUrls = new InstamartToolTipUrls(k(jSONObject, jSONObject2, cVar, in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.HANDPICKED_XP_KEY), k(jSONObject, jSONObject2, cVar, "gourmet"), k(jSONObject, jSONObject2, cVar, "maxsaverr"), k(jSONObject, jSONObject2, cVar, "instarush"), k(jSONObject, jSONObject2, cVar, "re_x_preselect_awareness"), k(jSONObject, jSONObject2, cVar, "re_x_preselect_interaction"), k(jSONObject, jSONObject2, cVar, "switch_background"), k(jSONObject, jSONObject2, cVar, "switch_logo"));
        r = new Pair(strM, instamartToolTipUrls);
        return instamartToolTipUrls;
    }

    public static final String k(JSONObject jSONObject, JSONObject jSONObject2, in.swiggy.android.dosplitbill.presentation.ui.c cVar, String str) {
        String strOptString = jSONObject2.optString(str);
        strOptString.getClass();
        String strN = n(str, strOptString, jSONObject);
        Integer num = (Integer) w.get(str);
        int iIntValue = num != null ? num.intValue() : 720;
        String string = StringsKt.u0(strN).toString();
        if (string.length() == 0) {
            return "";
        }
        return kotlin.text.x.x(string, "http", true) ? string : (String) cVar.invoke(StringsKt.z0(string, IOUtils.DIR_SEPARATOR_UNIX), Integer.valueOf(iIntValue));
    }

    public static InstamartToolTipUrls l(SharedPreferences sharedPreferences) {
        InstamartToolTipUrls instamartToolTipUrls;
        InstamartToolTipUrls instamartToolTipUrls2;
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("instamart_tooltip_cta_deeplinks", "{\n        \"handpicked\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true\\u0026customerPage=STORES_MxN_3\\u0026layoutId=5984\\u0026launch_discovery_wrapper_fragment=true\",\n        \"gourmet\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true&layoutId=12276&customerPage=STORES_MxN_52\",\n        \"maxsaverr\": \"\",\n        \"instarush\": \"\",\n        \"re_x_preselect_awareness\": \"\",\n        \"re_x_preselect_interaction\": \"\"\n    }");
        if (string == null) {
            string = "{\n        \"handpicked\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true\\u0026customerPage=STORES_MxN_3\\u0026layoutId=5984\\u0026launch_discovery_wrapper_fragment=true\",\n        \"gourmet\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true&layoutId=12276&customerPage=STORES_MxN_52\",\n        \"maxsaverr\": \"\",\n        \"instarush\": \"\",\n        \"re_x_preselect_awareness\": \"\",\n        \"re_x_preselect_interaction\": \"\"\n    }";
        }
        if (string.equals(u) && (instamartToolTipUrls2 = v) != null) {
            return instamartToolTipUrls2;
        }
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            instamartToolTipUrls = (InstamartToolTipUrls) aVar.b(string, InstamartToolTipUrls.Companion.serializer());
        } catch (Exception e2) {
            e2.printStackTrace();
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            aVar2.getClass();
            instamartToolTipUrls = (InstamartToolTipUrls) aVar2.b("{\n        \"handpicked\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true\\u0026customerPage=STORES_MxN_3\\u0026layoutId=5984\\u0026launch_discovery_wrapper_fragment=true\",\n        \"gourmet\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true&layoutId=12276&customerPage=STORES_MxN_52\",\n        \"maxsaverr\": \"\",\n        \"instarush\": \"\",\n        \"re_x_preselect_awareness\": \"\",\n        \"re_x_preselect_interaction\": \"\"\n    }", InstamartToolTipUrls.Companion.serializer());
        }
        u = string;
        v = instamartToolTipUrls;
        return instamartToolTipUrls;
    }

    public static ToolTipTargetData m(List list, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        list.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        Boolean bool = o1.f54402a;
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            arrayList.add(new Pair((ToolTipTargetData) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        List listS0 = CollectionsKt.s0(new androidx.camera.core.streamsharing.a(new n1(1), 12), arrayList);
        ArrayList<ToolTipTargetData> arrayList2 = new ArrayList(kotlin.collections.b0.q(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            arrayList2.add((ToolTipTargetData) ((Pair) it.next()).f87263a);
        }
        for (ToolTipTargetData toolTipTargetData : arrayList2) {
            if (o1.f(sharedPreferences, iFeatureFlags, toolTipTargetData.f57105a, toolTipTargetData.b)) {
                return toolTipTargetData;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public static String n(String str, String str2, JSONObject jSONObject) {
        String str3;
        String name;
        try {
            if (jSONObject.has(str)) {
                Object obj = jSONObject.get(str);
                if (Intrinsics.e(obj, JSONObject.NULL) || !(obj instanceof String)) {
                    str3 = str2;
                } else {
                    str3 = (String) obj;
                }
            } else {
                str3 = str2;
            }
        } catch (Exception unused) {
        }
        if (u.class.isAnonymousClass()) {
            name = u.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = u.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        StringBuilder sbW = defpackage.w.w("key = ", str, ", value = ", str3, ", \ndefault = ");
        sbW.append(str2);
        sbW.append(", \njson = ");
        sbW.append(jSONObject);
        in.swiggy.android.commons.utils.w.e(name, sbW.toString());
        return str3;
    }

    public static ValueSaverToolTipAssetUrls o(SharedPreferences sharedPreferences) {
        ValueSaverToolTipAssetUrls valueSaverToolTipAssetUrls;
        ValueSaverToolTipAssetUrls valueSaverToolTipAssetUrls2;
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("value_saver_tooltip_asset_urls", "{\n        \"bg_one\": \"Maxx_Saver/popup/Tooltip_OneBG.png\",\n        \"logo_one\": \"Maxx_Saver/popup/Tooltip_ONE_LOGO.png\",\n        \"bg_one_black\": \"Maxx_Saver/popup/Tooltip_OneBLCKBG.png\",\n        \"logo_one_black\": \"Maxx_Saver/popup/Tooltip_ONEBLCK_LOGO_v2.png\"\n    }");
        if (string == null) {
            string = "{\n        \"bg_one\": \"Maxx_Saver/popup/Tooltip_OneBG.png\",\n        \"logo_one\": \"Maxx_Saver/popup/Tooltip_ONE_LOGO.png\",\n        \"bg_one_black\": \"Maxx_Saver/popup/Tooltip_OneBLCKBG.png\",\n        \"logo_one_black\": \"Maxx_Saver/popup/Tooltip_ONEBLCK_LOGO_v2.png\"\n    }";
        }
        if (string.equals(s) && (valueSaverToolTipAssetUrls2 = t) != null) {
            return valueSaverToolTipAssetUrls2;
        }
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            valueSaverToolTipAssetUrls = (ValueSaverToolTipAssetUrls) aVar.b(string, ValueSaverToolTipAssetUrls.Companion.serializer());
        } catch (Exception e2) {
            e2.printStackTrace();
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            aVar2.getClass();
            valueSaverToolTipAssetUrls = (ValueSaverToolTipAssetUrls) aVar2.b("{\n        \"bg_one\": \"Maxx_Saver/popup/Tooltip_OneBG.png\",\n        \"logo_one\": \"Maxx_Saver/popup/Tooltip_ONE_LOGO.png\",\n        \"bg_one_black\": \"Maxx_Saver/popup/Tooltip_OneBLCKBG.png\",\n        \"logo_one_black\": \"Maxx_Saver/popup/Tooltip_ONEBLCK_LOGO_v2.png\"\n    }", ValueSaverToolTipAssetUrls.Companion.serializer());
        }
        s = string;
        t = valueSaverToolTipAssetUrls;
        return valueSaverToolTipAssetUrls;
    }

    public static void p() {
        f54446f = true;
    }

    public static void q() {
        f54447g = true;
        in.swiggy.android.mxn.feature.instamart.a aVar = f54450j;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static void r(Context context, SharedPreferences sharedPreferences, List list) {
        sharedPreferences.getClass();
        list.getClass();
        if (context == null) {
            return;
        }
        try {
            androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
            kotlinx.coroutines.n.w(qVarA, null, null, new InstamartLabelTooltipUtils$preloadMenuFilterTooltipAssets$1(list, context, Collections.synchronizedList(CollectionsKt.G0(g(sharedPreferences))), qVarA, sharedPreferences, new AtomicInteger(0), null), 3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void s(Context context, SharedPreferences sharedPreferences, List list) {
        sharedPreferences.getClass();
        list.getClass();
        if (context == null) {
            return;
        }
        try {
            androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
            Set<String> stringSet = sharedPreferences.getStringSet("prefetched_menu_search_tooltip_asset_urls", null);
            if (stringSet == null) {
                stringSet = EmptySet.f87282a;
            }
            kotlinx.coroutines.n.w(qVarA, null, null, new InstamartLabelTooltipUtils$preloadMenuSearchTooltipAssets$1(list, context, Collections.synchronizedList(CollectionsKt.G0(CollectionsKt.E0(stringSet))), qVarA, sharedPreferences, new AtomicInteger(0), null), 3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void t(Context context, SharedPreferences sharedPreferences, List list) {
        sharedPreferences.getClass();
        list.getClass();
        if (context == null) {
            return;
        }
        try {
            androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
            Set<String> stringSet = sharedPreferences.getStringSet("prefetched_search_tooltip_asset_urls", null);
            if (stringSet == null) {
                stringSet = EmptySet.f87282a;
            }
            kotlinx.coroutines.n.w(qVarA, null, null, new InstamartLabelTooltipUtils$preloadSearchFilterTooltipAssets$1(list, context, Collections.synchronizedList(CollectionsKt.G0(CollectionsKt.E0(stringSet))), qVarA, sharedPreferences, new AtomicInteger(0), null), 3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void u(Context context, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        Context applicationContext;
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a), null, null, new InstamartLabelTooltipUtils$preloadTooltipAssets$1(sharedPreferences, iFeatureFlags, applicationContext, null), 3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void v(Context context, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, boolean z, in.swiggy.android.commonsui.utils.dls.a aVar) {
        kVar.getClass();
        sharedPreferences.getClass();
        if (context == null) {
            return;
        }
        try {
            androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.o0.f88175a);
            o(sharedPreferences);
            kotlinx.coroutines.n.w(qVarA, null, null, new InstamartLabelTooltipUtils$preloadValueSaverTooltipAssets$1$1(kVar, sharedPreferences, z, aVar, context, qVarA, null), 3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void w(in.swiggy.android.mxn.feature.instamart.a aVar) {
        f54450j = aVar;
    }

    public static void x() {
        f54445e = false;
    }

    public static void y(List list) {
        list.getClass();
        synchronized (f54451k) {
            try {
                List listE0 = CollectionsKt.E0(CollectionsKt.H0(list));
                ArrayList arrayList = f54452l;
                List list2 = listE0;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new WeakReference((View) it.next()));
                }
                arrayList.addAll(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean z(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, ToolTipType toolTipType, String str) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        if (toolTipType != null) {
            Boolean bool = o1.f54402a;
            return o1.f(sharedPreferences, iFeatureFlags, toolTipType, str);
        }
        List listJ = kotlin.collections.a0.j(ToolTipType.MAXSAVERR, ToolTipType.INSTARUSH, ToolTipType.GOURMET, ToolTipType.HANDPICKED);
        Boolean bool2 = o1.f54402a;
        return o1.b(listJ, sharedPreferences, iFeatureFlags, str) != null;
    }
}
