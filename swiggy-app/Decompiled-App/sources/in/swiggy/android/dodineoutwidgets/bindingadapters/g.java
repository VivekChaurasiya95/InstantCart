package in.swiggy.android.dodineoutwidgets.bindingadapters;

import android.view.View;
import android.widget.LinearLayout;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46543a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f46544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f46545d;

    public /* synthetic */ g(LinearLayout linearLayout, LinearLayout linearLayout2, List list, int i2) {
        this.f46543a = i2;
        this.b = linearLayout;
        this.f46544c = linearLayout2;
        this.f46545d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f46543a;
        List list = this.f46545d;
        LinearLayout linearLayout = this.f46544c;
        switch (i2) {
            case 0:
                if (org.slf4j.helpers.g.k(linearLayout) > 0) {
                    org.slf4j.helpers.g.l(linearLayout, list);
                }
                break;
            default:
                if (org.slf4j.helpers.g.k(linearLayout) > 0) {
                    org.slf4j.helpers.g.m(linearLayout, list);
                }
                break;
        }
    }
}
