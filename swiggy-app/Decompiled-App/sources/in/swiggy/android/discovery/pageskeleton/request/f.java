package in.swiggy.android.discovery.pageskeleton.request;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.analytics.newrelic.m;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f42062f = x.U(new AppType[]{AppType.Instamart, AppType.DineoutShell, AppType.Toing});

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i f42063g = new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i(EmptyList.f87280a, UxVersion.UX_VERSION_UX4, "", p0.c(), p0.c(), p0.c(), p0.c(), p0.c(), 516);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f42064a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f42065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f42066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f42067e;

    public f(dagger.a aVar, dagger.a aVar2, in.swiggy.android.analytics.newrelic.b bVar, dagger.a aVar3, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f42064a = aVar;
        this.b = aVar2;
        this.f42065c = bVar;
        this.f42066d = aVar3;
        this.f42067e = aVar4;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    public static final void b(f fVar, i iVar, in.swiggy.koordinates.core.e eVar) {
        String str;
        String strA;
        Object obj = fVar.b.get();
        obj.getClass();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj;
        if (iVar instanceof h) {
            in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) bVar;
            eVar.getClass();
            cVar.x = eVar;
            in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i iVarA = ((h) iVar).a();
            iVarA.getClass();
            synchronized (cVar.s) {
                cVar.z = false;
                q0 q0Var = cVar.A;
                Boolean bool = Boolean.FALSE;
                q0Var.getClass();
                q0Var.l(null, bool);
                cVar.E = true;
            }
            synchronized (cVar.r) {
                cVar.t = iVarA;
                com.facebook.appevents.internal.e.P(cVar.f41785a, "page_skeleton_response", cVar.b.c(iVarA));
                androidx.work.impl.model.c cVar2 = cVar.f41788e;
                if (!((SharedPreferences) cVar2.f12620a).contains("skeleton_cache_version")) {
                    SharedPreferences sharedPreferences = (SharedPreferences) cVar2.f12620a;
                    ((in.swiggy.android.commoninterfaces.d) cVar2.b).getClass();
                    com.facebook.appevents.internal.e.P(sharedPreferences, "skeleton_cache_version", 1895);
                }
                ((in.swiggy.android.discovery.shimmercomms.d) cVar.f41790g.get()).c();
                cVar.G(iVarA);
                String strG = cVar.g();
                if (strG != null) {
                    m.b("food_pathways_xp_value", strG);
                }
                cVar.n(iVarA);
            }
            cVar.F(false);
            try {
                ((in.swiggy.android.discovery.datamanager.a) fVar.f42067e.get()).a(((h) iVar).a());
            } catch (Exception e2) {
                w.l("SkeletonRequester", e2);
            }
            str = "success";
        } else {
            if (!(iVar instanceof g)) {
                p.j();
                return;
            }
            g gVar = (g) iVar;
            s sVarA = gVar.a();
            if (sVarA != null) {
                String strB = gVar.b();
                in.swiggy.android.discovery.datamanager.c cVar3 = (in.swiggy.android.discovery.datamanager.c) bVar;
                in.swiggy.android.analytics.interfaces.a aVar = cVar3.f41787d;
                eVar.getClass();
                in.swiggy.android.discovery.datamanager.d dVar = cVar3.f41786c;
                boolean z = sVarA instanceof r;
                if (z) {
                    strA = ((r) sVarA).b();
                    if (strA == null) {
                        strA = "";
                    }
                } else if (sVarA instanceof q) {
                    strA = ((q) sVarA).a();
                } else if (strB == null) {
                    strA = "";
                } else {
                    strA = strB;
                }
                if (StringsKt.T(strA)) {
                    strA = "-";
                }
                aVar.a(aVar.t("ux4-home-page", "page-skeleton-api-error", strA, 9999));
                HashMap map = new HashMap();
                map.put(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, Double.valueOf(eVar.f85061a));
                map.put(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, Double.valueOf(eVar.b));
                if (sVarA instanceof in.swiggy.android.tejas.commons.error.b) {
                    in.swiggy.android.tejas.commons.error.b bVar2 = (in.swiggy.android.tejas.commons.error.b) sVarA;
                    dVar.d("blackzone", bVar2.b(), bVar2.a(), false, map);
                } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.c) {
                    in.swiggy.android.tejas.commons.error.c cVar4 = (in.swiggy.android.tejas.commons.error.c) sVarA;
                    dVar.d("descriptive", cVar4.b(), String.valueOf(cVar4.a()), false, map);
                } else if (sVarA instanceof j) {
                    in.swiggy.android.logging.listing.a.e(dVar, false, "serviceability", null, map, 12);
                } else if (sVarA instanceof o) {
                    in.swiggy.android.logging.listing.a.e(dVar, false, "throttle", null, map, 12);
                } else if (sVarA instanceof q) {
                    in.swiggy.android.commons.utils.contextservice.c cVar5 = dVar.f55575c;
                    if (cVar5 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    if (((in.swiggy.android.commons.utils.contextservice.b) cVar5).J()) {
                        in.swiggy.android.logging.listing.a.e(dVar, false, "server", ((q) sVarA).a(), map, 8);
                    } else {
                        dVar.d("client", "no internet", ((q) sVarA).a(), false, map);
                    }
                } else if (z) {
                    in.swiggy.android.commons.utils.contextservice.c cVar6 = dVar.f55575c;
                    if (cVar6 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    if (((in.swiggy.android.commons.utils.contextservice.b) cVar6).J()) {
                        String strB2 = ((r) sVarA).b();
                        in.swiggy.android.logging.listing.a.e(dVar, false, "server", strB2 == null ? "" : strB2, map, 8);
                    } else {
                        String strB3 = ((r) sVarA).b();
                        dVar.d("client", "no internet", strB3 == null ? "" : strB3, false, map);
                    }
                } else {
                    dVar.d("client", "undefined", strB == null ? "" : strB, false, map);
                }
            }
            ((in.swiggy.android.discovery.datamanager.c) bVar).F(true);
            str = LoggingConstants.FAILURE;
        }
        in.swiggy.android.discovery.datamanager.c cVar7 = (in.swiggy.android.discovery.datamanager.c) bVar;
        cVar7.D.t(new in.swiggy.android.discovery.pageskeleton.datamanager.c(cVar7.j()));
        in.swiggy.android.analytics.newrelic.b bVar3 = fVar.f42065c;
        HashMap map2 = new HashMap();
        map2.put("status", str);
        bVar3.c("page-skeleton-proto", map2);
    }

    public final n c(c cVar, Function0 function0) {
        f fVar;
        c cVar2;
        f0 f0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f42062f.contains(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42066d.get())).a())) {
            fVar = this;
            f0Var = new f0(new SkeletonRequester$stubbedLeg$1());
            cVar2 = cVar;
        } else {
            fVar = this;
            cVar2 = cVar;
            f0Var = new f0(new SkeletonRequester$unifiedLeg$1(cVar2, fVar, jCurrentTimeMillis, null));
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return new n(new d(new kotlinx.coroutines.flow.q(new SkeletonRequester$request$1(fVar, cVar2, function0, null), kotlinx.coroutines.flow.i.n(f0Var, kotlinx.coroutines.scheduling.d.f88225a)), fVar, cVar2, 0), new SkeletonRequester$request$3(fVar, cVar2, null), 1);
    }
}
