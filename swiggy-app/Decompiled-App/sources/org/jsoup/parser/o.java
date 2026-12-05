package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o extends p {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f90336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f90337d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f90339f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public org.jsoup.nodes.b f90343j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StringBuilder f90338e = new StringBuilder();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f90340g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f90341h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f90342i = false;

    public final void h(char c2) {
        String strValueOf = String.valueOf(c2);
        String str = this.f90337d;
        if (str != null) {
            strValueOf = str.concat(strValueOf);
        }
        this.f90337d = strValueOf;
    }

    public final void i(char c2) {
        this.f90341h = true;
        String str = this.f90339f;
        StringBuilder sb = this.f90338e;
        if (str != null) {
            sb.append(str);
            this.f90339f = null;
        }
        sb.append(c2);
    }

    public final void j(String str) {
        this.f90341h = true;
        String str2 = this.f90339f;
        StringBuilder sb = this.f90338e;
        if (str2 != null) {
            sb.append(str2);
            this.f90339f = null;
        }
        if (sb.length() == 0) {
            this.f90339f = str;
        } else {
            sb.append(str);
        }
    }

    public final void k(int[] iArr) {
        this.f90341h = true;
        String str = this.f90339f;
        StringBuilder sb = this.f90338e;
        if (str != null) {
            sb.append(str);
            this.f90339f = null;
        }
        for (int i2 : iArr) {
            sb.appendCodePoint(i2);
        }
    }

    public final void l(String str) {
        String str2 = this.b;
        if (str2 != null) {
            str = str2.concat(str);
        }
        this.b = str;
        this.f90336c = org.jsoup.internal.a.a(str);
    }

    public final String m() {
        String str = this.b;
        if (str != null && str.length() != 0) {
            return this.b;
        }
        com.google.gson.internal.c.t("Must be false");
        return null;
    }

    public final void n(String str) {
        this.b = str;
        this.f90336c = org.jsoup.internal.a.a(str);
    }

    public final void o() {
        String string;
        if (this.f90343j == null) {
            this.f90343j = new org.jsoup.nodes.b();
        }
        String str = this.f90337d;
        StringBuilder sb = this.f90338e;
        if (str != null) {
            String strTrim = str.trim();
            this.f90337d = strTrim;
            if (strTrim.length() > 0) {
                if (this.f90341h) {
                    string = sb.length() > 0 ? sb.toString() : this.f90339f;
                } else {
                    string = this.f90340g ? "" : null;
                }
                this.f90343j.a(this.f90337d, string);
            }
        }
        this.f90337d = null;
        this.f90340g = false;
        this.f90341h = false;
        p.g(sb);
        this.f90339f = null;
    }

    @Override // org.jsoup.parser.p
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public o f() {
        this.b = null;
        this.f90336c = null;
        this.f90337d = null;
        p.g(this.f90338e);
        this.f90339f = null;
        this.f90340g = false;
        this.f90341h = false;
        this.f90342i = false;
        this.f90343j = null;
        return this;
    }
}
