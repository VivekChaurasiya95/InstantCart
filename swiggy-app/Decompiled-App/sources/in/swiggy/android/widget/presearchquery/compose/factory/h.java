package in.swiggy.android.widget.presearchquery.compose.factory;

import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryWidgetKind;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76203a;
    public final /* synthetic */ k b;

    public /* synthetic */ h(k kVar, int i2) {
        this.f76203a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76203a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                str.getClass();
                int iN = kVar.f76210f.n(iIntValue == 15 ? in.swiggy.android.commonsui.ui.g.dimen_15dp : in.swiggy.android.commonsui.ui.g.dimen_20dp);
                return in.swiggy.android.commonsui.utils.dls.j.b(kVar.f76209e, false, null, null, false, false, 511).b(iN, iN, str);
            default:
                PreSearchQueryWidgetKind preSearchQueryWidgetKind = (PreSearchQueryWidgetKind) obj;
                String str2 = (String) obj2;
                preSearchQueryWidgetKind.getClass();
                str2.getClass();
                in.swiggy.android.mvvm.services.k kVar2 = kVar.f76210f;
                int i3 = (preSearchQueryWidgetKind == PreSearchQueryWidgetKind.TRENDING || preSearchQueryWidgetKind == PreSearchQueryWidgetKind.IDEAS_FOR_YOU) ? l.pre_search_query_trending_accessibility : l.pre_search_query_recent_accessibility;
                return new in.swiggy.android.widget.presearchquery.compose.i(kVar2.d(i3, str2), kVar2.getString(l.pre_search_query_action_accessibility));
        }
    }
}
