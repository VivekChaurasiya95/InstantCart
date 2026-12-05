package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47509a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47510c;

    public /* synthetic */ a(in.swiggy.android.mvvm.base.a aVar, Object obj, int i2) {
        this.f47509a = i2;
        this.b = aVar;
        this.f47510c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f47509a;
        String str = null;
        Object obj2 = this.f47510c;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) aVar;
                DealInformation dealInformation = (DealInformation) obj2;
                if (dealInformation != null) {
                    bVar.getClass();
                    String maxWarning = dealInformation.getMaxWarning();
                    if (maxWarning != null && !StringsKt.T(maxWarning)) {
                        str = maxWarning;
                    }
                }
                bVar.f47517h.f(str);
                break;
            case 1:
                b bVar2 = (b) aVar;
                DealInformation dealInformation2 = (DealInformation) obj2;
                if (dealInformation2 != null) {
                    bVar2.getClass();
                    String minWarning = dealInformation2.getMinWarning();
                    if (minWarning != null && !StringsKt.T(minWarning)) {
                        str = minWarning;
                    }
                }
                bVar2.f47518i.f(str);
                break;
            default:
                p pVar = (p) aVar;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                AnalyticsData analytics = ((DealNoteEntity) obj2).getData().getAnalytics();
                if (analytics != null) {
                    Map<String, String> extraData = analytics.getExtraData();
                    if (extraData == null) {
                        extraData = p0.c();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
                    linkedHashMap.put("dropdown_status", zBooleanValue ? "expanded" : "collapsed");
                    in.swiggy.android.analytics.interfaces.a aVarA4 = pVar.a4();
                    String screenName = analytics.getScreenName();
                    String str2 = screenName == null ? "" : screenName;
                    String clickObjectName = analytics.getClickObjectName();
                    String str3 = clickObjectName == null ? "" : clickObjectName;
                    String value = analytics.getValue();
                    String str4 = value == null ? "" : value;
                    Integer position = analytics.getPosition();
                    pVar.a4().d(aVarA4.s(str2, str3, str4, position != null ? position.intValue() : 9999, analytics.getContext(), linkedHashMap));
                }
                break;
        }
        return Unit.f87273a;
    }
}
