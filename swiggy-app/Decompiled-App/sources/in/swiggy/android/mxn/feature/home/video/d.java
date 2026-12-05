package in.swiggy.android.mxn.feature.home.video;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.runtime.h1;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import in.swiggy.android.widget.animated.carousel.compose.kit.i;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements com.google.android.exoplayer2.analytics.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59072a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f59072a = i2;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.analytics.c
    public final void onLoadCompleted(com.google.android.exoplayer2.analytics.a aVar, u uVar, c0 c0Var) {
        int i2 = this.f59072a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Map map = uVar.b;
                map.getClass();
                Uri uri = uVar.f18919a;
                uri.getClass();
                f fVar = (f) obj;
                in.swiggy.android.commonsFeature.utils.b.c(map, uri, uVar.f18920c, fVar.f59076d, fVar.q, fVar.r, null);
                break;
            case 1:
                Map map2 = uVar.b;
                map2.getClass();
                Uri uri2 = uVar.f18919a;
                uri2.getClass();
                in.swiggy.android.mxn.feature.reels.b bVar = (in.swiggy.android.mxn.feature.reels.b) obj;
                in.swiggy.android.commonsFeature.utils.b.c(map2, uri2, uVar.f18920c, bVar.I, bVar.P, bVar.Q, null);
                break;
            default:
                Function1 function1 = (Function1) ((h1) obj).getValue();
                Map map3 = uVar.b;
                map3.getClass();
                String string = uVar.f18919a.toString();
                string.getClass();
                function1.invoke(new i(map3, string, uVar.f18920c, null));
                break;
        }
    }

    @Override // com.google.android.exoplayer2.analytics.c
    public final void onLoadError(com.google.android.exoplayer2.analytics.a aVar, u uVar, c0 c0Var, IOException iOException, boolean z) {
        int i2 = this.f59072a;
        Object obj = this.b;
        iOException.getClass();
        switch (i2) {
            case 0:
                Map map = uVar.b;
                map.getClass();
                Uri uri = uVar.f18919a;
                uri.getClass();
                long j2 = uVar.f18920c;
                f fVar = (f) obj;
                SharedPreferences sharedPreferences = fVar.f59076d;
                in.swiggy.android.repositories.interfaces.b bVar = fVar.q;
                in.swiggy.android.analytics.newrelic.b bVar2 = fVar.r;
                HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException = iOException instanceof HttpDataSource$InvalidResponseCodeException ? (HttpDataSource$InvalidResponseCodeException) iOException : null;
                in.swiggy.android.commonsFeature.utils.b.c(map, uri, j2, sharedPreferences, bVar, bVar2, httpDataSource$InvalidResponseCodeException != null ? Integer.valueOf(httpDataSource$InvalidResponseCodeException.b) : null);
                break;
            case 1:
                in.swiggy.android.mxn.feature.reels.b bVar3 = (in.swiggy.android.mxn.feature.reels.b) obj;
                in.swiggy.android.discovery.b.x(bVar3.f59119e, true);
                Map map2 = uVar.b;
                map2.getClass();
                Uri uri2 = uVar.f18919a;
                uri2.getClass();
                long j3 = uVar.f18920c;
                SharedPreferences sharedPreferences2 = bVar3.I;
                in.swiggy.android.repositories.interfaces.b bVar4 = bVar3.P;
                in.swiggy.android.analytics.newrelic.b bVar5 = bVar3.Q;
                HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException2 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? (HttpDataSource$InvalidResponseCodeException) iOException : null;
                in.swiggy.android.commonsFeature.utils.b.c(map2, uri2, j3, sharedPreferences2, bVar4, bVar5, httpDataSource$InvalidResponseCodeException2 != null ? Integer.valueOf(httpDataSource$InvalidResponseCodeException2.b) : null);
                break;
            default:
                Function1 function1 = (Function1) ((h1) obj).getValue();
                Map map3 = uVar.b;
                map3.getClass();
                String string = uVar.f18919a.toString();
                string.getClass();
                long j4 = uVar.f18920c;
                HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException3 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? (HttpDataSource$InvalidResponseCodeException) iOException : null;
                function1.invoke(new i(map3, string, j4, httpDataSource$InvalidResponseCodeException3 != null ? Integer.valueOf(httpDataSource$InvalidResponseCodeException3.b) : null));
                break;
        }
    }
}
