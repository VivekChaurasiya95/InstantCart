package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11372a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11374d;

    public a(Object obj, int i2, int i3, int i4) {
        this.f11372a = i2;
        this.b = i3;
        this.f11374d = i4;
        this.f11373c = obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            int i2 = this.f11372a;
            if (i2 != aVar.f11372a) {
                return false;
            }
            if (i2 != 8 || Math.abs(this.f11374d - this.b) != 1 || this.f11374d != aVar.b || this.b != aVar.f11374d) {
                if (this.f11374d != aVar.f11374d || this.b != aVar.b) {
                    return false;
                }
                Object obj2 = this.f11373c;
                Object obj3 = aVar.f11373c;
                if (obj2 != null) {
                    if (!obj2.equals(obj3)) {
                        return false;
                    }
                } else if (obj3 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f11372a * 31) + this.b) * 31) + this.f11374d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i2 = this.f11372a;
        if (i2 == 1) {
            str = "add";
        } else if (i2 == 2) {
            str = "rm";
        } else if (i2 != 4) {
            str = i2 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.b);
        sb.append("c:");
        sb.append(this.f11374d);
        sb.append(",p:");
        return androidx.activity.a.o(sb, this.f11373c, "]");
    }
}
