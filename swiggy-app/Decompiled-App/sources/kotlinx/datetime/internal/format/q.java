package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutablePropertyReference1Impl f88397a;
    public final String b;

    public q(MutablePropertyReference1Impl mutablePropertyReference1Impl, String str) {
        str.getClass();
        this.f88397a = mutablePropertyReference1Impl;
        this.b = str;
    }

    public final Object a(Object obj) {
        Object obj2 = this.f88397a.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        defpackage.e.f(androidx.camera.camera2.internal.l.v(new StringBuilder("Field "), this.b, " is not set"));
        return null;
    }

    public final Object b(Object obj, Object obj2) {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = this.f88397a;
        Object obj3 = mutablePropertyReference1Impl.get(obj);
        if (obj3 == null) {
            mutablePropertyReference1Impl.f(obj, obj2);
            return null;
        }
        if (obj3.equals(obj2)) {
            return null;
        }
        return obj3;
    }

    public /* synthetic */ q(MutablePropertyReference1Impl mutablePropertyReference1Impl) {
        this(mutablePropertyReference1Impl, mutablePropertyReference1Impl.getName());
    }
}
