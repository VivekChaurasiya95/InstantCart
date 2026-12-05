package in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility;

import android.content.SharedPreferences;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.swiggylynx.plugin.payment.commonutil.b {

    @NotNull
    public static final a Companion = new a();
    public final in.swiggy.android.swiggylynx.ui.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f65462d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(io.reactivex.disposables.a aVar, in.swiggy.android.swiggylynx.ui.c cVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences) {
        super(bVar);
        aVar.getClass();
        bVar.getClass();
        this.b = cVar;
        this.f65461c = bVar;
    }

    public final void b(Map map) {
        map.put("event_source", "event_source_sdk");
        a(map);
    }
}
