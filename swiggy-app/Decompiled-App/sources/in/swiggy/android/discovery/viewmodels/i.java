package in.swiggy.android.discovery.viewmodels;

import android.content.SharedPreferences;
import android.location.Location;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.store.ServiceabilityStatus;
import in.swiggy.android.instamart_base.store.ServiceabilityType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import in.swiggy.android.mndutils.navigation.a2;
import in.swiggy.android.mndutils.navigation.f3;
import in.swiggy.android.mndutils.navigation.u3;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.NudgePriority;
import in.swiggy.android.nudgeFramework.NudgeTargetScreen;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.dls.componentkit.addressSelector.datamodel.IconType;
import in.swiggy.dls.componentkit.addressSelector.datamodel.SwiggyOneInfo$AnimationType;
import in.swiggy.koordinates.addressDefaulting.models.GpsOffReason;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Instant;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements in.swiggy.android.splashcommon.interfaces.a, in.swiggy.android.commonapp_kit.feature.header.h {
    public static final /* synthetic */ int B0 = 0;
    public final MutableLiveData A;
    public boolean A0;
    public final MutableLiveData B;
    public IconType C;
    public boolean D;
    public final MutableLiveData E;
    public final MutableLiveData F;
    public in.swiggy.android.analytics.firebase.b G;
    public in.swiggy.android.commons.utils.contextservice.c H;
    public in.swiggy.android.utils.w I;
    public final ObservableField J;
    public final ObservableField K;
    public u1 L;
    public u1 M;
    public final io.reactivex.processors.a N;
    public boolean O;
    public in.swiggy.koordinates.core.e P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public in.swiggy.android.analytics.interfaces.a T;
    public in.swiggy.android.analytics.newrelic.b U;
    public in.swiggy.android.analytics.impl.a V;
    public io.reactivex.processors.a W;
    public in.swiggy.android.instamart.repository.k X;
    public IFeatureFlags Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f43253a;
    public final MutableLiveData a0;
    public final in.swiggy.koordinates.compass.core.b b;
    public final MutableLiveData b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f43254c;
    public final MutableLiveData c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f43255d;
    public final ObservableInt d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.reverseGeocode.a f43256e;
    public final ObservableBoolean e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.disposables.a f43257f;
    public final ObservableBoolean f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f43258g;
    public final ObservableBoolean g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f43259h;
    public final ObservableField h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f43260i;
    public final ObservableInt i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f43261j;
    public final ObservableField j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f43262k;
    public final ObservableField k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f43263l;
    public final ObservableInt l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.nudgeFramework.d f43264m;
    public final ObservableField m0;
    public final in.swiggy.android.compass.defaulting.d n;
    public final ObservableField n0;
    public final boolean o;
    public final q0 o0;
    public final BusinessLine p;
    public final e0 p0;
    public final d0 q;
    public String q0;
    public final boolean r;
    public String r0;
    public final int s;
    public String s0;
    public final String t;
    public in.swiggy.dls.componentkit.addressSelector.datamodel.o t0;
    public final in.swiggy.android.swiggylocation.base.a u;
    public final q0 u0;
    public final AppType v;
    public final e0 v0;
    public final in.swiggy.android.splashcommon.b w;
    public in.swiggy.android.widget.restaurant.commons.services.i w0;
    public final ObservableInt x;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.k x0;
    public String y;
    public Function0 y0;
    public final ObservableField z;
    public boolean z0;

    public i(in.swiggy.android.mvvm.services.k kVar, in.swiggy.koordinates.compass.core.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar2, io.reactivex.disposables.a aVar3, ObservableBoolean observableBoolean, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.feature.address.dormantNudges.a aVar4, in.swiggy.android.nudgeFramework.d dVar, in.swiggy.android.compass.defaulting.d dVar2, BusinessLine businessLine, d0 d0Var, boolean z, int i2, String str, in.swiggy.android.swiggylocation.base.a aVar5, AppType appType, in.swiggy.android.splashcommon.b bVar2, int i3) {
        String str2;
        ObservableBoolean observableBoolean2 = (i3 & 64) != 0 ? new ObservableBoolean(true) : observableBoolean;
        boolean z2 = (i3 & 128) == 0;
        in.swiggy.android.listingkit.interfaces.k kVar3 = (i3 & 256) != 0 ? null : kVar2;
        boolean z3 = (i3 & 16384) != 0;
        BusinessLine businessLine2 = (32768 & i3) != 0 ? BusinessLine.Food : businessLine;
        boolean z4 = (131072 & i3) != 0 ? false : z;
        int i4 = (262144 & i3) != 0 ? in.swiggy.dls.componentkit.f.dls_ck_ic_profile : i2;
        String str3 = (i3 & 524288) != 0 ? null : str;
        kVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        observableBoolean2.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar4.getClass();
        dVar.getClass();
        dVar2.getClass();
        businessLine2.getClass();
        d0Var.getClass();
        aVar5.getClass();
        appType.getClass();
        bVar2.getClass();
        this.f43253a = kVar;
        this.b = bVar;
        this.f43254c = sharedPreferences;
        this.f43255d = aVar;
        this.f43256e = aVar2;
        this.f43257f = aVar3;
        this.f43258g = observableBoolean2;
        this.f43259h = z2;
        this.f43260i = kVar3;
        this.f43261j = iVar;
        this.f43262k = jVar;
        this.f43263l = aVar4;
        this.f43264m = dVar;
        this.n = dVar2;
        this.o = z3;
        this.p = businessLine2;
        this.q = d0Var;
        this.r = z4;
        this.s = i4;
        this.t = str3;
        this.u = aVar5;
        this.v = appType;
        this.w = bVar2;
        this.x = new ObservableInt();
        this.y = "-";
        this.z = new ObservableField(((in.swiggy.address.utils.c) aVar5).h(AddressIconSize.size20, false));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.A = mutableLiveData;
        this.B = mutableLiveData;
        this.C = IconType.OTHERS;
        MutableLiveData mutableLiveData2 = new MutableLiveData(Boolean.FALSE);
        this.E = mutableLiveData2;
        this.F = mutableLiveData2;
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).p();
        listP.getClass();
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar5);
        if (aVarM != null && (str2 = aVarM.b) != null) {
            w(str2);
        }
        this.J = new ObservableField();
        this.K = new ObservableField("");
        this.N = new io.reactivex.processors.a();
        this.O = true;
        this.Q = new ObservableField();
        this.R = new ObservableField();
        this.S = new ObservableField();
        this.Z = LazyKt.lazy(new f(this, 0));
        this.a0 = new MutableLiveData(kVar.f(in.swiggy.android.foodcommons.d.user_avatar_default));
        this.b0 = new MutableLiveData(8);
        this.c0 = new MutableLiveData();
        this.d0 = new ObservableInt(0);
        this.e0 = new ObservableBoolean(false);
        this.f0 = new ObservableBoolean(false);
        this.g0 = new ObservableBoolean(false);
        this.h0 = new ObservableField("");
        this.i0 = new ObservableInt(in.swiggy.android.commonsui.ui.f.blackGrape100);
        this.j0 = new ObservableField("");
        this.k0 = new ObservableField(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
        this.l0 = new ObservableInt(in.swiggy.android.foodcommons.d.bg_non_one_entry_point);
        this.m0 = new ObservableField(m(false));
        this.n0 = new ObservableField();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(in.swiggy.dls.componentkit.addressSelector.datamodel.j.f79965a);
        this.o0 = q0VarA;
        this.p0 = kotlinx.coroutines.flow.i.d(q0VarA);
        this.q0 = "";
        this.r0 = "";
        this.s0 = "null";
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new in.swiggy.android.commonapp_kit.feature.header.a((Boolean) null, (String) null, (String) null, 15));
        this.u0 = q0VarA2;
        this.v0 = kotlinx.coroutines.flow.i.d(q0VarA2);
    }

    public final boolean A() {
        String str;
        Object next;
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) this.b;
        if (((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).b;
            in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
            if (lVar != null && (str = lVar.f84868a) != null) {
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) this.f43255d).p();
                listP.getClass();
                Iterator it = listP.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((Address) next).getId(), str));
                Address address = (Address) next;
                if (Intrinsics.e(address != null ? Boolean.valueOf(address.getIsDormant()) : null, Boolean.TRUE) && ((address == null || address.p() != 4) && !in.swiggy.android.utils.w.f68108h && c() == null && !this.w.f64514f)) {
                    in.swiggy.android.feature.address.dormantNudges.a aVar = this.f43263l;
                    aVar.getClass();
                    if (aVar.f47632c) {
                        aVar.f47632c = false;
                        return false;
                    }
                    ArrayList arrayListB = aVar.b("dormant_address_nudge_timestamps");
                    kotlin.time.c cVar2 = kotlin.time.l.f87583a;
                    Instant instantA = cVar2.a();
                    kotlinx.datetime.j.Companion.getClass();
                    kotlinx.datetime.e eVar = kotlinx.datetime.j.f88409a;
                    kotlinx.datetime.t.Companion.getClass();
                    Instant instantB = org.jose4j.jwx.a.b(instantA, -1, eVar, kotlinx.datetime.s.a());
                    Instant instantB2 = org.jose4j.jwx.a.b(cVar2.a(), -7, eVar, kotlinx.datetime.s.a());
                    ArrayList arrayListB2 = aVar.b("recently_active_addresses");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListB2) {
                        if (Intrinsics.e(((Pair) obj).f87263a, str)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add((String) ((Pair) it2.next()).b);
                    }
                    if (in.swiggy.android.feature.address.dormantNudges.a.a(arrayList2, instantB) <= 0) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : arrayListB) {
                            if (Intrinsics.e(((Pair) obj2).f87263a, str)) {
                                arrayList3.add(obj2);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add((String) ((Pair) it3.next()).b);
                        }
                        if (in.swiggy.android.feature.address.dormantNudges.a.a(arrayList4, instantB) < 1) {
                            ArrayList arrayList5 = new ArrayList(b0.q(arrayListB, 10));
                            Iterator it4 = arrayListB.iterator();
                            while (it4.hasNext()) {
                                arrayList5.add((String) ((Pair) it4.next()).b);
                            }
                            if (in.swiggy.android.feature.address.dormantNudges.a.a(arrayList5, instantB) < 1) {
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj3 : arrayListB) {
                                    if (Intrinsics.e(((Pair) obj3).f87263a, str)) {
                                        arrayList6.add(obj3);
                                    }
                                }
                                ArrayList arrayList7 = new ArrayList(b0.q(arrayList6, 10));
                                Iterator it5 = arrayList6.iterator();
                                while (it5.hasNext()) {
                                    arrayList7.add((String) ((Pair) it5.next()).b);
                                }
                                if (in.swiggy.android.feature.address.dormantNudges.a.a(arrayList7, instantB2) < 2) {
                                    ArrayList arrayList8 = new ArrayList(b0.q(arrayListB, 10));
                                    Iterator it6 = arrayListB.iterator();
                                    while (it6.hasNext()) {
                                        arrayList8.add((String) ((Pair) it6.next()).b);
                                    }
                                    if (in.swiggy.android.feature.address.dormantNudges.a.a(arrayList8, instantB2) < 4) {
                                        this.A.setValue(new in.swiggy.android.commons.utils.l(new f3(this.p)));
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a() {
        this.A.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.i(false, this.p)));
        j().d(h());
    }

    public final void b() {
        if (this.f43258g.b) {
            this.A.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.i(this.f43259h, this.p)));
            j().d(h());
        }
    }

    public final Nudge c() {
        String str;
        Object next;
        Object next2;
        Object next3;
        in.swiggy.android.utils.w wVar = this.I;
        Object obj = null;
        if (wVar == null) {
            Intrinsics.l("ofoUtil");
            throw null;
        }
        Pair pairC = wVar.c();
        in.swiggy.android.utils.w wVar2 = this.I;
        if (wVar2 == null) {
            Intrinsics.l("ofoUtil");
            throw null;
        }
        boolean zA = wVar2.a(pairC, false);
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.b).f85010f.getValue()).b;
        in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
        if (lVar != null && (str = lVar.f84868a) != null) {
            in.swiggy.android.nudgeFramework.e eVar = (in.swiggy.android.nudgeFramework.e) this.f43264m.f60517f.getValue();
            if (!(eVar instanceof in.swiggy.android.nudgeFramework.a)) {
                if (eVar instanceof in.swiggy.android.nudgeFramework.b) {
                    ArrayList arrayList = ((in.swiggy.android.nudgeFramework.b) eVar).f60507a;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        Nudge nudge = (Nudge) obj2;
                        if (nudge.f60501g == NudgeTargetScreen.HOME_SCREEN && str.equals(nudge.f60499e) && !zA) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        Iterator it = arrayList2.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((Nudge) next).f60504j != NudgePriority.HIGHEST);
                        Nudge nudge2 = (Nudge) next;
                        if (nudge2 != null) {
                            return nudge2;
                        }
                        Iterator it2 = arrayList2.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (((Nudge) next2).f60504j != NudgePriority.HIGH);
                        Nudge nudge3 = (Nudge) next2;
                        if (nudge3 != null) {
                            return nudge3;
                        }
                        Iterator it3 = arrayList2.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it3.next();
                        } while (((Nudge) next3).f60504j != NudgePriority.MEDIUM);
                        Nudge nudge4 = (Nudge) next3;
                        if (nudge4 != null) {
                            return nudge4;
                        }
                        for (Object obj3 : arrayList2) {
                            if (((Nudge) obj3).f60504j == NudgePriority.LOW) {
                                obj = obj3;
                                break;
                            }
                        }
                        return (Nudge) obj;
                    }
                } else {
                    androidx.work.impl.model.p.j();
                }
            }
        }
        return null;
    }

    public final void d() {
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) this.b;
        if (!(((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.m)) {
            A();
            return;
        }
        q0 q0Var = cVar.f85012h;
        q0 q0Var2 = cVar.f85010f;
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) q0Var.getValue();
        if (aVar != null) {
            in.swiggy.koordinates.core.e eVar = aVar.f84847a;
            in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var2.getValue()).f84864a;
            eVar2.getClass();
            Location location = new Location("");
            location.setLatitude(eVar.f85061a);
            location.setLongitude(eVar.b);
            Location location2 = new Location("");
            location2.setLatitude(eVar2.f85061a);
            location2.setLongitude(eVar2.b);
            if (location.distanceTo(location2) > 500.0f && this.O && this.f43258g.b && !in.swiggy.android.utils.w.f68108h && com.facebook.appevents.j.C((Boolean) in.swiggy.android.utils.w.f68109i.get(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var2.getValue()).toString()))) {
                int i2 = com.bumptech.glide.d.h0(this.v) ? in.swiggy.android.foodcommons.d.ic_far_location_shell_app : in.swiggy.android.foodcommons.d.ic_far_location;
                int i3 = in.swiggy.android.foodcommons.i.hint_text_far_location_title;
                in.swiggy.android.mvvm.services.k kVar = this.f43253a;
                this.A.setValue(new in.swiggy.android.commons.utils.l(new u3(new LocationGPSFragmentDataHolder(kVar.getString(i3), kVar.getString(in.swiggy.android.foodcommons.i.hint_text_far_location_message), i2, kVar.getString(in.swiggy.android.foodcommons.i.select_another_location_far_location), kVar.getString(in.swiggy.android.foodcommons.i.continue_with_this_location_far_location), true), new f(this, 3), new f(this, 4), new f(this, 5), new f(this, 6))));
            }
        }
    }

    public final void e() {
        this.y0 = null;
        u1 u1Var = this.L;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.M;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        q0 q0Var = this.o0;
        q0Var.getClass();
        q0Var.l(null, in.swiggy.dls.componentkit.addressSelector.datamodel.j.f79965a);
    }

    public final LiveData f() {
        return this.B;
    }

    public final String g(String str) {
        str.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.H;
        if (cVar != null) {
            return ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), str);
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.analytics.gtm.c h() {
        if (this.p != BusinessLine.Instamart) {
            in.swiggy.android.analytics.gtm.c cVarT = j().t(this.y, "click-change-location", "-", 9999);
            cVarT.getClass();
            return cVarT;
        }
        in.swiggy.android.analytics.interfaces.a aVarJ = j();
        String str = this.y;
        in.swiggy.android.instamart.repository.k kVar = this.X;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarV = aVarJ.v(9999, str, "click-change-location", "-", p0.g(new Pair("storeId", kVar.f(StoreType.PRIMARY)), new Pair("bl", "IM")));
        cVarV.getClass();
        return cVarV;
    }

    public final void i(in.swiggy.koordinates.core.e eVar, Function1 function1) {
        eVar.getClass();
        u1 u1Var = this.M;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.M = kotlinx.coroutines.n.w(this.q, null, null, new DiscoveryPageHeaderViewModel$getGpsLocationDetails$1(this, eVar, function1, null), 3);
    }

    public final in.swiggy.android.analytics.interfaces.a j() {
        in.swiggy.android.analytics.interfaces.a aVar = this.T;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void k() {
        this.O = in.swiggy.android.network.interceptors.v.t(this.f43254c, "location_hint_listing", "true");
        IFeatureFlags iFeatureFlags = this.Y;
        if (iFeatureFlags != null) {
            this.g0.f(com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_do_pill_visibility_on_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && this.p == BusinessLine.Dineout);
            l(false);
        }
        this.J.z(new androidx.databinding.b(this, 9));
        u1 u1Var = this.L;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.L = kotlinx.coroutines.n.w(this.q, null, null, new DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1(this, null), 3);
        in.swiggy.android.compass.defaulting.d dVar = this.n;
        in.swiggy.android.compass.defaulting.e eVar = dVar.f33064h;
        GpsOffReason gpsOffReason = dVar.f33066j;
        in.swiggy.koordinates.compass.core.dataModels.i iVar = dVar.f33065i;
        in.swiggy.koordinates.compass.core.dataModels.f fVar = iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f ? (in.swiggy.koordinates.compass.core.dataModels.f) iVar : null;
        in.swiggy.koordinates.compass.core.dataModels.a aVar = fVar != null ? fVar.f84861a : null;
        boolean z = gpsOffReason != GpsOffReason.PERMISSION_MISSING;
        in.swiggy.android.commons.utils.w.e("in.swiggy.android.discovery.viewmodels.i", "sendGpsNoPermissionEvent : " + z);
        in.swiggy.android.analytics.newrelic.b bVar = this.U;
        if (bVar == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        HashMap map = new HashMap();
        map.put("app_launch_gps_permission_off", Boolean.valueOf(z));
        map.put("app_launch_gps_off", Boolean.valueOf(!z));
        bVar.h("app_launch_no_gps_permission", map);
        if (aVar != null) {
            long j2 = aVar.f84851f;
            in.swiggy.android.commons.utils.w.e("in.swiggy.android.discovery.viewmodels.i", "sendGpsLockTimeEvent : " + j2);
            in.swiggy.android.analytics.newrelic.b bVar2 = this.U;
            if (bVar2 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            HashMap map2 = new HashMap();
            map2.put("app_launch_gps_lock_time", Long.valueOf(j2));
            bVar2.a("app_launch_gps_lock", map2);
        }
        if (eVar != null && iVar != null && !(iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f)) {
            long j3 = dVar.f33068l - dVar.f33067k;
            boolean zEquals = eVar.f33072d.equals("GPS_TIMEOUT");
            boolean z2 = eVar.f33074f;
            in.swiggy.android.commons.utils.w.e("in.swiggy.android.discovery.viewmodels.i", "sendGpsFailedEvent: " + new in.swiggy.android.swiggylocation.utils.a(j3, zEquals, z2));
            in.swiggy.android.analytics.newrelic.b bVar3 = this.U;
            if (bVar3 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            HashMap map3 = new HashMap();
            map3.put("app_launch_gps_failure_time", Long.valueOf(j3));
            map3.put("app_launch_is_gps_timed_out", Boolean.valueOf(zEquals));
            map3.put("app_launch_is_from_pn", Boolean.valueOf(z2));
            bVar3.h("app_launch_gps_failure", map3);
        }
        io.reactivex.processors.a aVar2 = this.W;
        if (aVar2 != null) {
            this.f43257f.d(aVar2.l(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new g(this, 2), 7), new in.swiggy.android.dash.timeline.list.viewModel.component.n(new in.swiggy.android.discovery.pageviewmodels.z(24), 6)));
        } else {
            Intrinsics.l("croutonDetails");
            throw null;
        }
    }

    public final void l(boolean z) {
        if (z) {
            u(true);
        }
        if (this.D) {
            in.swiggy.dls.componentkit.addressSelector.datamodel.a aVarM = m(z);
            boolean z2 = this.g0.b;
            ObservableField observableField = this.m0;
            if (!z2) {
                observableField.f(aVarM);
                return;
            }
            kotlinx.coroutines.n.w(this.q, null, null, new DiscoveryPageHeaderViewModel$initAddressBarDataModel$1(this, aVarM, null), 3);
            observableField.f(in.swiggy.dls.componentkit.addressSelector.datamodel.a.a(aVarM, null, 65527));
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    public final in.swiggy.dls.componentkit.addressSelector.datamodel.a m(boolean z) {
        in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar;
        RemoteLottieItem data;
        in.swiggy.dls.componentkit.addressSelector.datamodel.n lVar;
        String lottieUrl;
        in.swiggy.dls.componentkit.addressSelector.datamodel.n mVar;
        SwiggyOneInfo$AnimationType swiggyOneInfo$AnimationType;
        ContainerAnimation containerAnimationB;
        Integer frequencyCapping;
        ContainerAnimation containerAnimationB2;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarE;
        List info;
        RemoteLottieEntity remoteLottieEntity;
        IconColor iconColor;
        String str;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarE2;
        List info2;
        in.swiggy.dls.componentkit.addressSelector.datamodel.b bVar = new in.swiggy.dls.componentkit.addressSelector.datamodel.b(this.C);
        ObservableField observableField = this.Q;
        String strD = (String) observableField.b;
        if (strD == null) {
            strD = "";
        }
        int length = strD.length();
        BusinessLine businessLine = this.p;
        if (length != 0 && businessLine == BusinessLine.Instamart) {
            in.swiggy.dls.componentkit.addressSelector.datamodel.o oVar = this.t0;
            if (oVar != null ? Intrinsics.e(oVar.f79977a, Boolean.TRUE) : false) {
                in.swiggy.dls.componentkit.addressSelector.datamodel.o oVar2 = this.t0;
                if ((oVar2 != null ? oVar2.f79978c : null) != null) {
                    strD = defpackage.w.D("To ", strD, ":");
                }
            }
        }
        String str2 = strD;
        ObservableField observableField2 = this.R;
        String str3 = (String) observableField2.b;
        String str4 = str3 == null ? "" : str3;
        boolean zZ0 = com.google.android.play.core.appupdate.b.z0(this.q0);
        in.swiggy.android.mvvm.services.k kVar2 = this.f43253a;
        if (zZ0) {
            kVar = this.x0;
            if (kVar != null || (aVarE = kVar.e()) == null || (info = aVarE.getInfo()) == null || (remoteLottieEntity = (RemoteLottieEntity) CollectionsKt.firstOrNull(info)) == null) {
                data = null;
            } else {
                data = remoteLottieEntity.getData();
            }
            if (data != null || (lottieUrl = data.getLottieUrl()) == null || lottieUrl.length() <= 0) {
                lVar = new in.swiggy.dls.componentkit.addressSelector.datamodel.l(new in.swiggy.android.dls.imageloading.e(this.q0, in.swiggy.android.commonsui.utils.dls.j.a(this.f43262k, this.p, null, null, false, false, 990), in.swiggy.android.commonsui.utils.dls.i.c(this.f43261j, 0, false, null, false, 30)), new f(this, 2), new in.swiggy.android.dls.a(kVar2.getString(in.swiggy.android.foodcommons.i.content_description_one_benefit), ""));
                mVar = lVar;
            } else {
                String lottieUrl2 = data.getLottieUrl();
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar3 = this.x0;
                AnimationType type = (kVar3 == null || (containerAnimationB2 = kVar3.b()) == null) ? null : containerAnimationB2.getType();
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar4 = this.x0;
                int iIntValue = (kVar4 == null || (containerAnimationB = kVar4.b()) == null || (frequencyCapping = containerAnimationB.getFrequencyCapping()) == null) ? 0 : frequencyCapping.intValue();
                List<DynamicInfoV2> dynamicInfoV2 = data.getDynamicInfoV2();
                ArrayList arrayList = new ArrayList(b0.q(dynamicInfoV2, 10));
                for (DynamicInfoV2 dynamicInfoV3 : dynamicInfoV2) {
                    RemoteLottieItem remoteLottieItem = data;
                    int i2 = iIntValue;
                    String key = dynamicInfoV3.getKey();
                    DynamicValue dynamicValue = dynamicInfoV3.getDynamicValue();
                    AnimationType animationType = type;
                    DynamicValue.Value value = dynamicValue instanceof DynamicValue.Value ? (DynamicValue.Value) dynamicValue : null;
                    arrayList.add(new in.swiggy.dls.componentkit.addressSelector.datamodel.k(key, androidx.compose.ui.unit.a.q("value", value != null ? value.getValue() : null)));
                    data = remoteLottieItem;
                    iIntValue = i2;
                    type = animationType;
                }
                RemoteLottieItem remoteLottieItem2 = data;
                int i3 = iIntValue;
                AnimationType animationType2 = type;
                int i4 = h.b[remoteLottieItem2.getRemoteLottieProperties().getRepeatMode().ordinal()] != 1 ? 1 : 2;
                int repeatCount = remoteLottieItem2.getRemoteLottieProperties().getRepeatCount();
                int i5 = i4;
                f fVar = new f(this, 1);
                in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a(kVar2.getString(in.swiggy.android.foodcommons.i.content_description_one_benefit), "");
                switch (animationType2 == null ? -1 : h.f43252a[animationType2.ordinal()]) {
                    case 1:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.UNRECOGNIZED;
                        break;
                    case 2:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.ANIMATION_TYPE_ENTRY_PUSH_DOWN;
                        break;
                    case 3:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT;
                        break;
                    case 4:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.ANIMATION_TYPE_WIDGET_JERKY;
                        break;
                    case 5:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX;
                        break;
                    case 6:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.ANIMATION_TYPE_ENTRY_PUSH_UP;
                        break;
                    default:
                        swiggyOneInfo$AnimationType = SwiggyOneInfo$AnimationType.ANIMATION_TYPE_INVALID;
                        break;
                }
                SwiggyOneInfo$AnimationType swiggyOneInfo$AnimationType2 = swiggyOneInfo$AnimationType;
                Integer numValueOf = Integer.valueOf(i3);
                String string = this.f43254c.getString("loyalty_lottie_animation_window", "0");
                mVar = new in.swiggy.dls.componentkit.addressSelector.datamodel.m(lottieUrl2, fVar, aVar, swiggyOneInfo$AnimationType2, numValueOf, string != null ? Integer.valueOf(Integer.parseInt(string)) : null, arrayList, Integer.valueOf(i5), Integer.valueOf(repeatCount));
            }
        } else {
            in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar5 = this.x0;
            if (kVar5 != null && (aVarE2 = kVar5.e()) != null && (info2 = aVarE2.getInfo()) != null) {
                List list = info2;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((RemoteLottieEntity) it.next()).getData().getLottieUrl().length() > 0) {
                                kVar = this.x0;
                                if (kVar != null) {
                                    data = null;
                                } else {
                                    data = null;
                                }
                                if (data != null) {
                                }
                                lVar = new in.swiggy.dls.componentkit.addressSelector.datamodel.l(new in.swiggy.android.dls.imageloading.e(this.q0, in.swiggy.android.commonsui.utils.dls.j.a(this.f43262k, this.p, null, null, false, false, 990), in.swiggy.android.commonsui.utils.dls.i.c(this.f43261j, 0, false, null, false, 30)), new f(this, 2), new in.swiggy.android.dls.a(kVar2.getString(in.swiggy.android.foodcommons.i.content_description_one_benefit), ""));
                                mVar = lVar;
                            }
                        }
                    }
                }
            }
            lVar = in.swiggy.dls.componentkit.addressSelector.datamodel.j.f79965a;
            mVar = lVar;
        }
        in.swiggy.dls.componentkit.addressSelector.datamodel.h hVarO = o();
        DiscoveryPageHeaderViewModel$initDataModel$1 discoveryPageHeaderViewModel$initDataModel$1 = new DiscoveryPageHeaderViewModel$initDataModel$1(0, this, i.class, "changeLocationAction", "changeLocationAction()V", 0);
        in.swiggy.android.dls.a aVar2 = new in.swiggy.android.dls.a(kVar2.getString(in.swiggy.android.foodcommons.i.selected_address_is) + " " + observableField.b + ", " + observableField2.b, kVar2.getString(in.swiggy.android.foodcommons.i.action_change_content_description));
        in.swiggy.dls.componentkit.addressSelector.datamodel.o oVar3 = this.t0;
        if (oVar3 != null || (str = this.t) == null) {
            iconColor = null;
        } else {
            iconColor = null;
            oVar3 = new in.swiggy.dls.componentkit.addressSelector.datamodel.o(null, null, new in.swiggy.dls.componentkit.addressSelector.datamodel.i(null, null, str, TextColor.COLOR_PRIMARY, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextStyleV2.CAPTION_NEUTRAL_BOLD));
        }
        AppType appType = this.v;
        ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(appType);
        in.swiggy.dls.componentkit.dineout.loyalty.a aVar3 = (in.swiggy.dls.componentkit.dineout.loyalty.a) this.Z.getF87262a();
        int iA = businessLine == BusinessLine.Instamart ? kVar2.a(in.swiggy.android.dls.g.brightBlue) : kVar2.a(in.swiggy.android.dls.g.orange1);
        if (com.bumptech.glide.d.h0(appType)) {
            iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        return new in.swiggy.dls.componentkit.addressSelector.datamodel.a(bVar, str2, str4, mVar, hVarO, discoveryPageHeaderViewModel$initDataModel$1, aVar2, oVar3, z, themeTypeU, aVar3, iA, iconColor, com.bumptech.glide.d.h0(appType), in.swiggy.android.utils.m.l(businessLine), in.swiggy.android.apputils.a.f30267a[appType.ordinal()] == 1 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_32dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    public final void n(List list, boolean z) {
        boolean z2;
        in.swiggy.dls.componentkit.addressSelector.datamodel.i iVar;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        in.swiggy.android.instamart_base.store.l lVar;
        in.swiggy.android.instamart_base.store.l lVar2;
        in.swiggy.android.instamart_base.store.l lVar3;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof in.swiggy.android.tejas.im.configs.g) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.tejas.im.configs.g gVar = (in.swiggy.android.tejas.im.configs.g) CollectionsKt.firstOrNull(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (obj2 instanceof in.swiggy.android.tejas.im.configs.i) {
                arrayList2.add(obj2);
            }
        }
        in.swiggy.android.tejas.im.configs.i iVar2 = (in.swiggy.android.tejas.im.configs.i) CollectionsKt.firstOrNull(arrayList2);
        if (gVar == null && iVar2 == null && !z) {
            u(false);
            return;
        }
        if (((iVar2 == null || (lVar3 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(iVar2.j())) == null) ? null : lVar3.f54248f) == ServiceabilityStatus.SERVICEABLE) {
            z2 = true;
        } else if (((iVar2 == null || (lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(iVar2.j())) == null) ? null : lVar2.f54248f) == ServiceabilityStatus.SERVICEABLE_WITH_SLOT) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = ((iVar2 == null || (lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(iVar2.j())) == null) ? null : lVar.f54249g) == ServiceabilityType.FAST_SERVICEABLE;
        if (gVar != null) {
            String strG = gVar.g();
            String strE = gVar.e();
            String strB = gVar.b();
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(gVar.d(), "text_color_high_emphasis");
            LabelFont labelFontC = gVar.c();
            TextStyleV2 textStyleV2L0 = (labelFontC == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontC, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1);
            LabelFont labelFontF = gVar.f();
            iVar = new in.swiggy.dls.componentkit.addressSelector.datamodel.i(strG, strE, strB, textColorC, textStyleV2L0, (labelFontF == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontF, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
        } else {
            iVar = null;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        this.t0 = new in.swiggy.dls.componentkit.addressSelector.datamodel.o(boolValueOf, Boolean.valueOf(z3), iVar);
        if (this.p == BusinessLine.Instamart) {
            in.swiggy.android.commonapp_kit.feature.header.a aVar = new in.swiggy.android.commonapp_kit.feature.header.a(boolValueOf, iVar != null ? iVar.f79960a : null, iVar != null ? iVar.b : null, 1);
            q0 q0Var = this.u0;
            q0Var.getClass();
            q0Var.l(null, aVar);
        }
        in.swiggy.dls.componentkit.addressSelector.c.f79935a.removeCallbacksAndMessages(null);
        l(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final in.swiggy.dls.componentkit.addressSelector.datamodel.h o() {
        String str;
        in.swiggy.android.restaurantlistingpage.repeatitems.e dVar;
        if (this.r) {
            return in.swiggy.dls.componentkit.addressSelector.datamodel.f.f79958a;
        }
        String str2 = this.r0;
        if (str2 == null) {
            str2 = "";
            str = str2;
        } else {
            str = "";
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(this.f43262k, this.p, null, null, false, false, 1022);
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
        int i2 = this.s;
        in.swiggy.android.dls.imageloading.a aVar = new in.swiggy.android.dls.imageloading.a(aVarA, this.f43261j.a(bucketKey$BucketKeyValue, Integer.valueOf(i2)));
        Integer num = (Integer) this.b0.getValue();
        in.swiggy.android.mvvm.services.k kVar = this.f43253a;
        if (num != null && num.intValue() == 0) {
            dVar = new in.swiggy.dls.componentkit.addressSelector.datamodel.d(com.bumptech.glide.d.c0(this.v) ? kVar.f(in.swiggy.android.foodcommons.d.notification_circle_bright_blue) : kVar.f(in.swiggy.android.foodcommons.d.notification_circle), new in.swiggy.android.dls.a(kVar.getString(in.swiggy.android.foodcommons.i.notification_description), str));
        } else {
            dVar = in.swiggy.dls.componentkit.addressSelector.datamodel.c.f79949f;
        }
        return new in.swiggy.dls.componentkit.addressSelector.datamodel.g(new in.swiggy.dls.componentkit.addressSelector.datamodel.e(str2, aVar, dVar, new DiscoveryPageHeaderViewModel$initProfileInfo$1(0, this, i.class, "invokeAccountsTab", "invokeAccountsTab()V", 0), new in.swiggy.android.dls.a(kVar.getString(in.swiggy.android.foodcommons.i.account_icon_content_description), kVar.getString(in.swiggy.android.searchresults.m.action_open)), Integer.valueOf(i2), ((in.swiggy.android.repositories.saveablecontexts.f) this.f43255d).Q().booleanValue()));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    public final void p(List list) {
        Object next;
        in.swiggy.android.analytics.gtm.c cVarI;
        String strF;
        String strF2;
        RemoteLottieItem data;
        String lottieUrl;
        String screenName;
        String impressionObjectName;
        String value;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarE;
        List info;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.k));
        in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar = next instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.k ? (in.swiggy.android.tejas.feature.home.model.pageconfig.k) next : null;
        this.x0 = kVar;
        ObservableBoolean observableBoolean = this.e0;
        if (kVar == null) {
            observableBoolean.f(false);
        } else {
            String strD = kVar.d();
            if (strD == null || strD.length() <= 0) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar2 = this.x0;
                if ((kVar2 != null ? kVar2.e() : null) == null) {
                    observableBoolean.f(false);
                }
            }
            in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar3 = this.x0;
            RemoteLottieEntity remoteLottieEntity = (kVar3 == null || (aVarE = kVar3.e()) == null || (info = aVarE.getInfo()) == null) ? null : (RemoteLottieEntity) info.get(0);
            in.swiggy.android.repositories.interfaces.a aVar = this.f43255d;
            if (remoteLottieEntity == null || (data = remoteLottieEntity.getData()) == null || (lottieUrl = data.getLottieUrl()) == null || lottieUrl.length() <= 0) {
                in.swiggy.android.analytics.interfaces.a aVarJ = j();
                String str = this.y;
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar4 = this.x0;
                String str2 = (kVar4 == null || (strF = kVar4.f()) == null) ? "" : strF;
                String strN = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).N();
                String str3 = strN == null ? "" : strN;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar5 = this.x0;
                cVarI = aVarJ.i(str, "impression-join-one-home-pill", str2, "-", str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar2, kVar5 != null ? kVar5.getRequestId() : null, null, 2));
                cVarI.getClass();
            } else {
                AnalyticsData analytics = remoteLottieEntity.getData().getAnalytics();
                in.swiggy.android.analytics.interfaces.a aVarJ2 = j();
                if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                    screenName = this.y;
                }
                if (analytics == null || (impressionObjectName = analytics.getImpressionObjectName()) == null) {
                    impressionObjectName = "cashback-pill";
                }
                if (analytics == null || (value = analytics.getValue()) == null) {
                    value = "-";
                }
                cVarI = aVarJ2.q(screenName, impressionObjectName, value, String.valueOf(analytics != null ? analytics.getPosition() : null), analytics != null ? analytics.getContext() : null);
                cVarI.getClass();
            }
            j().a(cVarI);
            in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar6 = this.x0;
            String strD2 = kVar6 != null ? kVar6.d() : null;
            in.swiggy.android.mvvm.services.k kVar7 = this.f43253a;
            if (strD2 != null) {
                this.q0 = strD2;
                in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                this.j0.f(in.swiggy.android.commons.utils.imageutil.g.m(kVar7.n(in.swiggy.android.commonsui.ui.g.dimen_40dp), kVar7.n(in.swiggy.android.commonsui.ui.g.dimen_14dp), 416, this.p, strD2, false, false, false, false));
            }
            in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar8 = this.x0;
            if (kVar8 != null && (strF2 = kVar8.f()) != null) {
                int length = strF2.length();
                ObservableBoolean observableBoolean2 = this.f0;
                ObservableInt observableInt = this.l0;
                ObservableField observableField = this.k0;
                if (length > 0) {
                    com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar7, in.swiggy.android.commonsui.ui.g.dimen_6dp, observableField);
                    in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
                    observableInt.f((Intrinsics.e(fVar.P(), Boolean.TRUE) && fVar.X().booleanValue()) ? in.swiggy.android.foodcommons.d.bg_one_entry_point : in.swiggy.android.foodcommons.d.bg_non_one_entry_point);
                    this.h0.f(strF2);
                    observableBoolean2.f(true);
                } else {
                    observableInt.f(in.swiggy.android.foodcommons.d.bg_one_entry_point);
                    observableField.f(Integer.valueOf(kVar7.n(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
                    observableBoolean2.f(false);
                }
            }
            in.swiggy.android.tejas.feature.home.model.pageconfig.k kVar9 = this.x0;
            this.i0.f(com.facebook.appevents.internal.e.Q(kVar9 != null ? kVar9.g() : null, kVar7.a(in.swiggy.android.commonsui.ui.f.blackGrape100)));
            observableBoolean.f(!this.g0.b);
        }
        l(false);
    }

    public final void q() {
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.w0;
        if (iVar == null) {
            Intrinsics.l("saveRestaurantService");
            throw null;
        }
        iVar.f77252l = "0";
        j().k(new in.swiggy.android.analytics.attribution.b(this.y, (String) null, (String) null, "image_card", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, "profile_icon_widget", "image_card", null, null, null, this.s0, null, null, null, 15263), 38));
        this.A.setValue(new in.swiggy.android.commons.utils.l(a2.f57227a));
        in.swiggy.android.analytics.gtm.c cVarT = j().t(this.y, "click-profile-tab", "-", 9999);
        cVarT.getClass();
        j().d(cVarT);
    }

    public final void r() {
        in.swiggy.android.analytics.gtm.b.d(this.y);
        if (this.o) {
            in.swiggy.android.analytics.gtm.c cVarT = j().t(this.y, "impression-profile-tab", "-", 9999);
            cVarT.getClass();
            j().a(cVarT);
        }
    }

    public final void s() {
        String str;
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) this.f43255d).p();
        listP.getClass();
        in.swiggy.android.swiggylocation.base.a aVar = this.u;
        in.swiggy.koordinates.compass.core.b bVar = this.b;
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar);
        if (aVarM != null && (str = aVarM.f64732a) != null && str.length() != 0) {
            v(aVarM);
        } else {
            v(null);
            i(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a, new g(this, 1));
        }
    }

    public final void t(String str, String str2) {
        if (com.bumptech.glide.d.e0(str)) {
            in.swiggy.android.analytics.firebase.b bVar = this.G;
            if (bVar == null) {
                Intrinsics.l("firebaseAnalyticsUtils");
                throw null;
            }
            bVar.d(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, str);
        }
        if (com.bumptech.glide.d.e0(str2)) {
            in.swiggy.android.analytics.firebase.b bVar2 = this.G;
            if (bVar2 != null) {
                bVar2.d(EntityTileTextContainer.AREA, str2);
            } else {
                Intrinsics.l("firebaseAnalyticsUtils");
                throw null;
            }
        }
    }

    public final void u(boolean z) {
        if (this.p != BusinessLine.Instamart) {
            return;
        }
        q0 q0Var = this.u0;
        in.swiggy.android.commonapp_kit.feature.header.a aVar = (in.swiggy.android.commonapp_kit.feature.header.a) q0Var.getValue();
        in.swiggy.android.commonapp_kit.feature.header.a aVar2 = new in.swiggy.android.commonapp_kit.feature.header.a(z, aVar.b, aVar.f31832c, aVar.f31833d);
        q0Var.getClass();
        q0Var.l(null, aVar2);
    }

    public final void v(in.swiggy.android.swiggylocation.helpers.a aVar) {
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        this.E.setValue(Boolean.valueOf(aVar == null || (((str3 = aVar.f64732a) == null || StringsKt.T(str3)) && ((str4 = aVar.f64733c) == null || StringsKt.T(str4)))));
        String str5 = "";
        if (aVar == null || (string = aVar.f64732a) == null) {
            string = "";
        }
        boolean zA0 = com.bumptech.glide.d.a0(string);
        in.swiggy.android.mvvm.services.k kVar = this.f43253a;
        if (zA0) {
            string = kVar.getString(in.swiggy.android.foodcommons.i.listing_toolbar_default_title);
        }
        ObservableField observableField = this.Q;
        observableField.f(string);
        w(aVar != null ? aVar.b : null);
        if (aVar == null || (str = aVar.f64733c) == null) {
            str = "";
        }
        ObservableField observableField2 = this.R;
        observableField2.f(str);
        if (aVar != null && (str2 = aVar.f64734d) != null) {
            str5 = str2;
        }
        this.S.f(str5);
        this.K.f(kVar.getString(in.swiggy.android.foodcommons.i.selected_address_is) + " " + observableField.b + ", " + observableField2.b);
        l(false);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    public final void w(String str) {
        Icon iconH;
        this.D = true;
        in.swiggy.android.swiggylocation.base.a aVar = this.u;
        if (str == null) {
            this.C = IconType.OTHERS;
            iconH = ((in.swiggy.address.utils.c) aVar).h(AddressIconSize.size20, false);
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -524144264) {
                if (iHashCode != 2255103) {
                    if (iHashCode == 2702129 && str.equals("Work")) {
                        this.C = IconType.WORK;
                        iconH = ((in.swiggy.address.utils.c) aVar).j(AddressIconSize.size20, false);
                    } else {
                        this.C = IconType.OTHERS;
                        iconH = ((in.swiggy.address.utils.c) aVar).h(AddressIconSize.size20, false);
                    }
                } else if (str.equals("Home")) {
                    this.C = IconType.HOME;
                    iconH = ((in.swiggy.address.utils.c) aVar).g(AddressIconSize.size20, false);
                } else {
                    this.C = IconType.OTHERS;
                    iconH = ((in.swiggy.address.utils.c) aVar).h(AddressIconSize.size20, false);
                }
            } else if (str.equals("Friends and Family")) {
                this.C = IconType.FRIENDS_AND_FAMILY;
                AddressIconSize addressIconSize = AddressIconSize.size20;
                ((in.swiggy.address.utils.c) aVar).getClass();
                addressIconSize.getClass();
                int i2 = in.swiggy.address.utils.b.f28927a[addressIconSize.ordinal()];
                if (i2 == 1) {
                    iconH = Icon.FNF_FILLED_12DP;
                } else if (i2 == 2) {
                    iconH = Icon.FNF_FILLED_16DP;
                } else if (i2 == 3) {
                    iconH = Icon.FNF_FILLED_20DP;
                } else {
                    if (i2 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    iconH = Icon.FNF_FILLED_24DP;
                }
            } else {
                this.C = IconType.OTHERS;
                iconH = ((in.swiggy.address.utils.c) aVar).h(AddressIconSize.size20, false);
            }
        }
        this.z.f(iconH);
    }

    public final void x(String str) {
        str.getClass();
        this.y = str;
    }

    public final void y(String str) {
        j().d(j().f(9999, this.y, "click-tooltip", "gps_and_location_far_off", str));
    }

    public final void z(String str) {
        if (str == null) {
            str = "";
        }
        this.r0 = str;
        l(false);
    }
}
