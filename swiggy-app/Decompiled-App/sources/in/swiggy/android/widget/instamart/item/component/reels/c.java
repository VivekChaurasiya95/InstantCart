package in.swiggy.android.widget.instamart.item.component.reels;

import android.app.Application;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f74030a;
    public final Lazy b;

    public c(Application application) {
        application.getClass();
        this.f74030a = application.getApplicationContext();
        this.b = LazyKt.lazy(new b(this, 0));
    }
}
