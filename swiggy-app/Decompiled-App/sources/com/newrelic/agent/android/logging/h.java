package com.newrelic.agent.android.logging;

import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24913a;
    public final /* synthetic */ Map b;

    public /* synthetic */ h(Map map, int i2) {
        this.f24913a = i2;
        this.b = map;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i2 = this.f24913a;
        Map map = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                return LogReporting.AgentLogger.lambda$logAll$1(map, str);
            default:
                return LogReporting.AgentLogger.lambda$logAttributes$0(map, str);
        }
    }
}
