package kotlinx.datetime.format;

/* JADX INFO: loaded from: classes8.dex */
public interface h0 {
    void a(AmPmMarker amPmMarker);

    Integer c();

    Integer d();

    default void g(kotlinx.datetime.internal.a aVar) {
        m(aVar != null ? Integer.valueOf(aVar.a(9)) : null);
    }

    Integer h();

    void i(Integer num);

    AmPmMarker k();

    void l(Integer num);

    void m(Integer num);

    Integer o();

    void p(Integer num);

    default kotlinx.datetime.internal.a r() {
        Integer numC = c();
        if (numC != null) {
            return new kotlinx.datetime.internal.a(numC.intValue(), 9);
        }
        return null;
    }

    void w(Integer num);

    Integer x();
}
