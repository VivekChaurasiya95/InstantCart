package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4606a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4607c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f4606a = i2;
        this.b = obj;
        this.f4607c = obj2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
        int i2 = this.f4606a;
        Object obj = this.f4607c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.foundation.text.contextmenu.data.d) obj2).f4588d.invoke(((f) obj).f4608a);
                break;
            default:
                com.google.android.gms.common.wrappers.b.d((Context) obj2, (TextClassification) obj);
                break;
        }
        return true;
    }
}
