package in.swiggy.android.instamart_widgets.pdp.actioncard;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.pdp.data.ActionCardEntity;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f54752a;

    public c(dagger.b bVar) {
        bVar.getClass();
        this.f54752a = bVar;
    }

    public final b a(ActionCardEntity actionCardEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map) {
        actionCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        b bVar = new b(actionCardEntity, businessLine, str, analyticsData, function0, map);
        this.f54752a.injectMembers(bVar);
        j jVar = bVar.f54749k;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        BusinessLine businessLine2 = BusinessLine.Instamart;
        k kVar = bVar.f54751m;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(kVar.n(g.dimen_36dp));
        k kVar2 = bVar.f54751m;
        if (kVar2 != null) {
            bVar.f54748j = j.a(jVar, businessLine2, numValueOf, Integer.valueOf(kVar2.n(g.dimen_36dp)), false, false, 992);
            return bVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }
}
