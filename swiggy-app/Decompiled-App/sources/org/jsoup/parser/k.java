package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends p {
    public final StringBuilder b = new StringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f90332c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StringBuilder f90333d = new StringBuilder();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StringBuilder f90334e = new StringBuilder();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f90335f = false;

    public k() {
        this.f90344a = Token$TokenType.Doctype;
    }

    @Override // org.jsoup.parser.p
    public final p f() {
        p.g(this.b);
        this.f90332c = null;
        p.g(this.f90333d);
        p.g(this.f90334e);
        this.f90335f = false;
        return this;
    }
}
