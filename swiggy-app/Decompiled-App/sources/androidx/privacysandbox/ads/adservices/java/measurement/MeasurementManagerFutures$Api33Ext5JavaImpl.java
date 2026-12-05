package androidx.privacysandbox.ads.adservices.java.measurement;

import _COROUTINE.a;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.b;
import androidx.privacysandbox.ads.adservices.measurement.c;
import androidx.privacysandbox.ads.adservices.measurement.d;
import com.google.common.util.concurrent.j;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class MeasurementManagerFutures$Api33Ext5JavaImpl extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f11301e;

    public MeasurementManagerFutures$Api33Ext5JavaImpl(b bVar) {
        this.f11301e = bVar;
    }

    @Override // _COROUTINE.a
    @NotNull
    public j C(@NotNull Uri uri) {
        uri.getClass();
        return androidx.privacysandbox.ads.adservices.java.internal.a.a(n.e(n.a(o0.f88175a), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1(this, uri, null), 3));
    }

    @NotNull
    public j N(@NotNull androidx.privacysandbox.ads.adservices.measurement.a aVar) {
        throw null;
    }

    @NotNull
    public j O(@NotNull Uri uri, InputEvent inputEvent) {
        uri.getClass();
        return androidx.privacysandbox.ads.adservices.java.internal.a.a(n.e(n.a(o0.f88175a), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1(this, uri, inputEvent, null), 3));
    }

    @NotNull
    public j P(@NotNull c cVar) {
        throw null;
    }

    @NotNull
    public j Q(@NotNull d dVar) {
        throw null;
    }

    @Override // _COROUTINE.a
    @NotNull
    public j s() {
        return androidx.privacysandbox.ads.adservices.java.internal.a.a(n.e(n.a(o0.f88175a), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1(this, null), 3));
    }
}
