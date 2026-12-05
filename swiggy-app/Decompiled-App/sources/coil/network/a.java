package coil.network;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;
import okio.i0;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f13301a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers f13305f;

    public a(k0 k0Var) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f13301a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<CacheControl>() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CacheControl.INSTANCE.parse(this.b.f13305f);
            }
        });
        this.b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<MediaType>() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str = this.b.f13305f.get(Constants.Network.CONTENT_TYPE_HEADER);
                if (str == null) {
                    return null;
                }
                return MediaType.INSTANCE.parse(str);
            }
        });
        this.f13302c = Long.parseLong(k0Var.z(Long.MAX_VALUE));
        this.f13303d = Long.parseLong(k0Var.z(Long.MAX_VALUE));
        int i2 = 0;
        this.f13304e = Integer.parseInt(k0Var.z(Long.MAX_VALUE)) > 0;
        int i3 = Integer.parseInt(k0Var.z(Long.MAX_VALUE));
        Headers.Builder builder = new Headers.Builder();
        while (i2 < i3) {
            i2++;
            builder.add(k0Var.z(Long.MAX_VALUE));
        }
        this.f13305f = builder.build();
    }

    public final void a(i0 i0Var) {
        i0Var.e0(this.f13302c);
        i0Var.writeByte(10);
        i0Var.e0(this.f13303d);
        i0Var.writeByte(10);
        i0Var.e0(this.f13304e ? 1L : 0L);
        i0Var.writeByte(10);
        Headers headers = this.f13305f;
        i0Var.e0(headers.size());
        i0Var.writeByte(10);
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            i0Var.L(headers.name(i2));
            i0Var.L(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            i0Var.L(headers.value(i2));
            i0Var.writeByte(10);
        }
    }

    public a(Response response) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f13301a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<CacheControl>() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CacheControl.INSTANCE.parse(this.b.f13305f);
            }
        });
        this.b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<MediaType>() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str = this.b.f13305f.get(Constants.Network.CONTENT_TYPE_HEADER);
                if (str == null) {
                    return null;
                }
                return MediaType.INSTANCE.parse(str);
            }
        });
        this.f13302c = response.getSentRequestAtMillis();
        this.f13303d = response.getReceivedResponseAtMillis();
        this.f13304e = response.getHandshake() != null;
        this.f13305f = response.getHeaders();
    }
}
