package org.jsoup.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f90357a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f90358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.jsoup.nodes.g f90359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f90360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f90361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f90362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f90363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f90364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f90365j;

    public final org.jsoup.nodes.i a() {
        int size = this.f90360e.size();
        if (size > 0) {
            return (org.jsoup.nodes.i) this.f90360e.get(size - 1);
        }
        return null;
    }

    public abstract boolean b(p pVar);

    public final boolean c(String str) {
        p pVar = this.f90362g;
        m mVar = this.f90365j;
        if (pVar == mVar) {
            m mVar2 = new m();
            mVar2.n(str);
            return b(mVar2);
        }
        mVar.f();
        mVar.n(str);
        return b(mVar);
    }

    public final void d(String str) {
        n nVar = this.f90364i;
        if (this.f90362g == nVar) {
            n nVar2 = new n();
            nVar2.n(str);
            b(nVar2);
        } else {
            nVar.f();
            nVar.n(str);
            b(nVar);
        }
    }

    public final void e() {
        p pVar;
        q qVar = this.f90358c;
        Token$TokenType token$TokenType = Token$TokenType.EOF;
        do {
            i iVar = qVar.f90355l;
            while (!qVar.f90348e) {
                qVar.f90346c.read(qVar, qVar.f90345a);
            }
            StringBuilder sb = qVar.f90350g;
            if (sb.length() != 0) {
                String string = sb.toString();
                sb.delete(0, sb.length());
                qVar.f90349f = null;
                iVar.b = string;
                pVar = iVar;
            } else {
                String str = qVar.f90349f;
                if (str != null) {
                    iVar.b = str;
                    qVar.f90349f = null;
                    pVar = iVar;
                } else {
                    qVar.f90348e = false;
                    pVar = qVar.f90347d;
                }
            }
            b(pVar);
            pVar.f();
        } while (pVar.f90344a != token$TokenType);
    }
}
