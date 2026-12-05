package in.swiggy.android.composer.feature.landing.floatingbottom;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.discovery.services.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37903a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f37907f;

    public /* synthetic */ a(int i2, String str, String str2, String str3, String str4, String str5) {
        this.b = str;
        this.f37904c = str2;
        this.f37905d = str3;
        this.f37906e = str4;
        this.f37907f = str5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37903a) {
            case 0:
                ((Integer) obj2).getClass();
                b0.k(this.b, this.f37904c, this.f37905d, this.f37906e, this.f37907f, (m) obj, j.t(1));
                break;
            default:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b0.k(this.b, this.f37904c, this.f37905d, this.f37906e, this.f37907f, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5) {
        this.b = str;
        this.f37904c = str2;
        this.f37905d = str3;
        this.f37906e = str4;
        this.f37907f = str5;
    }
}
