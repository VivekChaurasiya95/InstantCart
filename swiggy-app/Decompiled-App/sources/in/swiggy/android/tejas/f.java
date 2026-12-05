package in.swiggy.android.tejas;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    @NotNull
    public static final a Companion = new a(0);

    public /* synthetic */ f(int i2) {
        this();
    }

    public String toString() {
        if (this instanceof h) {
            h hVar = (h) this;
            Object objC = hVar.c();
            Integer numB = hVar.b();
            Boolean boolD = hVar.d();
            StringBuilder sb = new StringBuilder("Success[response=");
            sb.append(objC);
            sb.append(",httpStatusCode=");
            sb.append(numB);
            sb.append(",isCached=");
            return com.appsflyer.internal.k.j(sb, boolD, "]");
        }
        if (!(this instanceof g)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        g gVar = (g) this;
        return "Failure[error" + gVar.a() + ",response=" + gVar.d() + ",,httpStatusCode=" + gVar.c() + ",isCached=" + gVar.e() + "]";
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        public static g a(a aVar, in.swiggy.android.tejas.commons.error.s sVar, Object obj, Integer num, int i2) {
            Object obj2 = (i2 & 4) != 0 ? null : obj;
            Integer num2 = (i2 & 8) != 0 ? null : num;
            aVar.getClass();
            sVar.getClass();
            return new g(sVar, null, obj2, num2, null);
        }

        public static h b(a aVar, Object obj, Integer num, int i2) {
            if ((i2 & 4) != 0) {
                num = null;
            }
            aVar.getClass();
            return new h(obj, (Boolean) null, num);
        }

        private a() {
        }
    }

    private f() {
    }
}
