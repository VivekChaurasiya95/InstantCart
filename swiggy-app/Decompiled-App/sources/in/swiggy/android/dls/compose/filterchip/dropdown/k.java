package in.swiggy.android.dls.compose.filterchip.dropdown;

import android.content.Context;
import android.widget.ImageView;
import androidx.compose.foundation.text.f1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.text.x0;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.internal.x;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.widget.compose.kit.w;
import in.swiggy.android.widget.discovery.facets.compose.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44235a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ k(int i2, h1 h1Var) {
        this.f44235a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f44235a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1Var.setValue(Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32)));
                return Unit.f87273a;
            case 1:
                h1Var.setValue(new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj).f8737a));
                return Unit.f87273a;
            case 2:
                h1Var.setValue(new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj).f8737a));
                return Unit.f87273a;
            case 3:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                if (c0Var.f()) {
                    h1Var.setValue(c0Var);
                }
                return Unit.f87273a;
            case 4:
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                h1Var.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                return Unit.f87273a;
            case 5:
                Context context = (Context) obj;
                context.getClass();
                LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
                lottieAnimationView.setRepeatCount(0);
                lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                lottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
                lottieAnimationView.c(new v(h1Var, 2));
                return lottieAnimationView;
            case 6:
                h1Var.setValue(new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj).f8737a));
                return Unit.f87273a;
            case 7:
                FocusStateImpl focusStateImpl2 = (FocusStateImpl) obj;
                focusStateImpl2.getClass();
                ((Function1) h1Var.getValue()).invoke(new in.swiggy.android.search.query.compose.e(focusStateImpl2.isFocused()));
                return Unit.f87273a;
            case 8:
                ((f1) obj).getClass();
                ((Function1) h1Var.getValue()).invoke(in.swiggy.android.search.query.compose.f.f63444a);
                return Unit.f87273a;
            case 9:
                x0 x0Var = (x0) obj;
                x0Var.getClass();
                h1Var.setValue(Boolean.valueOf(x0Var.d()));
                return Unit.f87273a;
            case 10:
                x0 x0Var2 = (x0) obj;
                x0Var2.getClass();
                h1Var.setValue(Boolean.valueOf(x0Var2.d()));
                return Unit.f87273a;
            case 11:
                c0 c0Var2 = (c0) obj;
                c0Var2.getClass();
                Function1 function1 = (Function1) h1Var.getValue();
                androidx.compose.ui.geometry.c cVarQ = x.q(c0Var2, true);
                float f2 = cVarQ.f6993a;
                int iB = kotlin.math.c.b(f2);
                float f3 = cVarQ.b;
                function1.invoke(new in.swiggy.android.widget.compose.kit.c(iB, kotlin.math.c.b(f3), kotlin.math.c.b(cVarQ.f6994c - f2), kotlin.math.c.b(cVarQ.f6995d - f3)));
                return Unit.f87273a;
            case 12:
                w wVar = (w) obj;
                wVar.getClass();
                ((Function1) h1Var.getValue()).invoke(wVar);
                return Unit.f87273a;
            case 13:
                h1Var.setValue(new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj).f8737a));
                return Unit.f87273a;
            case 14:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h1Var.setValue(bool);
                return Unit.f87273a;
            case 15:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                h1Var.setValue(bool2);
                return Unit.f87273a;
            case 16:
                t tVar = (t) obj;
                tVar.getClass();
                if (Intrinsics.e((t) h1Var.getValue(), tVar)) {
                    h1Var.setValue(null);
                }
                return Unit.f87273a;
            case 17:
                t tVar2 = (t) obj;
                tVar2.getClass();
                if (Intrinsics.e((t) h1Var.getValue(), tVar2)) {
                    h1Var.setValue(null);
                }
                return Unit.f87273a;
            case 18:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                h1Var.setValue(bool3);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                h1Var.setValue(bool4);
                return Unit.f87273a;
            case 20:
                x0 x0Var3 = (x0) obj;
                x0Var3.getClass();
                h1Var.setValue(x0Var3);
                return Unit.f87273a;
            case 21:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                h1Var.setValue(bool5);
                return Unit.f87273a;
            case 22:
                c0 c0Var3 = (c0) obj;
                c0Var3.getClass();
                androidx.compose.ui.geometry.c cVarQ2 = x.q(c0Var3, true);
                androidx.compose.ui.geometry.c cVarQ3 = x.q(x.O(c0Var3), true);
                float fMin = Math.min(cVarQ2.f6995d, cVarQ3.f6995d) - Math.max(cVarQ2.b, cVarQ3.b);
                if (fMin < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fMin = 0.0f;
                }
                float fG = (int) (c0Var3.g() & 4294967295L);
                h1Var.setValue(Boolean.valueOf(fG > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (fMin / fG) * 100.0f > 90.0f));
                return Unit.f87273a;
            case 23:
                Boolean bool6 = (Boolean) obj;
                bool6.getClass();
                h1Var.setValue(bool6);
                return Unit.f87273a;
            case 24:
                ((coil.compose.f) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return Unit.f87273a;
            case 25:
                ((coil.compose.d) obj).getClass();
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            case 26:
                Boolean bool7 = (Boolean) obj;
                bool7.getClass();
                h1Var.setValue(bool7);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                h1Var.setValue(new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) obj).f8737a));
                return Unit.f87273a;
            case 28:
                Boolean bool8 = (Boolean) obj;
                bool8.getClass();
                h1Var.setValue(bool8);
                return Unit.f87273a;
            default:
                c0 c0Var4 = (c0) obj;
                c0Var4.getClass();
                c0 c0VarY = c0Var4.Y();
                h1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) ((c0VarY != null ? c0VarY.d(c0Var4, 0L) : 0L) >> 32))));
                return Unit.f87273a;
        }
    }
}
