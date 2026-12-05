package in.swiggy.android.track.v4.viewmodels;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f67502a;

    public h(i iVar) {
        this.f67502a = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i iVar = this.f67502a;
        in.swiggy.android.analytics.interfaces.a aVar = iVar.f67508i;
        String str = iVar.v;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        LinkedHashMap linkedHashMapI = p0.i(new Pair("retry_attempt", String.valueOf(iVar.A)));
        aVar2.getClass();
        aVar.d(aVar.f(9999, "order_info_and_instructions", "click-actions-page-reload", str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI)));
        iVar.A++;
        iVar.S3();
        return Unit.f87273a;
    }
}
