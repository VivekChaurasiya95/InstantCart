package com.swiggy.sand.badges.v1;

import androidx.compose.runtime.x;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.sf.foundation.gateway.v1.ABExperimentResult;
import in.swiggy.address.formV2.ui.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27153a;

    public /* synthetic */ a(int i2) {
        this.f27153a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f27153a) {
            case 0:
                ProtoAdapter.Companion companion = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                return companion.newMapAdapter(protoAdapter, protoAdapter);
            case 1:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, BadgesListObject.ADAPTER);
            case 2:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ABExperimentResult.ADAPTER);
            case 3:
                ProtoAdapter.Companion companion2 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
                return companion2.newMapAdapter(protoAdapter2, protoAdapter2);
            case 4:
                ProtoAdapter.Companion companion3 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
                return companion3.newMapAdapter(protoAdapter3, protoAdapter3);
            case 5:
                ProtoAdapter.Companion companion4 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
                return companion4.newMapAdapter(protoAdapter4, protoAdapter4);
            case 6:
                ProtoAdapter.Companion companion5 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter5 = ProtoAdapter.STRING;
                return companion5.newMapAdapter(protoAdapter5, protoAdapter5);
            case 7:
                ProtoAdapter.Companion companion6 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter6 = ProtoAdapter.STRING;
                return companion6.newMapAdapter(protoAdapter6, protoAdapter6);
            case 8:
                ProtoAdapter.Companion companion7 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter7 = ProtoAdapter.STRING;
                return companion7.newMapAdapter(protoAdapter7, protoAdapter7);
            case 9:
                ProtoAdapter.Companion companion8 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter8 = ProtoAdapter.STRING;
                return companion8.newMapAdapter(protoAdapter8, protoAdapter8);
            case 10:
                return Unit.f87273a;
            case 11:
                return Unit.f87273a;
            case 12:
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                x xVar = f0.f28251a;
                return null;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                return Unit.f87273a;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return Unit.f87273a;
            case 21:
                return androidx.compose.ui.unit.a.g();
            case 22:
                return Unit.f87273a;
            case 23:
                return Unit.f87273a;
            case 24:
                return Unit.f87273a;
            case 25:
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
