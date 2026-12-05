package kotlin.jvm.internal;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements kotlin.reflect.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final w f87461f = new w(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f87462a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f87463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final KVariance f87464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile List f87465e;

    public x(f fVar, KVariance kVariance) {
        kVariance.getClass();
        this.f87462a = fVar;
        this.b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.widget_item_textbanner.c(this, 25));
        this.f87463c = "PluginConfigT";
        this.f87464d = kVariance;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f87463c, xVar.f87463c) && this.f87462a.equals(xVar.f87462a);
    }

    public final int hashCode() {
        return this.f87463c.hashCode() + (this.f87462a.hashCode() * 31);
    }

    public final String toString() {
        f87461f.getClass();
        StringBuilder sb = new StringBuilder();
        int i2 = v.f87460a[this.f87464d.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                sb.append("in ");
            } else {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(this.f87463c);
        return sb.toString();
    }
}
