package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58512a;
    public final /* synthetic */ in.swiggy.dls.componentkit.rdpmasthead.datamodels.b b;

    public /* synthetic */ c(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar, int i2) {
        this.f58512a = i2;
        this.b = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f58512a;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.b;
        switch (i2) {
            case 0:
                int i3 = EdpEntityMastHeadWidgetItem.f58499j;
                bVar.A.invoke(bVar.G.f81632d);
                break;
            case 1:
                int i4 = EdpEntityMastHeadWidgetItem.f58499j;
                bVar.A.invoke(bVar.F.f81632d);
                break;
            case 2:
                int i5 = EntityMastHeadWidgetItem.C;
                bVar.A.invoke(bVar.G.f81632d);
                break;
            default:
                int i6 = EntityMastHeadWidgetItem.C;
                bVar.A.invoke(bVar.F.f81632d);
                break;
        }
    }
}
