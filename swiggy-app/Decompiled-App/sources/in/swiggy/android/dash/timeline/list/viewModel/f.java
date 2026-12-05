package in.swiggy.android.dash.timeline.list.viewModel;

import android.view.animation.DecelerateInterpolator;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dash.view.GenericTooltipLayout;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41133a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        switch (this.f41133a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                return Unit.f87273a;
            case 3:
                return Unit.f87273a;
            case 4:
                return Unit.f87273a;
            case 5:
                return Unit.f87273a;
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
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
                int i2 = GenericTooltipLayout.f41359j;
                return Unit.f87273a;
            case 22:
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                return keyStore;
            case 23:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 24:
                int i3 = DineoutScenesFragment.C1;
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 25:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 26:
                return new DecelerateInterpolator();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new DecelerateInterpolator();
            case 28:
                return new DecelerateInterpolator();
            default:
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(int i2) {
        this.f41133a = i2;
    }
}
