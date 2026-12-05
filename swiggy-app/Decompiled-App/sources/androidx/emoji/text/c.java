package androidx.emoji.text;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10525a;
    public final Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10526c;

    public c(List list, int i2, Throwable th) {
        in.swiggy.android.feature.logout.a.n(list, "initCallbacks cannot be null");
        this.f10525a = new ArrayList(list);
        this.f10526c = i2;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f10525a;
        int size = arrayList.size();
        int i2 = 0;
        if (this.f10526c != 1) {
            while (i2 < size) {
                ((b) arrayList.get(i2)).a(this.b);
                i2++;
            }
        } else {
            while (i2 < size) {
                ((b) arrayList.get(i2)).b();
                i2++;
            }
        }
    }
}
