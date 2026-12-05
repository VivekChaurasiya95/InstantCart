package io.ktor.http.cio;

import kotlin.sequences.m;
import kotlin.sequences.o;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.http.cio.internals.c f86166a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f86168d;

    public c(io.ktor.http.cio.internals.c cVar) {
        cVar.getClass();
        this.f86166a = cVar;
        this.f86168d = (b) e.b.t0();
    }

    public final io.ktor.http.cio.internals.b a(String str) {
        if (this.b == 0) {
            return null;
        }
        int i2 = io.ktor.http.cio.internals.f.f86185a;
        int iAbs = Math.abs(io.ktor.http.cio.internals.f.a(str, 0, str.length()));
        int i3 = this.f86167c;
        while (true) {
            int i4 = iAbs % i3;
            int i5 = i4 * 6;
            if (this.f86168d.a(i5) == -1) {
                return null;
            }
            if (b(i5, str)) {
                return (io.ktor.http.cio.internals.b) this.f86166a.subSequence(this.f86168d.a(i5 + 3), this.f86168d.a(i5 + 4));
            }
            iAbs = i4 + 1;
            i3 = this.f86167c;
        }
    }

    public final boolean b(int i2, CharSequence charSequence) {
        int iA = this.f86168d.a(i2 + 1);
        int iA2 = this.f86168d.a(i2 + 2);
        int i3 = io.ktor.http.cio.internals.f.f86185a;
        io.ktor.http.cio.internals.c cVar = this.f86166a;
        cVar.getClass();
        if (iA2 - iA != charSequence.length()) {
            return false;
        }
        for (int i4 = iA; i4 < iA2; i4++) {
            int iCharAt = cVar.charAt(i4);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence.charAt(i4 - iA);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public final void c(int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = this.b;
        double d2 = i7;
        int i8 = this.f86167c;
        if (d2 >= ((double) i8) * 0.75d) {
            b bVar = this.f86168d;
            this.b = 0;
            this.f86167c = (i8 * 2) | 128;
            b bVar2 = (b) e.b.t0();
            int size = (bVar.f86165a.size() * 2) | 1;
            for (int i9 = 0; i9 < size; i9++) {
                bVar2.f86165a.add(e.f86170a.t0());
            }
            this.f86168d = bVar2;
            m mVarA = o.a(new HeadersData$headersStarts$1(bVar, null));
            while (mVarA.hasNext()) {
                int iIntValue = ((Number) mVarA.next()).intValue();
                c(bVar.a(iIntValue + 1), bVar.a(iIntValue + 2), bVar.a(iIntValue + 3), bVar.a(iIntValue + 4));
            }
            e.b.k1(bVar);
            if (i7 != this.b) {
                com.google.gson.internal.c.t("Failed requirement.");
                return;
            }
        }
        io.ktor.http.cio.internals.c cVar = this.f86166a;
        int iAbs = Math.abs(io.ktor.http.cio.internals.f.a(cVar, i2, i3));
        CharSequence charSequenceSubSequence = cVar.subSequence(i2, i3);
        int i10 = iAbs % this.f86167c;
        int i11 = -1;
        while (true) {
            i6 = i10 * 6;
            if (this.f86168d.a(i6) == -1) {
                break;
            }
            if (b(i6, charSequenceSubSequence)) {
                i11 = i10;
            }
            i10 = (i10 + 1) % this.f86167c;
        }
        this.f86168d.b(i6, iAbs);
        this.f86168d.b(i6 + 1, i2);
        this.f86168d.b(i6 + 2, i3);
        this.f86168d.b(i6 + 3, i4);
        this.f86168d.b(i6 + 4, i5);
        this.f86168d.b(i6 + 5, -1);
        if (i11 != -1) {
            this.f86168d.b((i11 * 6) + 5, i10);
        }
        this.b++;
    }

    public final void d() {
        this.b = 0;
        this.f86167c = 0;
        d dVar = e.b;
        dVar.k1(this.f86168d);
        this.f86168d = (b) dVar.t0();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        d dVar = e.f86170a;
        b bVar = this.f86168d;
        bVar.getClass();
        m mVarA = o.a(new HeadersData$headersStarts$1(bVar, null));
        while (mVarA.hasNext()) {
            int iIntValue = ((Number) mVarA.next()).intValue();
            sb.append((CharSequence) "");
            int iA = this.f86168d.a(iIntValue + 1);
            int iA2 = this.f86168d.a(iIntValue + 2);
            io.ktor.http.cio.internals.c cVar = this.f86166a;
            sb.append(cVar.subSequence(iA, iA2));
            sb.append((CharSequence) " => ");
            sb.append(cVar.subSequence(this.f86168d.a(iIntValue + 3), this.f86168d.a(iIntValue + 4)));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
