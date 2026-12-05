package in.swiggy.android.splashcommon.service;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.v;
import androidx.core.view.a1;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.cloudbridge.c;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.interfaces.g;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.splashcommon.b;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.commoninterfaces.fragmentservices.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f64538a;
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f64539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f64540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.a f64541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.deeplink.interfaces.a f64542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f64543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f64544h;

    public a(Fragment fragment, AppCompatActivity appCompatActivity, b bVar) {
        bVar.getClass();
        this.f64538a = fragment;
        this.b = appCompatActivity;
        this.f64539c = bVar;
        LayoutInflater.Factory activity = fragment.getActivity();
        t tVar = null;
        in.swiggy.android.splashcommon.interfaces.b bVar2 = activity instanceof in.swiggy.android.splashcommon.interfaces.b ? (in.swiggy.android.splashcommon.interfaces.b) activity : null;
        if (bVar2 != null) {
            Object obj = ((HomeActivity) bVar2).u1().get();
            obj.getClass();
            tVar = (t) obj;
        }
        this.f64544h = tVar;
    }

    public final void a(boolean z) {
        Window window;
        c m2Var;
        Window window2;
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.c("actual-splash-time"));
        in.swiggy.android.deeplink.interfaces.a aVar = this.f64542f;
        if (aVar == null) {
            Intrinsics.l("bottomBarNavigator");
            throw null;
        }
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) aVar).b;
        if (str == null) {
            str = "";
        }
        t tVar = this.f64544h;
        if (tVar != null) {
            ((o) tVar).m0(str);
        }
        if (tVar != null) {
            ((o) tVar).w0(true);
        }
        b(this.f64538a);
        AppCompatActivity appCompatActivity = this.b;
        if (appCompatActivity != null && (window2 = appCompatActivity.getWindow()) != null) {
            window2.setNavigationBarColor(-1);
        }
        if (appCompatActivity != null && Build.VERSION.SDK_INT >= 28) {
            appCompatActivity.getWindow().setNavigationBarDividerColor(appCompatActivity.getColor(f.blackGrape0));
            Window window3 = appCompatActivity.getWindow();
            v vVar = new v(appCompatActivity.getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window3, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window3, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window3, vVar) : new l2(window3, vVar);
            }
            m2Var.Y(true);
        }
        if (Build.VERSION.SDK_INT >= 29 && appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
            window.setNavigationBarContrastEnforced(true);
        }
        if (!z || tVar == null) {
            return;
        }
        ((o) tVar).o0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Fragment fragment) {
        Object next;
        View view;
        FragmentManager supportFragmentManager;
        q1 q1VarBeginTransaction;
        AppCompatActivity appCompatActivity = this.b;
        if (appCompatActivity != 0 && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null && (q1VarBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            q1VarBeginTransaction.i(fragment);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
        boolean z = appCompatActivity instanceof in.swiggy.android.splashcommon.interfaces.b;
        in.swiggy.android.splashcommon.interfaces.b bVar = z ? (in.swiggy.android.splashcommon.interfaces.b) appCompatActivity : null;
        if (bVar != null) {
            ((HomeActivity) bVar).w1().U.removeAllViews();
        }
        if (this.f64539c.f64514f) {
            in.swiggy.android.splashcommon.interfaces.b bVar2 = z ? (in.swiggy.android.splashcommon.interfaces.b) appCompatActivity : null;
            if (bVar2 != null) {
                HomeActivity homeActivity = (HomeActivity) bVar2;
                z zVar = (z) ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).p0.b;
                a5 a5Var = zVar instanceof a5 ? (a5) zVar : null;
                if (a5Var != null) {
                    FrameLayout frameLayout = a5Var.w;
                    frameLayout.getClass();
                    List listO = s.o(new a1(frameLayout));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listO) {
                        if (((View) obj).getVisibility() == 0) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        view = (View) next;
                        if (view instanceof ImAddressSelectorItem) {
                            break;
                        }
                    } while (!(view instanceof AddressSelectorItem));
                    View view2 = (View) next;
                    if (view2 instanceof ImAddressSelectorItem) {
                        ImAddressSelectorItem imAddressSelectorItem = (ImAddressSelectorItem) view2;
                        imAddressSelectorItem.getAddressIcon().setAlpha(1.0f);
                        imAddressSelectorItem.getSla().setAlpha(1.0f);
                    } else if (view2 instanceof AddressSelectorItem) {
                        AddressSelectorItem addressSelectorItem = (AddressSelectorItem) view2;
                        addressSelectorItem.getIconIvBinding().setAlpha(1.0f);
                        addressSelectorItem.getSla().setAlpha(1.0f);
                    }
                }
                dagger.a aVar = homeActivity.O;
                if (aVar == null) {
                    Intrinsics.l("splashRevampUseCase");
                    throw null;
                }
                ((b) aVar.get()).d(false);
                LifecycleOwner lifecycleOwnerV = ((o) ((t) homeActivity.u1().get())).v();
                g gVar = lifecycleOwnerV instanceof g ? (g) lifecycleOwnerV : null;
                if (gVar != null) {
                    gVar.z();
                }
                homeActivity.v1().e4();
                homeActivity.Q1();
            }
        }
    }
}
