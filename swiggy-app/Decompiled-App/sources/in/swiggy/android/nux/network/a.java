package in.swiggy.android.nux.network;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.BlackZone;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.Communication;
import com.swiggy.gandalf.widgets.v2.GiftRevealWidget;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import com.swiggy.gandalf.widgets.v2.Response;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.SwiggyNotPresent;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GiftRevealCardEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.l;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60863a = 0;
    public final c b;

    public a(l lVar) {
        this.b = lVar;
    }

    public List a(Card card) {
        card.getClass();
        AnyMessage card2 = card.getCard();
        if ((card2 != null ? (GiftRevealWidget) card2.unpackOrNull(GiftRevealWidget.ADAPTER) : null) != null) {
            l lVar = (l) this.b;
            AnyMessage card3 = card.getCard();
            card3.getClass();
            GiftRevealCardEntity giftRevealCardEntity = (GiftRevealCardEntity) lVar.transform(card3.unpack(GiftRevealWidget.ADAPTER));
            if (giftRevealCardEntity != null) {
                return z.c(giftRevealCardEntity);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00f0  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PageOffset pageOffset;
        boolean z;
        boolean first_offset_request;
        Communication communication;
        BlackZone black_zone;
        Communication communication2;
        SwiggyNotPresent swiggy_not_present;
        List<CardInfo> cards;
        switch (this.f60863a) {
            case 0:
                Response response = (Response) obj;
                response.getClass();
                ArrayList arrayList = new ArrayList();
                SuccessResponse success = response.getSuccess();
                if (success != null && (cards = success.getCards()) != null) {
                    for (CardInfo cardInfo : cards) {
                        if (cardInfo.getCard() != null) {
                            a aVar = (a) this.b;
                            Card card = cardInfo.getCard();
                            card.getClass();
                            List<ListingCardEntity> listA = aVar.a(card);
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
                    first_offset_request = false;
                } else {
                    SuccessResponse success5 = response.getSuccess();
                    String message = (success5 == null || (communication = success5.getCommunication()) == null || (black_zone = communication.getBlack_zone()) == null) ? null : black_zone.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    if (message.length() > 0) {
                        z = true;
                        first_offset_request = false;
                    } else {
                        first_offset_request = false;
                        z = false;
                    }
                }
                EmptyList emptyList = EmptyList.f87280a;
                SuccessResponse success6 = response.getSuccess();
                Integer numValueOf = success6 != null ? Integer.valueOf(success6.getCache_expiry_time()) : null;
                String request_id = response.getRequest_id();
                Instant api_time = response.getApi_time();
                Long lValueOf = Long.valueOf(api_time != null ? api_time.getEpochSecond() : 0L);
                SuccessResponse success7 = response.getSuccess();
                if (success7 != null) {
                    first_offset_request = success7.getFirst_offset_request();
                }
                return new in.swiggy.android.tejas.feature.listing.l(arrayList, mVar, emptyList, numValueOf, request_id, lValueOf, first_offset_request, z, null, 3840);
            default:
                return a((Card) obj);
        }
    }

    public a(a aVar, in.swiggy.android.tejas.feature.listing.metadata.transformers.a aVar2, in.swiggy.android.tejas.feature.listing.pagination.transformer.a aVar3) {
        this.b = aVar;
    }
}
