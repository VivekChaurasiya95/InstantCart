package in.swiggy.android.atlas.tower;

import android.graphics.Bitmap;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.navigation.p0;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.compose.k;
import com.google.maps.android.compose.v;
import defpackage.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final void a(b bVar, boolean z, Bitmap bitmap, Function1 function1, m mVar, int i2) {
        i0 i0Var;
        bitmap.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(780477565);
        int i3 = i2 | (i0Var2.i(bVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(bitmap) ? 256 : 128) | (i0Var2.i(function1) ? 2048 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = bVar.f30491a;
            LatLng latLng = bVar.b;
            boolean zG = i0Var2.g(str);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new v(latLng);
                i0Var2.t0(objU);
            }
            v vVar = (v) objU;
            boolean zI = i0Var2.i(vVar) | i0Var2.i(bVar);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new TowerKt$Tower$1$1(vVar, bVar, null);
                i0Var2.t0(objU2);
            }
            j.g(i0Var2, latLng, (Function2) objU2);
            boolean zG2 = i0Var2.g(bitmap);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = in.swiggy.android.widget.clustercard.di.a.o(bitmap);
                i0Var2.t0(objU3);
            }
            com.google.android.gms.maps.model.b bVar2 = (com.google.android.gms.maps.model.b) objU3;
            bVar2.getClass();
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);
            float f2 = z ? 5.0f : 4.0f;
            boolean zI2 = ((i3 & 7168) == 2048) | i0Var2.i(bVar);
            Object objU4 = i0Var2.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new p0(9, function1, bVar);
                i0Var2.t0(objU4);
            }
            int i4 = v.f23446d;
            i0Var = i0Var2;
            k.c(vVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jFloatToRawIntBits, bVar2, 0L, false, f2, (Function1) objU4, null, null, null, i0Var, 392, 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o(bVar, z, bitmap, function1, i2, 6);
        }
    }
}
