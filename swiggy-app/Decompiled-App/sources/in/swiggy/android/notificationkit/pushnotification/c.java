package in.swiggy.android.notificationkit.pushnotification;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import androidx.core.app.s0;
import androidx.core.app.w;
import androidx.core.app.x;
import androidx.core.app.z;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends b {
    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public z d(Context context, in.swiggy.android.notificationkit.models.d dVar, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        s0 s0Var;
        context.getClass();
        pendingIntent.getClass();
        z zVar = new z(context, b(dVar.f60398h));
        zVar.f9697j = g();
        Bitmap bitmapO = dVar.f60395e;
        String str = dVar.f60394d;
        String str2 = dVar.f60393c;
        boolean z = false;
        if (bitmapO != null) {
            w wVar = new w();
            wVar.b = z.d(str2);
            wVar.f9666c = z.d(Html.fromHtml(str, 0).toString());
            wVar.f9667d = true;
            wVar.f9675e = IconCompat.d(bitmapO);
            wVar.f9676f = null;
            wVar.f9677g = true;
            s0Var = wVar;
        } else {
            x xVar = new x(z);
            xVar.b = z.d(str2);
            xVar.f9683f = z.d(str);
            s0Var = xVar;
        }
        zVar.p(s0Var);
        long jH = h();
        Notification notification = zVar.C;
        notification.when = jH;
        zVar.f9692e = z.d(str2);
        zVar.f9693f = z.d(str);
        zVar.q(str2);
        zVar.f9694g = pendingIntent;
        notification.deleteIntent = pendingIntent2;
        notification.icon = ((Number) this.f60404a.getF87262a()).intValue();
        zVar.v = dVar.f60397g;
        if (bitmapO == null) {
            bitmapO = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.o(context);
        }
        zVar.k(bitmapO);
        zVar.j(16, true);
        zVar.o(dVar.f60396f);
        return zVar;
    }

    public abstract int g();

    public long h() {
        return 0L;
    }
}
