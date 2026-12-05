package androidx.compose.material;

import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.composer.common.genericpermission.data.DialogDismissAction;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5455a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ b2(int i2, Function0 function0) {
        this.f5455a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5455a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                return Unit.f87273a;
            case 1:
                ((coil.compose.f) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 3:
                function0.invoke();
                return Unit.f87273a;
            case 4:
                ((View) obj).getClass();
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 5:
                function0.invoke();
                return Unit.f87273a;
            case 6:
                function0.invoke();
                return Unit.f87273a;
            case 7:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 8:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 9:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 10:
                function0.invoke();
                return Unit.f87273a;
            case 11:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.o(((Number) ((androidx.compose.animation.core.b) function0.invoke()).d()).floatValue());
                w0Var.t(((Number) ((androidx.compose.animation.core.b) function0.invoke()).d()).floatValue());
                w0Var.b(((Number) ((androidx.compose.animation.core.b) function0.invoke()).d()).floatValue());
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                w0Var2.b(((Number) ((androidx.compose.animation.core.b) function0.invoke()).d()).floatValue());
                return Unit.f87273a;
            case 13:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 14:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 15:
                function0.invoke();
                return Unit.f87273a;
            case 16:
                ((androidx.work.g) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 17:
                function0.invoke();
                return Unit.f87273a;
            case 18:
                ((DialogDismissAction) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                function0.invoke();
                return Unit.f87273a;
            case 20:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.f87273a;
            case 21:
                ((coil.compose.f) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 22:
                ((coil.compose.d) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 23:
                function0.invoke();
                return Unit.f87273a;
            case 24:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 25:
                ((Boolean) obj).booleanValue();
                function0.invoke();
                return Unit.f87273a;
            case 26:
                if (!((Boolean) obj).booleanValue()) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((DismissType) obj).getClass();
                function0.invoke();
                return Unit.f87273a;
            case 28:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                in.swiggy.android.widget.searchsuggestion.loading.compose.r rVar = in.swiggy.android.widget.searchsuggestion.loading.compose.l.f78254a;
                rVar.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)) / 2.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                long jI = in.swiggy.android.widget.searchsuggestion.loading.compose.l.i(0L, jFloatToRawIntBits);
                long jI2 = in.swiggy.android.widget.searchsuggestion.loading.compose.l.i((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), jFloatToRawIntBits);
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (4294967295L & dVar.f6924a.h())) * ((float) Math.tan(0.3490658700466156d))) + Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32));
                long j2 = androidx.compose.ui.graphics.a0.f7009e;
                return dVar.b(new in.swiggy.android.widget.searchlanding.loading.compose.g(fIntBitsToFloat3, this.b, rVar, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14))), jI, jI2, 1));
            default:
                function0.invoke();
                return Unit.f87273a;
        }
    }
}
