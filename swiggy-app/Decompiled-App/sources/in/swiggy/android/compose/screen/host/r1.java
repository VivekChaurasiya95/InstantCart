package in.swiggy.android.compose.screen.host;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35489a;

    public /* synthetic */ r1(int i2) {
        this.f35489a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f35489a) {
            case 0:
                throw new IllegalStateException("Child navigation is only available inside ComposeHost");
            case 1:
                androidx.compose.runtime.z2 z2Var = h2.f34992a;
                return null;
            case 2:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 3:
                throw new IllegalStateException("ComposeHostParentContent must be rendered from ComposeHostNavRoot");
            case 4:
                x4 x4Var = InstamartDiscoveryLandingEntity.Companion;
                kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
                return new kotlinx.serialization.internal.r0(z1Var, z1Var);
            case 5:
                x4 x4Var2 = InstamartDiscoveryLandingEntity.Companion;
                kotlinx.serialization.internal.z1 z1Var2 = kotlinx.serialization.internal.z1.f88597a;
                return new kotlinx.serialization.internal.r0(z1Var2, z1Var2);
            case 6:
                x4 x4Var3 = InstamartDiscoveryLandingEntity.Companion;
                kotlinx.serialization.internal.z1 z1Var3 = kotlinx.serialization.internal.z1.f88597a;
                return new kotlinx.serialization.internal.e(new kotlinx.serialization.internal.r0(z1Var3, z1Var3), 0);
            case 7:
                b5 b5Var = InstamartPrintPreviewRoute.Companion;
                return new kotlinx.serialization.internal.e(k3.f35153a, 0);
            case 8:
                b5 b5Var2 = InstamartPrintPreviewRoute.Companion;
                return new kotlinx.serialization.internal.e(m3.f35227a, 0);
            case 9:
                d5 d5Var = InstamartPrintUploadRoute.Companion;
                return new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0);
            case 10:
                return Unit.f87273a;
            case 11:
                return Unit.f87273a;
            case 12:
                return r7.f35516a;
            case 13:
                androidx.compose.runtime.x xVar = s7.f35564a;
                return Boolean.FALSE;
            case 14:
                return Unit.f87273a;
            case 15:
                return Long.valueOf(System.currentTimeMillis() / 1000);
            case 16:
                return Unit.f87273a;
            case 17:
                int i2 = pb.D3;
                return s0.f35544e;
            case 18:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                lf lfVar = MenuRoute.Companion;
                return new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0);
            case 21:
                lf lfVar2 = MenuRoute.Companion;
                return new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0);
            case 22:
                lf lfVar3 = MenuRoute.Companion;
                kotlinx.serialization.internal.z1 z1Var4 = kotlinx.serialization.internal.z1.f88597a;
                return new kotlinx.serialization.internal.r0(z1Var4, z1Var4);
            case 23:
                xg xgVar = RatingRoute.Companion;
                return new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0);
            case 24:
                return Unit.f87273a;
            case 25:
                ih ihVar = SearchResultDeeplinkData.Companion;
                kotlinx.serialization.internal.z1 z1Var5 = kotlinx.serialization.internal.z1.f88597a;
                return new kotlinx.serialization.internal.r0(z1Var5, z1Var5);
            case 26:
                throw new IllegalStateException("Search child content requires the parent SearchBar state");
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                throw new IllegalStateException("Search child entry requires its parent host");
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
