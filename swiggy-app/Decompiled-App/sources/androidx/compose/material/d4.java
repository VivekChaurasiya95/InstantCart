package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5528a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f5529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f5530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f5531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f5532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f5533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function2 f5535i;

    public /* synthetic */ d4(boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, long j2, long j3, androidx.compose.runtime.internal.f fVar, int i2) {
        this.b = z;
        this.f5529c = function0;
        this.f5530d = qVar;
        this.f5531e = z2;
        this.f5532f = j2;
        this.f5533g = j3;
        this.f5535i = fVar;
        this.f5534h = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5528a;
        int i3 = this.f5534h;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                j4.b(this.b, this.f5529c, this.f5530d, this.f5531e, this.f5535i, this.f5532f, this.f5533g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                j4.c(this.b, this.f5529c, this.f5530d, this.f5531e, this.f5532f, this.f5533g, (androidx.compose.runtime.internal.f) this.f5535i, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d4(boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, Function2 function2, long j2, long j3, int i2) {
        this.b = z;
        this.f5529c = function0;
        this.f5530d = qVar;
        this.f5531e = z2;
        this.f5535i = function2;
        this.f5532f = j2;
        this.f5533g = j3;
        this.f5534h = i2;
    }
}
