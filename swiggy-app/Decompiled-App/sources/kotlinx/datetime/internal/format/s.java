package kotlinx.datetime.internal.format;

import androidx.core.view.d2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes8.dex */
public abstract class s implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f88399a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f88400c;

    public s(a aVar, Integer num, Integer num2) {
        aVar.getClass();
        this.f88399a = aVar;
        this.b = num;
        this.f88400c = num2;
        if (num.intValue() >= 0) {
            return;
        }
        d2.h(num, "The minimum number of digits (", ") is negative");
        throw null;
    }

    @Override // kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return this.f88400c != null ? new kotlinx.datetime.internal.format.formatter.a() : new kotlinx.datetime.internal.format.formatter.d(this.b.intValue(), 1, new SignedIntFieldFormatDirective$formatter$formatter$1(1, this.f88399a.a(), q.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0));
    }

    @Override // kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.parser.m b() {
        a aVar = this.f88399a;
        q qVarA = aVar.a();
        String strC = aVar.c();
        qVarA.getClass();
        strC.getClass();
        Integer num = this.b;
        Integer num2 = this.f88400c;
        ArrayList arrayListL = a0.l(com.facebook.appevents.ml.g.Q(num, null, num2, qVarA, strC, true));
        arrayListL.add(com.facebook.appevents.ml.g.Q(num, 4, num2, qVarA, strC, false));
        List listJ = a0.j(new kotlinx.datetime.internal.format.parser.o("+"), new kotlinx.datetime.internal.format.parser.f(z.c(new kotlinx.datetime.internal.format.parser.s(5, null, qVarA, strC, false))));
        EmptyList emptyList = EmptyList.f87280a;
        arrayListL.add(new kotlinx.datetime.internal.format.parser.m(listJ, emptyList));
        return new kotlinx.datetime.internal.format.parser.m(emptyList, arrayListL);
    }

    @Override // kotlinx.datetime.internal.format.j
    public final a c() {
        return this.f88399a;
    }
}
