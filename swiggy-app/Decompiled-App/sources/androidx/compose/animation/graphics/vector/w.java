package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.b2;
import androidx.compose.animation.core.x1;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f2776a;
    public final int b;

    public w(b0 b0Var, int i2) {
        this.f2776a = b0Var;
        this.b = i2;
    }

    @Override // androidx.compose.animation.core.i
    public final b2 a(x1 x1Var) {
        return new a0(this.f2776a.a(x1Var), ((long) this.b) * Constants.Network.MAX_PAYLOAD_SIZE);
    }
}
