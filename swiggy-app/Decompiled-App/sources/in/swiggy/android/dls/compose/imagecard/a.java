package in.swiggy.android.dls.compose.imagecard;

import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements kotlin.jvm.functions.c {
    public static final a b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f44283c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44284a;

    public /* synthetic */ a(int i2) {
        this.f44284a = i2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f44284a) {
            case 0:
                m mVar = (m) obj2;
                int iIntValue = ((Number) obj3).intValue();
                ((v) obj).getClass();
                if ((iIntValue & 17) == 16) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    }
                }
                break;
            default:
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                ((v) obj).getClass();
                if ((iIntValue2 & 17) == 16) {
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
