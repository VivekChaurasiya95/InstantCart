package androidx.compose.foundation.text;

import android.graphics.DashPathEffect;
import androidx.compose.ui.focus.FocusStateImpl;
import com.google.mlkit.genai.common.GenAiException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4981a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    public /* synthetic */ n(int i2, androidx.compose.runtime.h1 h1Var) {
        this.f4981a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4981a;
        androidx.compose.runtime.h1 h1Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.text.modifiers.h hVar = (androidx.compose.foundation.text.modifiers.h) obj;
                h1Var.setValue(hVar.f4968c ? hVar.b : hVar.f4967a);
                return Unit.f87273a;
            case 1:
                List list = (List) obj;
                if (h1Var != null) {
                    h1Var.setValue(list);
                }
                return Unit.f87273a;
            case 2:
                ((Function1) h1Var.getValue()).invoke((androidx.compose.ui.geometry.b) obj);
                return Unit.f87273a;
            case 3:
                h1Var.setValue((androidx.compose.ui.layout.c0) obj);
                return Unit.f87273a;
            case 4:
                h1Var.setValue((androidx.compose.ui.layout.c0) obj);
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                h1Var.setValue(c0Var);
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.layout.c0 c0Var2 = (androidx.compose.ui.layout.c0) obj;
                c0Var2.getClass();
                h1Var.setValue(new androidx.compose.ui.unit.m(c0Var2.g()));
                return Unit.f87273a;
            case 7:
                androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                c0Var3.getClass();
                h1Var.setValue(new androidx.compose.ui.unit.m(c0Var3.g()));
                return Unit.f87273a;
            case 8:
                androidx.compose.ui.layout.c0 c0Var4 = (androidx.compose.ui.layout.c0) obj;
                c0Var4.getClass();
                long jC = c0Var4.C(0L);
                h1Var.setValue(new androidx.compose.ui.unit.k((((long) (((int) Float.intBitsToFloat((int) (jC >> 32))) + 20)) << 32) | (((long) (((int) Float.intBitsToFloat((int) (jC & 4294967295L))) + 48)) & 4294967295L)));
                return Unit.f87273a;
            case 9:
                ((coil.compose.f) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 10:
                ((coil.compose.d) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 11:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                h1Var.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                return Unit.f87273a;
            case 12:
                h1Var.setValue(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32)));
                return Unit.f87273a;
            case 13:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.compose.search.result.filters.r(0, h1Var);
            case 14:
                androidx.compose.ui.layout.c0 c0Var5 = (androidx.compose.ui.layout.c0) obj;
                c0Var5.getClass();
                h1Var.setValue(Boolean.valueOf(c0Var5.f() && ((int) (c0Var5.g() >> 32)) > 0 && ((int) (c0Var5.g() & 4294967295L)) > 0));
                return Unit.f87273a;
            case 15:
                in.swiggy.android.compose.search.result.overlays.i iVar = in.swiggy.android.compose.search.result.overlays.l.f37072a;
                ((Function0) h1Var.getValue()).invoke();
                return Unit.f87273a;
            case 16:
                in.swiggy.android.compose.search.result.overlays.i iVar2 = in.swiggy.android.compose.search.result.overlays.l.f37072a;
                ((Function0) h1Var.getValue()).invoke();
                return Unit.f87273a;
            case 17:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.compose.search.result.filters.r(1, h1Var);
            case 18:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.compose.search.result.filters.r(2, h1Var);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Float f2 = (Float) obj;
                f2.floatValue();
                h1Var.setValue(f2);
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.layout.c0 c0Var6 = (androidx.compose.ui.layout.c0) obj;
                c0Var6.getClass();
                h1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) (c0Var6.e0(0L) & 4294967295L))));
                return Unit.f87273a;
            case 21:
                String str = (String) obj;
                str.getClass();
                h1Var.setValue(str);
                return Unit.f87273a;
            case 22:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.compose.search.result.filters.r(3, h1Var);
            case 23:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h1Var.setValue(bool);
                return Unit.f87273a;
            case 24:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.compose.search.result.filters.r(4, h1Var);
            case 25:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                h1Var.setValue(bool2);
                return Unit.f87273a;
            case 26:
                String str2 = (String) obj;
                str2.getClass();
                h1Var.setValue(str2);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) h1Var.getValue();
                if (x0Var != null) {
                    androidx.compose.ui.text.x xVar = x0Var.b;
                    int i3 = xVar.f8697f;
                    for (int i4 = 0; i4 < i3; i4++) {
                        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                        lVarA.i(x0Var.e(i4), (xVar.b(i4) - 4.0f) + 6.0f);
                        lVarA.h(x0Var.f(i4), (xVar.b(i4) - 4.0f) + 6.0f);
                        androidx.compose.ui.graphics.drawscope.d.j0(dVar, lVarA, androidx.compose.ui.graphics.a0.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{5.0f, 5.0f}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), 14), 52);
                    }
                }
                return Unit.f87273a;
            case 28:
                androidx.compose.ui.text.x0 x0Var2 = (androidx.compose.ui.text.x0) obj;
                x0Var2.getClass();
                h1Var.setValue(x0Var2);
                return Unit.f87273a;
            default:
                ((coil.compose.f) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
        }
    }
}
