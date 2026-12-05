package com.google.common.base;

import androidx.camera.camera2.internal.u1;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements Iterator {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f22918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f22919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22920e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.e f22923h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractIterator$State f22917a = AbstractIterator$State.NOT_READY;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22921f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22922g = Integer.MAX_VALUE;

    public o(com.google.android.material.snackbar.e eVar, u1 u1Var, CharSequence charSequence) {
        this.f22923h = eVar;
        this.f22919d = (h) u1Var.f1238c;
        this.f22920e = u1Var.b;
        this.f22918c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        h hVar;
        AbstractIterator$State abstractIterator$State = this.f22917a;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        if (abstractIterator$State == abstractIterator$State2) {
            kotlinx.io.a.z();
            return false;
        }
        int i2 = a.f22905a[abstractIterator$State.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                this.f22917a = abstractIterator$State2;
                int i3 = this.f22921f;
                while (true) {
                    int length = this.f22921f;
                    if (length == -1) {
                        this.f22917a = AbstractIterator$State.DONE;
                        string = null;
                        break;
                    }
                    d dVar = (d) this.f22923h.b;
                    CharSequence charSequence = this.f22918c;
                    int length2 = charSequence.length();
                    com.google.android.gms.dynamite.f.P(length, length2);
                    while (true) {
                        if (length >= length2) {
                            length = -1;
                            break;
                        }
                        if (dVar.b(charSequence.charAt(length))) {
                            break;
                        }
                        length++;
                    }
                    if (length == -1) {
                        length = charSequence.length();
                        this.f22921f = -1;
                    } else {
                        this.f22921f = length + 1;
                    }
                    int i4 = this.f22921f;
                    if (i4 == i3) {
                        int i5 = i4 + 1;
                        this.f22921f = i5;
                        if (i5 > charSequence.length()) {
                            this.f22921f = -1;
                        }
                    } else {
                        while (true) {
                            hVar = this.f22919d;
                            if (i3 >= length || !hVar.b(charSequence.charAt(i3))) {
                                break;
                            }
                            i3++;
                        }
                        while (length > i3 && hVar.b(charSequence.charAt(length - 1))) {
                            length--;
                        }
                        if (!this.f22920e || i3 != length) {
                            int i6 = this.f22922g;
                            if (i6 == 1) {
                                length = charSequence.length();
                                this.f22921f = -1;
                                while (length > i3 && hVar.b(charSequence.charAt(length - 1))) {
                                    length--;
                                }
                            } else {
                                this.f22922g = i6 - 1;
                            }
                            string = charSequence.subSequence(i3, length).toString();
                            break;
                        }
                        i3 = this.f22921f;
                    }
                }
                this.b = string;
                if (this.f22917a != AbstractIterator$State.DONE) {
                    this.f22917a = AbstractIterator$State.READY;
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        this.f22917a = AbstractIterator$State.NOT_READY;
        String str = this.b;
        this.b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
