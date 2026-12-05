package in.swiggy.android.feature.listing.reminderbanner;

import android.graphics.Color;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.base.h;
import in.swiggy.android.commonapp.f;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes6.dex */
public class a extends h implements s {
    public final dagger.a A;
    public final d A0;
    public final Function0 B;
    public in.swiggy.android.discovery.itemremover.a C;
    public long D;
    public k E;
    public in.swiggy.android.tejas.feature.crosspollination.usecase.c F;
    public in.swiggy.android.instamart.repository.k G;
    public final ObservableField H;
    public final ObservableBoolean I;
    public final ObservableInt J;
    public final ObservableField K;
    public final ObservableBoolean L;
    public final ObservableInt M;
    public final ObservableInt N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableInt R;
    public final ObservableInt S;
    public final ObservableInt T;
    public final ObservableField U;
    public final ObservableField V;
    public final ObservableBoolean W;
    public final ObservableBoolean X;
    public final ObservableField Y;
    public final ObservableField Z;
    public final ObservableInt c0;
    public final ObservableInt p0;
    public final in.swiggy.android.tejas.feature.listing.timernudge.model.a v;
    public final BusinessLine w;
    public final in.swiggy.android.mvvm.services.k x;
    public final in.swiggy.android.commons.utils.contextservice.c y;
    public final AnalyticsData z;

    /* JADX WARN: Code duplicated, block: B:50:0x0161  */
    public a(in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar, BusinessLine businessLine, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, AnalyticsData analyticsData, dagger.a aVar2, Function0 function0) {
        int color;
        int color2;
        int color3;
        String strO;
        String engagementEntityType;
        String strC;
        String ctaTextColor;
        String ctaBgColor;
        aVar.getClass();
        businessLine.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.v = aVar;
        this.w = businessLine;
        this.x = kVar;
        this.y = cVar;
        this.z = analyticsData;
        this.A = aVar2;
        this.B = function0;
        this.D = System.currentTimeMillis();
        this.H = new ObservableField(aVar.j().getTitle());
        this.I = new ObservableBoolean(false);
        this.J = new ObservableInt();
        this.K = new ObservableField(aVar.j().getSubtitle());
        this.L = new ObservableBoolean(false);
        this.M = new ObservableInt();
        this.N = new ObservableInt();
        this.O = new ObservableField();
        this.P = new ObservableField(aVar.a().getText());
        this.Q = new ObservableField("CHOOSE NOW!");
        MetaInfo metaInfo = aVar.a().getMetaInfo();
        if (metaInfo == null || (ctaBgColor = metaInfo.getCtaBgColor()) == null) {
            color = 0;
        } else {
            try {
                color = Color.parseColor(ctaBgColor);
            } catch (Exception unused) {
                color = 0;
            }
        }
        this.R = new ObservableInt(color);
        MetaInfo metaInfo2 = this.v.a().getMetaInfo();
        if (metaInfo2 == null || (ctaTextColor = metaInfo2.getCtaTextColor()) == null) {
            color2 = 0;
        } else {
            try {
                color2 = Color.parseColor(ctaTextColor);
            } catch (Exception unused2) {
                color2 = 0;
            }
        }
        ObservableInt observableInt = new ObservableInt(color2);
        this.S = observableInt;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.c cVarI = this.v.i();
        if (cVarI == null || (strC = cVarI.c()) == null || strC.length() == 0) {
            color3 = observableInt.b;
        } else {
            String strC2 = cVarI.c();
            if (strC2 != null) {
                try {
                    color3 = Color.parseColor(strC2);
                } catch (Exception unused3) {
                    color3 = 0;
                }
            } else {
                color3 = 0;
            }
            if (color3 == 0) {
                color3 = observableInt.b;
            }
        }
        ObservableInt observableInt2 = new ObservableInt(color3);
        this.T = new ObservableInt(this.v.f() < 0 ? 0 : 8);
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.c cVarI2 = this.v.i();
        ObservableField observableField = new ObservableField(cVarI2 != null ? cVarI2.a() : null);
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.c cVarI3 = this.v.i();
        String str = "VALID FOR ";
        if (cVarI3 != null) {
            String strB = cVarI3.b();
            if (strB == null || strB.length() == 0) {
                if (StringsKt.T(this.v.d().getImageId())) {
                    str = "ENDS IN ";
                }
                strO = str;
            } else {
                strO = l.o(cVarI3.b(), " ");
            }
        } else {
            if (StringsKt.T(this.v.d().getImageId())) {
                str = "ENDS IN ";
            }
            strO = str;
        }
        ObservableField observableField2 = new ObservableField(strO);
        this.U = new ObservableField();
        this.V = new ObservableField();
        this.W = new ObservableBoolean(false);
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableField();
        this.Z = new ObservableField();
        this.c0 = new ObservableInt();
        this.p0 = new ObservableInt();
        ExpirationAlertViewModel$timerSectionViewModel$1 expirationAlertViewModel$timerSectionViewModel$1 = new ExpirationAlertViewModel$timerSectionViewModel$1(0, this, a.class, "getTimestamp", "getTimestamp()Ljava/lang/Long;", 0);
        long jF = this.v.f();
        ExpirationAlertViewModel$timerSectionViewModel$2 expirationAlertViewModel$timerSectionViewModel$2 = new ExpirationAlertViewModel$timerSectionViewModel$2(0, this, a.class, "onTimeExpired", "onTimeExpired()V", 0);
        ObservableInt observableInt3 = this.R;
        in.swiggy.android.mvvm.services.k kVar2 = this.x;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.y;
        BusinessLine businessLine2 = this.w;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = this.v.e();
        this.A0 = new d(expirationAlertViewModel$timerSectionViewModel$1, jF, expirationAlertViewModel$timerSectionViewModel$2, observableInt2, observableInt3, observableField2, observableField, kVar2, cVar2, businessLine2, (bVarE == null || (engagementEntityType = bVarE.getEngagementEntityType()) == null) ? "" : engagementEntityType);
    }

