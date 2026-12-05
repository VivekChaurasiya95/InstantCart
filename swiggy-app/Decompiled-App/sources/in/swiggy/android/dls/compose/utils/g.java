package in.swiggy.android.dls.compose.utils;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44957a = 0;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f44958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f44959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f44961f;

    public /* synthetic */ g(int i2, q qVar, long j2, long j3, Function0 function0, int i3) {
        this.f44960e = i2;
        this.f44961f = qVar;
        this.b = j2;
        this.f44958c = j3;
        this.f44959d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44957a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(7);
                h.a(this.f44960e, (q) this.f44961f, this.b, this.f44958c, this.f44959d, (m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.transition.h.s((String) this.f44961f, this.b, this.f44958c, this.f44959d, (m) obj, j.t(this.f44960e | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(String str, long j2, long j3, Function0 function0, int i2) {
        this.f44961f = str;
        this.b = j2;
        this.f44958c = j3;
        this.f44959d = function0;
        this.f44960e = i2;
    }
}
