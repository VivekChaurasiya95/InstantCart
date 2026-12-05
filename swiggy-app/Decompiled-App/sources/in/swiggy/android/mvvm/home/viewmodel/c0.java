package in.swiggy.android.mvvm.home.viewmodel;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableBoolean A;
    public in.swiggy.koordinates.compass.core.b A0;
    public dagger.a A1;
    public final ObservableField B;
    public final ObservableBoolean C;
    public in.swiggy.android.repositories.interfaces.a C0;
    public dagger.b C1;
    public final q0 D;
    public final e0 E;
    public final q0 F;
    public final e0 G;
    public final q0 H;
    public final e0 I;
    public final ObservableField J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final ObservableFloat M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableFloat P;
    public final ObservableInt Q;
    public final ObservableBoolean R;
    public final Lazy S;
    public final Lazy T;
    public dagger.a T1;
    public final Lazy U;
    public in.swiggy.android.swiggylocation.base.a U1;
    public dagger.a V;
    public final ObservableBoolean V1;
    public in.swiggy.android.apputils.d0 W;
    public final ObservableFloat W1;
    public dagger.a X;
    public final a0 X1;
    public SharedPreferences Y;
    public final Lazy Y1;
    public in.swiggy.android.commons.utils.contextservice.c Z;
    public final Lazy Z1;
    public final Lazy a2;
    public final Lazy b2;
    public IFeatureFlags c0;
    public in.swiggy.android.compass.defaulting.d c1;
    public final Lazy c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f57820d;
    public final Lazy d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f57821e;
    public in.swiggy.android.commons.utils.a e1;
    public final ObservableBoolean e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.disposables.a f57822f;
    public final Lazy f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f57823g;
    public dagger.a g1;
    public final Lazy g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f57824h;
    public boolean h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f57825i;
    public final Lazy i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.splashcommon.b f57826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.feature.header.e f57827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f57828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57829m;
    public boolean n;
    public boolean o;
    public final ObservableInt p;
    public in.swiggy.android.mvvm.services.k p0;
    public dagger.a p1;
    public ValueAnimator q;
    public final ObservableFloat r;
    public final ObservableFloat s;
    public final ObservableBoolean t;
    public final ObservableInt u;
    public final ObservableBoolean v;
    public final ObservableBoolean w;
    public final ObservableBoolean x;
    public dagger.a x1;
    public final ObservableBoolean y;
    public dagger.a y1;
    public final ObservableBoolean z;

    public c0(dagger.a aVar, kotlinx.coroutines.d0 d0Var, io.reactivex.disposables.a aVar2, in.swiggy.android.deeplink.interfaces.b bVar, MutableLiveData mutableLiveData, dagger.a aVar3, in.swiggy.android.splashcommon.b bVar2, in.swiggy.android.feature.header.e eVar, Function0 function0) {
        d0Var.getClass();
        aVar2.getClass();
        mutableLiveData.getClass();
        aVar3.getClass();
        eVar.getClass();
        this.f57820d = aVar;
        this.f57821e = d0Var;
        this.f57822f = aVar2;
        this.f57823g = bVar;
        this.f57824h = mutableLiveData;
        this.f57825i = aVar3;
        this.f57826j = bVar2;
        this.f57827k = eVar;
        this.f57828l = function0;
        this.p = new ObservableInt(0);
        this.r = new ObservableFloat(1.0f);
        this.s = new ObservableFloat(1.0f);
        int i2 = 1;
        this.t = new ObservableBoolean(true);
        this.u = new ObservableInt(0);
        this.v = new ObservableBoolean(false);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableBoolean(false);
        this.y = new ObservableBoolean(false);
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableField();
        this.C = eVar.f48922f;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.D = q0VarA;
        this.E = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.F = q0VarA2;
        this.G = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.H = q0VarA3;
        this.I = kotlinx.coroutines.flow.i.d(q0VarA3);
        this.J = new ObservableField("#00000000");
        this.K = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.N = new ObservableField();
        this.O = new ObservableField();
        this.P = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.Q = new ObservableInt(-1);
        this.R = new ObservableBoolean(false);
        this.S = LazyKt.lazy(new z(this, 0));
        this.T = LazyKt.lazy(new z(this, 10));
        this.U = LazyKt.lazy(new z(this, 11));
        this.V1 = new ObservableBoolean(true);
        this.W1 = new ObservableFloat(1.0f);
        this.X1 = new a0(this, i2);
        this.Y1 = LazyKt.lazy(new z(this, 12));
        this.Z1 = LazyKt.lazy(new z(this, 13));
        this.a2 = LazyKt.lazy(new z(this, 14));
        this.b2 = LazyKt.lazy(new z(this, i2));
        this.c2 = LazyKt.lazy(new z(this, 2));
        this.d2 = LazyKt.lazy(new z(this, 3));
        this.e2 = new ObservableBoolean(false);
        this.f2 = LazyKt.lazy(new z(this, 7));
        this.g2 = LazyKt.lazy(new z(this, 8));
        this.i2 = LazyKt.lazy(new z(this, 9));
    }

    public static void j4(c0 c0Var, boolean z, int i2) {
        boolean z2 = (i2 & 1) == 0;
        boolean z3 = (i2 & 2) == 0;
        boolean z4 = (i2 & 4) == 0;
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z5 = (i2 & 16) == 0;
        c0Var.w.f(z2);
        c0Var.x.f(z3);
        c0Var.y.f(z4);
        c0Var.z.f(z);
        c0Var.A.f(z5);
    }

    public final in.swiggy.android.discovery.viewmodels.i R3(String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (com.facebook.appevents.cloudbridge.c.C(str)) {
            return U3();
        }
        if (com.bumptech.glide.e.F(str)) {
            return V3();
        }
        if (com.bumptech.glide.e.A(str)) {
            return (in.swiggy.android.discovery.viewmodels.i) this.a2.getF87262a();
        }
        if (com.bumptech.glide.e.B(str) || com.bumptech.glide.e.I(str) || (com.bumptech.glide.e.H(str) && !z)) {
            return (in.swiggy.android.discovery.viewmodels.i) this.b2.getF87262a();
        }
        if (com.bumptech.glide.e.E(str)) {
            return (in.swiggy.android.discovery.viewmodels.i) this.c2.getF87262a();
        }
        return null;
    }

    public final in.swiggy.android.discovery.category.c S3() {
        return (in.swiggy.android.discovery.category.c) this.f2.getF87262a();
    }

    public final BusinessLine T3() {
        return (BusinessLine) this.D.getValue();
    }

    public final in.swiggy.android.discovery.viewmodels.i U3() {
        return (in.swiggy.android.discovery.viewmodels.i) this.Y1.getF87262a();
    }

    public final in.swiggy.android.discovery.viewmodels.i V3() {
        return (in.swiggy.android.discovery.viewmodels.i) this.Z1.getF87262a();
    }

    public final in.swiggy.android.discovery.viewmodels.i W3(BusinessLine businessLine) throws Throwable {
        Throwable th;
        String strB;
        in.swiggy.android.mvvm.services.k kVarZ3 = Z3();
        in.swiggy.koordinates.compass.core.b bVar = this.A0;
        if (bVar == null) {
            Intrinsics.l("mLocationContext");
            throw null;
        }
        SharedPreferences sharedPreferences = this.Y;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        in.swiggy.android.repositories.interfaces.a aVar = this.C0;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        dagger.a aVar2 = this.V;
        if (aVar2 == null) {
            Intrinsics.l("reverseGeoCodeManager");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.swiggylocation.reverseGeocode.a aVar3 = (in.swiggy.android.swiggylocation.reverseGeocode.a) obj;
        dagger.a aVar4 = this.p1;
        if (aVar4 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) aVar4.get();
        dagger.a aVar5 = this.y1;
        if (aVar5 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        Object obj2 = aVar5.get();
        obj2.getClass();
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) obj2;
        dagger.a aVar6 = this.x1;
        if (aVar6 == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj3 = aVar6.get();
        obj3.getClass();
        in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj3;
        dagger.a aVar7 = this.g1;
        if (aVar7 == null) {
            Intrinsics.l("dormantAddressHalfCardManager");
            throw null;
        }
        Object obj4 = aVar7.get();
        obj4.getClass();
        in.swiggy.android.feature.address.dormantNudges.a aVar8 = (in.swiggy.android.feature.address.dormantNudges.a) obj4;
        dagger.a aVar9 = this.X;
        if (aVar9 == null) {
            Intrinsics.l("smartNudgeManager");
            throw null;
        }
        Object obj5 = aVar9.get();
        obj5.getClass();
        in.swiggy.android.nudgeFramework.d dVar = (in.swiggy.android.nudgeFramework.d) obj5;
        in.swiggy.android.compass.defaulting.d dVar2 = this.c1;
        if (dVar2 == null) {
            Intrinsics.l("appDefaultingContext");
            throw null;
        }
        in.swiggy.android.commons.utils.a aVar10 = this.e1;
        if (aVar10 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar10).a())) {
            strB = Z3().b(in.swiggy.android.dls.g.banana_yellow);
            th = null;
        } else if (businessLine == BusinessLine.Instamart) {
            SharedPreferences sharedPreferences2 = this.Y;
            if (sharedPreferences2 == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            th = null;
            String string = sharedPreferences2.getString("im_toolbar_icon_background_color", null);
            if (string == null) {
                string = Z3().b(in.swiggy.android.dls.g.orange1);
            }
            strB = string;
        } else {
            th = null;
            strB = null;
        }
        in.swiggy.android.commons.utils.a aVar11 = this.e1;
        if (aVar11 == null) {
            Throwable th2 = th;
            Intrinsics.l("appBuildDetails");
            throw th2;
        }
        int iZ = in.swiggy.android.commons.utils.c.z(((in.swiggy.android.dependencyconfig.d) aVar11).a());
        in.swiggy.android.swiggylocation.base.a aVar12 = this.U1;
        if (aVar12 == null) {
            Throwable th3 = th;
            Intrinsics.l("addressPresentation");
            throw th3;
        }
        in.swiggy.android.commons.utils.a aVar13 = this.e1;
        if (aVar13 == null) {
            Throwable th4 = th;
            Intrinsics.l("appBuildDetails");
            throw th4;
        }
        Throwable th5 = th;
        in.swiggy.android.discovery.viewmodels.i iVar2 = new in.swiggy.android.discovery.viewmodels.i(kVarZ3, bVar, sharedPreferences, aVar, aVar3, this.f57822f, null, kVar, iVar, jVar, aVar8, dVar, dVar2, businessLine, this.f57821e, false, iZ, strB, aVar12, ((in.swiggy.android.dependencyconfig.d) aVar13).a(), this.f57826j, 147520);
        dagger.b bVar2 = this.C1;
        if (bVar2 != null) {
            bVar2.injectMembers(iVar2);
            return iVar2;
        }
        Intrinsics.l("discoveryPageHeaderViewModelMembersInjector");
        throw th5;
    }

    public final in.swiggy.android.discovery.category.h X3() {
        return (in.swiggy.android.discovery.category.h) this.g2.getF87262a();
    }

    public final dagger.a Y3() {
        dagger.a aVar = this.A1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k Z3() {
        in.swiggy.android.mvvm.services.k kVar = this.p0;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final int a4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.Z;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
        int iN = Z3().n(in.swiggy.android.commonapp.f.default_status_bar_height);
        numZ.getClass();
        return Math.max(numZ.intValue(), iN);
    }

    public final ObservableInt b4() {
        return (ObservableInt) this.S.getF87262a();
    }

    public final ObservableInt c4() {
        return (ObservableInt) this.U.getF87262a();
    }

    public final in.swiggy.android.apputils.d0 d4() {
        in.swiggy.android.apputils.d0 d0Var = this.W;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x0107  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x0138  */
    public final void e4(int i2, int i3, Integer num, boolean z) {
        int iH4;
        int iIntValue;
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) this.f57825i.get())).b;
        int iN = 0;
        boolean z2 = (str != null && com.bumptech.glide.e.H(str)) || (str != null && com.bumptech.glide.e.B(str));
        this.r.f(1.0f);
        float fC = kotlin.ranges.r.c((i2 * (-1.0f)) / i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        float fC2 = fC >= 0.96f ? kotlin.ranges.r.c(1.0f - ((fC - 0.96f) / 0.04000002f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) : 1.0f;
        this.s.f(fC2);
        this.W1.f(fC2);
        Function0 function0 = this.f57828l;
        if (fC < 0.96f) {
            int iN2 = in.swiggy.android.foodcartcommons.services.c.N("#00FFFFFF", 0);
            if (num != null && num.intValue() == iN2) {
                if (T3() != BusinessLine.Instamart && num != null && !z) {
                    iH4 = num.intValue();
                } else if (T3() != BusinessLine.Food && this.o && num != null) {
                    iH4 = num.intValue();
                } else if (z2) {
                    iH4 = 0;
                } else if (T3() != BusinessLine.Dineout && i2 <= (-i3)) {
                    iH4 = Z3().t(in.swiggy.android.dls.f.colorBackgroundPrimary, d4().b());
                } else if (((Boolean) function0.invoke()).booleanValue()) {
                    iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                } else {
                    iH4 = h4();
                }
                b4().f(iH4);
                ObservableInt observableIntC4 = c4();
                if (((Boolean) function0.invoke()).booleanValue() && this.h2) {
                    iN = -16777216;
                }
                observableIntC4.f(iN);
            } else {
                ObservableInt observableIntB4 = b4();
                in.swiggy.android.feature.header.e eVar = this.f57827k;
                if (eVar.f48922f.b) {
                    iIntValue = 0;
                } else {
                    iIntValue = num != null ? num.intValue() : h4();
                }
                observableIntB4.f(iIntValue);
                ObservableInt observableIntC5 = c4();
                if (((Boolean) function0.invoke()).booleanValue() && this.h2) {
                    iN = -16777216;
                } else if (!eVar.f48922f.b) {
                    String str2 = (String) this.J.b;
                    Integer numValueOf = T3() == BusinessLine.Dineout ? Integer.valueOf(d4().b()) : null;
                    if (numValueOf != null) {
                        iN = in.swiggy.android.restaurantlistingpage.repeatitems.e.F(Z3(), str2, 0, numValueOf.intValue());
                    } else if (str2 != null) {
                        iN = in.swiggy.android.foodcartcommons.services.c.N(str2, 0);
                    }
                }
                observableIntC5.f(iN);
            }
        } else {
            if (T3() != BusinessLine.Instamart) {
                if (T3() != BusinessLine.Food) {
                    if (z2) {
                        iH4 = 0;
                    } else if (T3() != BusinessLine.Dineout) {
                        if (((Boolean) function0.invoke()).booleanValue()) {
                            iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                        } else {
                            iH4 = h4();
                        }
                    } else if (((Boolean) function0.invoke()).booleanValue()) {
                        iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                    } else {
                        iH4 = h4();
                    }
                } else if (z2) {
                    iH4 = 0;
                } else if (T3() != BusinessLine.Dineout) {
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                    } else {
                        iH4 = h4();
                    }
                } else if (((Boolean) function0.invoke()).booleanValue()) {
                    iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                } else {
                    iH4 = h4();
                }
            } else if (T3() != BusinessLine.Food) {
                if (z2) {
                    iH4 = 0;
                } else if (T3() != BusinessLine.Dineout) {
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                    } else {
                        iH4 = h4();
                    }
                } else if (((Boolean) function0.invoke()).booleanValue()) {
                    iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                } else {
                    iH4 = h4();
                }
            } else if (z2) {
                iH4 = 0;
            } else if (T3() != BusinessLine.Dineout) {
                if (((Boolean) function0.invoke()).booleanValue()) {
                    iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
                } else {
                    iH4 = h4();
                }
            } else if (((Boolean) function0.invoke()).booleanValue()) {
                iH4 = Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary));
            } else {
                iH4 = h4();
            }
            b4().f(iH4);
            ObservableInt observableIntC6 = c4();
            if (((Boolean) function0.invoke()).booleanValue()) {
                iN = -16777216;
            }
            observableIntC6.f(iN);
        }
        if (this.n && T3() == BusinessLine.Instamart) {
            return;
        }
        this.u.f(1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    public final void f4(String str, String str2) {
        boolean zU;
        in.swiggy.android.deeplink.interfaces.b bVar = this.f57823g;
        if (str == null || StringsKt.T(str)) {
            zU = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) Y3().get())).u();
        } else if (!com.facebook.appevents.cloudbridge.c.C(str)) {
            in.swiggy.android.deeplinks.a aVar = (in.swiggy.android.deeplinks.a) bVar;
            if (!com.bumptech.glide.e.F(aVar.e(str)) ? !(!com.bumptech.glide.e.A(aVar.e(str)) ? !(com.bumptech.glide.e.H(aVar.e(str)) || com.bumptech.glide.e.I(aVar.e(str)) || (com.bumptech.glide.e.E(aVar.e(str)) && (str2 == null || StringsKt.T(str2) || com.bumptech.glide.e.E(str2)))) : !(str2 == null || StringsKt.T(str2) || com.bumptech.glide.e.A(str2))) : !(str2 == null || StringsKt.T(str2) || com.bumptech.glide.e.F(str2))) {
                zU = true;
            } else {
                zU = false;
            }
        } else if (str2 == null || StringsKt.T(str2) || com.facebook.appevents.cloudbridge.c.C(str2)) {
            zU = true;
        } else {
            zU = false;
        }
        this.v.f(zU);
        BusinessLine businessLineO = com.bumptech.glide.e.O(bVar, str);
        this.D.k(businessLineO);
        this.e2.f(T3() == BusinessLine.Dineout && d4().i());
        ((ObservableInt) this.T.getF87262a()).f(i4());
        this.f57824h.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mvvm.home.e(i4())));
        if (this.C.b || str == null || StringsKt.T(str)) {
            j4(this, false, 31);
        } else if (com.facebook.appevents.cloudbridge.c.C(str)) {
            j4(this, false, 30);
        } else {
            in.swiggy.android.deeplinks.a aVar2 = (in.swiggy.android.deeplinks.a) bVar;
            if (com.bumptech.glide.e.F(aVar2.e(str))) {
                j4(this, false, 29);
            } else if (com.bumptech.glide.e.A(aVar2.e(str))) {
                j4(this, false, 27);
            } else if (com.bumptech.glide.e.I(aVar2.e(str)) || com.bumptech.glide.e.H(aVar2.e(str))) {
                boolean zR = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) Y3().get())).r();
                IFeatureFlags iFeatureFlags = this.c0;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                in.swiggy.android.commons.utils.a aVar3 = this.e1;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                j4(this, !in.swiggy.android.commons.utils.c.G(iFeatureFlags, zR, com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar3).a())), 23);
            } else if (com.bumptech.glide.e.E(aVar2.e(str))) {
                j4(this, false, 15);
            }
        }
        if (businessLineO != null) {
            kotlinx.coroutines.n.w(this.f57821e, null, null, new HomePageRevampStaticLayoutViewModel$onDeeplinkChanged$1$1(this, businessLineO, null), 3);
        }
    }

    public final void g4() {
        b4().f(((Boolean) this.f57828l.invoke()).booleanValue() ? Color.parseColor(Z3().b(in.swiggy.android.commonapp.e.gourmet_dark_bg_primary)) : -1);
    }

    public final int h4() {
        if (T3() == BusinessLine.Dineout) {
            return Z3().t(in.swiggy.android.dls.f.canvasPrimary, d4().b());
        }
        return -1;
    }

    public final int i4() {
        if (T3() == BusinessLine.Dineout) {
            return Z3().t(in.swiggy.android.dls.f.canvasSecondary, d4().b());
        }
        if (T3() == BusinessLine.Events) {
            return -16777216;
        }
        return T3() == null ? 0 : -1;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.q = null;
        U3().e();
        V3().e();
        ((in.swiggy.android.discovery.viewmodels.i) this.a2.getF87262a()).e();
        ((in.swiggy.android.discovery.viewmodels.i) this.b2.getF87262a()).e();
        ((in.swiggy.android.discovery.viewmodels.i) this.c2.getF87262a()).e();
        super.onCleared();
    }
}
