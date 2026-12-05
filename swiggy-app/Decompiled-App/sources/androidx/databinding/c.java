package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    public c(n... nVarArr) {
        if (nVarArr.length != 0) {
            int i2 = 0;
            b bVar = new b(this, i2);
            while (i2 < nVarArr.length) {
                nVarArr[i2].z(bVar);
                i2++;
            }
        }
    }

    public c() {
    }
}
