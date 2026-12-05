package in.swiggy.android.perfkit.jankstats.internal;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.camera.camera2.internal.f2;
import androidx.compose.runtime.snapshots.h0;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.a1;
import androidx.metrics.performance.l;
import androidx.work.impl.model.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.compose.screen.host.w7;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.perfkit.recyclerview.f f61894a;
    public final in.swiggy.android.accounts.fragmentservices.impl.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.nux.login.b f61895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.perfkit.utils.b f61897e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f61900h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f61905m;
    public in.swiggy.android.nux.login.b t;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f61898f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f61899g = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f61901i = new LinkedHashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f61902j = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f61903k = new LinkedHashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f61904l = new LinkedHashSet();
    public final Handler n = new Handler(Looper.getMainLooper());
    public final String o = "fragment_visible";
    public final String p = "fragment_activity";
    public final String q = "fragment_tag";
    public final String r = "fragment_screen_name";
    public final HashMap s = new HashMap();
    public final Lazy u = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 11));

    public i(in.swiggy.android.perfkit.recyclerview.f fVar, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.nux.login.b bVar, boolean z, in.swiggy.android.perfkit.utils.b bVar2) {
        this.f61894a = fVar;
        this.b = eVar;
        this.f61895c = bVar;
        this.f61896d = z;
        this.f61897e = bVar2;
    }

    public static MapBuilder E(h hVar, long j2) {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("screen_owner", hVar.b);
        mapBuilder.put("jank_host_activity_name", hVar.f61886c);
        mapBuilder.put("screen_key_source", hVar.f61887d);
        mapBuilder.put("render_phase", FirebaseAnalytics.Param.CONTENT);
        mapBuilder.put("screen_duration_ms", Long.valueOf(j2));
        mapBuilder.put("surface_type", hVar.f61888e);
        String str = hVar.f61890g;
        if (str != null) {
            mapBuilder.put("screen_instance_key", str);
        }
        String str2 = hVar.f61891h;
        if (str2 != null) {
            mapBuilder.put("repro_deeplink", str2);
        }
        Boolean bool = hVar.f61889f;
        if (bool != null) {
            mapBuilder.put("compose_show_chrome", bool);
        }
        Map map = hVar.f61892i;
        if (map.isEmpty()) {
            map = null;
        }
        if (map != null) {
            mapBuilder.put("jank_screen_attributes", map);
        }
        return mapBuilder.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h b(Fragment fragment) {
        in.swiggy.android.perfkit.jankstats.d dVar;
        String str;
        String str2;
        Object failure;
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
            dVar = (in.swiggy.android.perfkit.jankstats.d) in.swiggy.android.perfkit.jankstats.b.b.get(in.swiggy.android.perfkit.jankstats.b.c(activity));
        } else {
            dVar = null;
        }
        String strK = k(fragment);
        Map mapC = dVar != null ? dVar.b : null;
        if (mapC == null) {
            mapC = p0.c();
        }
        LinkedHashMap linkedHashMapK = p0.k(mapC, fragment instanceof in.swiggy.android.perfkit.jankstats.e ? androidx.compose.ui.unit.a.q("surface_type", "compose") : p0.c());
        if (strK == null) {
            String strF = dVar != null ? dVar.f61872a : null;
            if (strF == null) {
                strF = f(fragment);
            }
            str = strF;
        } else {
            str = strK;
        }
        String simpleName = fragment.getClass().getSimpleName();
        FragmentActivity activity2 = fragment.getActivity();
        String simpleName2 = activity2 != null ? activity2.getClass().getSimpleName() : "unknown_activity";
        if (strK != null) {
            str2 = "provider";
        } else {
            str2 = dVar != null ? dVar.f61873c : "fragment_class";
        }
        String str3 = str2;
        in.swiggy.android.perfkit.jankstats.g gVar = fragment instanceof in.swiggy.android.perfkit.jankstats.g ? (in.swiggy.android.perfkit.jankstats.g) fragment : null;
        try {
            kotlin.k kVar = Result.b;
            failure = p0.c();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object objC = p0.c();
        if (failure instanceof Result.Failure) {
            failure = objC;
        }
        return c(str, simpleName, simpleName2, str3, linkedHashMapK, gVar, (Map) failure, g(fragment));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public static h c(String str, String str2, String str3, String str4, Map map, in.swiggy.android.perfkit.jankstats.g gVar, Map map2, String str5) {
        Object failure;
        String strE0;
        Object failure2;
        Object failure3;
        Object failure4;
        Object obj = map.get("surface_type");
        String str6 = null;
        str6 = null;
        str6 = null;
        str6 = null;
        str6 = null;
        String str7 = obj instanceof String ? (String) obj : null;
        if (str7 == null) {
            str7 = "view";
        } else {
            if (!str7.equals("compose")) {
                str7 = null;
            }
            if (str7 == null) {
                str7 = "view";
            }
        }
        String str8 = str7;
        try {
            kotlin.k kVar = Result.b;
            failure = gVar != null ? gVar.k0() : null;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        boolean z = failure instanceof Result.Failure;
        Object obj2 = failure;
        if (z) {
            obj2 = null;
        }
        String str9 = (String) obj2;
        Object obj3 = map.get("compose_show_chrome");
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        Boolean bool2 = (bool == null || !str8.equals("compose")) ? null : bool;
        if (gVar != null) {
            try {
                strE0 = gVar.E0();
            } catch (Throwable th2) {
                kotlin.k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
        } else {
            strE0 = null;
        }
        failure2 = strE0;
        boolean z2 = failure2 instanceof Result.Failure;
        Object obj4 = failure2;
        if (z2) {
            obj4 = null;
        }
        String str10 = (String) obj4;
        if (str10 == null) {
            Object obj5 = map.get("screen_instance_key");
            str10 = obj5 instanceof String ? (String) obj5 : null;
        }
        Set set = in.swiggy.android.perfkit.jankstats.j.f61909a;
        String str11 = (str10 == null || !androidx.compose.ui.unit.a.C("[A-Za-z0-9:_-]{1,80}", str10)) ? null : str10;
        if (str9 == null) {
            Object obj6 = map.get("repro_deeplink");
            str9 = obj6 instanceof String ? (String) obj6 : null;
            if (str9 == null) {
                str9 = str5;
            }
        }
        if (str9 != null) {
            if (StringsKt.T(str9)) {
                str9 = null;
            }
            if (str9 != null) {
                try {
                    String strN0 = StringsKt.n0(str9, '#');
                    String strN1 = StringsKt.n0(strN0, '?');
                    URI uri = new URI(strN1);
                    String scheme = uri.getScheme();
                    if (scheme != null && !StringsKt.T(scheme) && uri.getUserInfo() == null) {
                        List listD0 = StringsKt.d0(StringsKt.i0('?', strN0, ""), new char[]{'&'});
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj7 : listD0) {
                            if (!StringsKt.T((String) obj7)) {
                                arrayList.add(obj7);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (String str12 : arrayList) {
                            String strN2 = StringsKt.n0(str12, '=');
                            try {
                                kotlin.k kVar4 = Result.b;
                                failure4 = URLDecoder.decode(strN2, StandardCharsets.UTF_8.name());
                            } catch (Throwable th3) {
                                kotlin.k kVar5 = Result.b;
                                failure4 = new Result.Failure(th3);
                            }
                            boolean z3 = failure4 instanceof Result.Failure;
                            Object obj8 = failure4;
                            if (z3) {
                                obj8 = null;
                            }
                            String str13 = (String) obj8;
                            if (str13 == null) {
                                str12 = null;
                            } else {
                                Set set2 = in.swiggy.android.perfkit.jankstats.j.f61909a;
                                String lowerCase = str13.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (!set2.contains(lowerCase)) {
                                    str12 = null;
                                }
                            }
                            if (str12 != null) {
                                arrayList2.add(str12);
                            }
                        }
                        List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(10), arrayList2);
                        String str14 = listS0.isEmpty() ? strN1 : strN1 + "?" + CollectionsKt.b0(listS0, "&", null, null, null, 62);
                        int length = str14.length();
                        failure3 = str14;
                        if (length > 512) {
                            failure3 = null;
                        }
                        kotlin.k kVar6 = Result.b;
                        str6 = (String) (failure3 instanceof Result.Failure ? null : failure3);
                    }
                } catch (Throwable th4) {
                    kotlin.k kVar7 = Result.b;
                    failure3 = new Result.Failure(th4);
                }
            }
        }
        return new h(str, str2, str3, str4, str8, bool2, str11, str6, in.swiggy.android.perfkit.jankstats.j.a(map2), str5 == null ? "" : str5);
    }

    public static String f(Fragment fragment) {
        String simpleName = fragment.getClass().getSimpleName();
        if (StringsKt.T(simpleName)) {
            simpleName = "unknown";
        }
        return "fragment/" + ((Object) simpleName);
    }

    public static String g(Fragment fragment) {
        Object failure;
        Intent intent;
        try {
            kotlin.k kVar = Result.b;
            Bundle arguments = fragment.getArguments();
            if (arguments == null || (failure = arguments.getString("deeplink")) == null) {
                failure = arguments != null ? arguments.getString("launchReferrer") : null;
                if (failure == null) {
                    failure = arguments != null ? arguments.getString("deeplink_uri") : null;
                    if (failure == null) {
                        failure = arguments != null ? arguments.getString("orignal_deeplink") : null;
                        if (failure == null) {
                            FragmentActivity activity = fragment.getActivity();
                            failure = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getDataString();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (String) (failure instanceof Result.Failure ? null : failure);
    }

    public static String i(Fragment fragment) {
        return androidx.compose.ui.unit.a.i(System.identityHashCode(fragment), fragment.getClass().getName(), "_");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String k(Fragment fragment) {
        Object failure;
        in.swiggy.android.perfkit.jankstats.f fVar = fragment instanceof in.swiggy.android.perfkit.jankstats.f ? (in.swiggy.android.perfkit.jankstats.f) fragment : null;
        if (fVar == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = fVar.j();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str = (String) failure;
        if (str == null || StringsKt.T(str) || str.equals("BaseFragment")) {
            return null;
        }
        return str;
    }

    public static String m(Fragment fragment) {
        String str;
        String strK = k(fragment);
        if (strK != null) {
            return strK;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
            in.swiggy.android.perfkit.jankstats.d dVar = (in.swiggy.android.perfkit.jankstats.d) in.swiggy.android.perfkit.jankstats.b.b.get(in.swiggy.android.perfkit.jankstats.b.c(activity));
            if (dVar != null && (str = dVar.f61872a) != null) {
                return str;
            }
        }
        return f(fragment);
    }

    public static boolean n(FragmentManager fragmentManager) {
        List<Fragment> fragments = fragmentManager.getFragments();
        fragments.getClass();
        List<Fragment> list = fragments;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Fragment fragment : list) {
            if (fragment.isAdded() && !fragment.isRemoving()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean o(Fragment fragment) {
        org.jose4j.jwa.e m2;
        Boolean bool = null;
        in.swiggy.android.perfkit.utils.a aVar = fragment instanceof in.swiggy.android.perfkit.utils.a ? (in.swiggy.android.perfkit.utils.a) fragment : null;
        if (aVar != null && (m2 = aVar.getC0()) != null) {
            bool = (Boolean) m2.f90187d;
        }
        return (fragment.getView() == null || !fragment.isAdded() || !fragment.isResumed() || fragment.isHidden() || fragment.isDetached() || fragment.isRemoving() || Intrinsics.e(bool, Boolean.FALSE)) ? false : true;
    }

    public static boolean p(Fragment fragment) {
        if (fragment instanceof DialogFragment) {
            return true;
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        childFragmentManager.getClass();
        if (!w(childFragmentManager).equals(d.f61882a)) {
            return false;
        }
        FragmentManager childFragmentManager2 = fragment.getChildFragmentManager();
        childFragmentManager2.getClass();
        return !n(childFragmentManager2);
    }

    public static g w(FragmentManager fragmentManager) {
        fragmentManager.getClass();
        List<Fragment> fragments = fragmentManager.getFragments();
        fragments.getClass();
        Iterator it = new s0(fragments).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((h0) it).b;
            boolean zHasPrevious = listIterator.hasPrevious();
            d dVar = d.f61882a;
            if (!zHasPrevious) {
                return dVar;
            }
            Fragment fragment = (Fragment) listIterator.previous();
            if (fragment.isResumed() && !fragment.isHidden() && o(fragment)) {
                if (fragment instanceof DialogFragment) {
                    return new f(fragment);
                }
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                g gVarW = w(childFragmentManager);
                if (gVarW instanceof f) {
                    return gVarW;
                }
                e eVar = e.f61883a;
                if (!gVarW.equals(eVar)) {
                    if (!gVarW.equals(dVar)) {
                        p.j();
                        return null;
                    }
                    FragmentManager childFragmentManager2 = fragment.getChildFragmentManager();
                    childFragmentManager2.getClass();
                    if (!n(childFragmentManager2)) {
                        return new f(fragment);
                    }
                }
                return eVar;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(Activity activity) {
        k kVar;
        String strConcat;
        String str;
        Object failure;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strA = in.swiggy.android.perfkit.jankstats.b.a(activity);
        LinkedHashMap linkedHashMap = this.f61902j;
        if (linkedHashMap.containsKey(strA) || (kVar = (k) this.f61898f.get(strA)) == null) {
            return;
        }
        long j2 = this.f61905m + 1;
        this.f61905m = j2;
        String str2 = strA + ":" + j2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        in.swiggy.android.perfkit.jankstats.d dVar = (in.swiggy.android.perfkit.jankstats.d) in.swiggy.android.perfkit.jankstats.b.b.get(in.swiggy.android.perfkit.jankstats.b.c(activity));
        if (dVar == null || (strConcat = dVar.f61872a) == null) {
            strConcat = "activity/".concat(activity.getClass().getSimpleName());
        }
        String str3 = strConcat;
        String simpleName = activity.getClass().getSimpleName();
        String simpleName2 = activity.getClass().getSimpleName();
        if (dVar == null || (str = dVar.f61873c) == null) {
            str = "activity_class";
        }
        String str4 = str;
        Map mapC = dVar != null ? dVar.b : null;
        if (mapC == null) {
            mapC = p0.c();
        }
        Map map = mapC;
        in.swiggy.android.perfkit.jankstats.g gVar = activity instanceof in.swiggy.android.perfkit.jankstats.g ? (in.swiggy.android.perfkit.jankstats.g) activity : null;
        try {
            kotlin.k kVar2 = Result.b;
            failure = p0.c();
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Object objC = p0.c();
        if (failure instanceof Result.Failure) {
            failure = objC;
        }
        Map map2 = (Map) failure;
        Intent intent = activity.getIntent();
        linkedHashMap.put(strA, new b(str2, jUptimeMillis, c(str3, simpleName, simpleName2, str4, map, gVar, map2, intent != null ? intent.getDataString() : null)));
        try {
            View decorView = activity.getWindow().getDecorView();
            decorView.getClass();
            View rootView = decorView.getRootView();
            Object tag = rootView.getTag(l.metricsStateHolder);
            if (tag == null) {
                tag = new androidx.metrics.performance.j();
                rootView.setTag(l.metricsStateHolder, tag);
            }
            f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
            if (f2Var != null) {
                f2Var.c0("jank_visit_token", str2);
            }
            kVar.b.set(new j(str2));
            if (eVar != null && ((in.swiggy.android.perfkit.memory.d) eVar.f29599d).f61930a) {
                AtomicReference atomicReference = (AtomicReference) eVar.f29600e;
                Runtime runtime = Runtime.getRuntime();
                atomicReference.set(new in.swiggy.android.perfkit.memory.c(strA, (runtime.totalMemory() - runtime.freeMemory()) / FileUtils.ONE_MB));
            }
            n.K(kVar.f61908c, true);
            in.swiggy.android.perfkit.utils.b bVar2 = this.f61897e;
            if (bVar2 != null) {
                bVar2.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for activity: ".concat(activity.getClass().getSimpleName()));
            }
        } catch (Exception e2) {
            linkedHashMap.remove(strA);
            kVar.a(str2);
            if (eVar != null) {
                eVar.m(strA);
            }
            q("activity_tracking_start_failed", PerfkitLogLevel.ERROR, "Activity tracking start failed safely", activity.getClass().getSimpleName(), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fc A[Catch: Exception -> 0x021d, TryCatch #1 {Exception -> 0x021d, blocks: (B:95:0x01d8, B:98:0x01e5, B:100:0x01fc, B:101:0x0206), top: B:183:0x01d8 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x020c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0215  */
    /* JADX WARN: Code duplicated, block: B:109:0x0219 A[Catch: Exception -> 0x0212, TRY_LEAVE, TryCatch #9 {Exception -> 0x0212, blocks: (B:104:0x020e, B:109:0x0219), top: B:198:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0221  */
    /* JADX WARN: Code duplicated, block: B:116:0x0229 A[Catch: Exception -> 0x0262, TRY_LEAVE, TryCatch #8 {Exception -> 0x0262, blocks: (B:114:0x0223, B:116:0x0229), top: B:196:0x0223 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0240 A[Catch: Exception -> 0x0246, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x024b A[Catch: Exception -> 0x0246, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0257 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x0266 A[Catch: Exception -> 0x0246, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0275 A[Catch: Exception -> 0x0246, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0285 A[Catch: Exception -> 0x0246, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0297 A[Catch: Exception -> 0x0246, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x029d  */
    /* JADX WARN: Code duplicated, block: B:147:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cd A[Catch: Exception -> 0x0246, TRY_LEAVE, TryCatch #6 {Exception -> 0x0246, blocks: (B:120:0x0238, B:122:0x0240, B:126:0x024b, B:127:0x024e, B:130:0x0259, B:135:0x0266, B:137:0x0275, B:138:0x027f, B:140:0x0285, B:142:0x0297, B:145:0x029f, B:148:0x02ac, B:149:0x02b4, B:151:0x02cd), top: B:193:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:160:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:162:0x0308  */
    /* JADX WARN: Code duplicated, block: B:165:0x0318  */
    /* JADX WARN: Code duplicated, block: B:168:0x031f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0326  */
    /* JADX WARN: Code duplicated, block: B:172:0x032d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0335  */
    /* JADX WARN: Code duplicated, block: B:178:0x033e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0111  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0129  */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x0183 A[Catch: Exception -> 0x01a9, TRY_LEAVE, TryCatch #3 {Exception -> 0x01a9, blocks: (B:73:0x017a, B:76:0x0183), top: B:187:0x017a }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e0 A[Catch: Exception -> 0x01c6, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x01c6, blocks: (B:78:0x01a0, B:88:0x01c0, B:97:0x01e0), top: B:194:0x01a0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B(Fragment fragment) throws Throwable {
        FragmentActivity fragmentActivity;
        Object failure;
        k kVar;
        k kVar2;
        WeakReference weakReference;
        Fragment fragment2;
        String str;
        in.swiggy.android.perfkit.recyclerview.f fVar;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar;
        String str2;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar2;
        String str3;
        b bVar;
        View viewJ;
        WeakReference weakReference2;
        Fragment fragment3;
        View rootView;
        Object tag;
        f2 f2Var;
        String strC;
        b bVar2;
        View viewJ2;
        View rootView2;
        Object tag2;
        f2 f2Var2;
        ComponentName componentName;
        String shortClassName;
        String tag3;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar3;
        b bVar3;
        k kVar3;
        View rootView3;
        Object tag4;
        f2 f2Var3;
        String strI = i(fragment);
        h hVarB = b(fragment);
        String str4 = hVarB.f61888e;
        String str5 = hVarB.f61885a;
        in.swiggy.android.perfkit.utils.b bVar4 = this.f61897e;
        if (bVar4 != null) {
            bVar4.b(PerfkitLogLevel.DEBUG, "Starting monitoring for fragment: ".concat(str5));
        }
        if (!o(fragment)) {
            if (bVar4 != null) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Fragment not valid for tracking: ".concat(str5));
                return;
            }
            return;
        }
        if (!p(fragment)) {
            if (bVar4 != null) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Not a screen-level fragment, skipping: ".concat(str5));
                return;
            }
            return;
        }
        WeakReference weakReference3 = this.f61900h;
        Fragment fragment4 = weakReference3 != null ? (Fragment) weakReference3.get() : null;
        LinkedHashMap linkedHashMap = this.f61902j;
        if (fragment4 == fragment && linkedHashMap.containsKey(strI)) {
            if (bVar4 != null) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Fragment already being tracked: ".concat(str5));
                return;
            }
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        boolean z = fragment instanceof DialogFragment;
        LinkedHashMap linkedHashMap2 = this.f61898f;
        if (z) {
            String strI2 = i(fragment);
            LinkedHashMap linkedHashMap3 = this.f61899g;
            c cVar = (c) linkedHashMap3.get(strI2);
            if (cVar != null) {
                kVar2 = cVar.f61881c;
            } else {
                Dialog dialog = ((DialogFragment) fragment).getDialog();
                Window window = dialog != null ? dialog.getWindow() : null;
                if (window == null) {
                    fragmentActivity = activity;
                    kVar = null;
                } else {
                    try {
                        kotlin.k kVar4 = Result.b;
                        k kVar5 = new k(window, (a) this.u.getF87262a());
                        fragmentActivity = activity;
                        try {
                            n.K(kVar5.f61908c, false);
                            in.swiggy.android.perfkit.jankstats.b bVar5 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                            linkedHashMap3.put(strI2, new c(in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity), window, kVar5));
                            failure = kVar5;
                        } catch (Throwable th) {
                            th = th;
                            kotlin.k kVar6 = Result.b;
                            failure = new Result.Failure(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fragmentActivity = activity;
                    }
                    Throwable thA = Result.a(failure);
                    Object obj = failure;
                    if (thA != null) {
                        if (bVar4 != null) {
                            bVar4.b(PerfkitLogLevel.WARN, androidx.camera.camera2.internal.l.q("Dialog window is not ready for ", m(fragment), " (", thA.getClass().getSimpleName(), ")"));
                        }
                        obj = null;
                    }
                    kVar = (k) obj;
                }
            }
            if (kVar == null) {
                if (bVar4 != null) {
                    bVar4.b(PerfkitLogLevel.DEBUG, "Tracking window is not ready for fragment: ".concat(str5));
                    return;
                }
                return;
            }
            weakReference = this.f61900h;
            if (weakReference != null) {
                fragment2 = (Fragment) weakReference.get();
            } else {
                fragment2 = null;
            }
            if (fragment2 != null && !fragment2.equals(fragment)) {
                if (bVar4 != null) {
                    bVar4.b(PerfkitLogLevel.DEBUG, w.n("Switching from ", m(fragment2), " to ", str5));
                }
                D(fragment2);
            }
            long j2 = this.f61905m + 1;
            this.f61905m = j2;
            str = strI + ":" + j2;
            linkedHashMap.put(strI, new b(str, SystemClock.uptimeMillis(), hVarB));
            String str6 = "jank_visit_token";
            fVar = this.f61894a;
            eVar = this.b;
            if (eVar != null) {
                str2 = "jank_visit_token";
                if (!str4.equals("compose")) {
                    fVar.i(fragment, str5, hVarB.f61893j);
                }
                in.swiggy.android.perfkit.jankstats.b bVar6 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                strC = in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity);
                bVar2 = (b) linkedHashMap.remove(strC);
                if (bVar2 != null) {
                    kVar3 = (k) linkedHashMap2.get(strC);
                    if (kVar3 != null) {
                        kVar3.a(bVar2.f61878a);
                    }
                    View decorView = fragmentActivity.getWindow().getDecorView();
                    decorView.getClass();
                    rootView3 = decorView.getRootView();
                    tag4 = rootView3.getTag(l.metricsStateHolder);
                    if (tag4 == null) {
                        tag4 = new androidx.metrics.performance.j();
                        rootView3.setTag(l.metricsStateHolder, tag4);
                    }
                    f2Var3 = ((androidx.metrics.performance.j) tag4).f10936a;
                    if (f2Var3 != null) {
                        str3 = str2;
                        f2Var3.d0(str3);
                    } else {
                        str3 = str2;
                    }
                    if (eVar != null) {
                        eVar.m(strC);
                    }
                } else {
                    str3 = str2;
                }
                viewJ2 = j(fragment);
                if (viewJ2 != null) {
                    eVar3 = eVar;
                    q("fragment_view_disappeared", PerfkitLogLevel.WARN, "Fragment view disappeared before tracking started", str5, null);
                    bVar3 = (b) linkedHashMap.remove(strI);
                    if (bVar3 != null) {
                        kVar.a(bVar3.f61878a);
                    }
                    if (eVar3 != null) {
                        eVar3.m(strI);
                    }
                    u(strI);
                    if (str4.equals("compose")) {
                        return;
                    } else {
                        return;
                    }
                }
                rootView2 = viewJ2.getRootView();
                tag2 = rootView2.getTag(l.metricsStateHolder);
                if (tag2 == null) {
                    tag2 = new androidx.metrics.performance.j();
                    rootView2.setTag(l.metricsStateHolder, tag2);
                }
                f2Var2 = ((androidx.metrics.performance.j) tag2).f10936a;
                if (f2Var2 != null) {
                    f2Var2.c0(str3, str);
                    f2Var2.c0(this.o, "true");
                    String str7 = this.p;
                    componentName = fragmentActivity.getComponentName();
                    if (componentName != null) {
                        shortClassName = "unknown_activity";
                    } else {
                        shortClassName = "unknown_activity";
                    }
                    f2Var2.c0(str7, shortClassName);
                    String str8 = this.q;
                    tag3 = fragment.getTag();
                    if (tag3 == null) {
                        tag3 = "no_tag";
                    }
                    f2Var2.c0(str8, tag3);
                    f2Var2.c0(this.r, str5);
                }
                kVar.b.set(new j(str));
                n.K(kVar.f61908c, true);
                this.f61900h = new WeakReference(fragment);
                if (bVar4 != 0) {
                    bVar4.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for fragment: ".concat(str5));
                    return;
                }
                return;
            }
            try {
                if (((in.swiggy.android.perfkit.memory.d) eVar.f29599d).f61930a) {
                    AtomicReference atomicReference = (AtomicReference) eVar.f29600e;
                    Runtime runtime = Runtime.getRuntime();
                    str2 = "jank_visit_token";
                    try {
                        atomicReference.set(new in.swiggy.android.perfkit.memory.c(strI, (runtime.totalMemory() - runtime.freeMemory()) / FileUtils.ONE_MB));
                        if (!str4.equals("compose")) {
                            fVar.i(fragment, str5, hVarB.f61893j);
                        }
                        in.swiggy.android.perfkit.jankstats.b bVar7 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                        strC = in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity);
                        bVar2 = (b) linkedHashMap.remove(strC);
                        if (bVar2 != null) {
                            kVar3 = (k) linkedHashMap2.get(strC);
                            if (kVar3 != null) {
                                kVar3.a(bVar2.f61878a);
                            }
                            View decorView2 = fragmentActivity.getWindow().getDecorView();
                            decorView2.getClass();
                            rootView3 = decorView2.getRootView();
                            tag4 = rootView3.getTag(l.metricsStateHolder);
                            if (tag4 == null) {
                                tag4 = new androidx.metrics.performance.j();
                                rootView3.setTag(l.metricsStateHolder, tag4);
                            }
                            f2Var3 = ((androidx.metrics.performance.j) tag4).f10936a;
                            if (f2Var3 != null) {
                                str3 = str2;
                                f2Var3.d0(str3);
                            } else {
                                str3 = str2;
                            }
                            if (eVar != null) {
                                eVar.m(strC);
                            }
                        } else {
                            str3 = str2;
                        }
                        viewJ2 = j(fragment);
                        if (viewJ2 != null) {
                            eVar3 = eVar;
                            q("fragment_view_disappeared", PerfkitLogLevel.WARN, "Fragment view disappeared before tracking started", str5, null);
                            bVar3 = (b) linkedHashMap.remove(strI);
                            if (bVar3 != null) {
                                kVar.a(bVar3.f61878a);
                            }
                            if (eVar3 != null) {
                                eVar3.m(strI);
                            }
                            u(strI);
                            if (str4.equals("compose")) {
                                return;
                            } else {
                                return;
                            }
                        }
                        rootView2 = viewJ2.getRootView();
                        tag2 = rootView2.getTag(l.metricsStateHolder);
                        if (tag2 == null) {
                            tag2 = new androidx.metrics.performance.j();
                            rootView2.setTag(l.metricsStateHolder, tag2);
                        }
                        f2Var2 = ((androidx.metrics.performance.j) tag2).f10936a;
                        if (f2Var2 != null) {
                            f2Var2.c0(str3, str);
                            f2Var2.c0(this.o, "true");
                            String str9 = this.p;
                            componentName = fragmentActivity.getComponentName();
                            if (componentName != null) {
                                shortClassName = "unknown_activity";
                            } else {
                                shortClassName = "unknown_activity";
                            }
                            f2Var2.c0(str9, shortClassName);
                            String str10 = this.q;
                            tag3 = fragment.getTag();
                            if (tag3 == null) {
                                tag3 = "no_tag";
                            }
                            f2Var2.c0(str10, tag3);
                            f2Var2.c0(this.r, str5);
                        }
                        kVar.b.set(new j(str));
                        n.K(kVar.f61908c, true);
                        this.f61900h = new WeakReference(fragment);
                        if (bVar4 != 0) {
                            bVar4.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for fragment: ".concat(str5));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } else {
                    str2 = "jank_visit_token";
                    try {
                        if (!str4.equals("compose") && fVar != null) {
                            fVar.i(fragment, str5, hVarB.f61893j);
                        }
                        in.swiggy.android.perfkit.jankstats.b bVar8 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                        strC = in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity);
                        bVar2 = (b) linkedHashMap.remove(strC);
                        if (bVar2 != null) {
                            try {
                                kVar3 = (k) linkedHashMap2.get(strC);
                                if (kVar3 != null) {
                                    kVar3.a(bVar2.f61878a);
                                }
                                View decorView3 = fragmentActivity.getWindow().getDecorView();
                                decorView3.getClass();
                                rootView3 = decorView3.getRootView();
                                tag4 = rootView3.getTag(l.metricsStateHolder);
                                if (tag4 == null) {
                                    tag4 = new androidx.metrics.performance.j();
                                    rootView3.setTag(l.metricsStateHolder, tag4);
                                }
                                f2Var3 = ((androidx.metrics.performance.j) tag4).f10936a;
                                if (f2Var3 != null) {
                                    str3 = str2;
                                    try {
                                        f2Var3.d0(str3);
                                    } catch (Exception e3) {
                                        e = e3;
                                        eVar2 = eVar;
                                        q("fragment_tracking_start_failed", PerfkitLogLevel.ERROR, "Fragment tracking start failed safely", str5, e);
                                        bVar = (b) linkedHashMap.remove(strI);
                                        if (bVar != null) {
                                            kVar.a(bVar.f61878a);
                                        }
                                        viewJ = j(fragment);
                                        if (viewJ != null) {
                                            rootView = viewJ.getRootView();
                                            tag = rootView.getTag(l.metricsStateHolder);
                                            if (tag == null) {
                                                tag = new androidx.metrics.performance.j();
                                                rootView.setTag(l.metricsStateHolder, tag);
                                            }
                                            f2Var = ((androidx.metrics.performance.j) tag).f10936a;
                                            if (f2Var != null) {
                                                f2Var.d0(str3);
                                            }
                                        }
                                        weakReference2 = this.f61900h;
                                        if (weakReference2 != null) {
                                            fragment3 = (Fragment) weakReference2.get();
                                        } else {
                                            fragment3 = null;
                                        }
                                        if (Intrinsics.e(fragment3, fragment)) {
                                            this.f61900h = null;
                                        }
                                        u(strI);
                                        if (eVar2 != 0) {
                                            eVar2.m(strI);
                                        }
                                        if (str4.equals("compose")) {
                                        }
                                    }
                                } else {
                                    str3 = str2;
                                }
                                if (eVar != null) {
                                    eVar.m(strC);
                                }
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str2;
                            }
                        } else {
                            str3 = str2;
                        }
                        try {
                            viewJ2 = j(fragment);
                            try {
                                if (viewJ2 != null) {
                                    rootView2 = viewJ2.getRootView();
                                    tag2 = rootView2.getTag(l.metricsStateHolder);
                                    if (tag2 == null) {
                                        tag2 = new androidx.metrics.performance.j();
                                        rootView2.setTag(l.metricsStateHolder, tag2);
                                    }
                                    f2Var2 = ((androidx.metrics.performance.j) tag2).f10936a;
                                    if (f2Var2 != null) {
                                        f2Var2.c0(str3, str);
                                        f2Var2.c0(this.o, "true");
                                        String str11 = this.p;
                                        componentName = fragmentActivity.getComponentName();
                                        if (componentName != null || (shortClassName = componentName.getShortClassName()) == null) {
                                            shortClassName = "unknown_activity";
                                        }
                                        f2Var2.c0(str11, shortClassName);
                                        String str12 = this.q;
                                        tag3 = fragment.getTag();
                                        if (tag3 == null) {
                                            tag3 = "no_tag";
                                        }
                                        f2Var2.c0(str12, tag3);
                                        f2Var2.c0(this.r, str5);
                                    }
                                    kVar.b.set(new j(str));
                                    n.K(kVar.f61908c, true);
                                    this.f61900h = new WeakReference(fragment);
                                    if (bVar4 != 0) {
                                        bVar4.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for fragment: ".concat(str5));
                                        return;
                                    }
                                    return;
                                }
                                eVar3 = eVar;
                                try {
                                    q("fragment_view_disappeared", PerfkitLogLevel.WARN, "Fragment view disappeared before tracking started", str5, null);
                                    bVar3 = (b) linkedHashMap.remove(strI);
                                    if (bVar3 != null) {
                                        kVar.a(bVar3.f61878a);
                                    }
                                    if (eVar3 != null) {
                                        eVar3.m(strI);
                                    }
                                    u(strI);
                                    if (str4.equals("compose") || fVar == null) {
                                        return;
                                    }
                                    fVar.h(fragment, str5);
                                    return;
                                } catch (Exception e5) {
                                    e = e5;
                                    eVar2 = eVar3;
                                }
                            } catch (Exception e6) {
                                e = e6;
                                eVar2 = str6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            eVar2 = eVar;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        eVar2 = eVar;
                        str3 = str2;
                    }
                }
            } catch (Exception e9) {
                e = e9;
                str2 = "jank_visit_token";
            }
            q("fragment_tracking_start_failed", PerfkitLogLevel.ERROR, "Fragment tracking start failed safely", str5, e);
            bVar = (b) linkedHashMap.remove(strI);
            if (bVar != null) {
                kVar.a(bVar.f61878a);
            }
            viewJ = j(fragment);
            if (viewJ != null) {
                rootView = viewJ.getRootView();
                tag = rootView.getTag(l.metricsStateHolder);
                if (tag == null) {
                    tag = new androidx.metrics.performance.j();
                    rootView.setTag(l.metricsStateHolder, tag);
                }
                f2Var = ((androidx.metrics.performance.j) tag).f10936a;
                if (f2Var != null) {
                    f2Var.d0(str3);
                }
            }
            weakReference2 = this.f61900h;
            if (weakReference2 != null) {
                fragment3 = (Fragment) weakReference2.get();
            } else {
                fragment3 = null;
            }
            if (Intrinsics.e(fragment3, fragment)) {
                this.f61900h = null;
            }
            u(strI);
            if (eVar2 != 0) {
                eVar2.m(strI);
            }
            if (str4.equals("compose") || fVar == null) {
            }
            fVar.h(fragment, str5);
            return;
        }
        in.swiggy.android.perfkit.jankstats.b bVar9 = in.swiggy.android.perfkit.jankstats.b.f61864a;
        kVar2 = (k) linkedHashMap2.get(in.swiggy.android.perfkit.jankstats.b.c(activity));
        kVar = kVar2;
        fragmentActivity = activity;
        if (kVar == null) {
            if (bVar4 != null) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Tracking window is not ready for fragment: ".concat(str5));
                return;
            }
            return;
        }
        weakReference = this.f61900h;
        if (weakReference != null) {
            fragment2 = (Fragment) weakReference.get();
        } else {
            fragment2 = null;
        }
        if (fragment2 != null) {
            if (bVar4 != null) {
                bVar4.b(PerfkitLogLevel.DEBUG, w.n("Switching from ", m(fragment2), " to ", str5));
            }
            D(fragment2);
        }
        long j3 = this.f61905m + 1;
        this.f61905m = j3;
        str = strI + ":" + j3;
        linkedHashMap.put(strI, new b(str, SystemClock.uptimeMillis(), hVarB));
        String str13 = "jank_visit_token";
        fVar = this.f61894a;
        eVar = this.b;
        if (eVar != null) {
            str2 = "jank_visit_token";
            if (!str4.equals("compose")) {
                fVar.i(fragment, str5, hVarB.f61893j);
            }
            in.swiggy.android.perfkit.jankstats.b bVar10 = in.swiggy.android.perfkit.jankstats.b.f61864a;
            strC = in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity);
            bVar2 = (b) linkedHashMap.remove(strC);
            if (bVar2 != null) {
                kVar3 = (k) linkedHashMap2.get(strC);
                if (kVar3 != null) {
                    kVar3.a(bVar2.f61878a);
                }
                View decorView4 = fragmentActivity.getWindow().getDecorView();
                decorView4.getClass();
                rootView3 = decorView4.getRootView();
                tag4 = rootView3.getTag(l.metricsStateHolder);
                if (tag4 == null) {
                    tag4 = new androidx.metrics.performance.j();
                    rootView3.setTag(l.metricsStateHolder, tag4);
                }
                f2Var3 = ((androidx.metrics.performance.j) tag4).f10936a;
                if (f2Var3 != null) {
                    str3 = str2;
                    f2Var3.d0(str3);
                } else {
                    str3 = str2;
                }
                if (eVar != null) {
                    eVar.m(strC);
                }
            } else {
                str3 = str2;
            }
            viewJ2 = j(fragment);
            if (viewJ2 != null) {
                eVar3 = eVar;
                q("fragment_view_disappeared", PerfkitLogLevel.WARN, "Fragment view disappeared before tracking started", str5, null);
                bVar3 = (b) linkedHashMap.remove(strI);
                if (bVar3 != null) {
                    kVar.a(bVar3.f61878a);
                }
                if (eVar3 != null) {
                    eVar3.m(strI);
                }
                u(strI);
                if (str4.equals("compose")) {
                    return;
                } else {
                    return;
                }
            }
            rootView2 = viewJ2.getRootView();
            tag2 = rootView2.getTag(l.metricsStateHolder);
            if (tag2 == null) {
                tag2 = new androidx.metrics.performance.j();
                rootView2.setTag(l.metricsStateHolder, tag2);
            }
            f2Var2 = ((androidx.metrics.performance.j) tag2).f10936a;
            if (f2Var2 != null) {
                f2Var2.c0(str3, str);
                f2Var2.c0(this.o, "true");
                String str14 = this.p;
                componentName = fragmentActivity.getComponentName();
                if (componentName != null) {
                    shortClassName = "unknown_activity";
                } else {
                    shortClassName = "unknown_activity";
                }
                f2Var2.c0(str14, shortClassName);
                String str15 = this.q;
                tag3 = fragment.getTag();
                if (tag3 == null) {
                    tag3 = "no_tag";
                }
                f2Var2.c0(str15, tag3);
                f2Var2.c0(this.r, str5);
            }
            kVar.b.set(new j(str));
            n.K(kVar.f61908c, true);
            this.f61900h = new WeakReference(fragment);
            if (bVar4 != 0) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for fragment: ".concat(str5));
                return;
            }
            return;
        }
        if (((in.swiggy.android.perfkit.memory.d) eVar.f29599d).f61930a) {
            str2 = "jank_visit_token";
            if (!str4.equals("compose")) {
                fVar.i(fragment, str5, hVarB.f61893j);
            }
            in.swiggy.android.perfkit.jankstats.b bVar11 = in.swiggy.android.perfkit.jankstats.b.f61864a;
            strC = in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity);
            bVar2 = (b) linkedHashMap.remove(strC);
            if (bVar2 != null) {
                kVar3 = (k) linkedHashMap2.get(strC);
                if (kVar3 != null) {
                    kVar3.a(bVar2.f61878a);
                }
                View decorView5 = fragmentActivity.getWindow().getDecorView();
                decorView5.getClass();
                rootView3 = decorView5.getRootView();
                tag4 = rootView3.getTag(l.metricsStateHolder);
                if (tag4 == null) {
                    tag4 = new androidx.metrics.performance.j();
                    rootView3.setTag(l.metricsStateHolder, tag4);
                }
                f2Var3 = ((androidx.metrics.performance.j) tag4).f10936a;
                if (f2Var3 != null) {
                    str3 = str2;
                    f2Var3.d0(str3);
                } else {
                    str3 = str2;
                }
                if (eVar != null) {
                    eVar.m(strC);
                }
            } else {
                str3 = str2;
            }
            viewJ2 = j(fragment);
            if (viewJ2 != null) {
                eVar3 = eVar;
                q("fragment_view_disappeared", PerfkitLogLevel.WARN, "Fragment view disappeared before tracking started", str5, null);
                bVar3 = (b) linkedHashMap.remove(strI);
                if (bVar3 != null) {
                    kVar.a(bVar3.f61878a);
                }
                if (eVar3 != null) {
                    eVar3.m(strI);
                }
                u(strI);
                if (str4.equals("compose")) {
                    return;
                } else {
                    return;
                }
            }
            rootView2 = viewJ2.getRootView();
            tag2 = rootView2.getTag(l.metricsStateHolder);
            if (tag2 == null) {
                tag2 = new androidx.metrics.performance.j();
                rootView2.setTag(l.metricsStateHolder, tag2);
            }
            f2Var2 = ((androidx.metrics.performance.j) tag2).f10936a;
            if (f2Var2 != null) {
                f2Var2.c0(str3, str);
                f2Var2.c0(this.o, "true");
                String str16 = this.p;
                componentName = fragmentActivity.getComponentName();
                if (componentName != null) {
                    shortClassName = "unknown_activity";
                } else {
                    shortClassName = "unknown_activity";
                }
                f2Var2.c0(str16, shortClassName);
                String str17 = this.q;
                tag3 = fragment.getTag();
                if (tag3 == null) {
                    tag3 = "no_tag";
                }
                f2Var2.c0(str17, tag3);
                f2Var2.c0(this.r, str5);
            }
            kVar.b.set(new j(str));
            n.K(kVar.f61908c, true);
            this.f61900h = new WeakReference(fragment);
            if (bVar4 != 0) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for fragment: ".concat(str5));
                return;
            }
            return;
        }
        AtomicReference atomicReference2 = (AtomicReference) eVar.f29600e;
        Runtime runtime2 = Runtime.getRuntime();
        str2 = "jank_visit_token";
        atomicReference2.set(new in.swiggy.android.perfkit.memory.c(strI, (runtime2.totalMemory() - runtime2.freeMemory()) / FileUtils.ONE_MB));
        if (!str4.equals("compose")) {
            fVar.i(fragment, str5, hVarB.f61893j);
        }
        in.swiggy.android.perfkit.jankstats.b bVar12 = in.swiggy.android.perfkit.jankstats.b.f61864a;
        strC = in.swiggy.android.perfkit.jankstats.b.c(fragmentActivity);
        bVar2 = (b) linkedHashMap.remove(strC);
        if (bVar2 != null) {
            kVar3 = (k) linkedHashMap2.get(strC);
            if (kVar3 != null) {
                kVar3.a(bVar2.f61878a);
            }
            View decorView6 = fragmentActivity.getWindow().getDecorView();
            decorView6.getClass();
            rootView3 = decorView6.getRootView();
            tag4 = rootView3.getTag(l.metricsStateHolder);
            if (tag4 == null) {
                tag4 = new androidx.metrics.performance.j();
                rootView3.setTag(l.metricsStateHolder, tag4);
            }
            f2Var3 = ((androidx.metrics.performance.j) tag4).f10936a;
            if (f2Var3 != null) {
                str3 = str2;
                f2Var3.d0(str3);
            } else {
                str3 = str2;
            }
            if (eVar != null) {
                eVar.m(strC);
            }
        } else {
            str3 = str2;
        }
        viewJ2 = j(fragment);
        if (viewJ2 != null) {
            eVar3 = eVar;
            q("fragment_view_disappeared", PerfkitLogLevel.WARN, "Fragment view disappeared before tracking started", str5, null);
            bVar3 = (b) linkedHashMap.remove(strI);
            if (bVar3 != null) {
                kVar.a(bVar3.f61878a);
            }
            if (eVar3 != null) {
                eVar3.m(strI);
            }
            u(strI);
            if (str4.equals("compose")) {
                return;
            } else {
                return;
            }
        }
        rootView2 = viewJ2.getRootView();
        tag2 = rootView2.getTag(l.metricsStateHolder);
        if (tag2 == null) {
            tag2 = new androidx.metrics.performance.j();
            rootView2.setTag(l.metricsStateHolder, tag2);
        }
        f2Var2 = ((androidx.metrics.performance.j) tag2).f10936a;
        if (f2Var2 != null) {
            f2Var2.c0(str3, str);
            f2Var2.c0(this.o, "true");
            String str18 = this.p;
            componentName = fragmentActivity.getComponentName();
            if (componentName != null) {
                shortClassName = "unknown_activity";
            } else {
                shortClassName = "unknown_activity";
            }
            f2Var2.c0(str18, shortClassName);
            String str19 = this.q;
            tag3 = fragment.getTag();
            if (tag3 == null) {
                tag3 = "no_tag";
            }
            f2Var2.c0(str19, tag3);
            f2Var2.c0(this.r, str5);
        }
        kVar.b.set(new j(str));
        n.K(kVar.f61908c, true);
        this.f61900h = new WeakReference(fragment);
        if (bVar4 != 0) {
            bVar4.b(PerfkitLogLevel.DEBUG, "Enabled jank tracking for fragment: ".concat(str5));
            return;
        }
        return;
        eVar2 = eVar;
        str3 = str2;
        q("fragment_tracking_start_failed", PerfkitLogLevel.ERROR, "Fragment tracking start failed safely", str5, e);
        bVar = (b) linkedHashMap.remove(strI);
        if (bVar != null) {
            kVar.a(bVar.f61878a);
        }
        viewJ = j(fragment);
        if (viewJ != null) {
            rootView = viewJ.getRootView();
            tag = rootView.getTag(l.metricsStateHolder);
            if (tag == null) {
                tag = new androidx.metrics.performance.j();
                rootView.setTag(l.metricsStateHolder, tag);
            }
            f2Var = ((androidx.metrics.performance.j) tag).f10936a;
            if (f2Var != null) {
                f2Var.d0(str3);
            }
        }
        weakReference2 = this.f61900h;
        if (weakReference2 != null) {
            fragment3 = (Fragment) weakReference2.get();
        } else {
            fragment3 = null;
        }
        if (Intrinsics.e(fragment3, fragment)) {
            this.f61900h = null;
        }
        u(strI);
        if (eVar2 != 0) {
            eVar2.m(strI);
        }
        if (str4.equals("compose")) {
        }
    }

    public final void C(Activity activity, String str) {
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strA = in.swiggy.android.perfkit.jankstats.b.a(activity);
        b bVar2 = (b) this.f61902j.remove(strA);
        if (bVar2 == null) {
            return;
        }
        String str2 = bVar2.f61878a;
        k kVar = (k) this.f61898f.get(strA);
        in.swiggy.android.perfkit.utils.b bVar3 = this.f61897e;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
        try {
            if (kVar != null) {
                androidx.metrics.performance.e eVar2 = kVar.f61908c;
                if (eVar2 != null) {
                    n.K(eVar2, false);
                }
            }
            if (kVar != null) {
                kVar.b(str2, str, d(activity, bVar2));
            }
            View decorView = activity.getWindow().getDecorView();
            decorView.getClass();
            View rootView = decorView.getRootView();
            Object tag = rootView.getTag(l.metricsStateHolder);
            if (tag == null) {
                tag = new androidx.metrics.performance.j();
                rootView.setTag(l.metricsStateHolder, tag);
            }
            f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
            if (f2Var != null) {
                f2Var.d0("jank_visit_token");
            }
        } catch (Exception e2) {
            q("activity_tracking_stop_failed", PerfkitLogLevel.ERROR, "Activity tracking stop failed safely", activity.getClass().getSimpleName(), e2);
        } finally {
            if (kVar != null) {
                kVar.a(str2);
            }
            if (eVar != null) {
                eVar.m(strA);
            }
            if (bVar3 != null) {
                bVar3.b(PerfkitLogLevel.DEBUG, "Disabled jank tracking for activity: ".concat(activity.getClass().getSimpleName()));
            }
        }
    }

    public final void D(Fragment fragment) throws Throwable {
        String str;
        in.swiggy.android.perfkit.recyclerview.f fVar;
        String strI = i(fragment);
        LinkedHashMap linkedHashMap = this.f61902j;
        b bVar = (b) linkedHashMap.get(strI);
        String str2 = null;
        h hVar = bVar != null ? bVar.f61879c : null;
        String strM = hVar != null ? hVar.f61885a : m(fragment);
        in.swiggy.android.perfkit.utils.b bVar2 = this.f61897e;
        if (bVar2 != null) {
            bVar2.b(PerfkitLogLevel.DEBUG, "Internal stop tracking for: ".concat(strM));
        }
        WeakReference weakReference = this.f61900h;
        if ((weakReference != null ? (Fragment) weakReference.get() : null) != fragment) {
            if (bVar2 != null) {
                bVar2.b(PerfkitLogLevel.DEBUG, "Fragment not currently tracked: ".concat(strM));
                return;
            }
            return;
        }
        b bVar3 = (b) linkedHashMap.remove(strI);
        this.f61900h = null;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
        if (bVar3 == null) {
            if (bVar2 != null) {
                bVar2.b(PerfkitLogLevel.DEBUG, "Fragment visit already closed: ".concat(strM));
            }
            if (eVar != null) {
                eVar.m(strI);
            }
            u(strI);
            return;
        }
        try {
            if (hVar != null) {
                try {
                    str2 = hVar.f61888e;
                } catch (Exception e2) {
                    str = strM;
                    try {
                        q("fragment_tracking_stop_failed", PerfkitLogLevel.ERROR, "Fragment tracking stop failed safely", str, e2);
                        if (bVar2 != null) {
                            bVar2.b(PerfkitLogLevel.DEBUG, "Disabled jank tracking for fragment: ".concat(str));
                        }
                        u(strI);
                        if (eVar != null) {
                            eVar.m(strI);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        if (bVar2 != null) {
                            bVar2.b(PerfkitLogLevel.DEBUG, "Disabled jank tracking for fragment: ".concat(str));
                        }
                        u(strI);
                        if (eVar != null) {
                            eVar.m(strI);
                        }
                        throw th;
                    }
                }
            }
            if (!Intrinsics.e(str2, "compose") && (fVar = this.f61894a) != null) {
                fVar.h(fragment, strM);
            }
            k kVarH = h(fragment);
            if (kVarH != null) {
                n.K(kVarH.f61908c, false);
                kVarH.b(bVar3.f61878a, "Fragment " + strM + " switched out", e(fragment, bVar3));
                if (bVar2 != null) {
                    bVar2.b(PerfkitLogLevel.DEBUG, "Issued jank report for fragment: ".concat(strM));
                }
            }
            View viewJ = j(fragment);
            if (viewJ != null) {
                View rootView = viewJ.getRootView();
                Object tag = rootView.getTag(l.metricsStateHolder);
                if (tag == null) {
                    tag = new androidx.metrics.performance.j();
                    rootView.setTag(l.metricsStateHolder, tag);
                }
                f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
                if (f2Var != null) {
                    f2Var.d0(this.o);
                }
                if (f2Var != null) {
                    f2Var.d0("jank_visit_token");
                }
            }
            if (bVar2 != null) {
                bVar2.b(PerfkitLogLevel.DEBUG, "Disabled jank tracking for fragment: ".concat(strM));
            }
            u(strI);
            if (eVar != null) {
                eVar.m(strI);
            }
        } catch (Throwable th2) {
            th = th2;
            str = strM;
        }
    }

    public final void a(Activity activity, String str, String str2) {
        Object failure;
        LinkedHashMap linkedHashMap = this.f61898f;
        if (linkedHashMap.containsKey(str2)) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            Window window = activity.getWindow();
            window.getClass();
            failure = new k(window, (a) this.u.getF87262a());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        in.swiggy.android.perfkit.utils.b bVar = this.f61897e;
        if (thA != null) {
            if (bVar != null) {
                bVar.b(PerfkitLogLevel.WARN, androidx.camera.camera2.internal.l.q("Window is not ready for ", str, "; will retry on resume (", thA.getClass().getSimpleName(), ")"));
                return;
            }
            return;
        }
        k kVar3 = (k) failure;
        n.K(kVar3.f61908c, false);
        linkedHashMap.put(str2, kVar3);
        View decorView = activity.getWindow().getDecorView();
        decorView.getClass();
        View rootView = decorView.getRootView();
        Object tag = rootView.getTag(l.metricsStateHolder);
        if (tag == null) {
            tag = new androidx.metrics.performance.j();
            rootView.setTag(l.metricsStateHolder, tag);
        }
        f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
        if (f2Var != null) {
            f2Var.c0("Activity", str);
        }
        if (bVar != null) {
            bVar.b(PerfkitLogLevel.DEBUG, "Initialized JankStatsAggregator for activity: ".concat(str));
        }
    }

    public final in.swiggy.android.perfkit.jankstats.h d(Activity activity, b bVar) {
        in.swiggy.android.perfkit.jankstats.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strA = in.swiggy.android.perfkit.jankstats.b.a(activity);
        h hVar = bVar.f61879c;
        long jUptimeMillis = SystemClock.uptimeMillis() - bVar.b;
        if (jUptimeMillis < 0) {
            jUptimeMillis = 0;
        }
        String str = hVar.f61885a;
        LinkedHashMap linkedHashMapK = p0.k(E(hVar, jUptimeMillis), l(hVar));
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
        return new in.swiggy.android.perfkit.jankstats.h(str, p0.k(linkedHashMapK, eVar != null ? eVar.L(strA) : p0.c()));
    }

    public final in.swiggy.android.perfkit.jankstats.h e(Fragment fragment, b bVar) {
        String strI = i(fragment);
        h hVar = bVar.f61879c;
        String str = hVar.f61885a;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis() - bVar.b;
            if (jUptimeMillis < 0) {
                jUptimeMillis = 0;
            }
            LinkedHashMap linkedHashMapK = p0.k(E(hVar, jUptimeMillis), l(hVar));
            in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
            return new in.swiggy.android.perfkit.jankstats.h(str, p0.k(linkedHashMapK, eVar != null ? eVar.L(strI) : p0.c()));
        } catch (Exception e2) {
            q("fragment_report_failed", PerfkitLogLevel.ERROR, "Fragment report generation failed safely", str, e2);
            return null;
        }
    }

    public final k h(Fragment fragment) {
        String strI = i(fragment);
        if (fragment instanceof DialogFragment) {
            c cVar = (c) this.f61899g.get(strI);
            if (cVar != null) {
                return cVar.f61881c;
            }
            return null;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return null;
        }
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        return (k) this.f61898f.get(in.swiggy.android.perfkit.jankstats.b.c(activity));
    }

    public final View j(Fragment fragment) {
        if (!(fragment instanceof DialogFragment)) {
            return fragment.getView();
        }
        c cVar = (c) this.f61899g.get(i(fragment));
        if (cVar != null) {
            return cVar.b.getDecorView();
        }
        return null;
    }

    public final Map l(h hVar) {
        Object failure;
        String str = hVar.f61885a;
        if (hVar.f61888e.equals("compose")) {
            return p0.c();
        }
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.perfkit.recyclerview.f fVar = this.f61894a;
            failure = fVar != null ? fVar.e(str, hVar.f61893j) : null;
            if (failure == null) {
                failure = p0.c();
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            q("rv_summary_failed", PerfkitLogLevel.ERROR, "RecyclerView summary failed safely", str, thA);
        }
        Map mapC = p0.c();
        if (failure instanceof Result.Failure) {
            failure = mapC;
        }
        return (Map) failure;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Object failure;
        Map mapC;
        activity.getClass();
        String simpleName = activity.getClass().getSimpleName();
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.perfkit.recyclerview.f fVar = this.f61894a;
            if (fVar != null) {
                fVar.f62037l = activity.getApplicationContext();
            }
            AtomicBoolean atomicBoolean = in.swiggy.android.perfkit.memory.b.f61928a;
            boolean z = false;
            if (in.swiggy.android.perfkit.memory.b.b && in.swiggy.android.perfkit.memory.b.f61928a.compareAndSet(true, false)) {
                z = true;
            }
            if (bundle != null && z) {
                String simpleName2 = activity.getClass().getSimpleName();
                String simpleName3 = activity.getClass().getSimpleName();
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
                if (eVar == null || !((in.swiggy.android.perfkit.memory.d) eVar.f29599d).f61930a) {
                    mapC = p0.c();
                } else {
                    Runtime runtime = Runtime.getRuntime();
                    mapC = eVar.b((runtime.totalMemory() - runtime.freeMemory()) / FileUtils.ONE_MB, null);
                }
                v("activity_recreated", simpleName2, simpleName3, mapC);
            }
            String simpleName4 = activity.getClass().getSimpleName();
            in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
            a(activity, simpleName4, in.swiggy.android.perfkit.jankstats.b.c(activity));
            if (activity instanceof FragmentActivity) {
                z((FragmentActivity) activity);
            }
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            q("lifecycle_callback_failed", PerfkitLogLevel.ERROR, "activity_created failed safely", simpleName, thA);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Object failure;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar;
        LinkedHashMap linkedHashMap;
        FragmentManager supportFragmentManager;
        Fragment fragment;
        activity.getClass();
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
        com.moengage.core.internal.cache.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61868f;
        bVar2.getClass();
        bVar2.f23997a.remove(strC);
        in.swiggy.android.perfkit.jankstats.b.b.remove(strC);
        String simpleName = activity.getClass().getSimpleName();
        try {
            kotlin.k kVar = Result.b;
            String simpleName2 = activity.getClass().getSimpleName();
            String strC2 = in.swiggy.android.perfkit.jankstats.b.c(activity);
            this.f61903k.remove(strC2);
            this.f61904l.remove(strC2);
            WeakReference weakReference = this.f61900h;
            if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null) {
                if (fragment.getActivity() != activity) {
                    fragment = null;
                }
                if (fragment != null) {
                    D(fragment);
                }
            }
            a1 a1Var = (a1) this.s.remove(strC2);
            if (a1Var != null) {
                FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.unregisterFragmentLifecycleCallbacks(a1Var);
                }
            }
            LinkedHashMap linkedHashMap2 = this.f61899g;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (((c) entry.getValue()).f61880a.equals(strC2)) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = CollectionsKt.E0(linkedHashMap3.keySet()).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                eVar = this.b;
                linkedHashMap = this.f61902j;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                u(str);
                linkedHashMap.remove(str);
                if (eVar != null) {
                    str.getClass();
                    eVar.m(str);
                }
            }
            k kVar2 = (k) this.f61898f.remove(strC2);
            if (kVar2 != null) {
                n.K(kVar2.f61908c, false);
                b bVar3 = (b) linkedHashMap.remove(strC2);
                if (bVar3 != null) {
                    kVar2.a(bVar3.f61878a);
                }
            }
            linkedHashMap.remove(strC2);
            if (eVar != null) {
                eVar.m(strC2);
            }
            in.swiggy.android.perfkit.utils.b bVar4 = this.f61897e;
            if (bVar4 != null) {
                bVar4.b(PerfkitLogLevel.DEBUG, "Cleaned up JankStatsAggregator for activity: " + simpleName2);
            }
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            q("lifecycle_callback_failed", PerfkitLogLevel.ERROR, "activity_destroyed failed safely", simpleName, thA);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Object failure;
        Fragment fragment;
        activity.getClass();
        String simpleName = activity.getClass().getSimpleName();
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
            String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
            this.f61903k.remove(strC);
            this.f61904l.remove(strC);
            WeakReference weakReference = this.f61900h;
            if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null) {
                if (fragment.getActivity() != activity) {
                    fragment = null;
                }
                if (fragment != null) {
                    D(fragment);
                }
            }
            C(activity, "Activity " + activity.getClass().getSimpleName() + " paused");
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            q("lifecycle_callback_failed", PerfkitLogLevel.ERROR, "activity_paused failed safely", simpleName, thA);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Object failure;
        activity.getClass();
        String simpleName = activity.getClass().getSimpleName();
        try {
            kotlin.k kVar = Result.b;
            s(activity);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            q("lifecycle_callback_failed", PerfkitLogLevel.ERROR, "activity_resumed failed safely", simpleName, thA);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    public final void q(String str, PerfkitLogLevel perfkitLogLevel, String str2, String str3, Throwable th) {
        in.swiggy.android.perfkit.utils.b bVar = this.f61897e;
        if (bVar != null) {
            Map mapQ = str3 != null ? androidx.compose.ui.unit.a.q("owner", str3) : null;
            if (mapQ == null) {
                mapQ = p0.c();
            }
            bVar.a(new in.swiggy.android.perfkit.logging.a("jankstats", str, perfkitLogLevel, str2, mapQ, th));
        }
    }

    public final void r(Activity activity) throws Throwable {
        Fragment fragment;
        activity.getClass();
        WeakReference weakReference = this.f61900h;
        Fragment fragment2 = null;
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null && fragment.getActivity() == activity) {
            fragment2 = fragment;
        }
        LinkedHashMap linkedHashMap = this.f61902j;
        if (fragment2 != null && linkedHashMap.containsKey(i(fragment2))) {
            D(fragment2);
            if (!fragment2.isResumed() || fragment2.getView() == null) {
                return;
            }
            B(fragment2);
            return;
        }
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
        if (linkedHashMap.containsKey(strC)) {
            C(activity, "Activity screen metadata changed");
            if (!this.f61903k.contains(strC) || activity.isDestroyed()) {
                return;
            }
            A(activity);
        }
    }

    public final void s(Activity activity) {
        activity.getClass();
        if (activity.isDestroyed()) {
            return;
        }
        String simpleName = activity.getClass().getSimpleName();
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strC = in.swiggy.android.perfkit.jankstats.b.c(activity);
        in.swiggy.android.perfkit.recyclerview.f fVar = this.f61894a;
        if (fVar != null) {
            fVar.f62037l = activity.getApplicationContext();
        }
        if (!this.f61898f.containsKey(strC)) {
            a(activity, simpleName, strC);
        }
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null) {
            z(fragmentActivity);
        }
        this.f61903k.add(strC);
        x(activity);
    }

    public final void t(Activity activity) throws Throwable {
        Fragment fragment;
        Fragment fragment2 = null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        FragmentManager supportFragmentManager = fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null;
        WeakReference weakReference = this.f61900h;
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null && fragment.getActivity() == activity) {
            fragment2 = fragment;
        }
        d dVar = d.f61882a;
        g gVarW = supportFragmentManager != null ? w(supportFragmentManager) : dVar;
        boolean z = gVarW instanceof f;
        LinkedHashMap linkedHashMap = this.f61902j;
        if (z) {
            Fragment fragment3 = ((f) gVarW).f61884a;
            if (fragment2 == fragment3 && linkedHashMap.containsKey(i(fragment3))) {
                return;
            }
            if (fragment2 != null) {
                D(fragment2);
            }
            B(fragment3);
            return;
        }
        if (!gVarW.equals(e.f61883a)) {
            if (!gVarW.equals(dVar)) {
                p.j();
                return;
            }
            if (fragment2 != null) {
                D(fragment2);
            }
            A(activity);
            return;
        }
        if (fragment2 != null) {
            D(fragment2);
        }
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strA = in.swiggy.android.perfkit.jankstats.b.a(activity);
        b bVar2 = (b) linkedHashMap.remove(strA);
        if (bVar2 == null) {
            return;
        }
        k kVar = (k) this.f61898f.get(strA);
        if (kVar != null) {
            n.K(kVar.f61908c, false);
            kVar.a(bVar2.f61878a);
        }
        View decorView = activity.getWindow().getDecorView();
        decorView.getClass();
        View rootView = decorView.getRootView();
        Object tag = rootView.getTag(l.metricsStateHolder);
        if (tag == null) {
            tag = new androidx.metrics.performance.j();
            rootView.setTag(l.metricsStateHolder, tag);
        }
        f2 f2Var = ((androidx.metrics.performance.j) tag).f10936a;
        if (f2Var != null) {
            f2Var.d0("jank_visit_token");
        }
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.b;
        if (eVar != null) {
            eVar.m(strA);
        }
    }

    public final void u(String str) {
        c cVar = (c) this.f61899g.remove(str);
        if (cVar != null) {
            k kVar = cVar.f61881c;
            n.K(kVar.f61908c, false);
            b bVar = (b) this.f61902j.remove(str);
            if (bVar != null) {
                kVar.a(bVar.f61878a);
            }
        }
    }

    public final void v(String str, String str2, String str3, Map map) {
        Object failure;
        in.swiggy.android.nux.login.b bVar = this.f61895c;
        if (this.f61896d) {
            String strN = com.airbnb.lottie.compose.a.n(str, "_", str2 == null ? "" : str2, "_", str3 != null ? str3 : "");
            LinkedHashSet linkedHashSet = this.f61901i;
            if (linkedHashSet.add(strN)) {
                if (linkedHashSet.size() > 100) {
                    linkedHashSet.clear();
                }
                LinkedHashMap linkedHashMapI = p0.i(new Pair("memoryAnomalyType", str));
                if (str2 != null) {
                    String str4 = !StringsKt.T(str2) ? str2 : null;
                    if (str4 != null) {
                        linkedHashMapI.put("pageName", str4);
                    }
                }
                if (str3 != null) {
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        linkedHashMapI.put("activityName", str3);
                    }
                }
                Object obj = map.get("javaHeapDeltaMb");
                if (obj != null) {
                    linkedHashMapI.put("javaHeapDeltaMb", obj);
                }
                Object obj2 = map.get("deviceMemoryTier");
                if (obj2 != null) {
                    linkedHashMapI.put("deviceMemoryTier", obj2);
                }
                Object obj3 = map.get("recentMemoryPressure");
                if (obj3 != null) {
                    linkedHashMapI.put("recentMemoryPressure", obj3);
                }
                Object obj4 = map.get("javaHeapUsedMb");
                if (obj4 != null) {
                    linkedHashMapI.put("javaHeapUsedMb", obj4);
                }
                Object obj5 = map.get("lastTrimMemoryLevel");
                if (obj5 != null) {
                    linkedHashMapI.put("lastTrimMemoryLevel", obj5);
                }
                Object obj6 = map.get("lastTrimMemoryAgeMs");
                if (obj6 != null) {
                    linkedHashMapI.put("lastTrimMemoryAgeMs", obj6);
                }
                Object obj7 = map.get("sessionStartedAfterRecentLmk");
                if (obj7 != null) {
                    linkedHashMapI.put("sessionStartedAfterRecentLmk", obj7);
                }
                try {
                    kotlin.k kVar = Result.b;
                    bVar.invoke(linkedHashMapI);
                    failure = Unit.f87273a;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    q("memory_callback_failed", PerfkitLogLevel.ERROR, "Memory anomaly callback failed safely", str2, thA);
                }
            }
        }
    }

    public final void x(Activity activity) {
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        Handler handler = this.n;
        if (!zE) {
            if (handler.post(new in.swiggy.android.imPdp.views.g(26, this, activity))) {
                return;
            }
            q("reconciliation_dispatch_rejected", PerfkitLogLevel.WARN, "Unable to enqueue screen reconciliation", activity.getClass().getSimpleName(), null);
            return;
        }
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strA = in.swiggy.android.perfkit.jankstats.b.a(activity);
        if (!this.f61903k.contains(strA) || activity.isDestroyed()) {
            return;
        }
        LinkedHashSet linkedHashSet = this.f61904l;
        if (linkedHashSet.add(strA) && !handler.post(new com.moengage.pushbase.activities.d(24, this, strA, activity))) {
            linkedHashSet.remove(strA);
            q("reconciliation_dispatch_rejected", PerfkitLogLevel.WARN, "Unable to enqueue screen reconciliation", activity.getClass().getSimpleName(), null);
        }
    }

    public final void y(in.swiggy.android.nux.login.b bVar) {
        this.t = bVar;
    }

    public final void z(FragmentActivity fragmentActivity) {
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String strA = in.swiggy.android.perfkit.jankstats.b.a(fragmentActivity);
        HashMap map = this.s;
        if (map.containsKey(strA)) {
            return;
        }
        w7 w7Var = new w7(this, 5);
        fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(w7Var, true);
        map.put(strA, w7Var);
    }
}
