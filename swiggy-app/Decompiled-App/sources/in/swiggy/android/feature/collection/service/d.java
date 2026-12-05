package in.swiggy.android.feature.collection.service;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.widget.grid.dish.first.compose.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48172a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f48174d;

    public /* synthetic */ d(String str, String str2, String str3) {
        this.f48172a = 2;
        this.b = str;
        this.f48173c = str2;
        this.f48174d = str3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f48172a;
        n nVar = n.b;
        String str = this.f48174d;
        String str2 = this.f48173c;
        String str3 = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l.f(3072, i0Var, n2.g(nVar, 200.0f), this.b, this.f48173c, this.f48174d);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    l.f(3072, i0Var2, n2.g(nVar, 200.0f), this.b, this.f48173c, this.f48174d);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                int iIntValue3 = num.intValue();
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    h0.b(new in.swiggy.android.track.addressUpdate.models.a(str3, str2, str), i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case 3:
                num.getClass();
                t.d(str3, str2, str, mVar, j.t(1));
                break;
            default:
                num.getClass();
                t.d(str3, str2, str, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(String str, String str2, int i2, int i3, String str3) {
        this.f48172a = i3;
        this.b = str;
        this.f48173c = str2;
        this.f48174d = str3;
    }

    public /* synthetic */ d(String str, String str2, String str3, int i2) {
        this.f48172a = i2;
        this.b = str;
        this.f48173c = str2;
        this.f48174d = str3;
    }
}
