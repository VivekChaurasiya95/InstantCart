package androidx.sqlite;

/* JADX INFO: loaded from: classes.dex */
public interface c extends AutoCloseable {
    String R0(int i2);

    void b(int i2, long j2);

    int getColumnCount();

    String getColumnName(int i2);

    long getLong(int i2);

    void i(int i2);

    boolean isNull(int i2);

    void reset();

    boolean s1();

    void y(int i2, String str);
}
