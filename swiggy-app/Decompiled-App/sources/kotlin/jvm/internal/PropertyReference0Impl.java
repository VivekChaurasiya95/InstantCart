package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes8.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(p pVar, String str, String str2) {
        super(CallableReference.NO_RECEIVER, pVar.d(), str, str2, !(pVar instanceof kotlin.reflect.c) ? 1 : 0);
    }

    public Object get() {
        getGetter();
        throw null;
    }
}
