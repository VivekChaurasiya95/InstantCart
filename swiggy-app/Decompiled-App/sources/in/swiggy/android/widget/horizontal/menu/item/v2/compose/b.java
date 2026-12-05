package in.swiggy.android.widget.horizontal.menu.item.v2.compose;

import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.unit.m;
import coil.compose.f;
import coil.compose.g;
import com.facebook.internal.x;
import in.swiggy.android.compose.search.result.filters.r;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73250a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ b(int i2, h1 h1Var) {
        this.f73250a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f73250a;
        boolean z = false;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                c0 c0VarY = c0Var.Y();
                h1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) ((c0VarY != null ? c0VarY.d(c0Var, 0L) : 0L) >> 32))));
                return Unit.f87273a;
            case 1:
                g gVar = (g) obj;
                gVar.getClass();
                if (gVar instanceof f) {
                    h1Var.setValue(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 2:
                c0 c0Var2 = (c0) obj;
                c0Var2.getClass();
                androidx.compose.ui.geometry.c cVarQ = x.q(c0Var2, true);
                androidx.compose.ui.geometry.c cVarQ2 = x.q(x.O(c0Var2), true);
                if (cVarQ.f6993a >= cVarQ2.f6993a && cVarQ.b >= cVarQ2.b && cVarQ.f6994c <= cVarQ2.f6994c && cVarQ.f6995d <= cVarQ2.f6995d) {
                    z = true;
                }
                h1Var.setValue(Boolean.valueOf(z));
                return Unit.f87273a;
            case 3:
                c0 c0Var3 = (c0) obj;
                c0Var3.getClass();
                h1Var.setValue(c0Var3);
                return Unit.f87273a;
            case 4:
                h1Var.setValue(new m(((m) obj).f8737a));
                return Unit.f87273a;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h1Var.setValue(bool);
                return Unit.f87273a;
            case 6:
                f fVar = (f) obj;
                fVar.getClass();
                long jI = fVar.f13088a.i();
                int i3 = (int) (jI >> 32);
                if (Float.intBitsToFloat(i3) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    int i4 = (int) (jI & 4294967295L);
                    if (Float.intBitsToFloat(i4) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        h1Var.setValue(Float.valueOf(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4)));
                    }
                }
                return Unit.f87273a;
            case 7:
                h1Var.setValue(Integer.valueOf((int) (((m) obj).f8737a & 4294967295L)));
                return Unit.f87273a;
            case 8:
                h1Var.setValue(new m(((m) obj).f8737a));
                return Unit.f87273a;
            case 9:
                f fVar2 = (f) obj;
                fVar2.getClass();
                long jI2 = fVar2.f13088a.i();
                int i5 = (int) (jI2 >> 32);
                if (Float.intBitsToFloat(i5) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    int i6 = (int) (jI2 & 4294967295L);
                    if (Float.intBitsToFloat(i6) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        h1Var.setValue(Float.valueOf(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6)));
                    }
                }
                return Unit.f87273a;
            case 10:
                ((d0) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return new r(5, h1Var);
            case 11:
                ((d0) obj).getClass();
                h1Var.setValue(Boolean.TRUE);
                return new r(6, h1Var);
            case 12:
                g gVar2 = (g) obj;
                gVar2.getClass();
                if (gVar2 instanceof f) {
                    h1Var.setValue(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 13:
                c0 c0Var4 = (c0) obj;
                c0Var4.getClass();
                h1Var.setValue(new androidx.compose.ui.geometry.b(x.q(c0Var4, true).d()));
                return Unit.f87273a;
            case 14:
                x0 x0Var = (x0) obj;
                x0Var.getClass();
                h1Var.setValue(Boolean.valueOf(x0Var.b.f8697f > 1));
                return Unit.f87273a;
            case 15:
                ((d0) obj).getClass();
                return new r(7, h1Var);
            case 16:
                com.airbnb.lottie.value.b bVar = (com.airbnb.lottie.value.b) obj;
                bVar.getClass();
                CharSequence charSequence = (CharSequence) bVar.f14588c;
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                String str = (String) ((Map) h1Var.getValue()).get(string);
                return str != null ? str : string;
            default:
                h1Var.setValue(Integer.valueOf((int) (((m) obj).f8737a >> 32)));
                return Unit.f87273a;
        }
    }
}
