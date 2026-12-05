package in.swiggy.android.feature.dbbpopup.provider;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f48357a;
    public final d1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f48359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f48360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apputils.bottombar.d f48361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f48362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f48363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f48364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f48365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f48366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f48367l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.analytics.a f48368m;
    public final in.swiggy.android.dls.titleBar.delegate.f n;

    public f(ObservableField observableField, d1 d1Var, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.apputils.bottombar.d dVar, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, in.swiggy.android.overlay.handler.b bVar, dagger.a aVar6, Function0 function0) {
        observableField.getClass();
        d1Var.getClass();
        aVar2.getClass();
        aVar5.getClass();
        this.f48357a = observableField;
        this.b = d1Var;
        this.f48358c = cVar;
        this.f48359d = kVar;
        this.f48360e = aVar;
        this.f48361f = dVar;
        this.f48362g = aVar3;
        this.f48363h = aVar4;
        this.f48364i = aVar5;
        this.f48365j = bVar;
        this.f48366k = function0;
        this.f48368m = new in.swiggy.android.feature.dbbpopup.analytics.a(aVar2);
        this.n = new in.swiggy.android.dls.titleBar.delegate.f(aVar2, 3);
    }

    public static List b(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, Integer num) {
        if (num != null) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) CollectionsKt.W(num.intValue(), aVar.p());
            List listE = bVar != null ? bVar.e() : null;
            if (listE != null) {
                return listE;
            }
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b bVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) CollectionsKt.firstOrNull(aVar.p());
        return bVar2 != null ? bVar2.e() : EmptyList.f87280a;
    }

    public final in.swiggy.android.feature.dbbpopup.datamodel.d a(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.d dVar) {
        in.swiggy.android.view.slapill.a aVar;
        if (dVar == null) {
            return null;
        }
        String strA = dVar.a();
        Object obj = this.f48362g.get();
        obj.getClass();
        j jVar = (j) obj;
        float fD = dVar.d();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) this.f48358c).f31949a;
        in.swiggy.android.commonsui.utils.dls.a aVarB = j.b(jVar, false, Integer.valueOf(com.google.android.play.core.appupdate.b.Q(fD, context)), Integer.valueOf(com.google.android.play.core.appupdate.b.Q(dVar.b(), context)), false, false, 505);
        Object obj2 = this.f48363h.get();
        obj2.getClass();
        in.swiggy.android.commonsui.utils.dls.g gVarC = i.c((i) obj2, 0, false, null, false, 31);
        int iQ = com.google.android.play.core.appupdate.b.Q(dVar.d(), context);
        int iQ2 = com.google.android.play.core.appupdate.b.Q(dVar.b(), context);
        PaddingInfo paddingInfoC = dVar.c();
        if (paddingInfoC != null) {
            Float top = paddingInfoC.getTop();
            int iQ3 = top != null ? com.google.android.play.core.appupdate.b.Q(top.floatValue(), context) : 0;
            Float bottom = paddingInfoC.getBottom();
            int iQ4 = bottom != null ? com.google.android.play.core.appupdate.b.Q(bottom.floatValue(), context) : 0;
            Float start = paddingInfoC.getStart();
            int iQ5 = start != null ? com.google.android.play.core.appupdate.b.Q(start.floatValue(), context) : 0;
            Float end = paddingInfoC.getEnd();
            aVar = new in.swiggy.android.view.slapill.a(iQ3, iQ4, iQ5, end != null ? com.google.android.play.core.appupdate.b.Q(end.floatValue(), context) : 0);
        } else {
            aVar = null;
        }
        return new in.swiggy.android.feature.dbbpopup.datamodel.d(strA, aVarB, gVarC, iQ, iQ2, aVar);
    }

    public final in.swiggy.android.feature.dbbpopup.datamodel.g c(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, int i2, int i3, List list) {
        String link;
        BottomBarInfo bottomBarInfo;
        CTA cta;
        String strB = aVar.m().b();
        String strA = aVar.m().a();
        Object obj = this.f48362g.get();
        obj.getClass();
        in.swiggy.android.commonsui.utils.dls.a aVarB = j.b((j) obj, false, null, null, false, false, 496);
        Object obj2 = this.f48363h.get();
        obj2.getClass();
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strA, aVarB, i.c((i) obj2, -1, false, null, false, 28));
        List listB = list == null ? this.f48361f.b() : list;
        if (listB == null || (bottomBarInfo = (BottomBarInfo) CollectionsKt.W(i3, listB)) == null || (cta = bottomBarInfo.getCta()) == null || (link = cta.getLink()) == null) {
            link = "";
        }
        return new in.swiggy.android.feature.dbbpopup.datamodel.g(strB, i2, i3, eVar, link);
    }

    public final ArrayList d(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, BannerType bannerType, BottomToolTipCardType bottomToolTipCardType) {
        List<in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b> listP = aVar.p();
        ArrayList arrayList = new ArrayList(b0.q(listP, 10));
        for (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b bVar : listP) {
            String strB = bVar.b();
            Object obj = this.f48362g.get();
            obj.getClass();
            in.swiggy.android.commonsui.utils.dls.a aVarB = j.b((j) obj, false, null, null, false, false, 496);
            Object obj2 = this.f48363h.get();
            obj2.getClass();
            arrayList.add(new in.swiggy.android.feature.dbbpopup.datamodel.i(new in.swiggy.android.dls.imageloading.e(strB, aVarB, i.c((i) obj2, in.swiggy.android.commonsui.ui.f.transparent, true, null, false, 28)), bVar.l(), bVar.f(), bVar.d(), bVar.k(), bVar.m(), bVar.a(), bannerType, bottomToolTipCardType, aVar.b(), bVar.e()));
        }
        return arrayList;
    }

    public final in.swiggy.android.feature.dbbpopup.datamodel.j e(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar) {
        BannerType bannerTypeF = aVar.f();
        BannerType bannerType = BannerType.BG_LOTTIE;
        k kVar = this.f48359d;
        return (bannerTypeF == bannerType && aVar.i() == BottomToolTipCardType.CARD_LARGE) ? new in.swiggy.android.feature.dbbpopup.datamodel.j(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_32dp), kVar.s(in.swiggy.android.commonsui.ui.g.dimen_9dp)) : new in.swiggy.android.feature.dbbpopup.datamodel.j(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_56dp), kVar.s(in.swiggy.android.commonsui.ui.g.dimen_36dp));
    }

    public final void f(long j2, String str) {
        this.f48367l = System.currentTimeMillis();
        in.swiggy.android.feature.dbbpopup.datamanager.d dVar = (in.swiggy.android.feature.dbbpopup.datamanager.d) this.f48364i.get();
        LinkedHashMap linkedHashMap = dVar.b;
        if (str == null) {
            return;
        }
        dVar.a();
        in.swiggy.android.feature.dbbpopup.datamanager.c cVar = (in.swiggy.android.feature.dbbpopup.datamanager.c) linkedHashMap.get(str);
        if (cVar == null) {
            cVar = new in.swiggy.android.feature.dbbpopup.datamanager.c();
            cVar.f48284a = 0L;
            cVar.b = 0;
        }
        cVar.f48284a = j2;
        cVar.b++;
        linkedHashMap.put(str, cVar);
        dVar.f48286c.add(str);
        SharedPreferences sharedPreferences = dVar.f48285a;
        r rVar = dVar.f48287d;
        com.facebook.appevents.j.V(t.f87459a);
        com.facebook.appevents.internal.e.P(sharedPreferences, "bottom_bar_popup_last_shown_details", rVar.d(com.facebook.appevents.j.d(z1.f88597a, in.swiggy.android.feature.dbbpopup.datamanager.c.Companion.serializer()), linkedHashMap));
    }
}
