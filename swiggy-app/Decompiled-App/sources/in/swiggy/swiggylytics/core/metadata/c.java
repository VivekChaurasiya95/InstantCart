package in.swiggy.swiggylytics.core.metadata;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85606a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f85607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f85608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f85609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f85610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f85611g;

    public /* synthetic */ c(String str, long j2, int i2, int i3, int i4, String str2, int i5) {
        this.f85606a = i5;
        this.b = str;
        this.f85607c = j2;
        this.f85608d = i2;
        this.f85609e = i3;
        this.f85610f = i4;
        this.f85611g = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2 = this.f85606a;
        String str = this.f85611g;
        int i3 = this.f85610f;
        int i4 = this.f85609e;
        int i5 = this.f85608d;
        long j2 = this.f85607c;
        String str2 = this.b;
        switch (i2) {
            case 0:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("UPDATE event_meta SET persist_count = persist_count + 1, first_reason = COALESCE(first_reason, ?), last_reason = ?, first_persisted_at = CASE WHEN first_persisted_at = 0 THEN ? ELSE first_persisted_at END, last_persisted_at = ?, network_attempt_count = network_attempt_count + ?, network_failure_count = network_failure_count + ?, http_attempt_count = http_attempt_count + ? WHERE event_id = ?");
                try {
                    cVarU1.y(1, str2);
                    cVarU1.y(2, str2);
                    cVarU1.b(3, j2);
                    cVarU1.b(4, j2);
                    cVarU1.b(5, i5);
                    cVarU1.b(6, i4);
                    cVarU1.b(7, i3);
                    cVarU1.y(8, str);
                    cVarU1.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU1.close();
                }
            case 1:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("UPDATE event_meta SET persist_count = persist_count + 1, first_reason = COALESCE(first_reason, ?), last_reason = ?, first_persisted_at = CASE WHEN first_persisted_at = 0 THEN ? ELSE first_persisted_at END, last_persisted_at = ?, network_attempt_count = network_attempt_count + ?, network_failure_count = network_failure_count + ?, http_attempt_count = http_attempt_count + ? WHERE event_id = ?");
                try {
                    cVarU2.y(1, str2);
                    cVarU2.y(2, str2);
                    cVarU2.b(3, j2);
                    cVarU2.b(4, j2);
                    cVarU2.b(5, i5);
                    cVarU2.b(6, i4);
                    cVarU2.b(7, i3);
                    cVarU2.y(8, str);
                    cVarU2.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU2.close();
                }
            default:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                androidx.sqlite.c cVarU3 = aVar3.u1("UPDATE event_meta SET persist_count = persist_count + 1, first_reason = COALESCE(first_reason, ?), last_reason = ?, first_persisted_at = CASE WHEN first_persisted_at = 0 THEN ? ELSE first_persisted_at END, last_persisted_at = ?, network_attempt_count = network_attempt_count + ?, network_failure_count = network_failure_count + ?, http_attempt_count = http_attempt_count + ? WHERE event_id = ?");
                try {
                    cVarU3.y(1, str2);
                    cVarU3.y(2, str2);
                    cVarU3.b(3, j2);
                    cVarU3.b(4, j2);
                    cVarU3.b(5, i5);
                    cVarU3.b(6, i4);
                    cVarU3.b(7, i3);
                    cVarU3.y(8, str);
                    cVarU3.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU3.close();
                }
        }
    }
}
