package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38759a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f38760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f38762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f38763f;

    public /* synthetic */ u0(String str, h1 h1Var, Function1 function1, String str2, int i2, int i3) {
        this.f38759a = i3;
        this.b = str;
        this.f38760c = h1Var;
        this.f38761d = function1;
        this.f38762e = str2;
        this.f38763f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38759a;
        int i3 = this.f38763f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                e.g(this.b, this.f38760c, this.f38761d, this.f38762e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                e.h(this.b, this.f38760c, this.f38761d, this.f38762e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
