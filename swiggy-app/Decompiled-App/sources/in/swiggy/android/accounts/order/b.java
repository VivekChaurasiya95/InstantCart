package in.swiggy.android.accounts.order;

import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.FYIBanner;
import com.swiggy.gandalf.widgets.v2.FYIBannerGroup;
import com.swiggy.gandalf.widgets.v2.MapMarker;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import com.swiggy.presentation.dinersone.v1.EntityTile;
import com.swiggy.sf.foundation.gateway.v1.Dash;
import com.swiggy.sf.foundation.gateway.v1.DashLaunchInfo;
import com.swiggy.sf.foundation.gateway.v1.FeedbackOrder;
import com.swiggy.sf.foundation.gateway.v1.FeedbackOrderResponse;
import com.swiggy.sf.foundation.gateway.v1.Food;
import com.swiggy.sf.foundation.gateway.v1.FoodLaunchInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.feature.launch.model.network.e;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.tejas.oldapi.network.responses.q;
import in.swiggy.android.tejas.oldapi.network.responses.s;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29629a;
    public final in.swiggy.android.tejas.commons.transformers.c b;

    public b(c cVar, in.swiggy.android.tejas.feature.listing.metadata.transformers.a aVar, in.swiggy.android.tejas.feature.listing.pagination.transformer.a aVar2) {
        this.f29629a = 0;
        this.b = cVar;
    }

    public List a(List list) {
        in.swiggy.android.track.v4.data.mapwidget.model.a aVarTransform;
        ArrayList arrayListS = androidx.activity.a.s(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MapMarker mapMarker = (MapMarker) it.next();
            if (!Intrinsics.e(mapMarker, new MapMarker(null, null, null, null, null, 31, null)) && (aVarTransform = ((in.swiggy.android.track.v4.data.mapwidget.transformer.a) this.b).transform(mapMarker)) != null) {
                arrayListS.add(aVarTransform);
            }
        }
        return arrayListS;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0234  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PageOffset pageOffset;
        boolean z;
        Communication communication;
        BlackZone black_zone;
        Communication communication2;
        SwiggyNotPresent swiggy_not_present;
        List<CardInfo> cards;
        int i2 = this.f29629a;
        String message = null;
        s sVar = null;
        message = null;
        message = null;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.b;
        switch (i2) {
            case 0:
                Response response = (Response) obj;
                response.getClass();
                ArrayList arrayList = new ArrayList();
                SuccessResponse success = response.getSuccess();
                if (success != null && (cards = success.getCards()) != null) {
                    for (CardInfo cardInfo : cards) {
                        if (cardInfo.getCard() != null) {
                            Card card = cardInfo.getCard();
                            card.getClass();
                            List<ListingCardEntity> listA = ((c) cVar).a(card);
                            if (listA != null) {
                                RequestContextMetadata requestContextMetadataA = in.swiggy.android.tejas.feature.listing.metadata.transformers.a.a(response);
                                for (ListingCardEntity listingCardEntity : listA) {
                                    if (requestContextMetadataA != null) {
                                        listingCardEntity.setContextMetadata(requestContextMetadataA);
                                    }
                                    arrayList.add(listingCardEntity);
                                }
                            }
                        }
                    }
                }
                SuccessResponse success2 = response.getSuccess();
                if (success2 == null || (pageOffset = success2.getPage_offset()) == null) {
                    pageOffset = new PageOffset(null, null, null, null, 15, null);
                }
                in.swiggy.android.tejas.feature.listing.pagination.model.a aVarA = in.swiggy.android.tejas.feature.listing.pagination.transformer.a.a(pageOffset);
                boolean z2 = aVarA != null;
                String nextOffset = aVarA != null ? aVarA.getNextOffset() : null;
                SuccessResponse success3 = response.getSuccess();
                m mVar = new m(z2, nextOffset, success3 != null ? success3.getNext_fetch() : 0, aVarA, (String) null, 48);
                SuccessResponse success4 = response.getSuccess();
                if ((success4 == null || (communication2 = success4.getCommunication()) == null || (swiggy_not_present = communication2.getSwiggy_not_present()) == null) ? false : swiggy_not_present.getSwiggy_not_present()) {
                    z = true;
                } else {
                    SuccessResponse success5 = response.getSuccess();
                    if (success5 != null && (communication = success5.getCommunication()) != null && (black_zone = communication.getBlack_zone()) != null) {
                        message = black_zone.getMessage();
                    }
                    if (message == null) {
                        message = "";
                    }
                    if ((message.length() > 0) == true) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                EmptyList emptyList = EmptyList.f87280a;
                SuccessResponse success6 = response.getSuccess();
                Integer numValueOf = Integer.valueOf(success6 != null ? success6.getCache_expiry_time() : 0);
                String request_id = response.getRequest_id();
                Instant api_time = response.getApi_time();
                Long lValueOf = Long.valueOf(api_time != null ? api_time.getEpochSecond() : 0L);
                SuccessResponse success7 = response.getSuccess();
                return new l(arrayList, mVar, emptyList, numValueOf, request_id, lValueOf, success7 != null ? success7.getFirst_offset_request() : false, z, null, 3840);
            case 1:
                Dash dash = (Dash) obj;
                dash.getClass();
                if (dash.equals(new Dash(null, null, null, null, null, 31, null))) {
                    return null;
                }
                in.swiggy.android.launchApi.aggregated.transformers.abuse.a aVar = (in.swiggy.android.launchApi.aggregated.transformers.abuse.a) cVar;
                DashLaunchInfo info = dash.getInfo();
                if (info == null) {
                    info = new DashLaunchInfo(null, null, null, null, 15, null);
                }
                return new in.swiggy.android.tejas.commons.api.models.a(null, null, null, null, dash.getTid(), dash.getSid(), (e) aVar.transform(info));
            case 2:
                FeedbackOrderResponse feedbackOrderResponse = (FeedbackOrderResponse) obj;
                feedbackOrderResponse.getClass();
                if (!feedbackOrderResponse.equals(new FeedbackOrderResponse(null, 0, null, 7, null))) {
                    sVar = new s();
                    sVar.mPriority = feedbackOrderResponse.getPriority();
                    List<FeedbackOrder> orders = feedbackOrderResponse.getOrders();
                    ArrayList arrayList2 = new ArrayList(b0.q(orders, 10));
                    Iterator<T> it = orders.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder) ((in.swiggy.android.launchApi.aggregated.transformers.abuse.a) cVar).transform((FeedbackOrder) it.next()));
                    }
                    sVar.mFeedbackOrderData = arrayList2;
                }
                return sVar;
            case 3:
                Food food = (Food) obj;
                food.getClass();
                if (food.equals(new Food(null, null, null, null, null, 31, null))) {
                    return null;
                }
                c cVar2 = (c) cVar;
                FoodLaunchInfo info2 = food.getInfo();
                if (info2 == null) {
                    info2 = new FoodLaunchInfo(null, null, null, null, null, null, null, 127, null);
                }
                return new in.swiggy.android.tejas.commons.api.models.a(null, null, null, null, food.getTid(), food.getSid(), (q) cVar2.transform(info2));
            case 4:
                FYIBannerGroup fYIBannerGroup = (FYIBannerGroup) obj;
                fYIBannerGroup.getClass();
                List<FYIBanner> banners = fYIBannerGroup.getBanners();
                ArrayList arrayList3 = new ArrayList(b0.q(banners, 10));
                Iterator<T> it2 = banners.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((in.swiggy.android.tejas.feature.listing.fyibanner.transformer.a) cVar).transform((FYIBanner) it2.next()));
                }
                return new in.swiggy.android.track.v4.data.fyiscrollablebanner.model.b(new in.swiggy.android.track.v4.data.fyiscrollablebanner.model.a(arrayList3));
            case 5:
                return a((List) obj);
            default:
                EntityTile entityTile = (EntityTile) obj;
                entityTile.getClass();
                EntityTileV1 entityTileV1 = (EntityTileV1) ((in.swiggy.android.transformersPlugin.feature.events.grid.transformers.b) cVar).transform(entityTile);
                if (entityTileV1 != null) {
                    return new EntityTileListingCardEntity(entityTileV1);
                }
                return null;
        }
    }

    public /* synthetic */ b(in.swiggy.android.tejas.commons.transformers.c cVar, int i2) {
        this.f29629a = i2;
        this.b = cVar;
    }
}
