package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public interface a2 extends b2 {
    @Override // androidx.compose.animation.core.y1
    default long b(o oVar, o oVar2, o oVar3) {
        return ((long) (e() + c())) * Constants.Network.MAX_PAYLOAD_SIZE;
    }

    int c();

    int e();
}
