package in.swiggy.android.composer.feature.landing.plan;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.widget.grid.dish.first.compose.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37918a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37921e;

    public /* synthetic */ a(q qVar, String str, String str2, String str3, int i2) {
        this.f37918a = 1;
        this.b = qVar;
        this.f37919c = str;
        this.f37920d = str2;
        this.f37921e = str3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37918a) {
            case 0:
                ((Integer) obj2).getClass();
                l.f(j.t(3073), (m) obj, this.b, this.f37919c, this.f37920d, this.f37921e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                h0.a(j.t(1), (m) obj, this.b, this.f37919c, this.f37920d, this.f37921e);
                break;
            default:
                ((Integer) obj2).getClass();
                z.e(j.t(1), (m) obj, this.b, this.f37919c, this.f37920d, this.f37921e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(String str, String str2, String str3, q qVar, int i2, int i3) {
        this.f37918a = i3;
        this.f37919c = str;
        this.f37920d = str2;
        this.f37921e = str3;
        this.b = qVar;
    }
}
