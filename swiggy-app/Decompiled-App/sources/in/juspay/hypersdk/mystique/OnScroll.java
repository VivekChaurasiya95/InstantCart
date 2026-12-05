package in.juspay.hypersdk.mystique;

import android.widget.AbsListView;
import androidx.compose.ui.unit.a;
import in.juspay.hypersdk.core.DuiCallback;

/* JADX INFO: loaded from: classes5.dex */
public class OnScroll implements AbsListView.OnScrollListener {
    private final DuiCallback duiCallback;
    private String scrollCallback;
    private String scrollChangeCallback;

    public OnScroll(DuiCallback duiCallback) {
        this.duiCallback = duiCallback;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        DuiCallback duiCallback = this.duiCallback;
        StringBuilder sb = new StringBuilder("window.callUICallback('");
        a.y(sb, this.scrollCallback, "','", i2, ",");
        duiCallback.addJsToWebView(a.h(i3, i4, ",", "');", sb));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i2) {
        this.duiCallback.addJsToWebView("window.callUICallback('" + this.scrollChangeCallback + "'," + i2 + ");");
    }

    public void setScrollCallback(String str) {
        this.scrollCallback = str;
    }

    public void setScrollChangeCallback(String str) {
        this.scrollChangeCallback = str;
    }
}
