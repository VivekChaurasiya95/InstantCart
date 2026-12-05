package com.google.common.base;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class k implements kotlinx.datetime.internal.format.parser.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22915a;
    public String b;

    public k(String str, int i2) {
        this.f22915a = i2;
        switch (i2) {
            case 1:
                str.getClass();
                this.b = str;
                break;
            case 4:
                str.getClass();
                this.b = str;
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e2) {
            kotlinx.io.a.d(e2);
        }
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.parser.e
    public String d() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("expected '"), this.b, '\'');
    }

    public String e(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public String toString() {
        switch (this.f22915a) {
            case 1:
                return "Style(backgroundColor='" + b() + "')";
            default:
                return super.toString();
        }
    }
}
