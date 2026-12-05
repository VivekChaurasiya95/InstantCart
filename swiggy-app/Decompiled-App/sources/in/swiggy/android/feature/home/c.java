package in.swiggy.android.feature.home;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.j;
import com.newrelic.agent.android.logging.MessageValidator;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.discovery.pageviewmodels.s;
import in.swiggy.android.feature.dbbpopup.datamanager.d;
import in.swiggy.android.fragments.p004dynamicwidget.k;
import in.swiggy.android.mndutils.navigation.v3;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.o;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import in.swiggy.android.tejas.feature.home.model.pageconfig.VideoPopupType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.e;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import in.swiggy.android.tejas.feature.home.model.pageconfig.g;
import in.swiggy.android.tejas.feature.home.model.pageconfig.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f49026a;
    public final in.swiggy.android.feature.homevideopopup.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f49027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f49028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.permissions.pushnotification.a f49029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f49030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f49031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f49032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp_kit.discovery.a f49033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f49034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f49035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BusinessLine f49036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f49037m;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a n;
    public final h o;
    public final e p;
    public f q;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a r;
    public final ArrayList s;

    public c(List list, in.swiggy.android.feature.homevideopopup.c cVar, k kVar, d dVar, in.swiggy.android.discovery.permissions.pushnotification.a aVar, MutableLiveData mutableLiveData, SharedPreferences sharedPreferences, in.swiggy.android.overlay.handler.b bVar, in.swiggy.android.commonapp_kit.discovery.a aVar2, int i2, Long l2, String str, in.swiggy.android.feature.splash.a aVar3, BusinessLine businessLine, boolean z, int i3) {
        boolean zA;
        boolean z2 = (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? false : z;
        cVar.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        businessLine.getClass();
        this.f49026a = list;
        this.b = cVar;
        this.f49027c = kVar;
        this.f49028d = dVar;
        this.f49029e = aVar;
        this.f49030f = mutableLiveData;
        this.f49031g = sharedPreferences;
        this.f49032h = bVar;
        this.f49033i = aVar2;
        this.f49034j = i2;
        this.f49035k = str;
        this.f49036l = businessLine;
        this.f49037m = z2;
        this.s = new ArrayList();
        if (h()) {
            boolean z3 = n.f42264a;
            n.e(BusinessLine.Instamart);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HomeConfig homeConfig = (HomeConfig) it.next();
            if (homeConfig instanceof h) {
                h hVar = (h) homeConfig;
                for (g gVar : hVar.e()) {
                    Map mapG = gVar.g();
                    if (mapG != null && mapG.containsKey("benefitId")) {
                        gVar.i(gVar.e() + mapG.get("benefitId"));
                    }
                }
                this.o = hVar;
            } else if (homeConfig instanceof e) {
                this.p = (e) homeConfig;
            }
        }
        for (HomeConfig homeConfig2 : this.f49026a) {
            if ((homeConfig2 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a) && this.r == null) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar4 = (in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a) homeConfig2;
                this.f49029e.getClass();
                CTA ctaE = aVar4.e();
                if (!com.google.android.play.core.appupdate.b.x0(ctaE != null ? ctaE.getLink() : null) || !in.swiggy.android.discovery.permissions.pushnotification.c.f42287i) {
                    aVar4.i(this.f49036l);
                    this.r = aVar4;
                    if (l2 != null) {
                        long jLongValue = l2.longValue();
                        in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar5 = this.r;
                        if (aVar5 != null) {
                            aVar5.k(Long.valueOf(f(Long.valueOf(jLongValue))));
                        }
                    }
                }
            }
            if ((homeConfig2 instanceof f) && this.q == null) {
                k kVar2 = this.f49027c;
                f fVar = (f) homeConfig2;
                kVar2.getClass();
                if (!v.t(kVar2.b.f30839c, "enable_periodic_frequency_cap", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) || fVar.getPopUpPeriodicFrequencyCap() == null) {
                    zA = true;
                } else {
                    in.swiggy.android.cappingsdk.f fVar2 = kVar2.f51424d;
                    String entityId = fVar.getEntityId();
                    Long serverTimeStamp = fVar.getServerTimeStamp();
                    long jLongValue2 = serverTimeStamp != null ? serverTimeStamp.longValue() : System.currentTimeMillis();
                    PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = fVar.getPopUpPeriodicFrequencyCap();
                    int txCount = popUpPeriodicFrequencyCap != null ? popUpPeriodicFrequencyCap.getTxCount() : 0;
                    PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap2 = fVar.getPopUpPeriodicFrequencyCap();
                    zA = fVar2.a(txCount, entityId, jLongValue2, TimeUnit.DAYS.toMillis(popUpPeriodicFrequencyCap2 != null ? popUpPeriodicFrequencyCap2.getDyCount() : 0L));
                }
                if (zA) {
                    fVar.x(this.f49036l);
                    this.q = fVar;
                    if (l2 != null) {
                        long jLongValue3 = l2.longValue();
                        f fVar3 = this.q;
                        if (fVar3 != null) {
                            fVar3.z(Long.valueOf(f(Long.valueOf(jLongValue3))));
                        }
                    }
                }
            }
            if (homeConfig2 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar6 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a) homeConfig2;
                aVar6.s(this.f49033i.j());
                aVar6.t(this.f49036l);
                if (l2 != null) {
                    aVar6.u(Long.valueOf(f(Long.valueOf(l2.longValue()))));
                }
                this.s.add(homeConfig2);
            }
            if (homeConfig2 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar7 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) homeConfig2;
                this.n = aVar7;
                aVar7.i(this.f49033i.j());
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar8 = this.n;
                if (aVar8 != null) {
                    aVar8.setRequestId(this.f49035k);
                }
            }
        }
    }

    public static long f(Long l2) {
        long jLongValue = l2.longValue();
        return jLongValue != 0 ? TimeUnit.SECONDS.toMillis(jLongValue) : System.currentTimeMillis();
    }

    public static boolean g(f fVar) {
        CTA cta = fVar.getCta();
        String link = cta != null ? cta.getLink() : null;
        if (link != null && link.length() != 0) {
            try {
                return Intrinsics.e(Uri.parse(link).getQueryParameter("movieBeamType"), "GEO_TAG");
            } catch (Exception e2) {
                w.i("HomeConfigViewModel", "Error parsing MovieBeam geo tag flow", e2);
            }
        }
        return false;
    }

    public static /* synthetic */ Object n(c cVar, String str, int i2, int i3, BusinessLine businessLine, boolean z, SuspendLambda suspendLambda, int i4) {
        if ((i4 & 8) != 0) {
            businessLine = BusinessLine.Food;
        }
        BusinessLine businessLine2 = businessLine;
        if ((i4 & 16) != 0) {
            z = false;
        }
        return cVar.m(str, i2, i3, businessLine2, z, suspendLambda);
    }

    public final void a(h hVar, BusinessLine businessLine) {
        MutableLiveData mutableLiveData;
        businessLine.getClass();
        if (hVar == null || (mutableLiveData = this.f49030f) == null) {
            return;
        }
        mutableLiveData.setValue(new l(new in.swiggy.android.mndutils.navigation.e(hVar, businessLine, this.f49033i.j())));
    }

    public final boolean b() {
        ArrayList arrayList = this.s;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (c((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar) {
        if (aVar.o()) {
            return true;
        }
        String id = aVar.getId();
        Long lQ = aVar.q();
        long jLongValue = lQ != null ? lQ.longValue() : System.currentTimeMillis();
        int iA = aVar.l().a();
        long millis = TimeUnit.DAYS.toMillis(aVar.l().b());
        d dVar = this.f49028d;
        dVar.getClass();
        id.getClass();
        dVar.a();
        in.swiggy.android.feature.dbbpopup.datamanager.c cVar = (in.swiggy.android.feature.dbbpopup.datamanager.c) dVar.b.get(id);
        if (cVar != null) {
            return iA != 0 && jLongValue - cVar.f48284a >= millis / ((long) iA);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        HomeConfigViewModel$checkVideoCountExceeded$1 homeConfigViewModel$checkVideoCountExceeded$1;
        if (continuationImpl instanceof HomeConfigViewModel$checkVideoCountExceeded$1) {
            homeConfigViewModel$checkVideoCountExceeded$1 = (HomeConfigViewModel$checkVideoCountExceeded$1) continuationImpl;
            int i2 = homeConfigViewModel$checkVideoCountExceeded$1.f48951c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeConfigViewModel$checkVideoCountExceeded$1.f48951c = i2 - Integer.MIN_VALUE;
            } else {
                homeConfigViewModel$checkVideoCountExceeded$1 = new HomeConfigViewModel$checkVideoCountExceeded$1(this, continuationImpl);
            }
        } else {
            homeConfigViewModel$checkVideoCountExceeded$1 = new HomeConfigViewModel$checkVideoCountExceeded$1(this, continuationImpl);
        }
        Object objA = homeConfigViewModel$checkVideoCountExceeded$1.f48950a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeConfigViewModel$checkVideoCountExceeded$1.f48951c;
        boolean z = false;
        if (i3 == 0) {
            kotlin.l.b(objA);
            h hVar = this.o;
            List listE = hVar != null ? hVar.e() : null;
            if (listE != null && !listE.isEmpty()) {
                int iB = hVar != null ? hVar.b() : 2;
                boolean z2 = (hVar != null ? hVar.d() : null) == VideoPopupType.VIDEO_POPUP_TYPE_AD;
                homeConfigViewModel$checkVideoCountExceeded$1.f48951c = 1;
                objA = this.b.a(iB, listE, homeConfigViewModel$checkVideoCountExceeded$1, z2);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objA);
        if (!((Boolean) objA).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final f e() {
        return this.q;
    }

    public final boolean h() {
        List list = this.f49026a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((HomeConfig) it.next()) instanceof o) {
                return true;
            }
        }
        return false;
    }

    public final void i(int i2) {
        if (!this.s.isEmpty() && b() && this.n == null) {
            in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 26);
            in.swiggy.android.overlay.handler.b bVar2 = this.f49032h;
            if (!bVar2.e()) {
                bVar.invoke();
            } else {
                OverlayType overlayType = OverlayType.BOTTOM_BAR_OVERLAY;
                bVar2.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(bVar2.c(overlayType), z.c(Integer.valueOf(i2)), overlayType, (Function0) new in.swiggy.android.discovery.pageviewmodels.a(bVar, 1), (Function0) new s(this, 1), false, (String) null, 224)), false);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final void j() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar = this.n;
        if (aVar != null) {
            b bVar = new b(0, this, aVar);
            in.swiggy.android.overlay.handler.b bVar2 = this.f49032h;
            if (!bVar2.e()) {
                bVar.invoke();
                return;
            }
            OverlayType overlayType = OverlayType.BOTTOM_MEDIA_SHEET;
            in.swiggy.android.discovery.fragment.c cVar = new in.swiggy.android.discovery.fragment.c(9);
            overlayType.getClass();
            bVar2.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(bVar2.c(overlayType), z.c(Integer.valueOf(this.f49034j)), overlayType, (Function0) bVar, (Function0) cVar, false, (String) null, 224)), false);
        }
    }

    public final boolean k() {
        e eVar = this.p;
        return ((eVar != null ? eVar.b() : null) == null || (eVar != null ? eVar.c() : null) == null || (eVar != null ? eVar.d() : null) == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:60:0x0103  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0110, code lost:
    
        if (r14.n == null) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, int i2, int i3, BusinessLine businessLine, boolean z, ContinuationImpl continuationImpl) {
        HomeConfigViewModel$showDynamicWidget$1 homeConfigViewModel$showDynamicWidget$1;
        Object obj;
        boolean z2;
        int i4;
        f fVar;
        boolean z3;
        BusinessLine businessLine2;
        int i5;
        f fVar2;
        int i6;
        Object obj2;
        Object objA;
        if (continuationImpl instanceof HomeConfigViewModel$showDynamicWidget$1) {
            homeConfigViewModel$showDynamicWidget$1 = (HomeConfigViewModel$showDynamicWidget$1) continuationImpl;
            int i7 = homeConfigViewModel$showDynamicWidget$1.f48959i;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                homeConfigViewModel$showDynamicWidget$1.f48959i = i7 - Integer.MIN_VALUE;
            } else {
                homeConfigViewModel$showDynamicWidget$1 = new HomeConfigViewModel$showDynamicWidget$1(this, continuationImpl);
            }
        } else {
            homeConfigViewModel$showDynamicWidget$1 = new HomeConfigViewModel$showDynamicWidget$1(this, continuationImpl);
        }
        Object obj3 = homeConfigViewModel$showDynamicWidget$1.f48957g;
        Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i8 = homeConfigViewModel$showDynamicWidget$1.f48959i;
        boolean zE = false;
        if (i8 != 0) {
            if (i8 == 1) {
                int i9 = homeConfigViewModel$showDynamicWidget$1.f48955e;
                z2 = homeConfigViewModel$showDynamicWidget$1.f48956f;
                i5 = homeConfigViewModel$showDynamicWidget$1.f48954d;
                i4 = homeConfigViewModel$showDynamicWidget$1.f48953c;
                f fVar3 = homeConfigViewModel$showDynamicWidget$1.b;
                businessLine2 = homeConfigViewModel$showDynamicWidget$1.f48952a;
                kotlin.l.b(obj3);
                obj2 = obj3;
                obj = obj4;
                fVar2 = fVar3;
                i6 = i9;
            } else {
                if (i8 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z3 = homeConfigViewModel$showDynamicWidget$1.f48956f;
                int i10 = homeConfigViewModel$showDynamicWidget$1.f48954d;
                int i11 = homeConfigViewModel$showDynamicWidget$1.f48953c;
                fVar = homeConfigViewModel$showDynamicWidget$1.b;
                BusinessLine businessLine3 = homeConfigViewModel$showDynamicWidget$1.f48952a;
                kotlin.l.b(obj3);
                businessLine2 = businessLine3;
                i5 = i10;
                i4 = i11;
            }
            if (((Boolean) obj3).booleanValue()) {
            }
            return Boolean.FALSE;
        }
        kotlin.l.b(obj3);
        if (!z && (this.n != null || b())) {
            return Boolean.FALSE;
        }
        obj = obj4;
        f fVar4 = this.q;
        if (fVar4 != null) {
            fVar4.y(str);
            if (fVar4.getSource() == PopUpSource.POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE) {
                MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
                in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
                com.google.android.play.core.splitinstall.l.y(this, fVar4, i2, i3, businessLine, z);
                return Boolean.TRUE;
            }
            z2 = z;
            if (!z2 && g(fVar4) && in.swiggy.android.moviebeam.context.b.f57475d) {
                return Boolean.FALSE;
            }
            if (!z2) {
                if (this.o == null || this.f49032h.e()) {
                    i4 = i2;
                    fVar2 = fVar4;
                    businessLine2 = businessLine;
                    i5 = i3;
                    i6 = 0;
                    if (this.r == null) {
                        homeConfigViewModel$showDynamicWidget$1.f48952a = businessLine2;
                        homeConfigViewModel$showDynamicWidget$1.b = fVar2;
                        homeConfigViewModel$showDynamicWidget$1.f48953c = i4;
                        homeConfigViewModel$showDynamicWidget$1.f48954d = i5;
                        homeConfigViewModel$showDynamicWidget$1.f48956f = z2;
                        homeConfigViewModel$showDynamicWidget$1.f48955e = i6;
                        homeConfigViewModel$showDynamicWidget$1.f48959i = 2;
                        objA = this.f49027c.a(fVar2, homeConfigViewModel$showDynamicWidget$1);
                        if (objA != obj) {
                            obj3 = objA;
                            z3 = z2;
                            fVar = fVar2;
                            if (((Boolean) obj3).booleanValue()) {
                            }
                        }
                    }
                } else {
                    homeConfigViewModel$showDynamicWidget$1.f48952a = businessLine;
                    homeConfigViewModel$showDynamicWidget$1.b = fVar4;
                    i4 = i2;
                    homeConfigViewModel$showDynamicWidget$1.f48953c = i4;
                    homeConfigViewModel$showDynamicWidget$1.f48954d = i3;
                    homeConfigViewModel$showDynamicWidget$1.f48956f = z2;
                    homeConfigViewModel$showDynamicWidget$1.f48955e = 0;
                    homeConfigViewModel$showDynamicWidget$1.f48959i = 1;
                    Object objD = d(homeConfigViewModel$showDynamicWidget$1);
                    if (objD != obj) {
                        fVar2 = fVar4;
                        obj2 = objD;
                        businessLine2 = businessLine;
                        i5 = i3;
                        i6 = 0;
                    }
                }
                return obj;
            }
            i4 = i2;
            fVar = fVar4;
            z3 = z2;
            businessLine2 = businessLine;
            i5 = i3;
            if (!z3 && g(fVar)) {
                in.swiggy.android.moviebeam.context.b.f57475d = true;
            }
            CTA cta = fVar.getCta();
            String link = cta != null ? cta.getLink() : null;
            if (link != null && link.length() != 0) {
                try {
                    zE = Intrinsics.e(Uri.parse(link).getQueryParameter("tag"), "moviebeam");
                } catch (Exception e2) {
                    w.i("HomeConfigViewModel", "Error parsing MovieBeam popup", e2);
                }
            }
            if (zE) {
                MovieBeamLoginContextManager$State movieBeamLoginContextManager$State2 = in.swiggy.android.moviebeam.context.b.f57473a;
                in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.POPUP_SHOWING);
            }
            com.google.android.play.core.splitinstall.l.y(this, fVar, i4, i5, businessLine2, z3);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
        if (((Boolean) obj2).booleanValue() || businessLine2 == BusinessLine.Instamart) {
            if (this.r == null) {
                homeConfigViewModel$showDynamicWidget$1.f48952a = businessLine2;
                homeConfigViewModel$showDynamicWidget$1.b = fVar2;
                homeConfigViewModel$showDynamicWidget$1.f48953c = i4;
                homeConfigViewModel$showDynamicWidget$1.f48954d = i5;
                homeConfigViewModel$showDynamicWidget$1.f48956f = z2;
                homeConfigViewModel$showDynamicWidget$1.f48955e = i6;
                homeConfigViewModel$showDynamicWidget$1.f48959i = 2;
                objA = this.f49027c.a(fVar2, homeConfigViewModel$showDynamicWidget$1);
                if (objA != obj) {
                    obj3 = objA;
                    z3 = z2;
                    fVar = fVar2;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                }
                return obj;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(ContinuationImpl continuationImpl) {
        HomeConfigViewModel$showMultiCTAPopupDialog$1 homeConfigViewModel$showMultiCTAPopupDialog$1;
        FrequencyCapping frequencyCapping;
        if (continuationImpl instanceof HomeConfigViewModel$showMultiCTAPopupDialog$1) {
            homeConfigViewModel$showMultiCTAPopupDialog$1 = (HomeConfigViewModel$showMultiCTAPopupDialog$1) continuationImpl;
            int i2 = homeConfigViewModel$showMultiCTAPopupDialog$1.f48961c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeConfigViewModel$showMultiCTAPopupDialog$1.f48961c = i2 - Integer.MIN_VALUE;
            } else {
                homeConfigViewModel$showMultiCTAPopupDialog$1 = new HomeConfigViewModel$showMultiCTAPopupDialog$1(this, continuationImpl);
            }
        } else {
            homeConfigViewModel$showMultiCTAPopupDialog$1 = new HomeConfigViewModel$showMultiCTAPopupDialog$1(this, continuationImpl);
        }
        Object objC = homeConfigViewModel$showMultiCTAPopupDialog$1.f48960a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeConfigViewModel$showMultiCTAPopupDialog$1.f48961c;
        if (i3 == 0) {
            kotlin.l.b(objC);
            in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar = this.r;
            if (aVar != null) {
                homeConfigViewModel$showMultiCTAPopupDialog$1.f48961c = 1;
                in.swiggy.android.cappingsdk.b bVar = this.f49029e.f42285a;
                FrequencyCappingInfo frequencyCappingInfoD = aVar.d();
                if (frequencyCappingInfoD != null) {
                    String entityId = frequencyCappingInfoD.getEntityId();
                    String entityType = frequencyCappingInfoD.getEntityType();
                    FrequencyCapping frequencyCapping2 = frequencyCappingInfoD.getFrequencyCapping();
                    entityId.getClass();
                    entityType.getClass();
                    if (bVar.b() && (frequencyCapping = frequencyCappingInfoD.getFrequencyCapping()) != null && frequencyCapping.getCappingEnabled()) {
                        objC = (bVar.b() && frequencyCapping2 != null && frequencyCapping2.getCappingEnabled()) ? ((in.swiggy.android.cappingsdk.core.b) bVar.b.get()).c(frequencyCapping2.getCappingMode(), entityId, ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f30838a).A(), homeConfigViewModel$showMultiCTAPopupDialog$1) : Boolean.TRUE;
                    } else {
                        objC = Boolean.FALSE;
                    }
                } else {
                    objC = Boolean.FALSE;
                }
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.FALSE;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(objC);
        if (((Boolean) objC).booleanValue()) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar2 = this.r;
            if (aVar2 != null) {
                aVar2.j(new HomeConfigViewModel$showMultiCTAPopupDialog$2$1(this));
            }
            MutableLiveData mutableLiveData = this.f49030f;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(new l(new v3(this.r)));
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    /* JADX WARN: Code duplicated, block: B:72:0x012d A[PHI: r1 r2 r5 r7 r8 r12 r13 r14 r15
  0x012d: PHI (r1v7 int) = (r1v3 int), (r1v3 int), (r1v11 int) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r2v14 boolean) = (r2v10 boolean), (r2v10 boolean), (r2v18 boolean) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r5v10 int) = (r5v7 int), (r5v7 int), (r5v11 int) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r7v8 int) = (r7v6 int), (r7v6 int), (r7v9 int) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r8v9 boolean) = (r8v4 boolean), (r8v4 boolean), (r8v10 boolean) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r12v9 in.swiggy.android.commons.utils.imageutil.BusinessLine) = 
  (r12v6 in.swiggy.android.commons.utils.imageutil.BusinessLine)
  (r12v6 in.swiggy.android.commons.utils.imageutil.BusinessLine)
  (r12v10 in.swiggy.android.commons.utils.imageutil.BusinessLine)
 binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r13v6 boolean) = (r13v4 boolean), (r13v4 boolean), (r13v7 boolean) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r14v2 int) = (r14v1 int), (r14v1 int), (r14v3 int) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012d: PHI (r15v1 int) = (r15v0 int), (r15v0 int), (r15v2 int) binds: [B:54:0x00e4, B:58:0x00eb, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0169 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0188 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a7, code lost:
    
        if (r8 == r4) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(boolean z, int i2, BusinessLine businessLine, ContinuationImpl continuationImpl) {
        HomeConfigViewModel$showPopup$1 homeConfigViewModel$showPopup$1;
        int i3;
        int i4;
        boolean zB;
        boolean z2;
        int i5;
        Object objA;
        boolean z3;
        BusinessLine businessLine2;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z4;
        int i10;
        boolean zQ;
        int i11;
        boolean z5;
        int i12;
        Object objQ;
        BusinessLine businessLine3 = businessLine;
        if (continuationImpl instanceof HomeConfigViewModel$showPopup$1) {
            homeConfigViewModel$showPopup$1 = (HomeConfigViewModel$showPopup$1) continuationImpl;
            int i13 = homeConfigViewModel$showPopup$1.f48972l;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                homeConfigViewModel$showPopup$1.f48972l = i13 - Integer.MIN_VALUE;
            } else {
                homeConfigViewModel$showPopup$1 = new HomeConfigViewModel$showPopup$1(this, continuationImpl);
            }
        } else {
            homeConfigViewModel$showPopup$1 = new HomeConfigViewModel$showPopup$1(this, continuationImpl);
        }
        Object obj = homeConfigViewModel$showPopup$1.f48970j;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = homeConfigViewModel$showPopup$1.f48972l;
        SharedPreferences sharedPreferences = this.f49031g;
        boolean z6 = false;
        if (i14 != 0) {
            if (i14 == 1) {
                boolean z7 = homeConfigViewModel$showPopup$1.b;
                i4 = homeConfigViewModel$showPopup$1.f48966f;
                i3 = homeConfigViewModel$showPopup$1.f48965e;
                int i15 = homeConfigViewModel$showPopup$1.f48964d;
                z2 = homeConfigViewModel$showPopup$1.f48962a;
                BusinessLine businessLine4 = homeConfigViewModel$showPopup$1.f48969i;
                kotlin.l.b(obj);
                zB = z7;
                businessLine3 = businessLine4;
                i5 = i15;
                objA = obj;
            } else {
                if (i14 != 2) {
                    if (i14 == 3) {
                        kotlin.l.b(obj);
                        return obj;
                    }
                    if (i14 == 4) {
                        kotlin.l.b(obj);
                        return obj;
                    }
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z5 = homeConfigViewModel$showPopup$1.f48963c;
                i10 = homeConfigViewModel$showPopup$1.f48968h;
                i11 = homeConfigViewModel$showPopup$1.f48967g;
                z4 = homeConfigViewModel$showPopup$1.b;
                i7 = homeConfigViewModel$showPopup$1.f48966f;
                i8 = homeConfigViewModel$showPopup$1.f48965e;
                i9 = homeConfigViewModel$showPopup$1.f48964d;
                z3 = homeConfigViewModel$showPopup$1.f48962a;
                businessLine2 = homeConfigViewModel$showPopup$1.f48969i;
                kotlin.l.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return Boolean.FALSE;
            }
            zQ = z5;
            i6 = i11;
            if (i8 != 0) {
                if (j.O(sharedPreferences.getString("should_allow_video_popup_in_deeplink_flow_for_instamart", "true"), true) && businessLine2 == BusinessLine.Instamart) {
                    z6 = true;
                }
                i12 = this.f49034j;
                if (!z3 && zQ) {
                    homeConfigViewModel$showPopup$1.f48969i = null;
                    homeConfigViewModel$showPopup$1.f48962a = z3;
                    homeConfigViewModel$showPopup$1.f48964d = i9;
                    homeConfigViewModel$showPopup$1.f48965e = i8;
                    homeConfigViewModel$showPopup$1.f48966f = i7;
                    homeConfigViewModel$showPopup$1.b = z4;
                    homeConfigViewModel$showPopup$1.f48967g = i6;
                    homeConfigViewModel$showPopup$1.f48968h = i10;
                    homeConfigViewModel$showPopup$1.f48963c = zQ;
                    homeConfigViewModel$showPopup$1.f48972l = 3;
                    Object objQ2 = q(i12, i9, homeConfigViewModel$showPopup$1);
                    if (objQ2 != obj2) {
                        return objQ2;
                    }
                } else if (z3 || z6) {
                    homeConfigViewModel$showPopup$1.f48969i = null;
                    homeConfigViewModel$showPopup$1.f48962a = z3;
                    homeConfigViewModel$showPopup$1.f48964d = i9;
                    homeConfigViewModel$showPopup$1.f48965e = i8;
                    homeConfigViewModel$showPopup$1.f48966f = i7;
                    homeConfigViewModel$showPopup$1.b = z4;
                    homeConfigViewModel$showPopup$1.f48967g = i6;
                    homeConfigViewModel$showPopup$1.f48968h = i10;
                    homeConfigViewModel$showPopup$1.f48963c = zQ;
                    homeConfigViewModel$showPopup$1.f48972l = 4;
                    objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                    if (objQ != obj2) {
                        return objQ;
                    }
                }
                return obj2;
            }
            return Boolean.FALSE;
        }
        kotlin.l.b(obj);
        i3 = this.o != null ? 1 : 0;
        i4 = this.n != null ? 1 : 0;
        zB = b();
        f fVar = this.q;
        if (fVar == null || businessLine3 != BusinessLine.Instamart) {
            z2 = z;
            i5 = i2;
            z3 = z2;
            businessLine2 = businessLine3;
            i6 = 0;
            i7 = i4;
            i8 = i3;
            i9 = i5;
            z4 = zB;
            if (this.r == null && businessLine2 == BusinessLine.Food) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            zQ = x.q(sharedPreferences.getString("deeplink_type", ""), "EARN_FLOW", false);
            if (i7 == 0 || z4) {
                return Boolean.FALSE;
            }
            if (this.q == null) {
                if (i8 != 0) {
                    if (j.O(sharedPreferences.getString("should_allow_video_popup_in_deeplink_flow_for_instamart", "true"), true)) {
                        z6 = true;
                    }
                    i12 = this.f49034j;
                    if (!z3) {
                        if (z3) {
                        }
                        homeConfigViewModel$showPopup$1.f48969i = null;
                        homeConfigViewModel$showPopup$1.f48962a = z3;
                        homeConfigViewModel$showPopup$1.f48964d = i9;
                        homeConfigViewModel$showPopup$1.f48965e = i8;
                        homeConfigViewModel$showPopup$1.f48966f = i7;
                        homeConfigViewModel$showPopup$1.b = z4;
                        homeConfigViewModel$showPopup$1.f48967g = i6;
                        homeConfigViewModel$showPopup$1.f48968h = i10;
                        homeConfigViewModel$showPopup$1.f48963c = zQ;
                        homeConfigViewModel$showPopup$1.f48972l = 4;
                        objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    } else {
                        if (z3) {
                        }
                        homeConfigViewModel$showPopup$1.f48969i = null;
                        homeConfigViewModel$showPopup$1.f48962a = z3;
                        homeConfigViewModel$showPopup$1.f48964d = i9;
                        homeConfigViewModel$showPopup$1.f48965e = i8;
                        homeConfigViewModel$showPopup$1.f48966f = i7;
                        homeConfigViewModel$showPopup$1.b = z4;
                        homeConfigViewModel$showPopup$1.f48967g = i6;
                        homeConfigViewModel$showPopup$1.f48968h = i10;
                        homeConfigViewModel$showPopup$1.f48963c = zQ;
                        homeConfigViewModel$showPopup$1.f48972l = 4;
                        objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    }
                }
                return Boolean.FALSE;
            }
            if (i10 != 0) {
                return Boolean.FALSE;
            }
            if (i6 == 0) {
                if (i8 != 0) {
                    if (j.O(sharedPreferences.getString("should_allow_video_popup_in_deeplink_flow_for_instamart", "true"), true)) {
                        z6 = true;
                    }
                    i12 = this.f49034j;
                    if (!z3) {
                        if (z3) {
                        }
                        homeConfigViewModel$showPopup$1.f48969i = null;
                        homeConfigViewModel$showPopup$1.f48962a = z3;
                        homeConfigViewModel$showPopup$1.f48964d = i9;
                        homeConfigViewModel$showPopup$1.f48965e = i8;
                        homeConfigViewModel$showPopup$1.f48966f = i7;
                        homeConfigViewModel$showPopup$1.b = z4;
                        homeConfigViewModel$showPopup$1.f48967g = i6;
                        homeConfigViewModel$showPopup$1.f48968h = i10;
                        homeConfigViewModel$showPopup$1.f48963c = zQ;
                        homeConfigViewModel$showPopup$1.f48972l = 4;
                        objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    } else {
                        if (z3) {
                        }
                        homeConfigViewModel$showPopup$1.f48969i = null;
                        homeConfigViewModel$showPopup$1.f48962a = z3;
                        homeConfigViewModel$showPopup$1.f48964d = i9;
                        homeConfigViewModel$showPopup$1.f48965e = i8;
                        homeConfigViewModel$showPopup$1.f48966f = i7;
                        homeConfigViewModel$showPopup$1.b = z4;
                        homeConfigViewModel$showPopup$1.f48967g = i6;
                        homeConfigViewModel$showPopup$1.f48968h = i10;
                        homeConfigViewModel$showPopup$1.f48963c = zQ;
                        homeConfigViewModel$showPopup$1.f48972l = 4;
                        objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    }
                }
                return Boolean.FALSE;
            }
            if (!this.f49037m) {
                return Boolean.FALSE;
            }
            kotlinx.coroutines.channels.e eVar = (kotlinx.coroutines.channels.e) this.f49032h.f61322i.getF87262a();
            homeConfigViewModel$showPopup$1.f48969i = businessLine2;
            homeConfigViewModel$showPopup$1.f48962a = z3;
            homeConfigViewModel$showPopup$1.f48964d = i9;
            homeConfigViewModel$showPopup$1.f48965e = i8;
            homeConfigViewModel$showPopup$1.f48966f = i7;
            homeConfigViewModel$showPopup$1.b = z4;
            homeConfigViewModel$showPopup$1.f48967g = i6;
            homeConfigViewModel$showPopup$1.f48968h = i10;
            homeConfigViewModel$showPopup$1.f48963c = zQ;
            homeConfigViewModel$showPopup$1.f48972l = 2;
            Object objL = eVar.l(homeConfigViewModel$showPopup$1);
            if (objL != obj2) {
                i11 = i6;
                z5 = zQ;
                obj = objL;
                if (!((Boolean) obj).booleanValue()) {
                    return Boolean.FALSE;
                }
                zQ = z5;
                i6 = i11;
                if (i8 != 0) {
                    if (j.O(sharedPreferences.getString("should_allow_video_popup_in_deeplink_flow_for_instamart", "true"), true)) {
                        z6 = true;
                    }
                    i12 = this.f49034j;
                    if (!z3) {
                        if (z3) {
                        }
                        homeConfigViewModel$showPopup$1.f48969i = null;
                        homeConfigViewModel$showPopup$1.f48962a = z3;
                        homeConfigViewModel$showPopup$1.f48964d = i9;
                        homeConfigViewModel$showPopup$1.f48965e = i8;
                        homeConfigViewModel$showPopup$1.f48966f = i7;
                        homeConfigViewModel$showPopup$1.b = z4;
                        homeConfigViewModel$showPopup$1.f48967g = i6;
                        homeConfigViewModel$showPopup$1.f48968h = i10;
                        homeConfigViewModel$showPopup$1.f48963c = zQ;
                        homeConfigViewModel$showPopup$1.f48972l = 4;
                        objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    } else {
                        if (z3) {
                        }
                        homeConfigViewModel$showPopup$1.f48969i = null;
                        homeConfigViewModel$showPopup$1.f48962a = z3;
                        homeConfigViewModel$showPopup$1.f48964d = i9;
                        homeConfigViewModel$showPopup$1.f48965e = i8;
                        homeConfigViewModel$showPopup$1.f48966f = i7;
                        homeConfigViewModel$showPopup$1.b = z4;
                        homeConfigViewModel$showPopup$1.f48967g = i6;
                        homeConfigViewModel$showPopup$1.f48968h = i10;
                        homeConfigViewModel$showPopup$1.f48963c = zQ;
                        homeConfigViewModel$showPopup$1.f48972l = 4;
                        objQ = q(i12, i9, homeConfigViewModel$showPopup$1);
                        if (objQ != obj2) {
                            return objQ;
                        }
                    }
                }
                return Boolean.FALSE;
            }
        } else {
            homeConfigViewModel$showPopup$1.f48969i = businessLine3;
            z2 = z;
            homeConfigViewModel$showPopup$1.f48962a = z2;
            i5 = i2;
            homeConfigViewModel$showPopup$1.f48964d = i5;
            homeConfigViewModel$showPopup$1.f48965e = i3;
            homeConfigViewModel$showPopup$1.f48966f = i4;
            homeConfigViewModel$showPopup$1.b = zB;
            homeConfigViewModel$showPopup$1.f48972l = 1;
            objA = this.f49027c.a(fVar, homeConfigViewModel$showPopup$1);
        }
        return obj2;
        if (((Boolean) objA).booleanValue()) {
            z3 = z2;
            businessLine2 = businessLine3;
            i6 = 1;
        } else {
            z3 = z2;
            businessLine2 = businessLine3;
            i6 = 0;
        }
        i7 = i4;
        i8 = i3;
        i9 = i5;
        z4 = zB;
        if (this.r == null) {
            i10 = 0;
        } else {
            i10 = 0;
        }
        zQ = x.q(sharedPreferences.getString("deeplink_type", ""), "EARN_FLOW", false);
        if (i7 == 0) {
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object q(int i2, int i3, ContinuationImpl continuationImpl) {
        HomeConfigViewModel$showVideoPopUp$1 homeConfigViewModel$showVideoPopUp$1;
        int i4;
        String strH;
        List listE;
        g gVar;
        if (continuationImpl instanceof HomeConfigViewModel$showVideoPopUp$1) {
            homeConfigViewModel$showVideoPopUp$1 = (HomeConfigViewModel$showVideoPopUp$1) continuationImpl;
            int i5 = homeConfigViewModel$showVideoPopUp$1.f48975d;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                homeConfigViewModel$showVideoPopUp$1.f48975d = i5 - Integer.MIN_VALUE;
            } else {
                homeConfigViewModel$showVideoPopUp$1 = new HomeConfigViewModel$showVideoPopUp$1(this, continuationImpl);
            }
        } else {
            homeConfigViewModel$showVideoPopUp$1 = new HomeConfigViewModel$showVideoPopUp$1(this, continuationImpl);
        }
        Object objA = homeConfigViewModel$showVideoPopUp$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = homeConfigViewModel$showVideoPopUp$1.f48975d;
        h hVar = this.o;
        if (i6 == 0) {
            kotlin.l.b(objA);
            List listE2 = hVar != null ? hVar.e() : null;
            if (listE2 != null) {
                int iB = hVar != null ? hVar.b() : 2;
                boolean z = (hVar != null ? hVar.d() : null) == VideoPopupType.VIDEO_POPUP_TYPE_AD;
                homeConfigViewModel$showVideoPopUp$1.f48973a = i2;
                homeConfigViewModel$showVideoPopUp$1.f48975d = 1;
                objA = this.b.a(iB, listE2, homeConfigViewModel$showVideoPopUp$1, z);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i4 = i2;
            }
            return Boolean.FALSE;
        }
        if (i6 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i4 = homeConfigViewModel$showVideoPopUp$1.f48973a;
        kotlin.l.b(objA);
        if (((Boolean) objA).booleanValue()) {
            BusinessLine businessLine = this.f49036l;
            businessLine.getClass();
            in.swiggy.android.overlay.handler.b bVar = this.f49032h;
            if (bVar.e()) {
                OverlayType overlayType = OverlayType.FLOATING_VIDEO_OVERLAY;
                int iC = bVar.c(overlayType);
                List listC = z.c(Integer.valueOf(i4));
                if (hVar == null || (listE = hVar.e()) == null || (gVar = (g) CollectionsKt.firstOrNull(listE)) == null || (strH = gVar.h()) == null) {
                    strH = "";
                }
                bVar.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, listC, overlayType, (Function0) new t(20, this, hVar, businessLine), (Function0) new in.swiggy.android.discovery.fragment.c(this, 8), false, strH, 160)), false);
            } else {
                a(hVar, businessLine);
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
