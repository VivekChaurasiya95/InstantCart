package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.b2;
import androidx.compose.animation.core.x1;
import com.newrelic.agent.android.util.Constants;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2761a;

    public i(ArrayList arrayList) {
        this.f2761a = arrayList;
    }

    @Override // androidx.compose.animation.core.i
    public final b2 a(x1 x1Var) {
        ArrayList arrayList = this.f2761a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Pair pair = (Pair) arrayList.get(i2);
            arrayList2.add(new Pair(Long.valueOf(((long) ((Number) pair.f87263a).intValue()) * Constants.Network.MAX_PAYLOAD_SIZE), ((b0) pair.b).a(x1Var)));
        }
        return new z(arrayList2);
    }
}
