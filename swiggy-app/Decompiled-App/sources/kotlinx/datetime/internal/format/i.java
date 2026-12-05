package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f88368a;
    public final List b;

    public i(a aVar, List list) {
        aVar.getClass();
        this.f88368a = aVar;
        this.b = list;
    }

    @Override // kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return new kotlinx.datetime.internal.format.formatter.b(this.b, new DecimalFractionFieldFormatDirective$formatter$1(1, this.f88368a.a(), q.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0));
    }

    @Override // kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.parser.m b() {
        a aVar = this.f88368a;
        return new kotlinx.datetime.internal.format.parser.m(z.c(new kotlinx.datetime.internal.format.parser.f(z.c(new kotlinx.datetime.internal.format.parser.a(aVar.a(), aVar.c())))), EmptyList.f87280a);
    }

    @Override // kotlinx.datetime.internal.format.j
    public final a c() {
        return this.f88368a;
    }
}
