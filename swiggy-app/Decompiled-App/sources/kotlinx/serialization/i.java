package kotlinx.serialization;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.l;
import okhttp3.Handshake;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88502a;
    public final /* synthetic */ List b;

    public /* synthetic */ i(List list, int i2) {
        this.f88502a = i2;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f88502a;
        List list = this.b;
        switch (i2) {
            case 0:
                return ((l) list.get(0)).c();
            default:
                return Handshake.Companion.handshake$lambda$2(list);
        }
    }
}
