package androidx.compose.material3;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.instamart.discovery.landing.compose.screen.v0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6138a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6142f;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, long j2, int i2, int i3) {
        this.f6138a = i3;
        this.f6140d = obj;
        this.f6141e = obj2;
        this.f6142f = obj3;
        this.b = j2;
        this.f6139c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6138a) {
            case 0:
                ((Integer) obj2).getClass();
                f.a((androidx.compose.ui.graphics.painter.c) this.f6140d, (String) this.f6141e, (q) this.f6142f, this.b, (m) obj, androidx.compose.runtime.j.t(this.f6139c | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                v0.l((in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a) this.f6140d, (Function1) this.f6141e, (Function1) this.f6142f, this.b, (m) obj, androidx.compose.runtime.j.t(this.f6139c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
