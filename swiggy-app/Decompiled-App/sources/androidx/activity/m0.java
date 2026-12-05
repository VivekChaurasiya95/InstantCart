package androidx.activity;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.view.TextureView;
import androidx.compose.animation.core.t0;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.v1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.genai.common.GenAiException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f176a;

    public /* synthetic */ m0(float f2) {
        this.f176a = 22;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = null;
        switch (this.f176a) {
            case 0:
                ((Resources) obj).getClass();
                return Boolean.FALSE;
            case 1:
                ((Resources) obj).getClass();
                return Boolean.TRUE;
            case 2:
                androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) obj;
                z2 z2Var = AndroidCompositionLocals_androidKt.b;
                kVar.getClass();
                for (Context baseContext = (Context) androidx.compose.runtime.t.u(kVar, z2Var); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof Activity) {
                        context = baseContext;
                        return (Activity) context;
                    }
                }
                return (Activity) context;
            case 3:
                return Unit.f87273a;
            case 4:
                u0 u0Var = (u0) obj;
                long j2 = u0Var.f2678g;
                androidx.compose.runtime.snapshots.v vVar = u0Var.f2680i;
                if (vVar != null) {
                    vVar.d(u0Var.f2679h, u0Var, u1.f2685a);
                }
                long j3 = u0Var.f2678g;
                if (j2 != j3) {
                    t0 t0Var = u0Var.p;
                    if (t0Var != null) {
                        if (t0Var.f2665a > j3) {
                            u0Var.C();
                        } else {
                            t0Var.f2670g = j3;
                            if (t0Var.b == null) {
                                t0Var.f2671h = kotlin.math.c.c((1.0d - ((double) t0Var.f2668e.a(0))) * u0Var.f2678g);
                            }
                        }
                    } else if (j3 != 0) {
                        u0Var.F();
                    }
                }
                return Unit.f87273a;
            case 5:
                return new TextureView((Context) obj);
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                ((androidx.compose.ui.node.h0) obj).a();
                return Unit.f87273a;
            case 9:
                androidx.compose.runtime.internal.k kVar2 = (androidx.compose.runtime.internal.k) obj;
                int i2 = androidx.compose.foundation.m.f4292a;
                z2 z2Var2 = AndroidCompositionLocals_androidKt.b;
                kVar2.getClass();
                Context context2 = (Context) androidx.compose.runtime.t.u(kVar2, z2Var2);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) androidx.compose.runtime.t.u(kVar2, i1.f8066h);
                androidx.compose.foundation.u1 u1Var = (androidx.compose.foundation.u1) androidx.compose.runtime.t.u(kVar2, v1.f5317a);
                if (u1Var == null) {
                    return null;
                }
                return new androidx.compose.foundation.f(context2, dVar, u1Var.f5313a, u1Var.b);
            case 10:
                androidx.compose.ui.semantics.j jVar = androidx.compose.ui.semantics.j.f8225c;
                kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8256c;
                kotlin.reflect.k kVar3 = androidx.compose.ui.semantics.y.f8268a[1];
                ((androidx.compose.ui.semantics.b0) obj).a(a0Var, jVar);
                return Unit.f87273a;
            case 11:
                return new l2(((Integer) obj).intValue());
            case 12:
                return Unit.f87273a;
            case 13:
                return Boolean.TRUE;
            case 14:
                ((Long) obj).longValue();
                return Unit.f87273a;
            case 15:
                ((Float) obj).floatValue();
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
                throw androidx.camera.camera2.internal.l.f(obj);
            case 21:
                throw androidx.camera.camera2.internal.l.f(obj);
            case 22:
                throw androidx.camera.camera2.internal.l.f(obj);
            case 23:
                throw androidx.camera.camera2.internal.l.f(obj);
            case 24:
                return ((y2) obj).f3697f;
            case 25:
                return ((y2) obj).f3694c;
            case 26:
                return ((y2) obj).f3696e;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj).getClass();
                return null;
            case 28:
                return Unit.f87273a;
            default:
                List list = (List) obj;
                return new androidx.compose.foundation.lazy.d0(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    }

    public /* synthetic */ m0(float f2, float f3, float f4, float f5) {
        this.f176a = 21;
    }

    public /* synthetic */ m0(int i2) {
        this.f176a = i2;
    }

    public /* synthetic */ m0(a2 a2Var) {
        this.f176a = 23;
    }

    public /* synthetic */ m0(boolean z) {
        this.f176a = 0;
    }
}
