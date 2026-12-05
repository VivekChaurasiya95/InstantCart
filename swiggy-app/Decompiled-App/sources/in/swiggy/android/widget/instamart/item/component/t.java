package in.swiggy.android.widget.instamart.item.component;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74100a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.im.componentkit.items.g0 f74101c;

    public /* synthetic */ t(boolean z, in.swiggy.dls.im.componentkit.items.g0 g0Var, int i2) {
        this.f74100a = i2;
        this.b = z;
        this.f74101c = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        int i2 = this.f74100a;
        in.swiggy.dls.im.componentkit.items.g0 g0Var = this.f74101c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                int i3 = OpenFullItemV3Component.f73821l;
                if (z && (str = g0Var.f83833g) != null) {
                    g0Var.f83834h.invoke(str);
                    break;
                }
                break;
            default:
                int i4 = OpenItemV3Component.n;
                if (z && (str2 = g0Var.f83833g) != null) {
                    g0Var.f83834h.invoke(str2);
                    break;
                }
                break;
        }
    }
}
