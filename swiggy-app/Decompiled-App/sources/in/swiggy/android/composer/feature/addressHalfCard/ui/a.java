package in.swiggy.android.composer.feature.addressHalfCard.ui;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.widget.grid.compose.f;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37798a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f37800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37801e;

    public /* synthetic */ a(boolean z, Function0 function0, boolean z2, int i2) {
        this.b = z;
        this.f37800d = function0;
        this.f37799c = z2;
        this.f37801e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37798a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                o.a(j.t(this.f37801e | 1), mVar, this.f37800d, this.b, this.f37799c);
                break;
            default:
                f.j(j.t(this.f37801e | 1), mVar, this.f37800d, this.b, this.f37799c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(boolean z, boolean z2, Function0 function0, int i2) {
        this.b = z;
        this.f37799c = z2;
        this.f37800d = function0;
        this.f37801e = i2;
    }
}
