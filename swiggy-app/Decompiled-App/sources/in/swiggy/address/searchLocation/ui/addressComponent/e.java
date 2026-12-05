package in.swiggy.address.searchLocation.ui.addressComponent;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.v5.analytics.AddressFlowType;
import in.swiggy.address.v5.analytics.GpsState;
import in.swiggy.address.v5.analytics.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28671a;

    public /* synthetic */ e(int i2) {
        this.f28671a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f28671a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                return Unit.f87273a;
            case 3:
                return AddressFlowType._init_$_anonymous_();
            case 4:
                return GpsState.Companion.serializer();
            case 5:
                return AddressFlowType.Companion.serializer();
            case 6:
                return GpsState._init_$_anonymous_();
            case 7:
                return new kotlinx.serialization.internal.e(l.f28962a, 0);
            case 8:
                return Unit.f87273a;
            case 9:
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                return Unit.f87273a;
            case 12:
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                return Unit.f87273a;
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
                return Unit.f87273a;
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
