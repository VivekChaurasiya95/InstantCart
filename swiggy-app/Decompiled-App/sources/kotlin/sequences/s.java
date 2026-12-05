package kotlin.sequences;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.w;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class s extends r {
    public static Sequence d(Sequence sequence, int i2) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return sequence;
        }
        return sequence instanceof e ? ((e) sequence).a(i2) : new d(sequence, i2, 0);
    }

    public static Object e(Sequence sequence, int i2) {
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (Object obj : sequence) {
            int i4 = i3 + 1;
            if (i2 == i3) {
                return obj;
            }
            i3 = i4;
        }
        return null;
    }

    public static i f(Sequence sequence, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        return new i(sequence, true, function1);
    }

    public static i g(Sequence sequence) {
        sequence.getClass();
        return new i(sequence, false, new io.ktor.client.b(9));
    }

    public static Object h(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static j i(Sequence sequence, Function1 function1) {
        return new j(sequence, function1, SequencesKt___SequencesKt$flatMap$2.b);
    }

    public static j j(w wVar, in.swiggy.android.analytics.thirdparty.moengage.a aVar) {
        return new j(wVar, aVar, SequencesKt___SequencesKt$flatMap$1.b);
    }

    public static String k(Sequence sequence, String str) {
        sequence.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : sequence) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            kotlin.text.q.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static u l(Sequence sequence, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        return new u(sequence, function1);
    }

    public static i m(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return g(new u(sequence, function1));
    }

    public static Sequence n(Sequence sequence, int i2) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return h.f87518a;
        }
        return sequence instanceof e ? ((e) sequence).b(i2) : new d(sequence, i2, 1);
    }

    public static List o(Sequence sequence) {
        sequence.getClass();
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return EmptyList.f87280a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return z.c(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static final ArrayList p(i iVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iVar.iterator();
        while (true) {
            f fVar = (f) it;
            if (!fVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(fVar.next());
        }
    }
}
