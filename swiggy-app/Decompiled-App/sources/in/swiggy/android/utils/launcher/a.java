package in.swiggy.android.utils.launcher;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f68040a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68041c;

    public final void a(String str, String str2, boolean z) {
        str2.getClass();
        this.f68041c = true;
        if (this.f68040a == null) {
            this.f68040a = new ArrayList();
        }
        ArrayList arrayList = this.f68040a;
        if (arrayList != null) {
            arrayList.add(new b(str, z, str2));
        }
    }
}
