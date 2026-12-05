package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class w implements n0 {
    public static final w b = new w(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10480a;

    public /* synthetic */ w(int i2) {
        this.f10480a = i2;
    }

    @Override // androidx.datastore.preferences.protobuf.n0
    public final x0 a(Class cls) {
        switch (this.f10480a) {
            case 0:
                if (!z.class.isAssignableFrom(cls)) {
                    com.google.gson.internal.c.t("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (x0) z.d(cls.asSubclass(z.class)).c(GeneratedMessageLite$MethodToInvoke.BUILD_MESSAGE_INFO);
                } catch (Exception e2) {
                    retrofit2.b.c("Unable to get message info for ".concat(cls.getName()), e2);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.n0
    public final boolean b(Class cls) {
        switch (this.f10480a) {
            case 0:
                return z.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
