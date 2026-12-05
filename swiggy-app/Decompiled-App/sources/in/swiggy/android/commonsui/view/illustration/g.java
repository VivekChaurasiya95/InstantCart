package in.swiggy.android.commonsui.view.illustration;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.view.storyView.model.BrandPageMediaType;
import in.swiggy.android.commonsui.view.video.ExoPlayerHandler;
import in.swiggy.android.compass.reverseGeocode.u;
import in.swiggy.android.compass.reverseGeocode.x;
import in.swiggy.android.compose.instamart.giftcard.customization.data.f0;
import in.swiggy.android.compose.instamart.giftcard.customization.data.i0;
import in.swiggy.android.compose.instamart.giftcard.customization.data.l0;
import in.swiggy.android.compose.instamart.giftcard.customization.data.o0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32846a;

    public /* synthetic */ g(int i2) {
        this.f32846a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f32846a) {
            case 0:
                return new kotlinx.serialization.internal.e(k.f32850a, 0);
            case 1:
                return new kotlinx.serialization.internal.e(d.f32843a, 0);
            case 2:
                return new kotlinx.serialization.internal.e(a.f32839a, 0);
            case 3:
                return BrandPageMediaType._init_$_anonymous_();
            case 4:
                return BrandPageMediaType.Companion.serializer();
            case 5:
                return new kotlinx.serialization.internal.e(in.swiggy.android.commonsui.view.storyView.model.b.f32958a, 0);
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                return ExoPlayerHandler.sealedEventHandler_delegate$lambda$0();
            case 10:
                return ExoPlayerHandler.isVideoCompleted_delegate$lambda$0();
            case 11:
                return ExoPlayerHandler.onExoPlayerCustomVideoViewState_delegate$lambda$0();
            case 12:
                return new kotlinx.serialization.internal.e(u.f33104a, 0);
            case 13:
                return new kotlinx.serialization.internal.e(in.swiggy.android.compass.reverseGeocode.n.f33093a, 0);
            case 14:
                return new kotlinx.serialization.internal.e(x.f33111a, 0);
            case 15:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 16:
                return new kotlinx.serialization.internal.e(in.swiggy.android.compass.reverseGeocode.e.f33085a, 0);
            case 17:
                return new kotlinx.serialization.internal.e(f0.f33202a, 0);
            case 18:
                return new kotlinx.serialization.internal.e(i0.f33211a, 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new kotlinx.serialization.internal.e(o0.f33226a, 0);
            case 20:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 21:
                return new kotlinx.serialization.internal.e(l0.f33219a, 0);
            case 22:
                return Unit.f87273a;
            case 23:
                return Unit.f87273a;
            case 24:
                return new in.swiggy.android.logging.error.a("store-menu-print-customize-instamart", "mReferrer", null);
            case 25:
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Integer.valueOf(com.bumptech.glide.d.Q());
            case 28:
                throw new IllegalStateException("NavigationHandler is unavailable outside a decorated navigation entry");
            default:
                return Unit.f87273a;
        }
    }
}
