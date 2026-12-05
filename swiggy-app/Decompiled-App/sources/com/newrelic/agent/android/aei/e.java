package com.newrelic.agent.android.aei;

import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements UnaryOperator {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return AEITrace.lambda$parseThreadsData$2((String) obj);
    }
}
