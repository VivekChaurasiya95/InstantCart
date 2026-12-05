package in.swiggy.android.dogallery.ui;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.i0;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dogallery.viewmodel.DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.utils.g0;
import in.swiggy.android.view.SwiggyToolbar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/android/dogallery/ui/DineoutMenuFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dogallery/viewmodel/d;", "Lin/swiggy/android/dogallery/databinding/i;", "<init>", "()V", "com/facebook/appevents/iap/t", "in/swiggy/android/dogallery/ui/f", "in/swiggy/android/dogallery/ui/e", "do-gallery"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutMenuFragment extends BaseFragment {
    public static final /* synthetic */ int A1 = 0;
    public u1 A0;
    public androidx.viewpager2.adapter.e C0;
    public i c0;
    public final LinkedHashMap c1;
    public List e1;
    public Map g1;
    public u1 p0;
    public boolean p1;
    public boolean x1;
    public boolean y1;

    public DineoutMenuFragment() {
        super(in.swiggy.android.dogallery.f.fragment_dineout_menu, q.a(in.swiggy.android.dogallery.viewmodel.d.class));
        this.c1 = new LinkedHashMap();
        this.e1 = EmptyList.f87280a;
        this.g1 = p0.c();
    }

    public final void A1(boolean z, boolean z2) {
        Editable text = ((in.swiggy.android.dogallery.databinding.i) t1()).C.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        String string2 = StringsKt.u0(string).toString();
        if (string2.length() == 0) {
            this.e1 = EmptyList.f87280a;
            this.g1 = p0.c();
            i iVar = this.c0;
            if (iVar != null) {
                iVar.w(p0.c());
            }
            DlsTextView dlsTextView = ((in.swiggy.android.dogallery.databinding.i) t1()).E;
            dlsTextView.getClass();
            dlsTextView.setVisibility(8);
            AppCompatImageView appCompatImageView = ((in.swiggy.android.dogallery.databinding.i) t1()).x;
            appCompatImageView.getClass();
            appCompatImageView.setVisibility(8);
            AppCompatImageView appCompatImageView2 = ((in.swiggy.android.dogallery.databinding.i) t1()).w;
            appCompatImageView2.getClass();
            appCompatImageView2.setVisibility(8);
            return;
        }
        LinkedHashMap linkedHashMap = this.c1;
        if (linkedHashMap.isEmpty() && !z2) {
            DlsTextView dlsTextView2 = ((in.swiggy.android.dogallery.databinding.i) t1()).E;
            dlsTextView2.setText(getString(in.swiggy.android.dogallery.h.dineout_menu_search_processing));
            dlsTextView2.setVisibility(0);
            AppCompatImageView appCompatImageView3 = ((in.swiggy.android.dogallery.databinding.i) t1()).x;
            appCompatImageView3.getClass();
            appCompatImageView3.setVisibility(8);
            AppCompatImageView appCompatImageView4 = ((in.swiggy.android.dogallery.databinding.i) t1()).w;
            appCompatImageView4.getClass();
            appCompatImageView4.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            e eVar = (e) entry.getValue();
            List<f> list = eVar.f47105c;
            ArrayList arrayList2 = new ArrayList();
            for (f fVar : list) {
                Rect rect = fVar.b;
                if (!StringsKt.K(fVar.f47106a, string2, true)) {
                    rect = null;
                }
                if (rect != null) {
                    arrayList2.add(rect);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            Pair pair = arrayList2 != null ? new Pair(Integer.valueOf(iIntValue), new j(arrayList2, eVar.f47104a, eVar.b)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapN = p0.n(arrayList);
        this.g1 = mapN;
        List listR0 = CollectionsKt.r0(mapN.keySet());
        this.e1 = listR0;
        if (z && !listR0.isEmpty()) {
            int iIntValue2 = ((Number) CollectionsKt.U(this.e1)).intValue();
            ViewPager2 viewPager2 = ((in.swiggy.android.dogallery.databinding.i) t1()).G;
            viewPager2.getClass();
            if (viewPager2.getVisibility() == 0) {
                ((in.swiggy.android.dogallery.databinding.i) t1()).G.i(iIntValue2, false);
            } else {
                C1(iIntValue2);
            }
        }
        i iVar2 = this.c0;
        if (iVar2 != null) {
            iVar2.w(this.g1);
        }
        if (z2) {
            DlsTextView dlsTextView3 = ((in.swiggy.android.dogallery.databinding.i) t1()).E;
            dlsTextView3.setText(this.e1.isEmpty() ? getString(in.swiggy.android.dogallery.h.dineout_menu_search_no_results) : dlsTextView3.getResources().getQuantityString(in.swiggy.android.dogallery.g.dineout_menu_search_result_pages, this.e1.size(), Integer.valueOf(this.e1.size())));
            dlsTextView3.setVisibility(0);
        } else {
            DlsTextView dlsTextView4 = ((in.swiggy.android.dogallery.databinding.i) t1()).E;
            dlsTextView4.setText(getString(in.swiggy.android.dogallery.h.dineout_menu_search_processing));
            dlsTextView4.setVisibility(0);
        }
        J1(((in.swiggy.android.dogallery.databinding.i) t1()).G.getCurrentItem());
    }

    public final int B1() {
        BusinessLine businessLine = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47158f;
        ThemeType themeType = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47157e;
        if (themeType == null) {
            themeType = ThemeType.DINEOUT_LIGHT;
        }
        boolean zW = s.w(themeType);
        if (businessLine == BusinessLine.Events) {
            return zW ? in.swiggy.android.dogallery.d.dls_ck_events_placeholder_dark : in.swiggy.android.dogallery.d.dls_ck_events_placeholder;
        }
        return -1;
    }

    public final void C1(int i2) {
        Context f30397e = getF30397e();
        i iVar = null;
        if (f30397e != null) {
            ArrayList arrayList = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47159g;
            in.swiggy.android.commonsui.utils.dls.j jVar = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47165m;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
            in.swiggy.android.commonsui.utils.dls.i iVar2 = ((in.swiggy.android.dogallery.viewmodel.d) u1()).o;
            if (iVar2 == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            iVar = new i(f30397e, arrayList, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, B1(), false, null, false, 30));
        }
        this.c0 = iVar;
        int i3 = 1;
        ((in.swiggy.android.dogallery.databinding.i) t1()).G.setOffscreenPageLimit(1);
        ((in.swiggy.android.dogallery.databinding.i) t1()).G.setAdapter(this.c0);
        i iVar3 = this.c0;
        if (iVar3 != null) {
            iVar3.w(this.g1);
        }
        ((in.swiggy.android.dogallery.databinding.i) t1()).G.i(i2, false);
        androidx.viewpager2.adapter.e eVar = this.C0;
        if (eVar != null) {
            ((in.swiggy.android.dogallery.databinding.i) t1()).G.k(eVar);
        }
        androidx.viewpager2.adapter.e eVar2 = new androidx.viewpager2.adapter.e(this, i3);
        ((in.swiggy.android.dogallery.databinding.i) t1()).G.f(eVar2);
        this.C0 = eVar2;
        I1(i2);
        in.swiggy.android.dogallery.viewmodel.d dVar = (in.swiggy.android.dogallery.viewmodel.d) u1();
        dVar.getClass();
        dVar.w.f("");
        ViewPager2 viewPager2 = ((in.swiggy.android.dogallery.databinding.i) t1()).G;
        viewPager2.getClass();
        viewPager2.setVisibility(0);
        H1(true);
    }

    public final void D1() {
        ArrayList arrayList = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47159g;
        int size = arrayList != null ? arrayList.size() : 0;
        int i2 = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47160h;
        if (1 > i2 || i2 >= size) {
            C1(0);
        } else {
            C1(((in.swiggy.android.dogallery.viewmodel.d) u1()).f47160h);
        }
    }

    public final void E1() {
        ThemeType themeType = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47157e;
        if (themeType == null) {
            themeType = ThemeType.DINEOUT_LIGHT;
        }
        boolean zW = s.w(themeType);
        int iR3 = ((in.swiggy.android.dogallery.viewmodel.d) u1()).R3();
        LayoutInflater.Factory activity = getActivity();
        g0 g0Var = activity instanceof g0 ? (g0) activity : null;
        if (g0Var != null) {
            g0Var.a(iR3, zW);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    public final void F1() {
        Editable text;
        String url;
        Pair pair;
        if (!((in.swiggy.android.dogallery.viewmodel.d) u1()).f47164l || this.x1 || (text = ((in.swiggy.android.dogallery.databinding.i) t1()).C.getText()) == null || StringsKt.T(text)) {
            return;
        }
        Iterable iterable = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47159g;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        Iterable<Media> iterable2 = iterable;
        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
            return;
        }
        for (Media media : iterable2) {
            if (Intrinsics.e(media.getType(), "IMAGE") && (url = media.getUrl()) != null && !StringsKt.T(url)) {
                this.x1 = true;
                u1 u1Var = this.p0;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.p1 = false;
                this.c1.clear();
                Context f30397e = getF30397e();
                if (f30397e == null) {
                    return;
                }
                Iterable iterable3 = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47159g;
                if (iterable3 == null) {
                    iterable3 = EmptyList.f87280a;
                }
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                for (Object obj : iterable3) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    Media media2 = (Media) obj;
                    String url2 = media2.getUrl();
                    if (url2 == null) {
                        pair = null;
                    } else {
                        if (!Intrinsics.e(media2.getType(), "IMAGE") || StringsKt.T(url2)) {
                            url2 = null;
                        }
                        if (url2 != null) {
                            pair = new Pair(Integer.valueOf(i2), url2);
                        } else {
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                    i2 = i3;
                }
                if (arrayList.isEmpty()) {
                    this.p1 = true;
                    DlsTextView dlsTextView = ((in.swiggy.android.dogallery.databinding.i) t1()).E;
                    dlsTextView.getClass();
                    dlsTextView.setVisibility(8);
                    return;
                }
                Editable text2 = ((in.swiggy.android.dogallery.databinding.i) t1()).C.getText();
                if (text2 != null && !StringsKt.T(text2)) {
                    DlsTextView dlsTextView2 = ((in.swiggy.android.dogallery.databinding.i) t1()).E;
                    dlsTextView2.setText(getString(in.swiggy.android.dogallery.h.dineout_menu_search_processing));
                    dlsTextView2.setVisibility(0);
                }
                Context applicationContext = f30397e.getApplicationContext();
                int i4 = getResources().getDisplayMetrics().widthPixels;
                in.swiggy.android.commonsui.utils.dls.j jVar = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47165m;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                this.p0 = n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new DineoutMenuFragment$processMenuImages$2(arrayList, this, applicationContext, aVarB, i4, null), 3);
                return;
            }
        }
    }

    public final void H1(boolean z) {
        View decorView;
        com.facebook.appevents.cloudbridge.c m2Var;
        com.facebook.appevents.cloudbridge.c m2Var2;
        SwiggyToolbar swiggyToolbar = ((in.swiggy.android.dogallery.databinding.i) t1()).F;
        if (z) {
            swiggyToolbar.setNavigationUpButtonIconAppearance(o.DefaultBackButtonIconAppearanceWhite);
        } else {
            swiggyToolbar.setNavigationUpButtonIconAppearance(o.DefaultBackButtonIconAppearance);
        }
        ((in.swiggy.android.dogallery.databinding.i) t1()).F.C(!z, false);
        if (z) {
            LayoutInflater.Factory activity = getActivity();
            g0 g0Var = activity instanceof g0 ? (g0) activity : null;
            if (g0Var != null) {
                g0Var.a(-16777216, true);
            }
            FragmentActivity activity2 = getActivity();
            Window window = activity2 != null ? activity2.getWindow() : null;
            decorView = window != null ? window.getDecorView() : null;
            if (window != null && decorView != null) {
                v vVar = new v(decorView);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    m2Var2 = new o2(window, vVar);
                } else if (i2 >= 30) {
                    m2Var2 = new n2(window, vVar);
                } else {
                    m2Var2 = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                }
                m2Var2.B();
                m2Var2.Z(false);
            }
            ((in.swiggy.android.dogallery.databinding.i) t1()).A.setBackgroundColor(-16777216);
            return;
        }
        E1();
        ThemeType themeType = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47157e;
        if (themeType == null) {
            themeType = ThemeType.DINEOUT_LIGHT;
        }
        boolean z2 = !s.w(themeType);
        FragmentActivity activity3 = getActivity();
        Window window2 = activity3 != null ? activity3.getWindow() : null;
        decorView = window2 != null ? window2.getDecorView() : null;
        if (window2 != null && decorView != null) {
            v vVar2 = new v(decorView);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 35) {
                m2Var = new o2(window2, vVar2);
            } else if (i3 >= 30) {
                m2Var = new n2(window2, vVar2);
            } else {
                m2Var = i3 >= 26 ? new m2(window2, vVar2) : new l2(window2, vVar2);
            }
            m2Var.B();
            m2Var.Z(z2);
        }
        ((in.swiggy.android.dogallery.databinding.i) t1()).A.setBackgroundColor(((in.swiggy.android.dogallery.viewmodel.d) u1()).R3());
    }

    public final void I1(int i2) {
        DlsTextView dlsTextView = ((in.swiggy.android.dogallery.databinding.i) t1()).y;
        dlsTextView.getClass();
        dlsTextView.setVisibility(0);
        ArrayList arrayList = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47159g;
        String string = getString(in.swiggy.android.dogallery.h.dineout_menu_image_counter, Integer.valueOf(i2 + 1), Integer.valueOf(arrayList != null ? arrayList.size() : 0));
        string.getClass();
        ((in.swiggy.android.dogallery.databinding.i) t1()).y.setText(string);
    }

    public final void J1(int i2) {
        boolean z;
        AppCompatImageView appCompatImageView = ((in.swiggy.android.dogallery.databinding.i) t1()).x;
        appCompatImageView.getClass();
        List list = this.e1;
        boolean z2 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((Number) it.next()).intValue() < i2) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        appCompatImageView.setVisibility(z ? 0 : 8);
        AppCompatImageView appCompatImageView2 = ((in.swiggy.android.dogallery.databinding.i) t1()).w;
        appCompatImageView2.getClass();
        List list2 = this.e1;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
            } while (((Number) it2.next()).intValue() <= i2);
        } else {
            z2 = false;
            break;
        }
        appCompatImageView2.setVisibility(z2 ? 0 : 8);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Uri uri;
        String queryParameter;
        String str;
        layoutInflater.getClass();
        in.swiggy.android.dogallery.viewmodel.d dVar = (in.swiggy.android.dogallery.viewmodel.d) u1();
        Bundle arguments = getArguments();
        dVar.getClass();
        if (arguments != null) {
            boolean zContainsKey = arguments.containsKey("deeplink");
            boolean zContainsKey2 = arguments.containsKey("menu_images");
            boolean z = true;
            if (zContainsKey) {
                String string = arguments.getString("deeplink");
                if (string != null) {
                    try {
                        uri = string.length() == 0 ? null : Uri.parse(string);
                    } catch (Exception e2) {
                        w.l("UriUtil", e2);
                    }
                }
                List<String> pathSegments = uri != null ? uri.getPathSegments() : null;
                String str2 = "";
                if (uri == null || (queryParameter = uri.getQueryParameter("imageId")) == null) {
                    queryParameter = "";
                }
                dVar.u = queryParameter;
                dVar.f47162j = uri != null ? uri.getBooleanQueryParameter("apiCall", false) : false;
                if (pathSegments != null && (str = (String) CollectionsKt.W(0, pathSegments)) != null) {
                    str2 = str;
                }
                dVar.t = str2;
                dVar.f47163k = (uri != null && uri.getBooleanQueryParameter("focusSearch", false)) || arguments.getBoolean("focusSearch", false);
                if (dVar.t.length() > 0) {
                    u1 u1Var = dVar.n;
                    if (u1Var != null) {
                        p.c(u1Var);
                    }
                    dVar.s.f(Boolean.TRUE);
                    dVar.n = n.w(ViewModelKt.getViewModelScope(dVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1(null, dVar), 2);
                }
            }
            if (zContainsKey2) {
                dVar.f47159g = arguments.getParcelableArrayList("menu_images");
                dVar.f47160h = arguments.getInt("start_index", 0);
                dVar.f47161i = arguments.getBoolean("skip_preview_page", false);
                dVar.f47163k = dVar.f47163k || arguments.getBoolean("focusSearch", false);
            }
            Serializable serializable = arguments.getSerializable("theme_type");
            dVar.f47157e = serializable instanceof ThemeType ? (ThemeType) serializable : null;
            Serializable serializable2 = arguments.getSerializable("business_line");
            dVar.f47158f = serializable2 instanceof BusinessLine ? (BusinessLine) serializable2 : null;
            if (!arguments.containsKey("enableMenuSearch") ? !(!dVar.f47161i || dVar.f47163k) : !(arguments.getBoolean("enableMenuSearch") || dVar.f47163k)) {
                z = false;
            }
            dVar.f47164l = z;
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        u1 u1Var = this.A0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.A0 = null;
        u1 u1Var2 = this.p0;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.p0 = null;
        this.x1 = false;
        this.p1 = false;
        androidx.viewpager2.adapter.e eVar = this.C0;
        if (eVar != null) {
            ((in.swiggy.android.dogallery.databinding.i) t1()).G.k(eVar);
        }
        this.C0 = null;
        this.c0 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        k kVar;
        super.onPause();
        i iVar = this.c0;
        if (iVar == null || (kVar = (k) iVar.f47128i) == null) {
            return;
        }
        kVar.v.onVideoViewStateChanged(LifeCycleVideoViewConstants.ON_DISAPPEARED);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        k kVar;
        super.onResume();
        i iVar = this.c0;
        if (iVar == null || (kVar = (k) iVar.f47128i) == null) {
            return;
        }
        kVar.v.onVideoViewStateChanged(LifeCycleVideoViewConstants.ON_APPEARED);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        SwiggyToolbar swiggyToolbar = ((in.swiggy.android.dogallery.databinding.i) t1()).F;
        new WeakHashMap();
        if (swiggyToolbar == null) {
            com.google.gson.internal.c.t("Toolbar is necessary to create UIComponentService");
            return;
        }
        final int i2 = 0;
        swiggyToolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dogallery.ui.c
            public final /* synthetic */ DineoutMenuFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:12:0x0035  */
            /* JADX WARN: Code duplicated, block: B:22:0x0073  */
            /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                i0 onBackPressedDispatcher;
                Integer num;
                Integer num2;
                int i3 = i2;
                Object obj = null;
                DineoutMenuFragment dineoutMenuFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = DineoutMenuFragment.A1;
                        ViewPager2 viewPager2 = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G;
                        viewPager2.getClass();
                        if (viewPager2.getVisibility() != 0 || ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).f47161i || ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).t.length() != 0) {
                            in.swiggy.android.analytics.interfaces.a aVar = ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).p;
                            if (aVar == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            aVar.d(aVar.s("DO-Menu", "go-back", "back-click", 9999, null, null));
                            FragmentActivity activity = dineoutMenuFragment.getActivity();
                            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                                return;
                            }
                            onBackPressedDispatcher.c();
                            return;
                        }
                        ViewPager2 viewPager3 = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G;
                        viewPager3.getClass();
                        viewPager3.setVisibility(8);
                        DlsTextView dlsTextView = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).y;
                        dlsTextView.getClass();
                        dlsTextView.setVisibility(8);
                        dineoutMenuFragment.H1(false);
                        in.swiggy.android.dogallery.viewmodel.d dVar = (in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1();
                        String string = dineoutMenuFragment.getResources().getString(in.swiggy.android.dogallery.h.menu_text);
                        string.getClass();
                        dVar.getClass();
                        dVar.w.f(string);
                        return;
                    case 1:
                        List list = dineoutMenuFragment.e1;
                        ListIterator listIterator = list.listIterator(list.size());
                        while (listIterator.hasPrevious()) {
                            Object objPrevious = listIterator.previous();
                            if (((Number) objPrevious).intValue() < ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.getCurrentItem()) {
                                obj = objPrevious;
                                num = (Integer) obj;
                                if (num != null) {
                                    ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num.intValue(), true);
                                    return;
                                }
                                return;
                            }
                        }
                        num = (Integer) obj;
                        if (num != null) {
                            ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num.intValue(), true);
                            return;
                        }
                        return;
                    default:
                        for (Object obj2 : dineoutMenuFragment.e1) {
                            if (((Number) obj2).intValue() > ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.getCurrentItem()) {
                                obj = obj2;
                                num2 = (Integer) obj;
                                if (num2 != null) {
                                    ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num2.intValue(), true);
                                    return;
                                }
                                return;
                            }
                        }
                        num2 = (Integer) obj;
                        if (num2 != null) {
                            ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num2.intValue(), true);
                            return;
                        }
                        return;
                }
            }
        });
        final int i3 = 1;
        final int i4 = 2;
        if (((in.swiggy.android.dogallery.viewmodel.d) u1()).f47164l) {
            ((in.swiggy.android.dogallery.databinding.i) t1()).C.setOnFocusChangeListener(new in.swiggy.android.docamerapaybill.fragments.g(this, i4));
            AppCompatEditText appCompatEditText = ((in.swiggy.android.dogallery.databinding.i) t1()).C;
            appCompatEditText.getClass();
            appCompatEditText.addTextChangedListener(new g(this));
            ((in.swiggy.android.dogallery.databinding.i) t1()).x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dogallery.ui.c
                public final /* synthetic */ DineoutMenuFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code duplicated, block: B:12:0x0035  */
                /* JADX WARN: Code duplicated, block: B:22:0x0073  */
                /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    i0 onBackPressedDispatcher;
                    Integer num;
                    Integer num2;
                    int i5 = i3;
                    Object obj = null;
                    DineoutMenuFragment dineoutMenuFragment = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = DineoutMenuFragment.A1;
                            ViewPager2 viewPager2 = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G;
                            viewPager2.getClass();
                            if (viewPager2.getVisibility() != 0 || ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).f47161i || ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).t.length() != 0) {
                                in.swiggy.android.analytics.interfaces.a aVar = ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).p;
                                if (aVar == null) {
                                    Intrinsics.l("mSwiggyEventHandler");
                                    throw null;
                                }
                                aVar.d(aVar.s("DO-Menu", "go-back", "back-click", 9999, null, null));
                                FragmentActivity activity = dineoutMenuFragment.getActivity();
                                if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                                    return;
                                }
                                onBackPressedDispatcher.c();
                                return;
                            }
                            ViewPager2 viewPager3 = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G;
                            viewPager3.getClass();
                            viewPager3.setVisibility(8);
                            DlsTextView dlsTextView = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).y;
                            dlsTextView.getClass();
                            dlsTextView.setVisibility(8);
                            dineoutMenuFragment.H1(false);
                            in.swiggy.android.dogallery.viewmodel.d dVar = (in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1();
                            String string = dineoutMenuFragment.getResources().getString(in.swiggy.android.dogallery.h.menu_text);
                            string.getClass();
                            dVar.getClass();
                            dVar.w.f(string);
                            return;
                        case 1:
                            List list = dineoutMenuFragment.e1;
                            ListIterator listIterator = list.listIterator(list.size());
                            while (listIterator.hasPrevious()) {
                                Object objPrevious = listIterator.previous();
                                if (((Number) objPrevious).intValue() < ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.getCurrentItem()) {
                                    obj = objPrevious;
                                    num = (Integer) obj;
                                    if (num != null) {
                                        ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num.intValue(), true);
                                        return;
                                    }
                                    return;
                                }
                            }
                            num = (Integer) obj;
                            if (num != null) {
                                ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num.intValue(), true);
                                return;
                            }
                            return;
                        default:
                            for (Object obj2 : dineoutMenuFragment.e1) {
                                if (((Number) obj2).intValue() > ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.getCurrentItem()) {
                                    obj = obj2;
                                    num2 = (Integer) obj;
                                    if (num2 != null) {
                                        ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num2.intValue(), true);
                                        return;
                                    }
                                    return;
                                }
                            }
                            num2 = (Integer) obj;
                            if (num2 != null) {
                                ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num2.intValue(), true);
                                return;
                            }
                            return;
                    }
                }
            });
            ((in.swiggy.android.dogallery.databinding.i) t1()).w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dogallery.ui.c
                public final /* synthetic */ DineoutMenuFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code duplicated, block: B:12:0x0035  */
                /* JADX WARN: Code duplicated, block: B:22:0x0073  */
                /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    i0 onBackPressedDispatcher;
                    Integer num;
                    Integer num2;
                    int i5 = i4;
                    Object obj = null;
                    DineoutMenuFragment dineoutMenuFragment = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = DineoutMenuFragment.A1;
                            ViewPager2 viewPager2 = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G;
                            viewPager2.getClass();
                            if (viewPager2.getVisibility() != 0 || ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).f47161i || ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).t.length() != 0) {
                                in.swiggy.android.analytics.interfaces.a aVar = ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).p;
                                if (aVar == null) {
                                    Intrinsics.l("mSwiggyEventHandler");
                                    throw null;
                                }
                                aVar.d(aVar.s("DO-Menu", "go-back", "back-click", 9999, null, null));
                                FragmentActivity activity = dineoutMenuFragment.getActivity();
                                if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                                    return;
                                }
                                onBackPressedDispatcher.c();
                                return;
                            }
                            ViewPager2 viewPager3 = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G;
                            viewPager3.getClass();
                            viewPager3.setVisibility(8);
                            DlsTextView dlsTextView = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).y;
                            dlsTextView.getClass();
                            dlsTextView.setVisibility(8);
                            dineoutMenuFragment.H1(false);
                            in.swiggy.android.dogallery.viewmodel.d dVar = (in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1();
                            String string = dineoutMenuFragment.getResources().getString(in.swiggy.android.dogallery.h.menu_text);
                            string.getClass();
                            dVar.getClass();
                            dVar.w.f(string);
                            return;
                        case 1:
                            List list = dineoutMenuFragment.e1;
                            ListIterator listIterator = list.listIterator(list.size());
                            while (listIterator.hasPrevious()) {
                                Object objPrevious = listIterator.previous();
                                if (((Number) objPrevious).intValue() < ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.getCurrentItem()) {
                                    obj = objPrevious;
                                    num = (Integer) obj;
                                    if (num != null) {
                                        ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num.intValue(), true);
                                        return;
                                    }
                                    return;
                                }
                            }
                            num = (Integer) obj;
                            if (num != null) {
                                ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num.intValue(), true);
                                return;
                            }
                            return;
                        default:
                            for (Object obj2 : dineoutMenuFragment.e1) {
                                if (((Number) obj2).intValue() > ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.getCurrentItem()) {
                                    obj = obj2;
                                    num2 = (Integer) obj;
                                    if (num2 != null) {
                                        ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num2.intValue(), true);
                                        return;
                                    }
                                    return;
                                }
                            }
                            num2 = (Integer) obj;
                            if (num2 != null) {
                                ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).G.i(num2.intValue(), true);
                                return;
                            }
                            return;
                    }
                }
            });
            if (((in.swiggy.android.dogallery.viewmodel.d) u1()).f47163k && ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47164l) {
                this.y1 = true;
                ((in.swiggy.android.dogallery.databinding.i) t1()).C.post(new in.swiggy.android.commonsui.swipeslider.e(this, 16));
            }
        }
        ((in.swiggy.android.dogallery.viewmodel.d) u1()).v.observe(getViewLifecycleOwner(), new b(i4, new d(this, 0)));
        E1();
        if (((in.swiggy.android.dogallery.viewmodel.d) u1()).f47162j) {
            return;
        }
        if (((in.swiggy.android.dogallery.viewmodel.d) u1()).f47161i) {
            D1();
            return;
        }
        ((in.swiggy.android.dogallery.databinding.i) t1()).z.setLayoutManager(new LinearLayoutManager(getF30397e()));
        Context f30397e = getF30397e();
        i iVar = null;
        if (f30397e != null) {
            ArrayList arrayList = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47159g;
            in.swiggy.android.commonsui.utils.dls.j jVar = ((in.swiggy.android.dogallery.viewmodel.d) u1()).f47165m;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
            in.swiggy.android.commonsui.utils.dls.i iVar2 = ((in.swiggy.android.dogallery.viewmodel.d) u1()).o;
            if (iVar2 == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            iVar = new i(f30397e, arrayList, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, B1(), false, null, false, 30), new d(this, 1));
        }
        ((in.swiggy.android.dogallery.databinding.i) t1()).z.setAdapter(iVar);
        in.swiggy.android.dogallery.viewmodel.d dVar = (in.swiggy.android.dogallery.viewmodel.d) u1();
        String string = getResources().getString(in.swiggy.android.dogallery.h.menu_text);
        string.getClass();
        dVar.getClass();
        dVar.w.f(string);
    }
}
