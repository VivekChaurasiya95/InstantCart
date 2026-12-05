package jmjou;

import krrvc.rcibs;

/* JADX INFO: loaded from: classes8.dex */
public final class chmha implements rmqfk {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou f87234cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public chmha.irjuc f87235irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        rcibs.irjuc("EventLoggerJS", "initializing EventLoggerJS ..");
        this.f87234cqqlq = jmjouVar;
        chmha.irjuc irjucVar = (chmha.irjuc) chmhaVar.irjuc("bridgeCallback", null);
        this.f87235irjuc = irjucVar;
        rcibs.irjuc("EventLoggerJS", String.format("initialization completed bridgeCallback = {%s} is set", irjucVar));
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }
}
