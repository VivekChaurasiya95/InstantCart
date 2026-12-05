package in.swiggy.android.widget_item_dinersone_restaurant;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79300a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f79300a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String strValueOf;
        int i2 = this.f79300a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                return fVar.V0();
            case 1:
                return in.swiggy.android.commonsui.utils.dls.j.b(fVar.P0(), false, null, null, false, false, 511);
            case 2:
                in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b bVar = (in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b) CollectionsKt.firstOrNull(fVar.d1().f82785i);
                String str2 = bVar != null ? bVar.b : null;
                return str2 == null ? "" : str2;
            case 3:
                String str3 = (String) fVar.f2.getF87262a();
                return Boolean.valueOf(!(str3 == null || str3.length() == 0));
            case 4:
                String str4 = fVar.d1().w;
                return Boolean.valueOf(!(str4 == null || str4.length() == 0));
            case 5:
                in.swiggy.android.dls.imageloading.e eVar = (in.swiggy.android.dls.imageloading.e) CollectionsKt.firstOrNull(fVar.d1().f82788l);
                return (eVar == null || (str = eVar.f45173a) == null) ? "" : str;
            default:
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = fVar.b2;
                DinersoneRestaurantEntity dinersoneRestaurantEntity = fVar.N;
                if (jCurrentTimeMillis - j2 >= 250) {
                    fVar.b2 = jCurrentTimeMillis;
                    fVar.c2.f(true);
                    fVar.Q0().a();
                    fVar.Q0().b();
                    boolean z = fVar.E.b;
                    Object obj = z ? "Remove from favorites" : "Add to favorites";
                    String str5 = z ? "Remove from favorites" : "Add to favorites";
                    fVar.d2.f(obj);
                    fVar.e2.f(str5);
                    in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVarD1 = fVar.d1();
                    in.swiggy.android.dochatbot.events.f fVar2 = fVar.Y1;
                    if (fVar2 == null) {
                        Intrinsics.l("analyticsHandler");
                        throw null;
                    }
                    String str6 = aVarD1.w;
                    String str7 = aVarD1.f82778a;
                    String str8 = fVar.m2;
                    String str9 = fVar.n2;
                    String str10 = aVarD1.b;
                    String id = dinersoneRestaurantEntity.getData().getId();
                    if (id == null) {
                        id = "";
                    }
                    in.swiggy.swiggy.mxn_kit.dineout.a aVar = fVar.X1;
                    String str11 = aVar != null ? aVar.f85385a : null;
                    if (str11 == null) {
                        str11 = "";
                    }
                    String str12 = aVar != null ? aVar.b : null;
                    if (str12 == null) {
                        str12 = "";
                    }
                    String str13 = aVar != null ? aVar.f85386c : null;
                    if (str13 == null) {
                        str13 = "";
                    }
                    String str14 = aVar != null ? aVar.f85387d : null;
                    if (str14 == null) {
                        str14 = "";
                    }
                    long j3 = aVar != null ? aVar.f85388e : 0L;
                    if (aVar == null || (strValueOf = String.valueOf(aVar.f85389f)) == null) {
                        strValueOf = "0";
                    }
                    in.swiggy.swiggy.mxn_kit.dineout.a aVar2 = fVar.X1;
                    String str15 = aVar2 != null ? aVar2.f85390g : null;
                    String str16 = str15 == null ? "" : str15;
                    String str17 = fVar.o;
                    int i3 = fVar.V1;
                    String id2 = dinersoneRestaurantEntity.getData().getId();
                    String str18 = id2 == null ? "" : id2;
                    String str19 = strValueOf;
                    String str20 = str13;
                    String str21 = str12;
                    String str22 = str11;
                    switch (fVar2.f45521a) {
                        case 0:
                            str17.getClass();
                            fVar2.b.d(fVar2.b.v(i3 + 1, str17, "wishlist-click-rx", str18, p0.g(new Pair("entry_source", str16), new Pair("tag", str6), new Pair("rest_name", str7), new Pair(FirebaseAnalytics.Param.LOCATION, str8), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str9), new Pair("rating", str10), new Pair("entity", id), new Pair("message", str14), new Pair("conversation_id", str22), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str21), new Pair("parent_message_id", str20), new Pair("message_timestamp", String.valueOf(j3)), new Pair("sender", "BOT"), new Pair("response_time", str19.toString()))));
                            break;
                        default:
                            str17.getClass();
                            fVar2.b.d(fVar2.b.v(i3 + 1, str17, "wishlist-click-rx", str18, p0.g(new Pair("entry_source", str16), new Pair("tag", str6), new Pair("rest_name", str7), new Pair(FirebaseAnalytics.Param.LOCATION, str8), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str9), new Pair("rating", str10), new Pair("entity", id), new Pair("message", str14), new Pair("conversation_id", str22), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str21), new Pair("parent_message_id", str20), new Pair("message_timestamp", String.valueOf(j3)), new Pair("sender", "BOT"), new Pair("response_time", str19.toString()))));
                            break;
                    }
                }
                return Unit.f87273a;
        }
    }
}
