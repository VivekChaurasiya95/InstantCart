package in.swiggy.android.compose.search.suggestion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37598a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37599c;

    public /* synthetic */ s(Object obj, long j2, int i2) {
        this.f37598a = i2;
        this.f37599c = obj;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        int i2 = this.f37598a;
        long j2 = this.b;
        Object obj = this.f37599c;
        switch (i2) {
            case 0:
                u uVar = (u) obj;
                if (!uVar.A) {
                    r rVar = uVar.z;
                    o oVar = rVar instanceof o ? (o) rVar : null;
                    if (oVar != null && oVar.f37595a == j2 && uVar.l() && (str = uVar.t) != null && (str2 = uVar.u) != null) {
                        uVar.b(str, str2, null, false, SearchSuggestionRequestOrigin.Retry);
                    }
                }
                return Unit.f87273a;
            default:
                return Long.valueOf(RealWebSocket.initReaderAndWriter$lambda$0$0((RealWebSocket) obj, j2));
        }
    }
}
