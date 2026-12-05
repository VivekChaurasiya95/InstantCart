package androidx.activity;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f177a;

    public /* synthetic */ n0(int i2) {
        this.f177a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f177a) {
            case 0:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                return new androidx.compose.animation.core.k(((Float) obj).floatValue());
            case 2:
                return new androidx.compose.animation.core.k(((Integer) obj).intValue());
            case 3:
                return Integer.valueOf((int) ((androidx.compose.animation.core.k) obj).f2585a);
            case 4:
                return new androidx.compose.animation.core.k(((androidx.compose.ui.unit.g) obj).f8729a);
            case 5:
                return new androidx.compose.ui.unit.g(((androidx.compose.animation.core.k) obj).f2585a);
            case 6:
                androidx.compose.ui.unit.h hVar = (androidx.compose.ui.unit.h) obj;
                return new androidx.compose.animation.core.l(Float.intBitsToFloat((int) (hVar.f8730a >> 32)), Float.intBitsToFloat((int) (hVar.f8730a & 4294967295L)));
            case 7:
                androidx.compose.animation.core.l lVar = (androidx.compose.animation.core.l) obj;
                return new androidx.compose.ui.unit.h((((long) Float.floatToRawIntBits(lVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(lVar.f2590a)) << 32));
            case 8:
                androidx.compose.ui.geometry.e eVar = (androidx.compose.ui.geometry.e) obj;
                return new androidx.compose.animation.core.l(Float.intBitsToFloat((int) (eVar.f7003a >> 32)), Float.intBitsToFloat((int) (eVar.f7003a & 4294967295L)));
            case 9:
                androidx.compose.animation.core.l lVar2 = (androidx.compose.animation.core.l) obj;
                return new androidx.compose.ui.geometry.e((((long) Float.floatToRawIntBits(lVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(lVar2.f2590a)) << 32));
            case 10:
                androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj;
                return new androidx.compose.animation.core.l(Float.intBitsToFloat((int) (bVar.f6991a >> 32)), Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L)));
            case 11:
                androidx.compose.animation.core.l lVar3 = (androidx.compose.animation.core.l) obj;
                return new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(lVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(lVar3.f2590a)) << 32));
            case 12:
                long j2 = ((androidx.compose.ui.unit.k) obj).f8732a;
                return new androidx.compose.animation.core.l((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case 13:
                androidx.compose.animation.core.l lVar4 = (androidx.compose.animation.core.l) obj;
                return new androidx.compose.ui.unit.k((((long) Math.round(lVar4.b)) & 4294967295L) | (((long) Math.round(lVar4.f2590a)) << 32));
            case 14:
                long j3 = ((androidx.compose.ui.unit.m) obj).f8737a;
                return new androidx.compose.animation.core.l((int) (j3 >> 32), (int) (j3 & 4294967295L));
            case 15:
                androidx.compose.animation.core.l lVar5 = (androidx.compose.animation.core.l) obj;
                int iRound = Math.round(lVar5.f2590a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(lVar5.b);
                return new androidx.compose.ui.unit.m((((long) iRound) << 32) | (((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L));
            case 16:
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj;
                return new androidx.compose.animation.core.n(cVar.f6993a, cVar.b, cVar.f6994c, cVar.f6995d);
            case 17:
                androidx.compose.animation.core.n nVar = (androidx.compose.animation.core.n) obj;
                return new androidx.compose.ui.geometry.c(nVar.f2596a, nVar.b, nVar.f2597c, nVar.f2598d);
            case 18:
                return Float.valueOf(((androidx.compose.animation.core.k) obj).f2585a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                ((Long) obj).longValue();
                return Unit.f87273a;
            case 21:
                androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) obj;
                z2 z2Var = AndroidCompositionLocals_androidKt.b;
                kVar.getClass();
                if (((Context) androidx.compose.runtime.t.u(kVar, z2Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return androidx.compose.foundation.gestures.e.b;
                }
                androidx.compose.foundation.gestures.c.f3345a.getClass();
                return androidx.compose.foundation.gestures.b.f3343c;
            case 22:
                androidx.compose.ui.input.pointer.a0 a0Var = (androidx.compose.ui.input.pointer.a0) obj;
                return Boolean.valueOf(!(a0Var != null ? androidx.compose.ui.input.pointer.a0.b(a0Var.d(), 2) : false));
            case 23:
                return Unit.f87273a;
            case 24:
                a.z(obj);
                throw null;
            case 25:
                a.z(obj);
                throw null;
            case 26:
                a.z(obj);
                throw null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
