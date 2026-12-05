package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f10409a;
    public static final e0 b;

    static {
        v0 v0Var = v0.f10478c;
        e0 e0Var = null;
        try {
            e0Var = (e0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f10409a = e0Var;
        b = new e0();
    }
}
