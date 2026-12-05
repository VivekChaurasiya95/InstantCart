package in.swiggy.android.feature.userConsent.ui;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50552a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f50553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f50554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f50555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f50556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f50557g;

    public /* synthetic */ e(String str, String str2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i2, int i3) {
        this.f50552a = i3;
        this.b = str;
        this.f50553c = str2;
        this.f50554d = function0;
        this.f50555e = function1;
        this.f50556f = function2;
        this.f50557g = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50552a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                h.g(this.b, this.f50553c, this.f50554d, this.f50555e, this.f50556f, this.f50557g, (m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = j.t(1);
                h.h(this.b, this.f50553c, this.f50554d, this.f50555e, this.f50556f, this.f50557g, (m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
