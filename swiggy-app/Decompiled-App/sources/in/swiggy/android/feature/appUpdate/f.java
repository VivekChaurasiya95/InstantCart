package in.swiggy.android.feature.appUpdate;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModel;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import java.util.Calendar;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f47739a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f47740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f47742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f47743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f47744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.composer.feature.appUpdate.data.a f47745h;

    public f(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.differentialapps.b bVar) {
        iFeatureFlags.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f47739a = iFeatureFlags;
        this.b = cVar;
        this.f47740c = kVar;
        this.f47741d = aVar;
        this.f47742e = sharedPreferences;
        this.f47743f = bVar;
    }

    public static in.swiggy.android.composer.feature.appUpdate.data.a L3(f fVar, String str, String str2, String str3, boolean z) {
        EmptyList emptyList = EmptyList.f87280a;
        fVar.getClass();
        emptyList.getClass();
        if (str2 == null) {
            str2 = "Be a Smart Cookie!";
        }
        String str4 = str2;
        if (str3 == null) {
            str3 = "Join 12 million people who love using our updated app";
        }
        return new in.swiggy.android.composer.feature.appUpdate.data.a(str, str4, str3, emptyList, z);
    }

    public final String J3() {
        this.f47743f.getClass();
        return "";
    }

    public final in.swiggy.android.composer.feature.appUpdate.data.a K3() {
        J3();
        return new in.swiggy.android.composer.feature.appUpdate.data.a("", "Be a Smart Cookie!", "Join 12 million people who love using our updated app", EmptyList.f87280a, true);
    }

    public final void M3(Boolean bool) {
        in.swiggy.android.composer.feature.appUpdate.data.a aVarK3;
        String strH;
        this.f47744g = bool != null ? bool.booleanValue() : false;
        this.f47743f.getClass();
        String value = this.f47739a.getValue("app_update_popup_config");
        boolean z = this.f47744g;
        if (value == null || (strH = in.swiggy.android.discovery.b.H(value)) == null) {
            aVarK3 = K3();
        } else {
            in.swiggy.android.feature.appUpdate.data.a aVar = (in.swiggy.android.feature.appUpdate.data.a) m.t().a(strH, in.swiggy.android.feature.appUpdate.data.a.class);
            int iN = this.f47740c.n(in.swiggy.android.commonapp.f.dimen_85dp);
            try {
                aVarK3 = new in.swiggy.android.composer.feature.appUpdate.data.a(in.swiggy.android.commons.utils.contextservice.c.l(this.b, iN, iN, aVar.getIllustration(), null, 56), aVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String(), aVar.getSubtitle(), aVar.getNewSection(), z);
            } catch (Exception unused) {
                aVarK3 = K3();
            }
        }
        this.f47745h = aVarK3;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2)) {
            this.f47742e.edit().putInt("update_type_optional_day", Calendar.getInstance().get(5)).apply();
        }
        N3("impression-app-update-pop-up", Intrinsics.e(bool, bool2) ? "dismissable" : "non-dismissable", false);
    }

    public final void N3(String str, String str2, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarF = this.f47741d.f(9999, "app-update", str, "", str2);
        in.swiggy.android.analytics.interfaces.a aVar = this.f47741d;
        if (z) {
            aVar.d(cVarF);
        } else {
            aVar.a(cVarF);
        }
    }
}
