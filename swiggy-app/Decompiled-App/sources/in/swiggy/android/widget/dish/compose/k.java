package in.swiggy.android.widget.dish.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70835a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f70836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f70837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70838e;

    public /* synthetic */ k(String str, boolean z, Function0 function0, int i2, int i3) {
        this.f70835a = i3;
        this.b = str;
        this.f70836c = z;
        this.f70837d = function0;
        this.f70838e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70835a;
        int i3 = this.f70838e;
        Function0 function0 = this.f70837d;
        boolean z = this.f70836c;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t.A(str, z, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                in.swiggy.android.feature.fingerprint.e.j(str, z, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
