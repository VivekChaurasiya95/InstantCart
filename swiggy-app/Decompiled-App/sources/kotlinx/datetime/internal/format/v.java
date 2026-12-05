package kotlinx.datetime.internal.format;

/* JADX INFO: loaded from: classes8.dex */
public abstract class v implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f88406a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f88407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f88408d;

    public v(u uVar, int i2, Integer num) {
        uVar.getClass();
        this.f88406a = uVar;
        this.b = i2;
        this.f88407c = num;
        int i3 = uVar.f88405e;
        this.f88408d = i3;
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "The minimum number of digits (", ") is negative"));
            throw null;
        }
        if (i3 < i2) {
            in.swiggy.android.widget.dish.compose.factory.d.g("The maximum number of digits (", i3, i2, ") is less than the minimum number of digits (");
            throw null;
        }
        if (num == null || num.intValue() > i2) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i2 + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return this.f88407c != null ? new kotlinx.datetime.internal.format.formatter.a() : new kotlinx.datetime.internal.format.formatter.d(this.b, 2, new UnsignedIntFieldFormatDirective$formatter$formatter$1(1, this.f88406a.f88402a, q.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0));
    }

    @Override // kotlinx.datetime.internal.format.j
    public final kotlinx.datetime.internal.format.parser.m b() {
        Integer numValueOf = Integer.valueOf(this.b);
        Integer numValueOf2 = Integer.valueOf(this.f88408d);
        u uVar = this.f88406a;
        return com.facebook.appevents.ml.g.Q(numValueOf, numValueOf2, this.f88407c, uVar.f88402a, uVar.b, false);
    }

    @Override // kotlinx.datetime.internal.format.j
    public final /* bridge */ /* synthetic */ a c() {
        return this.f88406a;
    }
}
