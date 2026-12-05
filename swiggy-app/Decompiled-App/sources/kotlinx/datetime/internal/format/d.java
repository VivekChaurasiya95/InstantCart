package kotlinx.datetime.internal.format;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends f {
    public final kotlinx.datetime.internal.format.formatter.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.datetime.internal.format.parser.m f88361c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List list) {
        super(list);
        list.getClass();
        this.b = super.a();
        this.f88361c = super.b();
    }

    @Override // kotlinx.datetime.internal.format.f, kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.f, kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.parser.m b() {
        return this.f88361c;
    }
}
