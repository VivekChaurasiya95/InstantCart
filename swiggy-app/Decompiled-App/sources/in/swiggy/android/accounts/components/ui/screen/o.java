package in.swiggy.android.accounts.components.ui.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29562a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ o(int i2, Function1 function1) {
        this.f29562a = i2;
        this.b = function1;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f29562a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(Boolean.valueOf(!((Boolean) obj).booleanValue()));
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function1.invoke(bool);
                break;
            case 2:
                function1.invoke(new Float(kotlin.ranges.r.c(((Number) obj).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f)));
                break;
            default:
                function1.invoke(new Float(((Number) obj).floatValue()));
                break;
        }
        return Unit.f87273a;
    }
}
