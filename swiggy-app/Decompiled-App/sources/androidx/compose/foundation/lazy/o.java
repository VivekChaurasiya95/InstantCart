package androidx.compose.foundation.lazy;

import androidx.compose.runtime.h1;
import com.google.mlkit.genai.common.GenAiException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4104a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ o(int i2, h1 h1Var) {
        this.f4104a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4104a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                return new l((Function1) h1Var.getValue());
            case 1:
                return new androidx.compose.foundation.lazy.grid.h((Function1) h1Var.getValue());
            case 2:
                return new androidx.compose.foundation.lazy.staggeredgrid.d((Function1) h1Var.getValue());
            case 3:
                if (h1Var != null) {
                    return (List) h1Var.getValue();
                }
                return null;
            case 4:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) h1Var.getValue();
                if (c0Var != null) {
                    return c0Var;
                }
                androidx.compose.foundation.internal.a.d("Required value was null.");
                androidx.work.impl.model.p.e();
                return null;
            case 5:
                androidx.compose.ui.layout.c0 c0Var2 = (androidx.compose.ui.layout.c0) h1Var.getValue();
                if (c0Var2 != null) {
                    return c0Var2;
                }
                androidx.compose.foundation.internal.a.d("Required value was null.");
                androidx.work.impl.model.p.e();
                return null;
            case 6:
                androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) h1Var.getValue();
                if (c0Var3 == null) {
                    return null;
                }
                if (!c0Var3.f() || ((int) (c0Var3.g() >> 32)) <= 0 || ((int) (c0Var3.g() & 4294967295L)) <= 0) {
                    c0Var3 = null;
                }
                if (c0Var3 != null) {
                    return new com.swiggy.android.dw.renderer.compose.behaviour.a(c0Var3, com.facebook.internal.x.q(c0Var3, true));
                }
                return null;
            case 7:
                h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                return Unit.f87273a;
            case 8:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 9:
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 10:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 11:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 12:
                h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                return Unit.f87273a;
            case 13:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 14:
                if (((Boolean) ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).y.invoke()).booleanValue()) {
                    ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).z.invoke();
                }
                return Unit.f87273a;
            case 15:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 16:
                Boolean bool = (Boolean) ((Function0) h1Var.getValue()).invoke();
                bool.getClass();
                return bool;
            case 17:
                in.swiggy.android.compose.search.result.overlays.m mVar = (in.swiggy.android.compose.search.result.overlays.m) h1Var.getValue();
                if (mVar != null) {
                    in.swiggy.android.compose.search.result.overlays.m mVar2 = ((Boolean) mVar.f37086f.invoke()).booleanValue() ? mVar : null;
                    if (mVar2 != null) {
                        mVar2.f37087g.invoke();
                    }
                }
                return Unit.f87273a;
            case 18:
                Boolean bool2 = (Boolean) ((Function0) h1Var.getValue()).invoke();
                bool2.getClass();
                return bool2;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Boolean bool3 = (Boolean) ((Function0) h1Var.getValue()).invoke();
                bool3.getClass();
                return bool3;
            case 20:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.compose.search.core.k.f36116a);
                return Unit.f87273a;
            case 21:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.compose.search.core.l.f36118a);
                return Unit.f87273a;
            case 22:
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 23:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 24:
                h1Var.setValue(0);
                return Unit.f87273a;
            case 25:
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 26:
                Boolean bool4 = (Boolean) h1Var.getValue();
                bool4.booleanValue();
                return bool4;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.search.query.compose.h.f63446a);
                return Unit.f87273a;
            case 28:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.search.query.compose.c.f63441a);
                return Unit.f87273a;
            default:
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.search.query.compose.d.f63442a);
                return Boolean.TRUE;
        }
    }
}
