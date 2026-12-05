package in.swiggy.android.dodineoutwidgets.viewmodels.footer;

import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46775a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f46775a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CtaListData data;
        int i2 = this.f46775a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                return new ObservableInt(eVar.f46777d.n(g.dimen_100dp));
            default:
                k kVar = eVar.f46779f;
                CTA cta = eVar.n;
                String link = cta != null ? cta.getLink() : null;
                if (((in.swiggy.android.repositories.saveablecontexts.f) eVar.f46778e).T()) {
                    if (Intrinsics.e(cta != null ? cta.getType() : null, "disabled")) {
                        MutableLiveData mutableLiveData = eVar.f46781h;
                        ToolTipInfoEntity tooltip = cta.getTooltip();
                        mutableLiveData.postValue(tooltip != null ? tooltip.getText() : null);
                    } else if (link != null && link.length() != 0) {
                        HashMap map = new HashMap();
                        map.put("darkTheme", Boolean.valueOf(eVar.f46786m));
                        kVar.c(map, "deeplink", link);
                    }
                } else {
                    k.v(kVar, "login", null, null, 6);
                }
                AnalyticsData analyticsData = null;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = eVar.f46780g;
                String str = eVar.f46784k;
                String str2 = eVar.f46785l;
                CtaListEntity ctaListEntity = eVar.o;
                if (ctaListEntity != null && (data = ctaListEntity.getData()) != null) {
                    analyticsData = data.getAnalyticsData();
                }
                eVar2.O(cta, str, str2, analyticsData, eVar.p);
                return Unit.f87273a;
        }
    }
}
