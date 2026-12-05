package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.i0;
import androidx.compose.ui.n;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements kotlin.jvm.functions.h {
    @Override // kotlin.jvm.functions.h
    public final Object h(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, i0 i0Var, Integer num) {
        int i2;
        String str = (String) obj;
        boolean zBooleanValue = bool.booleanValue();
        d dVar = (d) obj2;
        kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) obj3;
        Function0 function0 = (Function0) obj4;
        int iIntValue = num.intValue();
        int i3 = iIntValue & 6;
        n nVar = n.b;
        if (i3 == 0) {
            i2 = (i0Var.g(nVar) ? 4 : 2) | iIntValue;
        } else {
            i2 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i2 |= i0Var.g(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i2 |= i0Var.h(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i2 |= i0Var.g(dVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i2 |= i0Var.i(cVar) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i2 |= i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i2 & 1, (599187 & i2) != 599186)) {
            l.c(str, zBooleanValue, dVar, nVar, cVar, function0, i0Var, (i2 & 458752) | ((i2 >> 3) & 1022) | ((i2 << 9) & 7168) | (57344 & i2));
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
