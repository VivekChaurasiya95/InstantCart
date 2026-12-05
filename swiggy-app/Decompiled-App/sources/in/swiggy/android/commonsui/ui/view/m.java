package in.swiggy.android.commonsui.ui.view;

import androidx.activity.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorizontalTextLayout f32518a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f32520d;

    public /* synthetic */ m(HorizontalTextLayout horizontalTextLayout, long j2, int i2, j jVar) {
        this.f32518a = horizontalTextLayout;
        this.b = j2;
        this.f32519c = i2;
        this.f32520d = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HorizontalTextLayout horizontalTextLayout = this.f32518a;
        if (horizontalTextLayout.f32467f) {
            return Unit.f87273a;
        }
        horizontalTextLayout.f32463a.postDelayed(new q(horizontalTextLayout, this.f32519c, this.f32520d, 10), this.b);
        return Unit.f87273a;
    }
}
