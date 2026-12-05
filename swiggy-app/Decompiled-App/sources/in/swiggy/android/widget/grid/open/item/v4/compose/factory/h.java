package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72522a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f72522a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72522a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Unit unit = Unit.f87273a;
                ((kotlinx.coroutines.channels.m) ((kotlinx.coroutines.channels.n) obj)).g(unit);
                return unit;
            case 1:
                in.swiggy.android.imCart.customisation.b.f52160c.remove((h) obj);
                return Unit.f87273a;
            default:
                String strT = com.facebook.appevents.j.T(((a0) obj).f72494c.getValue("im_price_first_item_config"), com.facebook.appevents.j.T("{\"minItemWidth\":0,\"largerAddButtonWidthThreshold\":999}", ""));
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                Object objB = null;
                if (strT != null && !StringsKt.T(strT)) {
                    try {
                        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        objB = rVar2.b(strT, okio.b0.f(rVar2.b, kotlin.jvm.internal.q.c(in.swiggy.android.widget.instamart.item.utils.f.class)));
                    } catch (Throwable th) {
                        in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    }
                    break;
                }
                in.swiggy.android.widget.instamart.item.utils.f fVar = (in.swiggy.android.widget.instamart.item.utils.f) objB;
                return fVar == null ? new in.swiggy.android.widget.instamart.item.utils.f() : fVar;
        }
    }
}
