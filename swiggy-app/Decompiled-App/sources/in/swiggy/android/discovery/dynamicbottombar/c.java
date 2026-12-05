package in.swiggy.android.discovery.dynamicbottombar;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.commonapp.databinding.f2;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.feature.dbbpopup.view.FYICrouton;
import in.swiggy.android.feature.dbbpopup.view.viewmodel.f;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mndutils.interfaces.v;
import in.swiggy.android.mvvm.home.services.j;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager2 f41803a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f41804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f41805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.a f41806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f41807f;

    public c(ViewPager2 viewPager2, j jVar, dagger.a aVar, d dVar, in.swiggy.android.deeplink.interfaces.a aVar2, in.swiggy.android.deeplink.interfaces.b bVar) {
        viewPager2.getClass();
        dVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        this.f41803a = viewPager2;
        this.b = jVar;
        this.f41804c = aVar;
        this.f41805d = dVar;
        this.f41806e = aVar2;
        this.f41807f = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Bundle bundle, String str) {
        Bundle bundleB;
        boolean z;
        int i2;
        FYICrouton fYICrouton;
        boolean z2;
        Fragment fragmentC;
        w wVarV1;
        c cVar = this;
        str.getClass();
        dagger.a aVar = cVar.f41804c;
        t tVar = (t) aVar.get();
        if (tVar != null) {
            o oVar = (o) tVar;
            if (!oVar.t().f64514f && !oVar.t().b) {
                AppCompatActivity appCompatActivity = oVar.f57674a;
                HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
                if (homeActivity != null && (wVarV1 = homeActivity.v1()) != null) {
                    wVarV1.e4();
                }
            }
            oVar.t().b = true;
        }
        in.swiggy.android.deeplinks.a aVar2 = (in.swiggy.android.deeplinks.a) cVar.f41807f;
        String strE = aVar2.e(str);
        Object obj = aVar.get();
        obj.getClass();
        t tVar2 = (t) obj;
        d dVar = cVar.f41805d;
        dVar.getClass();
        Set<in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a> set = dVar.f41809c;
        strE.getClass();
        Lazy lazy = l.f30816a;
        String strZ = StringsKt.Z(strE, RemoteSettings.FORWARD_SLASH_STRING);
        for (in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a aVar3 : set) {
            if (aVar3.a(strZ)) {
                Function0 function0C = aVar3.c(strE, tVar2);
                Lazy lazy2 = l.f30816a;
                String strZ2 = StringsKt.Z(strE, RemoteSettings.FORWARD_SLASH_STRING);
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        bundleB = null;
                        break;
                    }
                    in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a aVar4 = (in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a) it.next();
                    if (aVar4.a(strZ2)) {
                        bundleB = aVar4.b(strE);
                        break;
                    }
                }
                boolean zX = x.x(strE, "toing://", false);
                String strH = zX ? strE : strE.length() == 0 ? null : dVar.f41808a.h(strE);
                int iA = zX ? 0 : dVar.a(strE);
                j jVar = cVar.b;
                HomeActivity homeActivity2 = jVar.f57658a;
                jVar.o();
                b bVar = (b) cVar.f41806e;
                String str2 = bVar.b;
                if (str2 == null) {
                    str2 = "";
                }
                int iA2 = dVar.a(str2);
                if (iA2 == iA && (fragmentC = jVar.c()) != 0 && fragmentC.isVisible() && (fragmentC instanceof v)) {
                    ((v) fragmentC).n0(null);
                }
                boolean z3 = iA2 != iA;
                LifecycleOwner lifecycleOwnerC = jVar.c();
                in.swiggy.android.swiggylynx.lynxFragment.b bVar2 = lifecycleOwnerC instanceof in.swiggy.android.swiggylynx.lynxFragment.b ? (in.swiggy.android.swiggylynx.lynxFragment.b) lifecycleOwnerC : null;
                if (bVar2 != null) {
                    LynxFragment lynxFragment = (LynxFragment) bVar2;
                    if (lynxFragment.I1().Y3() && lynxFragment.I1().y) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = true;
                }
                if (strH == null) {
                    i2 = iA2;
                } else {
                    if (iA2 != iA) {
                        cVar.b(false);
                    }
                    bVar.b = strH;
                    Bundle bundle2 = bundle == null ? bundleB : bundle;
                    if (jVar.f57669m) {
                        jVar.f57669m = false;
                        jVar.f().P.setAdapter(new in.swiggy.android.commonsui.viewpager.b(homeActivity2));
                    }
                    v0 adapter = cVar.f41803a.getAdapter();
                    in.swiggy.android.commonsui.viewpager.b bVar3 = adapter instanceof in.swiggy.android.commonsui.viewpager.b ? (in.swiggy.android.commonsui.viewpager.b) adapter : null;
                    if (bVar3 != null) {
                        String str3 = strH;
                        i2 = iA2;
                        bVar3.D(str3, function0C, new androidx.compose.animation.core.a(bVar3, str3, cVar, bundle2, 17));
                    } else {
                        i2 = iA2;
                    }
                }
                if (i2 != iA) {
                    if (((in.swiggy.android.apputils.bottombar.d) jVar.r.getF87262a()).b().size() >= 2) {
                        LifecycleOwner lifecycleOwnerC2 = jVar.c();
                        in.swiggy.android.swiggylynx.lynxFragment.b bVar4 = lifecycleOwnerC2 instanceof in.swiggy.android.swiggylynx.lynxFragment.b ? (in.swiggy.android.swiggylynx.lynxFragment.b) lifecycleOwnerC2 : null;
                        if (bVar4 != null) {
                            LynxFragment lynxFragment2 = (LynxFragment) bVar4;
                            if (lynxFragment2.I1().Y3() && lynxFragment2.I1().y) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else {
                            z2 = true;
                        }
                        boolean z4 = z && z2;
                        jVar.p(z2, z4);
                        jVar.q(z2, z4);
                        jVar.k(z2);
                    } else {
                        jVar.k(false);
                    }
                    jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    jVar.f().X.setVisibility(0);
                    Fragment fragmentC2 = jVar.c();
                    if (Intrinsics.e(fragmentC2 != 0 ? Boolean.valueOf(fragmentC2.isVisible()) : null, Boolean.TRUE) && (fragmentC2 instanceof in.swiggy.android.discovery.interfaces.e)) {
                        ((c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) fragmentC2)).u1()).getClass();
                    }
                    jVar.t();
                }
                if (iA != -1) {
                    DynamicBottomBar dynamicBottomBarE = jVar.e();
                    if (dynamicBottomBarE != null) {
                        dynamicBottomBarE.setSelectedTab(iA);
                    }
                    in.swiggy.android.discovery.category.c cVarS3 = homeActivity2.v1().T4().S3();
                    if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) cVarS3.f41664f.get())).u()) {
                        cVarS3.f41669k.invoke();
                        cVarS3.x.f(iA);
                        cVarS3.w.f(iA);
                        cVarS3.W3(iA);
                    }
                }
                jVar.g();
                if (z3) {
                    homeActivity2.W0();
                    String str4 = bVar.b;
                    String strD = jVar.d();
                    if (str4 == null) {
                        str4 = "";
                    }
                    ((o) ((t) aVar.get())).B0(com.bumptech.glide.e.A(aVar2.e(str4)) && com.bumptech.glide.e.A(strD), false);
                }
                jVar.t();
                if (z3 && i2 != -1 && jVar.f().T.m()) {
                    z zVar = (z) jVar.f().T.b;
                    f2 f2Var = zVar instanceof f2 ? (f2) zVar : null;
                    if (f2Var != null && (fYICrouton = f2Var.w) != null) {
                        fYICrouton.setVisibility(8);
                    }
                    w wVarV2 = homeActivity2.v1();
                    f fVar = wVarV2.b4;
                    if (fVar != null) {
                        fVar.a().f(false);
                    }
                    f fVar2 = wVarV2.b4;
                    if (fVar2 != null) {
                        fVar2.b();
                    }
                    wVarV2.C5(true);
                    return;
                }
                return;
            }
            cVar = this;
        }
        throw new IllegalStateException("Cannot find initializer for deeplink ".concat(strZ).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(boolean z) {
        Fragment fragmentC = this.b.c();
        if (fragmentC != 0 && fragmentC.isVisible() && (fragmentC instanceof in.swiggy.android.bottombar.interfaces.d)) {
            ((in.swiggy.android.bottombar.interfaces.d) fragmentC).J0(z);
        }
    }
}
