package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41222a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f41223c;

    public /* synthetic */ c(d dVar, String str, int i2) {
        this.f41222a = i2;
        this.b = dVar;
        this.f41223c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41222a;
        String str = this.f41223c;
        d dVar = this.b;
        String str2 = (String) obj;
        switch (i2) {
            case 0:
                str2.getClass();
                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                SharedPreferences sharedPreferences = dVar.f41226d;
                HashMap map = (HashMap) cVarT.b(sharedPreferences.getString("track_card_shown_ids", null), new CardViewModel$saveTrackCardShownCount$1$savedCardIds$1().getType());
                if (map == null) {
                    map = new HashMap();
                }
                in.swiggy.android.tejas.oldapi.models.track.b bVar = (in.swiggy.android.tejas.oldapi.models.track.b) map.get(str);
                if (bVar == null) {
                    bVar = new in.swiggy.android.tejas.oldapi.models.track.b();
                }
                bVar.d(bVar.getShownCount() + 1);
                map.put(str, bVar);
                sharedPreferences.edit().putString("track_card_shown_ids", kotlin.jvm.internal.m.t().c(map)).apply();
                break;
            default:
                str2.getClass();
                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                SharedPreferences sharedPreferences2 = dVar.f41226d;
                HashMap map2 = (HashMap) cVarT2.b(sharedPreferences2.getString("track_card_shown_ids", null), new CardViewModel$saveTrackCardClickCount$1$savedCardIds$1().getType());
                if (map2 == null) {
                    map2 = new HashMap();
                }
                in.swiggy.android.tejas.oldapi.models.track.b bVar2 = (in.swiggy.android.tejas.oldapi.models.track.b) map2.get(str);
                if (bVar2 == null) {
                    bVar2 = new in.swiggy.android.tejas.oldapi.models.track.b();
                }
                bVar2.c(bVar2.getCtaClickCount() + 1);
                map2.put(str, bVar2);
                sharedPreferences2.edit().putString("track_card_shown_ids", kotlin.jvm.internal.m.t().c(map2)).apply();
                break;
        }
        return Unit.f87273a;
    }
}
