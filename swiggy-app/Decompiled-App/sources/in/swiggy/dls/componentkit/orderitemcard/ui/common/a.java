package in.swiggy.dls.componentkit.orderitemcard.ui.common;

import android.graphics.DashPathEffect;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.w0;
import com.facebook.appevents.cloudbridge.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81413a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f81414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f81415d;

    public /* synthetic */ a(float f2, float f3, float f4, int i2) {
        this.f81413a = i2;
        this.b = f2;
        this.f81414c = f3;
        this.f81415d = f4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f81413a;
        float f2 = this.f81414c;
        float f3 = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                dVar.getClass();
                dVar.w(in.swiggy.dls.componentkit.orderitemcard.ui.a.f81405g, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f))), (496 & 8) != 0 ? 0.0f : this.f81415d, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : new m(new DashPathEffect(new float[]{f3, f2}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                break;
            default:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.m(f3);
                w0Var.b(f2);
                float f4 = (f2 * 0.5f) + 0.5f;
                w0Var.o(f4);
                w0Var.t(f4);
                w0Var.D(c.e(0.5f, 1.0f));
                w0Var.G((1.0f - f2) * this.f81415d);
                break;
        }
        return Unit.f87273a;
    }
}
