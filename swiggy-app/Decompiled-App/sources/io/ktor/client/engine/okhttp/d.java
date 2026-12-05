package io.ktor.client.engine.okhttp;

import com.newrelic.agent.android.util.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okhttp3.Request;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f85875a;
    public final /* synthetic */ Request.Builder b;

    public d(boolean z, Request.Builder builder) {
        this.f85875a = z;
        this.b = builder;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if (!this.f85875a || !str.equals(Constants.Network.CONTENT_LENGTH_HEADER)) {
            this.b.addHeader(str, str2);
        }
        return Unit.f87273a;
    }
}
