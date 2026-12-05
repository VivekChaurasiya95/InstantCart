package in.swiggy.android.instamartcommons.imReels.player;

import android.content.SharedPreferences;
import android.net.Uri;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements com.google.android.exoplayer2.analytics.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f55194a;
    public final /* synthetic */ in.swiggy.android.repositories.interfaces.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.newrelic.b f55195c;

    public c(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2) {
        this.f55194a = sharedPreferences;
        this.b = bVar;
        this.f55195c = bVar2;
    }

    @Override // com.google.android.exoplayer2.analytics.c
    public final void onLoadCompleted(com.google.android.exoplayer2.analytics.a aVar, u uVar, c0 c0Var) {
        Map map = uVar.b;
        map.getClass();
        Uri uri = uVar.f18919a;
        uri.getClass();
        in.swiggy.android.commonsFeature.utils.b.c(map, uri, uVar.f18920c, this.f55194a, this.b, this.f55195c, null);
    }

    @Override // com.google.android.exoplayer2.analytics.c
    public final void onLoadError(com.google.android.exoplayer2.analytics.a aVar, u uVar, c0 c0Var, IOException iOException, boolean z) {
        iOException.getClass();
        Map map = uVar.b;
        map.getClass();
        Uri uri = uVar.f18919a;
        uri.getClass();
        long j2 = uVar.f18920c;
        HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException = iOException instanceof HttpDataSource$InvalidResponseCodeException ? (HttpDataSource$InvalidResponseCodeException) iOException : null;
        in.swiggy.android.commonsFeature.utils.b.c(map, uri, j2, this.f55194a, this.b, this.f55195c, httpDataSource$InvalidResponseCodeException != null ? Integer.valueOf(httpDataSource$InvalidResponseCodeException.b) : null);
    }
}
