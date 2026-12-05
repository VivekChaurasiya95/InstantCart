package androidx.compose.material3;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6152a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f6153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f6155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f6156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6157g;

    public /* synthetic */ h(float f2, float f3, int i2, int i3, long j2, long j3, q qVar) {
        this.f6156f = qVar;
        this.f6153c = j2;
        this.b = f2;
        this.f6154d = j3;
        this.f6157g = i2;
        this.f6155e = f3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6152a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                i.a(this.b, this.f6155e, this.f6157g, androidx.compose.runtime.j.t(439), this.f6153c, this.f6154d, mVar, this.f6156f);
                break;
            default:
                in.swiggy.android.nux.loginlimit.h.f(this.b, this.f6153c, this.f6154d, this.f6155e, this.f6156f, mVar, androidx.compose.runtime.j.t(this.f6157g | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(float f2, long j2, long j3, float f3, q qVar, int i2) {
        this.b = f2;
        this.f6153c = j2;
        this.f6154d = j3;
        this.f6155e = f3;
        this.f6156f = qVar;
        this.f6157g = i2;
    }
}
