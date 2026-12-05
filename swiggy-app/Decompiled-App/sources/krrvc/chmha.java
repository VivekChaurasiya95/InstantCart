package krrvc;

/* JADX INFO: loaded from: classes8.dex */
public final class chmha implements qwsnv.qwsnv {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ cqqlq f88716cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ String f88717irjuc;

    public chmha(cqqlq cqqlqVar, String str) {
        this.f88716cqqlq = cqqlqVar;
        this.f88717irjuc = str;
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(String str) {
        jmjou.jmjou jmjouVar = this.f88716cqqlq.f88720irjuc;
        String str2 = this.f88717irjuc;
        jmjouVar.getClass();
        rcibs.jmjou("AnalyticsManager", String.format("events!!! ingestion succeeded. count = {%d}, payload = {%s}", Integer.valueOf(jmjou.jmjou.cqqlq(str2).length()), this.f88717irjuc));
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(String str, int i2) {
        jmjou.jmjou jmjouVar = this.f88716cqqlq.f88720irjuc;
        String str2 = this.f88717irjuc;
        jmjouVar.getClass();
        rcibs.cqqlq("AnalyticsManager", String.format("Failed to inject events!!!, count = {%d},responseCode = {%d}, response = {%s} for payload = {%s}", Integer.valueOf(jmjou.jmjou.cqqlq(str2).length()), Integer.valueOf(i2), str, this.f88717irjuc));
    }
}
