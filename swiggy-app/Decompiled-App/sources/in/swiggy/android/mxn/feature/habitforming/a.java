package in.swiggy.android.mxn.feature.habitforming;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58879a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f58879a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58879a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.commonsui.utils.recyclerview.a((int) in.swiggy.android.utils.k.d(6.0f, bVar.S3()));
            default:
                bVar.B.f(false);
                return Unit.f87273a;
        }
    }
}
