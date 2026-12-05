package androidx.core.os;

import android.os.OutcomeReceiver;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    public static final OutcomeReceiver a(m mVar) {
        return new ContinuationOutcomeReceiver(mVar);
    }
}
