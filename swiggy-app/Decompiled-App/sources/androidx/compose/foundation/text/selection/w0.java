package androidx.compose.foundation.text.selection;

import android.os.Build;
import androidx.compose.foundation.a2;
import androidx.compose.foundation.c2;
import androidx.compose.foundation.i1;
import androidx.compose.foundation.l1;
import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5231a;
    public final /* synthetic */ androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f5232c;

    public /* synthetic */ w0(androidx.compose.ui.unit.d dVar, h1 h1Var, int i2) {
        this.f5231a = i2;
        this.b = dVar;
        this.f5232c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5231a;
        h1 h1Var = this.f5232c;
        androidx.compose.ui.unit.d dVar = this.b;
        switch (i2) {
            case 0:
                y0 y0Var = new y0(0, (Function0) obj);
                w0 w0Var = new w0(dVar, h1Var, 1);
                if (l1.a()) {
                    return l1.a() ? new i1(y0Var, w0Var, Build.VERSION.SDK_INT == 28 ? a2.f2966a : c2.f2978a) : androidx.compose.ui.n.b;
                }
                kotlinx.io.a.y("Magnifier is only supported on API level 28 and higher.");
                return null;
            default:
                androidx.compose.ui.unit.i iVar = (androidx.compose.ui.unit.i) obj;
                h1Var.setValue(new androidx.compose.ui.unit.m((((long) dVar.S(androidx.compose.ui.unit.i.a(iVar.f8731a))) & 4294967295L) | (((long) dVar.S(androidx.compose.ui.unit.i.b(iVar.f8731a))) << 32)));
                return Unit.f87273a;
        }
    }
}
