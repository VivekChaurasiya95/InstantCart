package in.swiggy.android.feature.explicitSignals.helpers;

import in.swiggy.android.foodcommons.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48662a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f48662a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f48662a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mndutils.explicitSignals.helpers.a aVar = dVar.f48672j;
                if (aVar != null) {
                    aVar.B1();
                }
                break;
            case 1:
                dVar.m(dVar.f48668f.getString(i.unhide_error_message));
                break;
            default:
                dVar.m(dVar.f48668f.getString(i.undo_hide_error_message));
                break;
        }
        return Unit.f87273a;
    }
}
