package in.swiggy.android.widget.collection.masthead.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.dish.dishviewmodels.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69496a;
    public final /* synthetic */ in.swiggy.android.widget.collection.masthead.compose.kit.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f69497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69498d;

    public /* synthetic */ a(in.swiggy.android.widget.collection.masthead.compose.kit.a aVar, q qVar, int i2, int i3) {
        this.f69496a = i3;
        this.b = aVar;
        this.f69497c = qVar;
        this.f69498d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69496a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h0.e(this.b, this.f69497c, mVar, j.t(this.f69498d | 1));
                break;
            default:
                h0.g(this.b, this.f69497c, mVar, j.t(this.f69498d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
