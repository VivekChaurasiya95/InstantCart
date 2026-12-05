package defpackage;

import com.bureau.network.RetroFitInstance;
import com.google.android.exoplayer2.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public interface b0 {

    public final class LPT9 extends Lambda implements Function0<d1> {
        public final /* synthetic */ g0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT9(g0 g0Var) {
            super(0);
            this.b = g0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (d1) RetroFitInstance.INSTANCE.getRetrofitInstance(this.b.f27480d).create(d1.class);
        }
    }

    void a(boolean z);

    void b(r rVar);

    void c();

    void e();
}
