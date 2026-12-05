package com.amazon.android.apay.commonlibrary.instrumentationlib.publisher;

import android.content.Context;
import androidx.work.NetworkType;
import androidx.work.e;
import androidx.work.g;
import androidx.work.impl.q;
import androidx.work.t;
import com.amazon.android.apay.commonlibrary.instrumentationlib.worker.EventsPublisherWorker;
import com.amazon.android.apay.commonlibrary.interfaces.model.ClientSdkData;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f14662a;
    public final ClientSdkData b;

    public a(ClientSdkData clientSdkData) {
        this.b = clientSdkData;
        Context b = clientSdkData.getB();
        b.getClass();
        q qVarE = q.e(b);
        qVarE.getClass();
        this.f14662a = qVarE;
    }

    public final t a(String str) {
        t tVar = new t(EventsPublisherWorker.class);
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        tVar.f12388c.f12662j = new e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t(LoggingConstants.THREE_DS_EVENT, str);
        ClientSdkData clientSdkData = this.b;
        linkedHashMapT.put("clientId", clientSdkData.getF14686a());
        linkedHashMapT.put("clientSdkName", clientSdkData.getF14687c());
        linkedHashMapT.put("clientSdkVersion", clientSdkData.getF14688d());
        linkedHashMapT.put("clientAdditionalMetadata", clientSdkData.getF14689e());
        g gVar = new g(linkedHashMapT);
        com.bumptech.glide.e.V(gVar);
        tVar.f12388c.f12657e = gVar;
        return tVar;
    }
}
