package in.swiggy.android.dls.compose.cardcontainer;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f44200a;

    public c(f fVar) {
        this.f44200a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                this.f44200a.invoke(mVar, 0);
            }
        } else {
            this.f44200a.invoke(mVar, 0);
        }
        return Unit.f87273a;
    }
}
