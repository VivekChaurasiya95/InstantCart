package in.swiggy.android.dls.compose.superbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.foodcartcommons.services.c {
    public final in.swiggy.android.menu.header.s b;

    public m(in.swiggy.android.menu.header.s sVar) {
        super(15);
        this.b = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.b.equals(((m) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // in.swiggy.android.foodcartcommons.services.c
    public final String toString() {
        return "Tertiary(config=" + this.b + ")";
    }
}
