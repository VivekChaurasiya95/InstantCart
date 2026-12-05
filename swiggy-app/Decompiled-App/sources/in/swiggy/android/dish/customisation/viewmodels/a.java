package in.swiggy.android.dish.customisation.viewmodels;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements in.swiggy.android.commons.utils.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43398a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f43398a = i2;
        this.b = dVar;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        String str;
        String str2;
        int i2 = this.f43398a;
        d dVar = this.b;
        dVar.getClass();
        switch (i2) {
            case 0:
                HashMap map = new HashMap();
                AddonGroup addonGroup = dVar.r;
                if (addonGroup != null && (str = addonGroup.mId) != null) {
                    map.put(FirebaseAnalytics.Param.GROUP_ID, str);
                }
                dVar.E.d(dVar.E.q(dVar.F, "click-customization-half-card-item", "clear-all", "", in.swiggy.android.tejas.commons.utils.a.a().c(map)));
                for (in.swiggy.android.mvvm.base.a aVar : dVar.u) {
                    if (aVar instanceof e) {
                        e eVar = (e) aVar;
                        if (eVar.f43415g.b && dVar.t.contains(eVar) && eVar.f43416h.b) {
                            new b(dVar, 0).a(0, eVar);
                        }
                    }
                }
                break;
            default:
                HashMap map2 = new HashMap();
                AddonGroup addonGroup2 = dVar.r;
                if (addonGroup2 != null && (str2 = addonGroup2.mId) != null) {
                    map2.put(FirebaseAnalytics.Param.GROUP_ID, str2);
                }
                dVar.E.d(dVar.E.q(dVar.F, "click-customization-half-card-item", "select-all", "", in.swiggy.android.tejas.commons.utils.a.a().c(map2)));
                for (in.swiggy.android.mvvm.base.a aVar2 : dVar.u) {
                    if (aVar2 instanceof e) {
                        e eVar2 = (e) aVar2;
                        if (!eVar2.f43415g.b && !dVar.t.contains(eVar2) && eVar2.f43416h.b) {
                            new b(dVar, 0).a(0, eVar2);
                        }
                    }
                }
                break;
        }
    }
}
