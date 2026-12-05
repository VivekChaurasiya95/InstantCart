package in.swiggy.android.feature.bottombar.l1bottombar;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.discovery.fragment.r;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f47782a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f47783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f47784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f47785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f47786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f47788h;

    public b(dagger.a aVar, ImmutableSet immutableSet, dagger.a aVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, r rVar) {
        aVar.getClass();
        immutableSet.getClass();
        this.f47782a = aVar;
        this.b = immutableSet;
        this.f47783c = aVar2;
        this.f47784d = bVar;
        this.f47785e = rVar;
        this.f47786f = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 11));
        this.f47788h = new ArrayList();
    }

    public static ArrayList f(Fragment fragment) {
        Fragment fragmentFindFragmentByTag;
        fragment.getClass();
        ArrayList arrayList = new ArrayList();
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        childFragmentManager.getClass();
        List<Fragment> fragments = childFragmentManager.getFragments();
        fragments.getClass();
        for (Fragment fragment2 : fragments) {
            String tag = fragment2.getTag();
            if (tag != null && !a0.j("Food", "Instamart", "Dineout", "Gifting").contains(tag) && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(fragment2.getTag())) != null) {
                arrayList.add(fragmentFindFragmentByTag);
            }
        }
        return arrayList;
    }

    public final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Lazy lazy = l.f30816a;
        return (l.f(str) || ((in.swiggy.android.discovery.dynamicbottombar.e) this.f47782a.get()).a(str, this.f47788h) == null) ? false : true;
    }

    public final ArrayList b() {
        return this.f47788h;
    }

    public final String c() {
        return this.f47787g;
    }

    public final int d(String str) {
        str.getClass();
        in.swiggy.android.discovery.dynamicbottombar.e eVar = (in.swiggy.android.discovery.dynamicbottombar.e) this.f47782a.get();
        ArrayList arrayList = this.f47788h;
        String strA = eVar.a(str, arrayList);
        int i2 = -1;
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            if (Intrinsics.e(((BottomBarInfo) obj).getCta().getLink(), strA)) {
                i2 = i3;
            }
            i3 = i4;
        }
        return i2;
    }

    public final String e(String str) {
        str.getClass();
        if (com.facebook.appevents.cloudbridge.c.C(str)) {
            return "Food";
        }
        if (com.bumptech.glide.e.F(str)) {
            return "Instamart";
        }
        if (com.bumptech.glide.e.A(str)) {
            return "Dineout";
        }
        if (com.bumptech.glide.e.E(str)) {
            return "Gifting";
        }
        in.swiggy.android.discovery.dynamicbottombar.e eVar = (in.swiggy.android.discovery.dynamicbottombar.e) this.f47782a.get();
        ArrayList<BottomBarInfo> arrayList = this.f47788h;
        String strA = eVar.a(str, arrayList);
        for (BottomBarInfo bottomBarInfo : arrayList) {
            if (Intrinsics.e(bottomBarInfo.getCta().getLink(), strA)) {
                String title = bottomBarInfo.getTitle();
                return title == null ? "" : title;
            }
        }
        return "";
    }

    public final void g(String str) {
        this.f47787g = str;
    }
}
