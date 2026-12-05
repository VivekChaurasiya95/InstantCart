package in.swiggy.android.dls.compose.onelabel;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import in.swiggy.android.dls.onelabel.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44454a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f44454a = i2;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        int i2 = this.f44454a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        str = fVar.b;
                        if (str == null) {
                            str = "";
                        }
                        k.a.k(0, mVar, null, str);
                    }
                } else {
                    str = fVar.b;
                    if (str == null) {
                        str = "";
                    }
                    k.a.k(0, mVar, null, str);
                }
                break;
            default:
                m mVar2 = (m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        k.a.k(0, mVar2, null, fVar.f45182a);
                    }
                } else {
                    k.a.k(0, mVar2, null, fVar.f45182a);
                }
                break;
        }
        return Unit.f87273a;
    }
}
