package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter;

import android.view.View;
import androidx.recyclerview.widget.v0;
import com.google.android.exoplayer2.ui.g0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82630a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f82631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f82632d;

    public /* synthetic */ f(v0 v0Var, int i2, int i3, int i4) {
        this.f82630a = i4;
        this.f82632d = v0Var;
        this.b = i2;
        this.f82631c = i3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        int i2 = this.f82630a;
        int i3 = this.f82631c;
        int i4 = this.b;
        v0 v0Var = this.f82632d;
        switch (i2) {
            case 0:
                i iVar = (i) v0Var;
                int i5 = iVar.f82637f;
                iVar.f82637f = i4;
                iVar.i(i5);
                iVar.i(i4);
                iVar.f82636e.invoke(Integer.valueOf(i3));
                break;
            default:
                g0 g0Var = (g0) v0Var;
                int i6 = g0Var.f19407e;
                g0Var.f19407e = i4;
                g0Var.i(i6);
                g0Var.i(i4);
                ((in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.b) g0Var.f19409g).invoke(Integer.valueOf(i3));
                break;
        }
    }
}
