package in.swiggy.android.crosspollination.feature.productexpiryalert;

import android.content.SharedPreferences;
import com.bumptech.glide.d;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.ReminderAnalyticsEventHandler$ReminderType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.feature.crosspollination.usecase.c;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g;
import in.swiggy.android.tejas.oldapi.models.track.pageconfig.e;
import in.swiggy.android.track.v4.viewmodels.m;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f39165a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f39166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f39167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f39168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f39169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f39170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b f39171h;

    public b(a aVar, SharedPreferences sharedPreferences, j jVar, i iVar, m mVar, c cVar, d0 d0Var, in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar) {
        aVar.getClass();
        sharedPreferences.getClass();
        jVar.getClass();
        iVar.getClass();
        cVar.getClass();
        d0Var.getClass();
        this.f39165a = aVar;
        this.b = sharedPreferences;
        this.f39166c = jVar;
        this.f39167d = iVar;
        this.f39168e = mVar;
        this.f39169f = cVar;
        this.f39170g = d0Var;
        this.f39171h = bVar;
    }

    public static final ReminderAnalyticsEventHandler$ReminderType a(b bVar, e eVar) {
        return eVar.f() >= 0 ? ReminderAnalyticsEventHandler$ReminderType.Expiry : ReminderAnalyticsEventHandler$ReminderType.Claim;
    }

    public final in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a b(e eVar) {
        String entityId;
        eVar.getClass();
        FrequencyCappingInfo frequencyCappingInfoG = eVar.g();
        String str = (frequencyCappingInfoG == null || (entityId = frequencyCappingInfoG.getEntityId()) == null) ? "" : entityId;
        CrossButton crossButtonD = eVar.d();
        String strH = eVar.h();
        in.swiggy.android.commonsui.utils.dls.a aVarB = j.b(this.f39166c, false, null, null, false, false, 511);
        int iIntValue = h.blue_placeholder;
        Integer num = d.f14991h;
        if (num != null) {
            iIntValue = num.intValue();
        }
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(strH, aVarB, i.c(this.f39167d, iIntValue, false, null, false, 30));
        String strC = eVar.c();
        in.swiggy.android.commonsui.utils.dls.a aVarB2 = j.b(this.f39166c, false, null, null, false, false, 511);
        int iIntValue2 = h.blue_placeholder;
        Integer num2 = d.f14991h;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        in.swiggy.android.dls.imageloading.e eVar3 = new in.swiggy.android.dls.imageloading.e(strC, aVarB2, i.c(this.f39167d, iIntValue2, false, null, false, 30));
        long jF = eVar.f();
        String title = eVar.k().getTitle();
        if (title == null) {
            title = "";
        }
        String titleColor = eVar.k().getTitleColor();
        if (titleColor == null) {
            titleColor = "";
        }
        g gVar = new g(title, new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h(titleColor));
        String subtitle = eVar.k().getSubtitle();
        if (subtitle == null) {
            subtitle = "";
        }
        String subtitleColor = eVar.k().getSubtitleColor();
        String str2 = str;
        return new in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a(str2, crossButtonD, eVar2, eVar3, jF, gVar, new g(subtitle, new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h(subtitleColor != null ? subtitleColor : "")), new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h(eVar.l()), new n(9, this, eVar), new t(6, this, eVar, str), new ProductExpiryAlertProvider$getDataModel$1$3(0, this, b.class, "onExpire", "onExpire()V", 0), new in.swiggy.android.accounts.fragmentservices.impl.e(this, eVar, str2, eVar, 6));
    }
}
