package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.view.MenuItem;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4651a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y(Object obj, int i2) {
        this.f4651a = i2;
        this.b = obj;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
        int i2 = this.f4651a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                z.a((RemoteAction) obj);
                return true;
            case 1:
                menuItem.getClass();
                ((Function0) ((Map.Entry) obj).getValue()).invoke();
                return true;
            default:
                menuItem.getClass();
                com.bumptech.glide.f.g((in.swiggy.android.commonapp.search.compose.result.overlays.m) obj);
                return false;
        }
    }
}
