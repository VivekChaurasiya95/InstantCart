package in.swiggy.android.dls.bottomhalfcards;

import androidx.compose.material.k1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import in.swiggy.android.dls.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43993a = new a();

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.cross_filled_circle_44dp, mVar, 0), in.swiggy.android.widget.instamart.grid.di.a.A(mVar, p.close_popup), null, a0.f7015k, mVar, 3072, 4);
            }
        } else {
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.cross_filled_circle_44dp, mVar, 0), in.swiggy.android.widget.instamart.grid.di.a.A(mVar, p.close_popup), null, a0.f7015k, mVar, 3072, 4);
        }
        return Unit.f87273a;
    }
}
