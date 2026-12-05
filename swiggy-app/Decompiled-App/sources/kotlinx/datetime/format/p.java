package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements f, h0, kotlinx.datetime.internal.format.parser.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f88332a;
    public final q b;

    public p(o oVar, q qVar) {
        this.f88332a = oVar;
        this.b = qVar;
    }

    @Override // kotlinx.datetime.format.h0
    public final void a(AmPmMarker amPmMarker) {
        this.b.f88335c = amPmMarker;
    }

    @Override // kotlinx.datetime.format.f
    public final Integer b() {
        return this.f88332a.f88329c;
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer c() {
        return this.b.f88338f;
    }

    @Override // kotlinx.datetime.internal.format.parser.b
    public final Object copy() {
        o oVar = this.f88332a;
        s sVar = oVar.f88328a;
        o oVar2 = new o(new s(sVar.f88343a, sVar.b), oVar.b, oVar.f88329c, oVar.f88330d);
        q qVar = this.b;
        return new p(oVar2, new q(qVar.f88334a, qVar.b, qVar.f88335c, qVar.f88336d, qVar.f88337e, qVar.f88338f));
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer d() {
        return this.b.b;
    }

    @Override // kotlinx.datetime.format.f
    public final void e(Integer num) {
        this.f88332a.b = num;
    }

    @Override // kotlinx.datetime.format.f
    public final void f(Integer num) {
        this.f88332a.f88329c = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final void g(kotlinx.datetime.internal.a aVar) {
        this.b.g(aVar);
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer h() {
        return this.b.f88337e;
    }

    @Override // kotlinx.datetime.format.h0
    public final void i(Integer num) {
        this.b.f88337e = num;
    }

    @Override // kotlinx.datetime.format.f
    public final void j(Integer num) {
        this.f88332a.f88330d = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final AmPmMarker k() {
        return this.b.f88335c;
    }

    @Override // kotlinx.datetime.format.h0
    public final void l(Integer num) {
        this.b.b = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final void m(Integer num) {
        this.b.f88338f = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final void n(Integer num) {
        this.f88332a.f88328a.b = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer o() {
        return this.b.f88336d;
    }

    @Override // kotlinx.datetime.format.h0
    public final void p(Integer num) {
        this.b.f88336d = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final Integer q() {
        return this.f88332a.f88328a.f88343a;
    }

    @Override // kotlinx.datetime.format.h0
    public final kotlinx.datetime.internal.a r() {
        return this.b.r();
    }

    @Override // kotlinx.datetime.format.f
    public final Integer s() {
        return this.f88332a.b;
    }

    @Override // kotlinx.datetime.format.f
    public final Integer t() {
        return this.f88332a.f88330d;
    }

    @Override // kotlinx.datetime.format.q0
    public final void u(Integer num) {
        this.f88332a.f88328a.f88343a = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final Integer v() {
        return this.f88332a.f88328a.b;
    }

    @Override // kotlinx.datetime.format.h0
    public final void w(Integer num) {
        this.b.f88334a = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer x() {
        return this.b.f88334a;
    }
}
