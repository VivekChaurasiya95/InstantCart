package in.swiggy.android.composer.feature.itemPass;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.accounts.utils.b;
import in.swiggy.android.composer.feature.landing.plan.benefittracker.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37899a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f37901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f37902e;

    public /* synthetic */ a(int i2, int i3, String str, String str2, Function0 function0, Function0 function1) {
        this.f37899a = i3;
        this.b = str;
        this.f37900c = str2;
        this.f37901d = function0;
        this.f37902e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37899a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                b.a(this.b, this.f37900c, this.f37901d, this.f37902e, (m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = j.t(7);
                e.c(this.b, this.f37900c, this.f37901d, this.f37902e, (m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
