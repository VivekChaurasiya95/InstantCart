package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.im.v1.Content;
import com.swiggy.locationplatform.centraladdressservice.v1.ScreenTimeStamps;
import com.swiggy.locationplatform.centraladdressservice.v1.TimestampList;
import com.swiggy.presentation.dinersone.v1.GenerateBillStateRenderConfig;
import com.swiggy.presentation.dinersone.v1.SlotInfo;
import com.swiggy.presentation.dinersone.v2.UserSessionConfigState;
import com.swiggy.presentation.food.v2.EdgeCacheApiHeaders;
import com.swiggy.presentation.food.v2.EnrichedItem;
import com.swiggy.presentation.food.v2.ItemNudge;
import com.swiggy.presentation.food.v2.OfferCommsStyle;
import com.swiggy.presentation.food.v2.RawCrossSellItems;
import com.swiggy.presentation.food.v2.RecordInfo;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cp implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26822a;

    public /* synthetic */ cp(int i2) {
        this.f26822a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26822a) {
            case 0:
                ProtoAdapter.Companion companion = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                return companion.newMapAdapter(protoAdapter, protoAdapter);
            case 1:
                ProtoAdapter.Companion companion2 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
                return companion2.newMapAdapter(protoAdapter2, protoAdapter2);
            case 2:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, Content.ADAPTER);
            case 3:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, TimestampList.ADAPTER);
            case 4:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ScreenTimeStamps.ADAPTER);
            case 5:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, TimestampList.ADAPTER);
            case 6:
                ProtoAdapter.Companion companion3 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
                return companion3.newMapAdapter(protoAdapter3, protoAdapter3);
            case 7:
                ProtoAdapter.Companion companion4 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
                return companion4.newMapAdapter(protoAdapter4, protoAdapter4);
            case 8:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BOOL);
            case 9:
                ProtoAdapter.Companion companion5 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter5 = ProtoAdapter.STRING;
                return companion5.newMapAdapter(protoAdapter5, protoAdapter5);
            case 10:
                ProtoAdapter.Companion companion6 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter6 = ProtoAdapter.STRING;
                return companion6.newMapAdapter(protoAdapter6, protoAdapter6);
            case 11:
                ProtoAdapter.Companion companion7 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter7 = ProtoAdapter.STRING;
                return companion7.newMapAdapter(protoAdapter7, protoAdapter7);
            case 12:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, TextContainer.ADAPTER);
            case 13:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, GenerateBillStateRenderConfig.ADAPTER);
            case 14:
                ProtoAdapter.Companion companion8 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter8 = ProtoAdapter.STRING;
                return companion8.newMapAdapter(protoAdapter8, protoAdapter8);
            case 15:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, TextContainer.ADAPTER);
            case 16:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, SlotInfo.ADAPTER);
            case 17:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, UserSessionConfigState.ADAPTER);
            case 18:
                ProtoAdapter.Companion companion9 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter9 = ProtoAdapter.STRING;
                return companion9.newMapAdapter(protoAdapter9, protoAdapter9);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, RawCrossSellItems.ADAPTER);
            case 20:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, EnrichedItem.ADAPTER);
            case 21:
                ProtoAdapter.Companion companion10 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter10 = ProtoAdapter.STRING;
                return companion10.newMapAdapter(protoAdapter10, protoAdapter10);
            case 22:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, EdgeCacheApiHeaders.ADAPTER);
            case 23:
                ProtoAdapter.Companion companion11 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter11 = ProtoAdapter.STRING;
                return companion11.newMapAdapter(protoAdapter11, protoAdapter11);
            case 24:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, RecordInfo.ADAPTER);
            case 25:
                ProtoAdapter.Companion companion12 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter12 = ProtoAdapter.STRING;
                return companion12.newMapAdapter(protoAdapter12, protoAdapter12);
            case 26:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ItemNudge.ADAPTER);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, OfferCommsStyle.ADAPTER);
            case 28:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, TextContainer.ADAPTER);
            default:
                ProtoAdapter.Companion companion13 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter13 = ProtoAdapter.STRING;
                return companion13.newMapAdapter(protoAdapter13, protoAdapter13);
        }
    }
}
