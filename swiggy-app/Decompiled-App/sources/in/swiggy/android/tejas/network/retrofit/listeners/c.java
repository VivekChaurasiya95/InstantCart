package in.swiggy.android.tejas.network.retrofit.listeners;

import android.content.SharedPreferences;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.network.retrofit.utils.g;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.Call;
import okhttp3.EventListener;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements EventListener.Factory {

    @NotNull
    private final in.swiggy.android.tejas.network.retrofit.utils.b logger;

    @NotNull
    private final AtomicLong nextSequence;

    public c(in.swiggy.android.tejas.network.retrofit.utils.b bVar) {
        bVar.getClass();
        this.logger = bVar;
        this.nextSequence = new AtomicLong(1L);
    }

    @Override // okhttp3.EventListener.Factory
    public final EventListener create(Call call) {
        boolean zBooleanValue;
        call.getClass();
        in.swiggy.android.network.c cVar = (in.swiggy.android.network.c) this.logger;
        Boolean bool = cVar.f60196d;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            SharedPreferences sharedPreferences = cVar.f60194a;
            sharedPreferences.getClass();
            boolean zT = v.t(sharedPreferences, "request_event_tracking_enabled", "true");
            cVar.f60196d = Boolean.valueOf(zT);
            zBooleanValue = zT;
        }
        return zBooleanValue ? new b(new g(this.nextSequence.getAndIncrement(), call.request().getUrl().getUrl()), this.logger) : EventListener.NONE;
    }
}
