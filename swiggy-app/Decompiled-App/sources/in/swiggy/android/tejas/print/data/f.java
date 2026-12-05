package in.swiggy.android.tejas.print.data;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    public static final class a extends f {

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return -1208689160;
        }

        public final String toString() {
            return "None";
        }
    }

    public /* synthetic */ f(int i2) {
        this();
    }

    private f() {
    }
}
