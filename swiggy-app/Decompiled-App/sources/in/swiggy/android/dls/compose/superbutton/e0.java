package in.swiggy.android.dls.compose.superbutton;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44493a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f44494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f44495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f44496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f44497f;

    public /* synthetic */ e0(y yVar, String str, String str2, boolean z, int i2, int i3) {
        this.f44493a = i3;
        this.b = yVar;
        this.f44494c = str;
        this.f44495d = str2;
        this.f44496e = z;
        this.f44497f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44493a) {
            case 0:
                ((Integer) obj2).intValue();
                coil3.network.g.p(this.b, this.f44494c, this.f44495d, this.f44496e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f44497f | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                coil3.network.g.i(this.b, this.f44494c, this.f44495d, this.f44496e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f44497f | 1));
                break;
        }
        return Unit.f87273a;
    }
}
