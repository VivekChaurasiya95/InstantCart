package in.swiggy.android.composer.common;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37748a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f37749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f37750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f37753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f37754h;

    public /* synthetic */ v(String str, int i2, androidx.compose.ui.graphics.a0 a0Var, long j2, TextColor textColor, Function0 function0, int i3, int i4) {
        this.f37748a = 3;
        this.b = str;
        this.f37753g = i2;
        this.f37751e = a0Var;
        this.f37749c = j2;
        this.f37752f = textColor;
        this.f37750d = function0;
        this.f37754h = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37748a;
        int i3 = this.f37753g;
        Object obj3 = this.f37752f;
        Object obj4 = this.f37751e;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                w.a((androidx.compose.ui.c) obj5, this.f37749c, this.f37750d, (androidx.compose.ui.window.v) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT, this.f37754h);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                w.a((androidx.compose.ui.c) obj5, this.f37749c, this.f37750d, (androidx.compose.ui.window.v) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT2, this.f37754h);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                w.a((androidx.compose.ui.c) obj5, this.f37749c, this.f37750d, (androidx.compose.ui.window.v) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT3, this.f37754h);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(24577);
                in.swiggy.android.widget.menu.header.compose.h0.o((String) obj5, this.f37753g, (androidx.compose.ui.graphics.a0) obj4, this.f37749c, (TextColor) obj3, this.f37750d, (androidx.compose.runtime.m) obj, iT4, this.f37754h);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ v(androidx.compose.ui.c cVar, long j2, Function0 function0, androidx.compose.ui.window.v vVar, androidx.compose.runtime.internal.f fVar, int i2, int i3, int i4) {
        this.f37748a = i4;
        this.b = cVar;
        this.f37749c = j2;
        this.f37750d = function0;
        this.f37751e = vVar;
        this.f37752f = fVar;
        this.f37753g = i2;
        this.f37754h = i3;
    }
}
