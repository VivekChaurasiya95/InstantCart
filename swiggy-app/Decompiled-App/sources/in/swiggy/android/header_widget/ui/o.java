package in.swiggy.android.header_widget.ui;

import androidx.compose.runtime.y2;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51903a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i2) {
        this.f51903a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51903a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Float.valueOf(q.j((y2) obj));
            case 1:
                ((Function0) obj).invoke();
                return Unit.f87273a;
            default:
                ((Function1) obj).invoke(CollapseReason.AUTO_COLLAPSE);
                return Unit.f87273a;
        }
    }
}
