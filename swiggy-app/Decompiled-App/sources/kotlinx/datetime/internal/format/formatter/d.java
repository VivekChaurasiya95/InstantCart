package kotlinx.datetime.internal.format.formatter;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f88365a;

    public d(int i2, int i3, Function1 function1) {
        switch (i3) {
            case 2:
                this.f88365a = function1;
                if (i2 < 0) {
                    kotlinx.io.a.q(l.j(i2, "The minimum number of digits (", ") is negative"));
                    throw null;
                }
                if (i2 <= 9) {
                    return;
                }
                kotlinx.io.a.q(l.j(i2, "The minimum number of digits (", ") exceeds the length of an Int"));
                throw null;
            default:
                this.f88365a = function1;
                if (i2 < 0) {
                    kotlinx.io.a.q(l.j(i2, "The minimum number of digits (", ") is negative"));
                    throw null;
                }
                if (i2 <= 9) {
                    return;
                }
                kotlinx.io.a.q(l.j(i2, "The minimum number of digits (", ") exceeds the length of an Int"));
                throw null;
        }
    }

    public d(List list) {
        list.getClass();
        this.f88365a = list;
    }

    public d(c cVar, Function1 function1) {
        cVar.getClass();
        this.f88365a = function1;
    }
}