    public static ArrayList h4(BusinessLine businessLine, ArrayList arrayList, Map map, String str) {
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart) {
            return null;
        }
        HashMap mapR = a1.r(map);
        if (str != null) {
            mapR.put("screenName", str);
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        arrayList2.add(mapR);
        return arrayList2;
    }

    public static void l4(String str, String str2, ObservableField observableField, ObservableInt observableInt, ObservableBoolean observableBoolean) {
        observableField.getClass();
        observableInt.getClass();
        observableBoolean.getClass();
        int color = 0;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            observableBoolean.f(false);
            return;
        }
        observableField.f(str);
        try {
            color = Color.parseColor(str2);
        } catch (Exception unused) {
        }
        observableInt.f(color);
        observableBoolean.f(true);
    }

    @Override // in.swiggy.android.commonsui.ui.base.b
    public final void T3() {
        this.A0.init();
    }

    public final void i4() {
        this.A0.n.f(null);
        in.swiggy.android.discovery.itemremover.a aVar = this.C;
        if (aVar != null) {
            aVar.N2(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        int color;
        boolean z;
        int color2;
        this.A0.init();
        in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar = this.v;
        String strB = aVar.b();
        int color3 = 0;
        if (strB != null) {
            try {
                color = Color.parseColor(strB);
            } catch (Exception unused) {
                color = 0;
            }
        } else {
            color = 0;
        }
        this.N.f(color);
        TextInfo textInfoJ = aVar.j();
        l4(textInfoJ.getTitle(), textInfoJ.getTitleColor(), this.H, this.J, this.I);
        l4(textInfoJ.getSubtitle(), textInfoJ.getSubtitleColor(), this.K, this.M, this.L);
        this.O.f(aVar.a().getText());
        this.U.f(f4().d(m.expiration_timer_content_description, aVar.j().getTitle(), aVar.j().getSubtitle()));
        int iS = (int) f4().s(g.dimen_16dp);
        this.V.f(in.swiggy.android.commons.utils.contextservice.c.l(V3(), iS, iS, aVar.d().getImageId(), null, 56));
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar.e();
        boolean zEquals = "ENGAGEMENT_ENTITY_TYPE_CHURN_MANAGEMENT".equals(bVarE != null ? bVarE.getEngagementEntityType() : null);
        ObservableBoolean observableBoolean = this.W;
        observableBoolean.f(zEquals);
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE2 = aVar.e();
        if (in.swiggy.android.tejas.feature.listing.timernudge.transformer.b.EXPIRY_CASH_ENGAGEMENT_TYPE.equals(bVarE2 != null ? bVarE2.getEngagementEntityType() : null)) {
            z = true;
        } else {
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE3 = aVar.e();
            if (in.swiggy.android.tejas.feature.listing.timernudge.transformer.b.EXPIRY_CASH_ENGAGEMENT_DO_TYPE.equals(bVarE3 != null ? bVarE3.getEngagementEntityType() : null)) {
                z = true;
            } else {
                z = false;
            }
        }
        this.X.f(z);
        this.Y.f(in.swiggy.android.commons.utils.contextservice.c.l(V3(), (int) f4().s(f.expiration_alert_image_height), (int) f4().s(f.expiration_alert_image_width), aVar.c().getAssetId(), null, 56));
        this.P.f(aVar.a().getText());
        if (observableBoolean.b) {
            this.Q.f("EXCLUSIVE OFFER");
            in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
            this.Z.f(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), aVar.c().getAssetId()));
        }
        MetaInfo metaInfo = aVar.a().getMetaInfo();
        String ctaBgColor = metaInfo != null ? metaInfo.getCtaBgColor() : null;
        if (ctaBgColor != null) {
            try {
                color2 = Color.parseColor(ctaBgColor);
            } catch (Exception unused2) {
                color2 = 0;
            }
        } else {
            color2 = 0;
        }
        this.R.f(color2);
        MetaInfo metaInfo2 = aVar.a().getMetaInfo();
        String ctaTextColor = metaInfo2 != null ? metaInfo2.getCtaTextColor() : null;
        if (ctaTextColor != null) {
            try {
                color3 = Color.parseColor(ctaTextColor);
            } catch (Exception unused3) {
            }
        }
        this.S.f(color3);
        k4();
    }

    public final void j4(String str) {
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        AnalyticsData analyticsData = this.z;
        if (analyticsData != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData != null) {
                linkedHashMap.putAll(extraData);
            }
            if (this.w == BusinessLine.Instamart) {
                in.swiggy.android.instamart.repository.k kVar = this.G;
                if (kVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                String strF = kVar.f(StoreType.PRIMARY);
                if (strF == null) {
                    strF = "-";
                }
                linkedHashMap.put("storeId", strF);
                linkedHashMap.put("bl", "IM");
            }
            String screenName = analyticsData.getScreenName();
            String clickObjectName = analyticsData.getClickObjectName();
            in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar = this.v;
            String strH = aVar.h();
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar.e();
            Pair pair = new Pair("engagementId", kotlinx.serialization.json.m.c(bVarE != null ? bVarE.getEngagementId() : null));
            Pair pair2 = new Pair("Banner_type", kotlinx.serialization.json.m.c(aVar.f() < 0 ? "Reminder_widget_without_timer" : "Reminder_widget_with_timer"));
            Pair pair3 = new Pair("Event_type", kotlinx.serialization.json.m.c(str));
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE2 = aVar.e();
            aVarB4.d(aVarB4.s(screenName, clickObjectName, strH, iIntValue, new z(p0.g(pair, pair2, pair3, new Pair("engagementType", kotlinx.serialization.json.m.c(bVarE2 != null ? bVarE2.getEngagementEntityType() : null)))).toString(), linkedHashMap));
        }
    }

    public void k4() {
        boolean z = this.X.b;
        ObservableInt observableInt = this.p0;
        ObservableInt observableInt2 = this.c0;
        if (z) {
            int iS = (int) f4().s(g.dimen_86dp);
            observableInt2.f(iS);
            observableInt.f(iS);
        } else {
            int iS2 = (int) f4().s(g.dimen_79dp);
            observableInt2.f(iS2);
            observableInt.f(iS2);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar = this.v;
        AnalyticsData analyticsData = this.z;
        if (analyticsData != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData != null) {
                linkedHashMap.putAll(extraData);
            }
            if (this.w == BusinessLine.Instamart) {
                in.swiggy.android.instamart.repository.k kVar = this.G;
                if (kVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                String strF = kVar.f(StoreType.PRIMARY);
                if (strF == null) {
                    strF = "-";
                }
                linkedHashMap.put("storeId", strF);
                linkedHashMap.put("bl", "IM");
            }
            String screenName = analyticsData.getScreenName();
            String impressionObjectName = analyticsData.getImpressionObjectName();
            String strH = aVar.h();
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar.e();
            Pair pair = new Pair("engagementId", kotlinx.serialization.json.m.c(bVarE != null ? bVarE.getEngagementId() : null));
            Pair pair2 = new Pair("Banner_type", kotlinx.serialization.json.m.c(aVar.f() < 0 ? "Reminder_widget_without_timer" : "Reminder_widget_with_timer"));
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE2 = aVar.e();
            aVarB4.a(aVarB4.s(screenName, impressionObjectName, strH, iIntValue, new z(p0.g(pair, pair2, new Pair("engagementType", kotlinx.serialization.json.m.c(bVarE2 != null ? bVarE2.getEngagementEntityType() : null)))).toString(), linkedHashMap));
        }
        in.swiggy.android.cappingsdk.b bVar = (in.swiggy.android.cappingsdk.b) this.A.get();
        CappingMode cappingMode = CappingMode.VIEW;
        FrequencyCappingInfo frequencyCappingInfoG = aVar.g();
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(frequencyCappingInfoG.getEntityId(), frequencyCappingInfoG.getEntityType(), aVar.g().getFrequencyCapping(), false));
    }

    public void onClick() {
        ArrayList arrayListH4;
        String engagementEntityType;
        Map<String, String> mapC;
        j4("Click_CTA");
        in.swiggy.android.cappingsdk.b bVar = (in.swiggy.android.cappingsdk.b) this.A.get();
        CappingMode cappingMode = CappingMode.CLICK;
        in.swiggy.android.tejas.feature.listing.timernudge.model.a aVar = this.v;
        FrequencyCappingInfo frequencyCappingInfoG = aVar.g();
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(frequencyCappingInfoG.getEntityId(), frequencyCappingInfoG.getEntityType(), aVar.g().getFrequencyCapping(), false));
        if (this.X.b) {
            Function0 function0 = this.B;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            AnalyticsData analyticsData = this.z;
            if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                mapC = p0.c();
            }
            arrayListH4 = h4(this.w, arrayList, mapC, analyticsData != null ? analyticsData.getScreenName() : null);
        } else {
            arrayListH4 = null;
        }
        k kVar = this.E;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        String type = aVar.a().getType();
        String str = "";
        k.q(kVar, type == null ? "" : type, aVar.a().getLink(), null, arrayListH4, 4);
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = aVar.e();
        if (bVarE != null && (engagementEntityType = bVarE.getEngagementEntityType()) != null) {
            str = engagementEntityType;
        }
        if (str.equals(in.swiggy.android.tejas.feature.listing.timernudge.transformer.b.EXPIRY_CASH_ENGAGEMENT_TYPE)) {
            return;
        }
        i4();
    }
}
