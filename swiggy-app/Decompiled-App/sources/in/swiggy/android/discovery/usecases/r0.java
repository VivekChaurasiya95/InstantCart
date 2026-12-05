package in.swiggy.android.discovery.usecases;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42956a;
    public final /* synthetic */ v0 b;

    public /* synthetic */ r0(v0 v0Var, int i2) {
        this.f42956a = i2;
        this.b = v0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42956a;
        v0 v0Var = this.b;
        switch (i2) {
            case 0:
                v0Var.f42989h.O4();
                return Unit.f87273a;
            default:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(70, "im_pagination_on_visible_height"), v0Var.f42990i.getValue("im_pagination_on_visible_height")));
        }
    }
}
