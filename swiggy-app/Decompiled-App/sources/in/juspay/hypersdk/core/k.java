package in.juspay.hypersdk.core;

import android.view.MenuItem;
import android.widget.PopupMenu;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements PopupMenu.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27616a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27617c;

    public /* synthetic */ k(String str, int i2, Object obj) {
        this.f27616a = i2;
        this.f27617c = obj;
        this.b = str;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i2 = this.f27616a;
        String str = this.b;
        Object obj = this.f27617c;
        switch (i2) {
            case 0:
                return ((AndroidInterface) obj).lambda$showPopup$16(str, menuItem);
            default:
                return ((InflateView) obj).lambda$parseKeys$11(str, menuItem);
        }
    }
}
