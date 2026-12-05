package in.swiggy.android.widget_item_dinersone_restaurant.generated.callback;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.menucommons.datamodel.s0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.track.databinding.l0;
import in.swiggy.android.widget.multisizemxn.d;
import in.swiggy.android.widget.primaryfilters.internal.e;
import in.swiggy.android.widget_item_dinersone_restaurant.j;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widgetitem.dishfirst.o;
import in.swiggy.android.widgetitem.dishfirst.p;
import in.swiggy.android.widgetitem.menufooter.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79305a;
    public Object b;

    public a(l0 l0Var) {
        this.f79305a = 0;
        this.b = l0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.menu.impl.a aVar;
        CTA cta;
        String link;
        ArrayList arrayList;
        switch (this.f79305a) {
            case 0:
                l0 l0Var = (l0) this.b;
                switch (l0Var.w) {
                    case 10:
                        j jVar = (j) l0Var.z;
                        if (jVar != null) {
                            jVar.onClick();
                        }
                        break;
                    default:
                        n nVar = (n) l0Var.z;
                        if (nVar != null) {
                            nVar.onClick();
                        }
                        break;
                }
                break;
            case 1:
                ((o) this.b).onClick();
                break;
            case 2:
                ((p) this.b).onClick();
                break;
            case 3:
                c cVar = (c) this.b;
                ObservableField observableField = cVar.n;
                CharSequence charSequence = (CharSequence) observableField.b;
                if (charSequence != null && charSequence.length() != 0 && (aVar = cVar.f79525e) != null) {
                    CardType cardType = CardType.FULL_SCREEN;
                    BannerType bannerType = BannerType.WEBVIEW;
                    String str = (String) observableField.b;
                    if (str == null) {
                        str = "";
                    }
                    h1 h1Var = cVar.f79524d;
                    String str2 = h1Var.b;
                    Long l2 = h1Var.f56065c;
                    Restaurant restaurantA = h1Var.a();
                    String str3 = restaurantA != null ? restaurantA.mId : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("?context=MenuFeedback&request_id=");
                    sb.append(str2);
                    sb.append("&load_timestamp=");
                    sb.append(l2);
                    String strV = l.v(sb, "&restaurant_id=", str3);
                    PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = PopUpWidgetCrossButtonPosition.NONE;
                    float fS = cVar.b.s(g.dimen_16dp);
                    cardType.getClass();
                    bannerType.getClass();
                    popUpWidgetCrossButtonPosition.getClass();
                    aVar.f56022a.setValue(new in.swiggy.android.commons.utils.l(new s0(cardType, bannerType, strV, popUpWidgetCrossButtonPosition, fS)));
                }
                break;
            case 4:
                d dVar = (d) this.b;
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar2 = dVar.f75881a;
                AssetData foregroundAsset = dVar2.a().f().getForegroundAsset();
                if (foregroundAsset != null && (cta = foregroundAsset.getCta()) != null && (link = cta.getLink()) != null && link.length() != 0) {
                    AssetData foregroundAsset2 = dVar2.a().f().getForegroundAsset();
                    AnalyticsData analyticsData = foregroundAsset2 != null ? foregroundAsset2.getAnalyticsData() : null;
                    if (analyticsData != null) {
                        Map<String, String> extraData = analyticsData.getExtraData();
                        LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                        HashMap map = dVar.w;
                        if (map != null) {
                            linkedHashMap.putAll(map);
                        }
                        linkedHashMap.put("bl", "IM");
                        in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f75883d;
                        String screenName = analyticsData.getScreenName();
                        String clickObjectName = analyticsData.getClickObjectName();
                        String str4 = clickObjectName == null ? "-" : clickObjectName;
                        String value = analyticsData.getValue();
                        String str5 = value == null ? "-" : value;
                        Integer position = analyticsData.getPosition();
                        int iIntValue = position != null ? position.intValue() : 9999;
                        String context = analyticsData.getContext();
                        dVar.f75883d.d(aVar2.s(screenName, str4, str5, iIntValue, context == null ? "-" : context, linkedHashMap));
                    }
                    BusinessLine businessLine = BusinessLine.Instamart;
                    Function0 function0 = dVar.A;
                    ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
                    Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
                    String screenName2 = analyticsData != null ? analyticsData.getScreenName() : null;
                    businessLine.getClass();
                    if (extraData2 != null) {
                        HashMap mapR = a1.r(extraData2);
                        if (screenName2 != null) {
                            mapR.put("screenName", screenName2);
                        }
                        arrayList = new ArrayList();
                        if (arrayList2 != null) {
                            arrayList.addAll(arrayList2);
                        }
                        n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
                        mapR.remove("storeId");
                        arrayList.add(mapR);
                    } else {
                        arrayList = null;
                    }
                    dVar.I0(cta.getType(), cta.getLink(), arrayList, null);
                }
                break;
            case 5:
                ((e) this.b).onClick();
                break;
            case 6:
                ((in.swiggy.android.widget.primaryfilters.internal.c) this.b).onClick();
                break;
            default:
                ((in.swiggy.android.widget.primaryfilters.internal.n) this.b).onClick();
                break;
        }
        return null;
    }

    public /* synthetic */ a(int i2) {
        this.f79305a = i2;
    }
}
