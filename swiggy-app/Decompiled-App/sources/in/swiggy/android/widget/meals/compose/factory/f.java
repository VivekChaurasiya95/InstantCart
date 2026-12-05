package in.swiggy.android.widget.meals.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.app.v;
import androidx.compose.ui.graphics.drawscope.h;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.p;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.work.impl.model.z;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.widget.dish.compose.factory.j;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.m;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74869a;

    public /* synthetic */ f(int i2) {
        this.f74869a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f74869a) {
            case 0:
                w.l("MealAddButtonSlot", (Throwable) obj);
                return Unit.f87273a;
            case 1:
                w.l(in.swiggy.android.widget.menu.combo.item.compose.factory.e.f74956a, (Throwable) obj);
                return Unit.f87273a;
            case 2:
                w.l(in.swiggy.android.widget.menu.combo.item.compose.factory.e.f74956a, (Throwable) obj);
                return Unit.f87273a;
            case 3:
                m mVar = (m) obj;
                mVar.getClass();
                return mVar.b;
            case 4:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.l(b0Var, 0);
                return Unit.f87273a;
            case 5:
                ((Throwable) obj).getClass();
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                float fL0 = dVar.l0() * 1.0f;
                float fL1 = dVar.l0() * 8.0f;
                float f2 = fL1 - fL0;
                l lVarA = p.a();
                l.d(lVarA, new androidx.compose.ui.geometry.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)), Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)), 0L, (((long) Float.floatToRawIntBits(fL1)) << 32) | (((long) Float.floatToRawIntBits(fL1)) & 4294967295L), (((long) Float.floatToRawIntBits(fL1)) << 32) | (((long) Float.floatToRawIntBits(fL1)) & 4294967295L), 0L));
                l lVarA2 = p.a();
                l.d(lVarA2, new androidx.compose.ui.geometry.d(fL0, fL0, Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)) - fL0, Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)) - fL0, 0L, (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0L));
                return dVar.a(new j(10, lVarA, com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.android.dls.compose.theme.a.i0), new androidx.compose.ui.graphics.a0(in.swiggy.android.dls.compose.theme.a.f0)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)), 8), lVarA2));
            case 7:
                androidx.compose.ui.draw.d dVar2 = (androidx.compose.ui.draw.d) obj;
                dVar2.getClass();
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{-69648, -69395, -2321});
                gradientDrawable.setCornerRadius(dVar2.l0() * 16.0f);
                gradientDrawable.setStroke(kotlin.math.c.b(dVar2.l0() * 1.0f), i0.o(in.swiggy.android.dls.compose.theme.a.r0));
                return dVar2.a(new in.swiggy.android.widget.faq.compose.a(gradientDrawable, 26));
            case 8:
                return Unit.f87273a;
            case 9:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 10:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.f(1);
                return Unit.f87273a;
            case 11:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                z zVarX0 = dVar3.x0();
                long jY = zVarX0.y();
                zVarX0.k().save();
                try {
                    v vVar = (v) zVarX0.b;
                    z zVar = (z) vVar.b;
                    vVar.x(Float.intBitsToFloat((int) (zVar.y() >> 32)) / 20.0f, Float.intBitsToFloat((int) (4294967295L & zVar.y())) / 20.0f, 0L);
                    l lVar = in.swiggy.android.widget.menu.header.compose.b.f75379a;
                    long j2 = in.swiggy.android.dls.compose.theme.a.T;
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar3, lVar, j2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar3, lVar, j2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new h(2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 1, null, 18), 52);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVarX0, jY);
                }
            case 12:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 13:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, "More options");
                y.l(b0Var2, 0);
                return Unit.f87273a;
            case 14:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 15:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 16:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 17:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 18:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 20:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 21:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 22:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 23:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 24:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 25:
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                w0Var2.o(1.0833334f);
                w0Var2.t(1.0833334f);
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.l(b0Var3, 0);
                return Unit.f87273a;
            default:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.l(b0Var4, 0);
                return Unit.f87273a;
        }
    }
}
