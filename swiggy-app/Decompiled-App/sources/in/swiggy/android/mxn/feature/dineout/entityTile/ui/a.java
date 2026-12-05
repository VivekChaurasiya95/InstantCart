package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58510a;
    public final /* synthetic */ in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e b;

    public /* synthetic */ a(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar, int i2) {
        this.f58510a = i2;
        this.b = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f58510a;
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar = this.b;
        switch (i2) {
            case 0:
                int i3 = EdpEntityMastHeadWidgetItem.f58499j;
                eVar.invoke();
                break;
            default:
                int i4 = EntityMastHeadWidgetItem.C;
                eVar.invoke();
                break;
        }
    }
}
