package androidx.activity.compose;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.gestures.w;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.lazy.grid.y;
import androidx.compose.foundation.n0;
import androidx.compose.foundation.u1;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z2;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.google.mlkit.genai.common.GenAiException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f125a;

    public /* synthetic */ b(int i2) {
        this.f125a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f125a) {
            case 0:
                return UUID.randomUUID().toString();
            case 1:
                return Unit.f87273a;
            case 2:
                x xVar = p.f154a;
                return null;
            case 3:
                x xVar2 = q.f155a;
                return null;
            case 4:
                x xVar3 = e1.f3031a;
                return n0.f4300a;
            case 5:
                return new u1();
            case 6:
                return new l2(0);
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                float f2 = w.f3473a;
                return Boolean.TRUE;
            case 10:
                return new y(0, 0);
            case 11:
                return new androidx.compose.foundation.lazy.staggeredgrid.w(new int[]{0}, new int[]{0});
            case 12:
                return new androidx.compose.ui.unit.k(0L);
            case 13:
                return new androidx.compose.ui.unit.k(0L);
            case 14:
                long j2 = androidx.compose.material3.tokens.a.z;
                return new androidx.compose.material3.a(j2, androidx.compose.material3.tokens.a.f6194j, androidx.compose.material3.tokens.a.A, androidx.compose.material3.tokens.a.f6195k, androidx.compose.material3.tokens.a.f6189e, androidx.compose.material3.tokens.a.E, androidx.compose.material3.tokens.a.n, androidx.compose.material3.tokens.a.F, androidx.compose.material3.tokens.a.o, androidx.compose.material3.tokens.a.R, androidx.compose.material3.tokens.a.t, androidx.compose.material3.tokens.a.S, androidx.compose.material3.tokens.a.u, androidx.compose.material3.tokens.a.f6186a, androidx.compose.material3.tokens.a.f6191g, androidx.compose.material3.tokens.a.I, androidx.compose.material3.tokens.a.r, androidx.compose.material3.tokens.a.Q, androidx.compose.material3.tokens.a.s, j2, androidx.compose.material3.tokens.a.f6190f, androidx.compose.material3.tokens.a.f6188d, androidx.compose.material3.tokens.a.b, androidx.compose.material3.tokens.a.f6192h, androidx.compose.material3.tokens.a.f6187c, androidx.compose.material3.tokens.a.f6193i, androidx.compose.material3.tokens.a.x, androidx.compose.material3.tokens.a.y, androidx.compose.material3.tokens.a.D, androidx.compose.material3.tokens.a.J, androidx.compose.material3.tokens.a.P, androidx.compose.material3.tokens.a.K, androidx.compose.material3.tokens.a.L, androidx.compose.material3.tokens.a.M, androidx.compose.material3.tokens.a.N, androidx.compose.material3.tokens.a.O, androidx.compose.material3.tokens.a.B, androidx.compose.material3.tokens.a.C, androidx.compose.material3.tokens.a.f6196l, androidx.compose.material3.tokens.a.f6197m, androidx.compose.material3.tokens.a.G, androidx.compose.material3.tokens.a.H, androidx.compose.material3.tokens.a.p, androidx.compose.material3.tokens.a.q, androidx.compose.material3.tokens.a.T, androidx.compose.material3.tokens.a.U, androidx.compose.material3.tokens.a.v, androidx.compose.material3.tokens.a.w);
            case 15:
                z2 z2Var = androidx.compose.material3.b.f6135a;
                return Boolean.TRUE;
            case 16:
                return androidx.compose.material3.tokens.e.f6212a;
            case 17:
                return new androidx.compose.runtime.saveable.d(new LinkedHashMap());
            case 18:
                z2 z2Var2 = androidx.compose.runtime.tooling.f.f6806a;
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return CreationExtras.Empty.INSTANCE;
            case 20:
                return LocalViewModelStoreOwner.LocalViewModelStoreOwner$lambda$0();
            case 21:
                return new HashSet();
            case 22:
                x xVar4 = androidx.navigation3.scene.h.f11146a;
                return null;
            case 23:
                throw new IllegalStateException("Unexpected access to LocalNavAnimatedContentScope. You should only access LocalNavAnimatedContentScope inside a NavEntry passed to NavDisplay. AnimatedContentScope in OverlayScenes are no-op.");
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
