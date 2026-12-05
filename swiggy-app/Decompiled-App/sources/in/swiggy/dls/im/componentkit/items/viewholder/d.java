package in.swiggy.dls.im.componentkit.items.viewholder;

import android.view.View;
import com.google.android.exoplayer2.e0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84180a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f84180a = i2;
        this.b = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f84180a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.V();
                break;
            case 1:
                if (fVar.F) {
                    e0 e0Var = fVar.x;
                    if (e0Var != null) {
                        e0Var.v(false);
                    }
                    fVar.F = false;
                } else {
                    fVar.V();
                }
                fVar.W();
                break;
            default:
                fVar.U();
                break;
        }
    }
}
