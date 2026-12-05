package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f8393a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8394c;

    public d(int i2) {
        this.f8393a = new StringBuilder(i2);
        this.b = new ArrayList();
        this.f8394c = new ArrayList();
        new ArrayList();
    }

    public final void a(s0 s0Var, int i2, int i3) {
        this.f8394c.add(new c(null, i2, i3, 8, s0Var));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        boolean z = charSequence instanceof h;
        StringBuilder sb = this.f8393a;
        if (!z) {
            sb.append(charSequence, i2, i3);
            return this;
        }
        h hVar = (h) charSequence;
        int length = sb.length();
        sb.append((CharSequence) hVar.b, i2, i3);
        List listB = i.b(hVar, i2, i3, null);
        if (listB != null) {
            int size = listB.size();
            for (int i4 = 0; i4 < size; i4++) {
                f fVar = (f) listB.get(i4);
                Object obj = fVar.f8400a;
                this.f8394c.add(new c(fVar.f8402d, fVar.b + length, fVar.f8401c + length, obj));
            }
        }
        return this;
    }

    public final void b(h hVar) {
        StringBuilder sb = this.f8393a;
        int length = sb.length();
        sb.append(hVar.b);
        List list = hVar.f8469a;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                f fVar = (f) list.get(i2);
                Object obj = fVar.f8400a;
                this.f8394c.add(new c(fVar.f8402d, fVar.b + length, fVar.f8401c + length, obj));
            }
        }
    }

    public final void c(String str) {
        this.f8393a.append(str);
    }

    public final void d(Function1 function1) {
        ArrayList arrayList = this.f8394c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            f fVar = (f) function1.invoke(((c) arrayList.get(i2)).a(Integer.MIN_VALUE));
            Object obj = fVar.f8400a;
            arrayList.set(i2, new c(fVar.f8402d, fVar.b, fVar.f8401c, obj));
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            androidx.compose.ui.text.internal.a.c("Nothing to pop.");
        }
        ((c) arrayList.remove(arrayList.size() - 1)).f8382c = this.f8393a.length();
    }

    public final void f(int i2) {
        ArrayList arrayList = this.b;
        if (i2 >= arrayList.size()) {
            androidx.compose.ui.text.internal.a.c(i2 + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i2) {
            e();
        }
    }

    public final void g(String str, String str2) {
        c cVar = new c(str, this.f8393a.length(), 0, 4, new u0(str2));
        ArrayList arrayList = this.b;
        arrayList.add(cVar);
        this.f8394c.add(cVar);
        arrayList.size();
    }

    public final int h(c0 c0Var) {
        c cVar = new c(null, this.f8393a.length(), 0, 12, c0Var);
        ArrayList arrayList = this.b;
        arrayList.add(cVar);
        this.f8394c.add(cVar);
        return arrayList.size() - 1;
    }

    public final int i(s0 s0Var) {
        c cVar = new c(null, this.f8393a.length(), 0, 12, s0Var);
        ArrayList arrayList = this.b;
        arrayList.add(cVar);
        this.f8394c.add(cVar);
        return arrayList.size() - 1;
    }

    public final h j() {
        StringBuilder sb = this.f8393a;
        String string = sb.toString();
        ArrayList arrayList = this.f8394c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(((c) arrayList.get(i2)).a(sb.length()));
        }
        return new h(string, arrayList2);
    }

    public /* synthetic */ d() {
        this(16);
    }

    public d(h hVar) {
        this();
        b(hVar);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof h) {
            b((h) charSequence);
            return this;
        }
        this.f8393a.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        this.f8393a.append(c2);
        return this;
    }
}
