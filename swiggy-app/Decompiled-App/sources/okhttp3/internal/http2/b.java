package okhttp3.internal.http2;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88803a;
    public final /* synthetic */ Http2Connection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f88804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ErrorCode f88805d;

    public /* synthetic */ b(Http2Connection http2Connection, int i2, ErrorCode errorCode, int i3) {
        this.f88803a = i3;
        this.b = http2Connection;
        this.f88804c = i2;
        this.f88805d = errorCode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f88803a;
        ErrorCode errorCode = this.f88805d;
        int i3 = this.f88804c;
        Http2Connection http2Connection = this.b;
        switch (i2) {
            case 0:
                return Http2Connection.writeSynResetLater$lambda$0(http2Connection, i3, errorCode);
            default:
                return Http2Connection.pushResetLater$lambda$0(http2Connection, i3, errorCode);
        }
    }
}
