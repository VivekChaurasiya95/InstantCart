package defpackage;

import androidx.compose.foundation.lazy.l;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.y2;
import androidx.compose.ui.draw.d;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.unit.k;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.ui.editaddressV2.j;
import in.swiggy.android.compose.search.result.filters.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90924a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ r(y2 y2Var, int i2) {
        this.f90924a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f90924a;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.o(((Number) y2Var.getValue()).floatValue());
                w0Var.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 1:
                d dVar = (d) obj;
                dVar.getClass();
                return dVar.b(new r(y2Var, 2));
            case 2:
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                androidx.compose.ui.graphics.drawscope.d.A(h0Var, (w) y2Var.getValue(), 0L, 0L, b.DEFAULT_ASPECT_RATIO, null, 126);
                h0Var.a();
                return Unit.f87273a;
            case 3:
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                w0Var2.b(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 4:
                w0 w0Var3 = (w0) obj;
                w0Var3.getClass();
                w0Var3.b(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 5:
                w0 w0Var4 = (w0) obj;
                w0Var4.getClass();
                w0Var4.b(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 6:
                in.swiggy.android.compose.search.result.filters.b bVar = (in.swiggy.android.compose.search.result.filters.b) obj;
                bVar.getClass();
                c cVar = (c) y2Var.getValue();
                if (cVar != null) {
                    cVar.k(bVar);
                }
                return Unit.f87273a;
            case 7:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new k(((long) ((Number) y2Var.getValue()).intValue()) << 32);
            case 8:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new k(((long) kotlin.math.c.b(((Number) y2Var.getValue()).floatValue())) << 32);
            case 9:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, "Results found for " + y2Var.getValue() + ". Taking you to the search results page");
                return Unit.f87273a;
            case 10:
                w0 w0Var5 = (w0) obj;
                w0Var5.getClass();
                w0Var5.o(((Number) y2Var.getValue()).floatValue());
                w0Var5.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 11:
                w0 w0Var6 = (w0) obj;
                w0Var6.getClass();
                w0Var6.o(((Number) y2Var.getValue()).floatValue());
                w0Var6.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 12:
                l lVar = (l) obj;
                lVar.getClass();
                List list = (List) y2Var.getValue();
                lVar.n(list.size(), null, new j(list, 12), new f(new in.swiggy.address.ui.editaddressV2.l(list, 3), true, 802480018));
                return Unit.f87273a;
            case 13:
                w0 w0Var7 = (w0) obj;
                w0Var7.getClass();
                w0Var7.b(((Number) y2Var.getValue()).floatValue());
                w0Var7.G(w0Var7.s.l0() * 48.0f * (1.0f - ((Number) y2Var.getValue()).floatValue()));
                return Unit.f87273a;
            case 14:
                w0 w0Var8 = (w0) obj;
                w0Var8.getClass();
                w0Var8.m(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 15:
                w0 w0Var9 = (w0) obj;
                w0Var9.getClass();
                w0Var9.o(((Number) y2Var.getValue()).floatValue());
                w0Var9.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 16:
                w0 w0Var10 = (w0) obj;
                w0Var10.getClass();
                w0Var10.o(((Number) y2Var.getValue()).floatValue());
                w0Var10.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 17:
                w0 w0Var11 = (w0) obj;
                w0Var11.getClass();
                w0Var11.m(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 18:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float fMin = Math.min(Float.intBitsToFloat((int) (dVar2.h() >> 32)), Float.intBitsToFloat((int) (dVar2.h() & 4294967295L))) / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.T(dVar2, ((a0) y2Var.getValue()).f7017a, 0L, 0L, (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMin)) & 4294967295L), null, 246);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                w0 w0Var12 = (w0) obj;
                w0Var12.getClass();
                w0Var12.o(((Number) y2Var.getValue()).floatValue());
                w0Var12.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 20:
                w0 w0Var13 = (w0) obj;
                w0Var13.getClass();
                w0Var13.o(((Number) y2Var.getValue()).floatValue());
                w0Var13.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 21:
                w0 w0Var14 = (w0) obj;
                w0Var14.getClass();
                w0Var14.o(((Number) y2Var.getValue()).floatValue());
                w0Var14.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 22:
                w0 w0Var15 = (w0) obj;
                w0Var15.getClass();
                w0Var15.o(((Number) y2Var.getValue()).floatValue());
                w0Var15.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 23:
                w0 w0Var16 = (w0) obj;
                w0Var16.getClass();
                w0Var16.o(((Number) y2Var.getValue()).floatValue());
                w0Var16.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 24:
                w0 w0Var17 = (w0) obj;
                w0Var17.getClass();
                w0Var17.o(((Number) y2Var.getValue()).floatValue());
                w0Var17.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 25:
                w0 w0Var18 = (w0) obj;
                w0Var18.getClass();
                w0Var18.o(((Number) y2Var.getValue()).floatValue());
                w0Var18.t(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 26:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, String.valueOf(((Number) y2Var.getValue()).intValue()));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                w0 w0Var19 = (w0) obj;
                w0Var19.getClass();
                w0Var19.m(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            case 28:
                w0 w0Var20 = (w0) obj;
                w0Var20.getClass();
                w0Var20.b(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
            default:
                w0 w0Var21 = (w0) obj;
                w0Var21.getClass();
                w0Var21.b(((Number) y2Var.getValue()).floatValue());
                return Unit.f87273a;
        }
    }
}
