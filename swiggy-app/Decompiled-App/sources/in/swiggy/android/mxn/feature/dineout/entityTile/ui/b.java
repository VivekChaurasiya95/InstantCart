package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58511a;
    public final /* synthetic */ in.swiggy.dls.componentkit.rdpmasthead.datamodels.b b;

    public /* synthetic */ b(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar, int i2) {
        this.f58511a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58511a;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.b;
        switch (i2) {
            case 0:
                int i3 = EdpEntityMastHeadWidgetItem.f58499j;
                bVar.B.invoke();
                break;
            default:
                int i4 = EntityMastHeadWidgetItem.C;
                bVar.B.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
