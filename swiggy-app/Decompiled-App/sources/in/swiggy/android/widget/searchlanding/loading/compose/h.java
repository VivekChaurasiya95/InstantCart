package in.swiggy.android.widget.searchlanding.loading.compose;

import com.airbnb.lottie.compose.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78152a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f78153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f78155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f78156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f78157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f78158h;

    public /* synthetic */ h(s sVar, String str, boolean z, int i2, String str2, Function1 function1, int i3, int i4) {
        this.f78152a = i4;
        this.b = sVar;
        this.f78153c = str;
        this.f78154d = z;
        this.f78155e = i2;
        this.f78156f = str2;
        this.f78157g = function1;
        this.f78158h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78152a;
        int i3 = this.f78158h;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                j.g(this.b, this.f78153c, this.f78154d, this.f78155e, this.f78156f, this.f78157g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.loading.compose.l.g(this.b, this.f78153c, this.f78154d, this.f78155e, this.f78156f, this.f78157g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
