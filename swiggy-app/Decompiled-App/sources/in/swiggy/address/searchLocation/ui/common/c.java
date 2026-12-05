package in.swiggy.address.searchLocation.ui.common;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28710a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28714f;

    public /* synthetic */ c(q qVar, boolean z, boolean z2, Function0 function0, boolean z3, int i2) {
        this.f28713e = qVar;
        this.b = z;
        this.f28711c = z2;
        this.f28714f = function0;
        this.f28712d = z3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28710a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                h.d((q) this.f28713e, this.b, this.f28711c, (Function0) this.f28714f, this.f28712d, (m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = j.t(24577);
                t.m((String) this.f28714f, this.b, this.f28711c, this.f28712d, (q) this.f28713e, (m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = j.t(1);
                h0.I(this.b, this.f28711c, this.f28712d, (Function0) this.f28714f, (Function0) this.f28713e, (m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(String str, boolean z, boolean z2, boolean z3, q qVar, int i2) {
        this.f28714f = str;
        this.b = z;
        this.f28711c = z2;
        this.f28712d = z3;
        this.f28713e = qVar;
    }

    public /* synthetic */ c(boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, int i2) {
        this.b = z;
        this.f28711c = z2;
        this.f28712d = z3;
        this.f28714f = function0;
        this.f28713e = function1;
    }
}
