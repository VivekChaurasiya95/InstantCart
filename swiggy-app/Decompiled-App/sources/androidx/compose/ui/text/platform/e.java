package androidx.compose.ui.text.platform;

import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.node.c1;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8580a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8581c;

    public /* synthetic */ e(Object obj, long j2, int i2) {
        this.f8580a = i2;
        this.f8581c = obj;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f8580a;
        long j2 = this.b;
        Object obj = this.f8581c;
        switch (i2) {
            case 0:
                return ((x0) ((w) obj)).b(j2);
            case 1:
                return ((String) ((c1) obj).f7783g) + " deleteBatch() : Deleting Batch, batch-id: " + j2;
            case 2:
                String str = (String) obj;
                LinkedHashMap linkedHashMap = in.swiggy.android.perfkit.startup.internal.app_lifecycle.f.b;
                if (linkedHashMap.containsKey(str)) {
                    linkedHashMap.put(str, new in.swiggy.android.perfkit.startup.internal.app_lifecycle.e(j2, false));
                }
                return Unit.f87273a;
            default:
                return Long.valueOf(Http2Connection._init_$lambda$0((Http2Connection) obj, j2));
        }
    }
}
