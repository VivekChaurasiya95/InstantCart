package kotlin.io;

import androidx.work.impl.model.p;
import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends kotlin.collections.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f87406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f87407d;

    public g(i iVar) {
        this.f87407d = iVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f87406c = arrayDeque;
        File file = iVar.f87409a;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new d(file));
        } else {
            this.f87294a = 2;
        }
    }

    @Override // kotlin.collections.b
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.f87406c;
            h hVar = (h) arrayDeque.peek();
            if (hVar == null) {
                file = null;
                break;
            }
            File fileA = hVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(hVar.f87408a) || !fileA.isDirectory() || arrayDeque.size() >= this.f87407d.f87413f) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.f87294a = 2;
        } else {
            this.b = file;
            this.f87294a = 1;
        }
    }

    public final b b(File file) {
        int i2 = f.f87405a[this.f87407d.b.ordinal()];
        if (i2 == 1) {
            return new e(this, file);
        }
        if (i2 == 2) {
            return new c(this, file);
        }
        p.j();
        return null;
    }
}
