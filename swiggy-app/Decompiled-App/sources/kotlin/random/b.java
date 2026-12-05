package kotlin.random;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends kotlin.random.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f87475c = new a();

    public static final class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public final Object initialValue() {
            return new java.util.Random();
        }
    }

    @Override // kotlin.random.a
    public final java.util.Random h() {
        Object obj = this.f87475c.get();
        obj.getClass();
        return (java.util.Random) obj;
    }
}
