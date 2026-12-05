package in.swiggy.android.feature.print;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.work.impl.model.p;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.instamart.repository.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f49711a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f49713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f49714e;

    public b(Fragment fragment, in.swiggy.android.listingkit.interfaces.k kVar, k kVar2, in.swiggy.android.analytics.interfaces.a aVar, f fVar, in.swiggy.android.analytics.newrelic.b bVar) {
        fragment.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f49711a = fragment;
        this.b = kVar2;
        this.f49712c = aVar;
        this.f49713d = fVar;
        this.f49714e = bVar;
    }

    public static /* synthetic */ void d(b bVar, EventType eventType, String str, String str2, Map map, int i2) {
        if ((i2 & 16) != 0) {
            map = null;
        }
        bVar.c(eventType, str, str2, 9999, map);
    }

    public final void a() {
        FragmentActivity activity = this.f49711a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void b(String str, Map map) {
        String lowerCase = "error".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        in.swiggy.android.analytics.newrelic.b bVar = this.f49714e;
        if (iHashCode != -80148009) {
            if (iHashCode != 96794) {
                if (iHashCode == 96784904 && lowerCase.equals("error")) {
                    bVar.h(str, map);
                    return;
                }
            } else if (lowerCase.equals("api")) {
                bVar.b(str, map);
                return;
            }
        } else if (lowerCase.equals("generic")) {
            bVar.a(str, map);
            return;
        }
        bVar.a(str, map);
    }

    public final void c(EventType eventType, String str, String str2, int i2, Map map) {
        eventType.getClass();
        str.getClass();
        HashMap mapE = p0.e(new Pair("bl", "IM"), new Pair("storeID", this.b.d()));
        if (map != null) {
            mapE.putAll(map);
        }
        in.swiggy.android.analytics.gtm.c cVarV = this.f49712c.v(i2, str, str2, "-", mapE);
        int i3 = a.f49710a[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f49712c;
        if (i3 == 1) {
            aVar.a(cVarV);
        } else if (i3 == 2) {
            aVar.d(cVarV);
        } else {
            p.j();
        }
    }

    public final void e(String str, String str2, String str3, String str4, Function1 function1, Function0 function0) {
        FragmentManager supportFragmentManager;
        String name;
        String name2;
        str.getClass();
        str2.getClass();
        FragmentActivity activity = this.f49711a.getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        if (in.swiggy.android.commonsui.ui.fragment.e.class.isAnonymousClass()) {
            name = in.swiggy.android.commonsui.ui.fragment.e.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = in.swiggy.android.commonsui.ui.fragment.e.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        if (supportFragmentManager.findFragmentByTag(name) == null) {
            CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(2, str, str2, str3, str4, str4 == null, str4 == null, false, true, ThemeType.INSTAMART_LIGHT, null, 25216);
            customDialogV4M.Q = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(function1, customDialogV4M, function0, false, 27);
            if (in.swiggy.android.commonsui.ui.fragment.e.class.isAnonymousClass()) {
                name2 = in.swiggy.android.commonsui.ui.fragment.e.class.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = in.swiggy.android.commonsui.ui.fragment.e.class.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            customDialogV4M.show(supportFragmentManager, name2);
        }
    }

    public final void g(ArrayList arrayList, d0 d0Var, in.swiggy.android.feature.print.viewmodels.g gVar, in.swiggy.android.feature.print.viewmodels.g gVar2) {
        FragmentManager supportFragmentManager;
        d0Var.getClass();
        FragmentActivity activity = this.f49711a.getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PrintFragment");
        PrintPreviewFragment printPreviewFragment = fragmentFindFragmentByTag instanceof PrintPreviewFragment ? (PrintPreviewFragment) fragmentFindFragmentByTag : null;
        if (printPreviewFragment != null) {
            n.w(d0Var, null, null, new FragmentActionServices$updatePrintPreviewDataAndUi$1$1$1(printPreviewFragment, arrayList, gVar, gVar2, null), 3);
        }
    }
}
